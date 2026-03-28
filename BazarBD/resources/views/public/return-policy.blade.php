@extends('layouts.app')

@section('title', 'Return Policy – BazarBD')

@section('content')
<div class="max-w-4xl mx-auto px-4 py-8">
    @include('components.breadcrumb', ['items' => [['label' => 'Home', 'url' => '/'], ['label' => 'Return Policy']]])

    <div class="bg-white rounded-xl shadow-sm border p-6 md:p-10">
        <h1 class="text-3xl font-bold text-gray-900 mb-2">Return & Refund Policy</h1>
        <p class="text-sm text-gray-500 mb-8">Last updated: {{ now()->format('F d, Y') }}</p>

        <!-- Return Window Highlight -->
        <div class="bg-green-50 border border-green-200 rounded-xl p-6 mb-8 text-center">
            <div class="text-4xl mb-2">📦</div>
            <h2 class="text-2xl font-bold text-green-800">7-Day Return Window</h2>
            <p class="text-green-700 mt-1">Return eligible items within 7 days of delivery, hassle-free.</p>
        </div>

        <!-- Step-by-Step Process -->
        <h2 class="text-xl font-bold text-gray-900 mb-4">How to Return an Item</h2>
        <div class="grid md:grid-cols-4 gap-4 mb-10">
            @php
            $steps = [
                ['icon' => '📋', 'title' => 'Step 1', 'desc' => 'Go to your Orders page and select the item you want to return.'],
                ['icon' => '✍️', 'title' => 'Step 2', 'desc' => 'Click "Request Return" and fill in the reason and upload photos if applicable.'],
                ['icon' => '📬', 'title' => 'Step 3', 'desc' => 'Pack the item securely in original packaging. A courier will be arranged for pickup.'],
                ['icon' => '💰', 'title' => 'Step 4', 'desc' => 'Once received and verified, your refund will be processed within 5-10 business days.'],
            ];
            @endphp
            @foreach($steps as $step)
            <div class="bg-gray-50 rounded-lg p-4 text-center">
                <div class="text-3xl mb-2">{{ $step['icon'] }}</div>
                <h3 class="font-bold text-gray-800 mb-1">{{ $step['title'] }}</h3>
                <p class="text-sm text-gray-600">{{ $step['desc'] }}</p>
            </div>
            @endforeach
        </div>

        <!-- Condition Guidelines -->
        <h2 class="text-xl font-bold text-gray-900 mb-4">Return Conditions</h2>
        <div class="grid md:grid-cols-2 gap-6 mb-10">
            <div class="border border-green-200 rounded-lg p-5">
                <h3 class="font-bold text-green-700 mb-3">✅ Eligible for Return</h3>
                <ul class="space-y-2 text-sm text-gray-600">
                    <li class="flex items-start gap-2"><span class="text-green-500 mt-0.5">•</span> Item received within the last 7 days</li>
                    <li class="flex items-start gap-2"><span class="text-green-500 mt-0.5">•</span> Product is unused, unaltered, and in original condition</li>
                    <li class="flex items-start gap-2"><span class="text-green-500 mt-0.5">•</span> Original packaging and tags are intact</li>
                    <li class="flex items-start gap-2"><span class="text-green-500 mt-0.5">•</span> Wrong or defective item received</li>
                    <li class="flex items-start gap-2"><span class="text-green-500 mt-0.5">•</span> Item differs significantly from listing description</li>
                    <li class="flex items-start gap-2"><span class="text-green-500 mt-0.5">•</span> Missing items or accessories from the order</li>
                </ul>
            </div>
            <div class="border border-red-200 rounded-lg p-5">
                <h3 class="font-bold text-red-700 mb-3">❌ Not Eligible for Return</h3>
                <ul class="space-y-2 text-sm text-gray-600">
                    <li class="flex items-start gap-2"><span class="text-red-500 mt-0.5">•</span> More than 7 days since delivery</li>
                    <li class="flex items-start gap-2"><span class="text-red-500 mt-0.5">•</span> Product has been used, washed, or altered</li>
                    <li class="flex items-start gap-2"><span class="text-red-500 mt-0.5">•</span> Original packaging or tags removed</li>
                    <li class="flex items-start gap-2"><span class="text-red-500 mt-0.5">•</span> Perishable goods (food, flowers)</li>
                    <li class="flex items-start gap-2"><span class="text-red-500 mt-0.5">•</span> Intimate items (underwear, swimwear)</li>
                    <li class="flex items-start gap-2"><span class="text-red-500 mt-0.5">•</span> Digital products or gift cards</li>
                    <li class="flex items-start gap-2"><span class="text-red-500 mt-0.5">•</span> Items marked as "Final Sale" or "Non-Returnable"</li>
                </ul>
            </div>
        </div>

        <!-- Refund Methods -->
        <h2 class="text-xl font-bold text-gray-900 mb-4">Refund Methods</h2>
        <div class="bg-gray-50 rounded-lg p-5 mb-10">
            <div class="overflow-x-auto">
                <table class="w-full text-sm">
                    <thead>
                        <tr class="border-b">
                            <th class="text-left py-2 font-semibold text-gray-800">Payment Method</th>
                            <th class="text-left py-2 font-semibold text-gray-800">Refund To</th>
                            <th class="text-left py-2 font-semibold text-gray-800">Processing Time</th>
                        </tr>
                    </thead>
                    <tbody class="text-gray-600">
                        <tr class="border-b"><td class="py-2">bKash</td><td>Original bKash account</td><td>3-5 business days</td></tr>
                        <tr class="border-b"><td class="py-2">Nagad</td><td>Original Nagad account</td><td>3-5 business days</td></tr>
                        <tr class="border-b"><td class="py-2">SSLCommerz (Card/Bank)</td><td>Original card/bank</td><td>5-10 business days</td></tr>
                        <tr><td class="py-2">Cash on Delivery</td><td>bKash/Nagad (your choice)</td><td>3-5 business days</td></tr>
                    </tbody>
                </table>
            </div>
        </div>

        <!-- FAQ -->
        <h2 class="text-xl font-bold text-gray-900 mb-4">Frequently Asked Questions</h2>
        <div x-data="{ open: null }" class="space-y-3 mb-8">
            @php
            $faqs = [
                ['q' => 'Do I pay for return shipping?', 'a' => 'If the return is due to a vendor error (wrong item, defective product, or different from description), return shipping is free. For change-of-mind returns, a small return shipping fee may apply.'],
                ['q' => 'Can I exchange instead of return?', 'a' => 'Currently, we process returns and refunds. For exchanges, please return the original item and place a new order for the desired item.'],
                ['q' => 'What if my item arrived damaged?', 'a' => 'Please take photos of the damaged item and packaging, then submit a return request immediately. Damaged items are always eligible for a full refund including shipping.'],
                ['q' => 'How do I track my return?', 'a' => 'Once your return is approved and picked up, you can track the return shipment from your Orders page under the "Returns" tab.'],
                ['q' => 'What if the vendor rejects my return?', 'a' => 'If you believe the rejection is unfair, you can escalate the issue through our Support Ticket system and our team will review the case.'],
            ];
            @endphp
            @foreach($faqs as $i => $faq)
            <div class="border rounded-lg">
                <button @click="open === {{ $i }} ? open = null : open = {{ $i }}" class="w-full flex items-center justify-between p-4 text-left hover:bg-gray-50 transition">
                    <span class="font-medium text-gray-800">{{ $faq['q'] }}</span>
                    <svg :class="open === {{ $i }} && 'rotate-180'" class="w-5 h-5 text-gray-400 transition-transform flex-shrink-0 ml-2" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 9l-7 7-7-7"/></svg>
                </button>
                <div x-show="open === {{ $i }}" x-collapse class="px-4 pb-4">
                    <p class="text-gray-600 text-sm">{{ $faq['a'] }}</p>
                </div>
            </div>
            @endforeach
        </div>

        <div class="bg-blue-50 border border-blue-200 rounded-lg p-4 text-center">
            <p class="text-blue-800 text-sm">Need help with a return? <a href="{{ route('contact') }}" class="font-semibold hover:underline">Contact our support team</a></p>
        </div>
    </div>
</div>
@endsection
