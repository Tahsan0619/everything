<?php

namespace App\Http\Controllers;

use App\Models\Cart;
use App\Models\Product;
use Illuminate\Http\Request;
use Illuminate\Support\Facades\Auth;

class CartController extends Controller
{
    public function index()
    {
        $cartItems = collect();
        $total = 0;

        if (Auth::check()) {
            $cartItems = Cart::where('user_id', Auth::id())
                ->with(['product.vendor', 'product.images'])
                ->get();
            $total = $cartItems->sum(fn($item) => $item->product->effective_price * $item->quantity);
        }

        return view('public.cart', compact('cartItems', 'total'));
    }

    public function add(Request $request)
    {
        $request->validate([
            'product_id' => ['required', 'exists:products,id'],
            'quantity' => ['sometimes', 'integer', 'min:1'],
            'variant_id' => ['nullable', 'exists:product_variants,id'],
        ]);

        $product = Product::where('id', $request->product_id)
            ->where('status', 'published')
            ->firstOrFail();

        if ($product->isOutOfStock()) {
            return response()->json(['message' => 'Product is out of stock.'], 422);
        }

        $quantity = $request->get('quantity', 1);

        $cartItem = Cart::where('user_id', Auth::id())
            ->where('product_id', $product->id)
            ->where('variant_id', $request->variant_id)
            ->first();

        if ($cartItem) {
            $cartItem->update(['quantity' => $cartItem->quantity + $quantity]);
        } else {
            Cart::create([
                'user_id' => Auth::id(),
                'product_id' => $product->id,
                'variant_id' => $request->variant_id,
                'quantity' => $quantity,
                'price' => $product->effective_price,
            ]);
        }

        $cartCount = Cart::where('user_id', Auth::id())->sum('quantity');

        return response()->json([
            'message' => 'Product added to cart.',
            'cart_count' => $cartCount,
        ]);
    }

    public function update(Request $request, Cart $cart)
    {
        if ($cart->user_id !== Auth::id()) {
            abort(403);
        }

        $request->validate([
            'quantity' => ['required', 'integer', 'min:1'],
        ]);

        $cart->update(['quantity' => $request->quantity]);

        $cartItems = Cart::where('user_id', Auth::id())
            ->with('product')
            ->get();
        $total = $cartItems->sum(fn($item) => $item->product->effective_price * $item->quantity);

        return response()->json([
            'message' => 'Cart updated.',
            'total' => $total,
            'item_total' => $cart->product->effective_price * $request->quantity,
        ]);
    }

    public function remove(Cart $cart)
    {
        if ($cart->user_id !== Auth::id()) {
            abort(403);
        }

        $cart->delete();

        $cartCount = Cart::where('user_id', Auth::id())->sum('quantity');

        return response()->json([
            'message' => 'Item removed from cart.',
            'cart_count' => $cartCount,
        ]);
    }
}
