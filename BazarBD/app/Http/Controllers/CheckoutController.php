<?php

namespace App\Http\Controllers;

use App\Models\Address;
use App\Models\Cart;
use App\Models\Coupon;
use App\Models\District;
use App\Models\Division;
use App\Models\Order;
use App\Models\OrderItem;
use Illuminate\Http\Request;
use Illuminate\Support\Facades\Auth;
use Illuminate\Support\Facades\DB;

class CheckoutController extends Controller
{
    public function index()
    {
        $cartItems = Cart::where('user_id', Auth::id())
            ->with(['product.vendor', 'product.images'])
            ->get();

        if ($cartItems->isEmpty()) {
            return redirect()->route('cart.index')->with('error', 'Your cart is empty.');
        }

        $subtotal = $cartItems->sum(fn($item) => $item->product->effective_price * $item->quantity);

        $addresses = Address::where('user_id', Auth::id())->latest()->get();
        $divisions = Division::where('is_active', true)->orderBy('name')->get();

        return view('checkout.index', compact('cartItems', 'subtotal', 'addresses', 'divisions'));
    }

    public function store(Request $request)
    {
        $validated = $request->validate([
            'address_id' => ['required_without:new_address', 'nullable', 'exists:addresses,id'],
            'new_address' => ['sometimes', 'boolean'],
            'address_name' => ['required_if:new_address,1', 'nullable', 'string', 'max:255'],
            'address_phone' => ['required_if:new_address,1', 'nullable', 'string', 'max:20'],
            'address_line' => ['required_if:new_address,1', 'nullable', 'string', 'max:500'],
            'address_division_id' => ['required_if:new_address,1', 'nullable', 'exists:divisions,id'],
            'address_district_id' => ['required_if:new_address,1', 'nullable', 'exists:districts,id'],
            'address_postal_code' => ['nullable', 'string', 'max:10'],
            'payment_method' => ['required', 'in:bkash,nagad,sslcommerz,cod'],
            'coupon_code' => ['nullable', 'string'],
            'notes' => ['nullable', 'string', 'max:500'],
        ]);

        $cartItems = Cart::where('user_id', Auth::id())
            ->with(['product.vendor'])
            ->get();

        if ($cartItems->isEmpty()) {
            return redirect()->route('cart.index')->with('error', 'Your cart is empty.');
        }

        DB::beginTransaction();

        try {
            // Resolve address
            if ($request->boolean('new_address')) {
                $address = Address::create([
                    'user_id' => Auth::id(),
                    'label' => $validated['address_name'] ?? 'Home',
                    'recipient_name' => $validated['address_name'],
                    'phone' => $validated['address_phone'],
                    'address_line_1' => $validated['address_line'],
                    'division_id' => $validated['address_division_id'],
                    'district_id' => $validated['address_district_id'],
                    'postal_code' => $validated['address_postal_code'] ?? null,
                ]);
            } else {
                $address = Address::where('id', $validated['address_id'])
                    ->where('user_id', Auth::id())
                    ->firstOrFail();
            }

            $subtotal = $cartItems->sum(fn($item) => $item->product->effective_price * $item->quantity);
            $discount = 0;

            // Apply coupon
            if ($request->filled('coupon_code')) {
                $coupon = Coupon::where('code', $request->coupon_code)->first();
                if ($coupon && $coupon->isValid()) {
                    $discount = $coupon->calculateDiscount($subtotal);
                    $coupon->increment('used_count');
                }
            }

            $shippingFee = 60; // Default shipping fee in BDT
            $total = $subtotal - $discount + $shippingFee;

            // Create order
            $order = Order::create([
                'user_id' => Auth::id(),
                'order_number' => Order::generateOrderNumber(),
                'address_id' => $address->id,
                'subtotal' => $subtotal,
                'discount' => $discount,
                'shipping_fee' => $shippingFee,
                'total' => $total,
                'payment_method' => $validated['payment_method'],
                'payment_status' => $validated['payment_method'] === 'cod' ? 'pending' : 'pending',
                'status' => 'pending',
                'notes' => $validated['notes'] ?? null,
                'coupon_code' => $request->coupon_code,
            ]);

            // Create order items
            foreach ($cartItems as $cartItem) {
                OrderItem::create([
                    'order_id' => $order->id,
                    'product_id' => $cartItem->product_id,
                    'vendor_id' => $cartItem->product->vendor_id,
                    'variant_id' => $cartItem->variant_id,
                    'product_name' => $cartItem->product->name,
                    'quantity' => $cartItem->quantity,
                    'price' => $cartItem->product->effective_price,
                    'total' => $cartItem->product->effective_price * $cartItem->quantity,
                ]);

                // Decrement stock
                $cartItem->product->decrement('stock', $cartItem->quantity);
            }

            // Clear cart
            Cart::where('user_id', Auth::id())->delete();

            DB::commit();

            return redirect()->route('checkout.success', $order)->with('success', 'Order placed successfully!');
        } catch (\Exception $e) {
            DB::rollBack();
            return back()->with('error', 'Something went wrong. Please try again.');
        }
    }

    public function success(Order $order)
    {
        if ($order->user_id !== Auth::id()) {
            abort(403);
        }

        $order->load(['items.product', 'address']);

        return view('checkout.success', compact('order'));
    }

    public function failed(Order $order)
    {
        if ($order->user_id !== Auth::id()) {
            abort(403);
        }

        return view('checkout.failed', compact('order'));
    }

    public function getDistricts(Division $division)
    {
        $districts = District::where('division_id', $division->id)->orderBy('name')->get(['id', 'name']);
        return response()->json($districts);
    }
}
