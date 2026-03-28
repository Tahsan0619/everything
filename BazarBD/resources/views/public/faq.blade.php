@extends('layouts.app')

@section('title', 'FAQ – BazarBD')

@section('content')
<div class="max-w-4xl mx-auto px-4 py-8">
    @include('components.breadcrumb', ['items' => [['label' => 'Home', 'url' => '/'], ['label' => 'FAQ']]])

    <h1 class="text-3xl font-bold text-gray-900 mb-2">Frequently Asked Questions</h1>
    <p class="text-gray-600 mb-8">Find answers to common questions about shopping, selling, and using BazarBD.</p>

    <!-- Search FAQ -->
    <div class="mb-8" x-data="{ search: '', filter(text) { return !this.search || text.toLowerCase().includes(this.search.toLowerCase()) } }">
        <div class="relative">
            <svg class="absolute left-3 top-1/2 -translate-y-1/2 w-5 h-5 text-gray-400" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z"/></svg>
            <input type="text" x-model="search" placeholder="Search FAQ..." class="w-full pl-10 pr-4 py-3 border rounded-xl focus:ring-2 focus:ring-[var(--division-primary)] focus:border-transparent">
        </div>

        <!-- Buyers FAQ -->
        <div class="mt-8" x-show="filter('buyer shopping order payment delivery cart checkout')">
            <h2 class="text-xl font-bold text-gray-800 mb-4 flex items-center gap-2">
                <span class="w-8 h-8 bg-blue-100 text-blue-600 rounded-lg flex items-center justify-center text-sm">🛒</span>
                For Buyers
            </h2>
            <div x-data="{ open: null }" class="space-y-3 mb-10">
                @php
                $buyerFaqs = [
                    ['q' => 'How do I create an account?', 'a' => 'Click "Register" in the top navigation bar. Fill in your name, email, phone number, and create a password. You can also register using your social media accounts. After registration, verify your email to activate your account.'],
                    ['q' => 'What payment methods are accepted?', 'a' => 'BazarBD supports bKash, Nagad, SSLCommerz (credit/debit cards, net banking), and Cash on Delivery (COD). COD is available in select areas within Bangladesh.'],
                    ['q' => 'How can I track my order?', 'a' => 'Go to your Dashboard → Orders, click on the order you want to track. You\'ll see real-time tracking with status updates: Pending → Processing → Shipped → In Transit → Delivered. You also receive SMS/email notifications at each stage.'],
                    ['q' => 'How do I return a product?', 'a' => 'If you\'re within the 7-day return window, go to your Orders page, select the item, and click "Request Return". Provide a reason and photos if applicable. Once approved, a courier will be arranged for pickup. See our Return Policy page for details.'],
                    ['q' => 'How long does delivery take?', 'a' => 'Delivery times vary by location: Dhaka city: 1-3 days, Division headquarters: 2-4 days, Districts: 3-5 days, Remote areas: 5-7 days. Vendors process orders within 1-2 business days before shipping.'],
                    ['q' => 'Can I cancel my order?', 'a' => 'You can cancel your order if it hasn\'t been shipped yet. Go to your Orders page and click "Cancel Order". If the order has already been shipped, you\'ll need to wait for delivery and then initiate a return.'],
                    ['q' => 'What is the Loyalty Points program?', 'a' => 'Earn points on every purchase! Points can be redeemed for discounts on future orders. Check your Dashboard to see your points balance and redemption options.'],
                    ['q' => 'How do I use a coupon code?', 'a' => 'At checkout, enter your coupon code in the "Apply Coupon" field. The discount will be applied to your order total. Some coupons are vendor-specific and apply only to products from that vendor.'],
                ];
                @endphp
                @foreach($buyerFaqs as $i => $faq)
                <div class="border rounded-lg" x-show="filter('{{ strtolower($faq['q'] . ' ' . $faq['a']) }}')">
                    <button @click="open === {{ $i }} ? open = null : open = {{ $i }}" class="w-full flex items-center justify-between p-4 text-left hover:bg-gray-50 transition">
                        <span class="font-medium text-gray-800">{{ $faq['q'] }}</span>
                        <svg :class="open === {{ $i }} && 'rotate-180'" class="w-5 h-5 text-gray-400 transition-transform flex-shrink-0 ml-2" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 9l-7 7-7-7"/></svg>
                    </button>
                    <div x-show="open === {{ $i }}" x-collapse class="px-4 pb-4">
                        <p class="text-gray-600 text-sm">{{ $faq['a'] }}</p>
                        <div class="mt-3 flex items-center gap-2 text-xs text-gray-400">
                            <span>Was this helpful?</span>
                            <button @click="$el.closest('div').querySelector('.thanks').classList.remove('hidden'); $el.closest('.flex').classList.add('hidden')" class="text-green-600 hover:underline">👍 Yes</button>
                            <button @click="$el.closest('div').querySelector('.thanks').classList.remove('hidden'); $el.closest('.flex').classList.add('hidden')" class="text-red-600 hover:underline">👎 No</button>
                        </div>
                        <p class="thanks hidden text-xs text-green-600 mt-2">Thanks for your feedback!</p>
                    </div>
                </div>
                @endforeach
            </div>
        </div>

        <!-- Vendors FAQ -->
        <div x-show="filter('vendor sell store shop kyc commission payout earnings products listing')">
            <h2 class="text-xl font-bold text-gray-800 mb-4 flex items-center gap-2">
                <span class="w-8 h-8 bg-green-100 text-green-600 rounded-lg flex items-center justify-center text-sm">🏪</span>
                For Vendors
            </h2>
            <div x-data="{ open: null }" class="space-y-3 mb-10">
                @php
                $vendorFaqs = [
                    ['q' => 'How do I become a vendor on BazarBD?', 'a' => 'Click "Become a Vendor" on the homepage or register page. Fill in your business details, upload required KYC documents (NID, trade license if applicable), and submit for verification. Our team reviews applications within 2-3 business days.'],
                    ['q' => 'What are the commission rates?', 'a' => 'Commission rates vary by product category, typically ranging from 5% to 15%. You can view the exact commission rate for each category in your Vendor Dashboard under Settings. Commission is deducted automatically from each sale.'],
                    ['q' => 'How do I get paid?', 'a' => 'Earnings are available for withdrawal after a 7-day holding period (to cover potential returns). You can withdraw to bKash, Nagad, or bank transfer. Minimum withdrawal amount is ৳500. Payouts are processed within 1-3 business days.'],
                    ['q' => 'How do I list a product?', 'a' => 'Go to Vendor Dashboard → Products → Add New Product. Fill in all details including title, description, price, images (up to 8), variants, and shipping information. Products are reviewed and approved within 24 hours.'],
                    ['q' => 'Can I run promotions and flash sales?', 'a' => 'Yes! Go to your Vendor Dashboard → Flash Sales to create time-limited deals with discounted prices. You can also create coupon codes under the Coupons section for specific products or your entire store.'],
                    ['q' => 'What KYC documents are required?', 'a' => 'Required: National ID (NID) card, a selfie for verification, and a phone number. For business accounts, a trade license is also required. All documents are securely stored and used only for verification purposes.'],
                    ['q' => 'How do I handle returns?', 'a' => 'When a buyer requests a return, you\'ll receive a notification. Review the return request and approve/reject within 48 hours. If approved, a courier will pick up the item. Once received, inspect the item and confirm the return for refund processing.'],
                ];
                @endphp
                @foreach($vendorFaqs as $i => $faq)
                <div class="border rounded-lg" x-show="filter('{{ strtolower($faq['q'] . ' ' . $faq['a']) }}')">
                    <button @click="open === {{ $i }} ? open = null : open = {{ $i }}" class="w-full flex items-center justify-between p-4 text-left hover:bg-gray-50 transition">
                        <span class="font-medium text-gray-800">{{ $faq['q'] }}</span>
                        <svg :class="open === {{ $i }} && 'rotate-180'" class="w-5 h-5 text-gray-400 transition-transform flex-shrink-0 ml-2" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 9l-7 7-7-7"/></svg>
                    </button>
                    <div x-show="open === {{ $i }}" x-collapse class="px-4 pb-4">
                        <p class="text-gray-600 text-sm">{{ $faq['a'] }}</p>
                        <div class="mt-3 flex items-center gap-2 text-xs text-gray-400">
                            <span>Was this helpful?</span>
                            <button @click="$el.closest('div').querySelector('.thanks').classList.remove('hidden'); $el.closest('.flex').classList.add('hidden')" class="text-green-600 hover:underline">👍 Yes</button>
                            <button @click="$el.closest('div').querySelector('.thanks').classList.remove('hidden'); $el.closest('.flex').classList.add('hidden')" class="text-red-600 hover:underline">👎 No</button>
                        </div>
                        <p class="thanks hidden text-xs text-green-600 mt-2">Thanks for your feedback!</p>
                    </div>
                </div>
                @endforeach
            </div>
        </div>

        <!-- General FAQ -->
        <div x-show="filter('general account security password email contact support')">
            <h2 class="text-xl font-bold text-gray-800 mb-4 flex items-center gap-2">
                <span class="w-8 h-8 bg-purple-100 text-purple-600 rounded-lg flex items-center justify-center text-sm">ℹ️</span>
                General
            </h2>
            <div x-data="{ open: null }" class="space-y-3 mb-10">
                @php
                $generalFaqs = [
                    ['q' => 'Is BazarBD available nationwide?', 'a' => 'Yes! BazarBD serves all 8 divisions and 64 districts of Bangladesh. Delivery times and availability may vary by location. Use the division selector on the homepage to see products and vendors relevant to your area.'],
                    ['q' => 'How do I reset my password?', 'a' => 'Click "Forgot Password" on the login page. Enter your registered email address, and we\'ll send a password reset link. The link is valid for 60 minutes. You can also reset via OTP sent to your registered phone number.'],
                    ['q' => 'How can I contact BazarBD support?', 'a' => 'You can reach us through: the Contact page on our website, support tickets from your Dashboard, email at support@bazarbd.com, or phone at +880 1XXX-XXXXXX. Our support team is available Sunday-Thursday, 9am-6pm BST.'],
                    ['q' => 'Is my personal information safe?', 'a' => 'Yes. We use industry-standard encryption (SSL/TLS) for all data transmission. Payment information is processed through PCI-compliant third-party providers. We never share your personal data with unauthorized parties. See our Privacy Policy for details.'],
                    ['q' => 'What languages does BazarBD support?', 'a' => 'BazarBD is currently available in English and Bangla (বাংলা). You can switch languages using the language selector in the navigation bar.'],
                    ['q' => 'How do I report a problem or suspicious activity?', 'a' => 'Use the Support Ticket system in your Dashboard, or contact us directly through the Contact page. For urgent security concerns, email security@bazarbd.com immediately.'],
                ];
                @endphp
                @foreach($generalFaqs as $i => $faq)
                <div class="border rounded-lg" x-show="filter('{{ strtolower($faq['q'] . ' ' . $faq['a']) }}')">
                    <button @click="open === {{ $i }} ? open = null : open = {{ $i }}" class="w-full flex items-center justify-between p-4 text-left hover:bg-gray-50 transition">
                        <span class="font-medium text-gray-800">{{ $faq['q'] }}</span>
                        <svg :class="open === {{ $i }} && 'rotate-180'" class="w-5 h-5 text-gray-400 transition-transform flex-shrink-0 ml-2" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 9l-7 7-7-7"/></svg>
                    </button>
                    <div x-show="open === {{ $i }}" x-collapse class="px-4 pb-4">
                        <p class="text-gray-600 text-sm">{{ $faq['a'] }}</p>
                        <div class="mt-3 flex items-center gap-2 text-xs text-gray-400">
                            <span>Was this helpful?</span>
                            <button @click="$el.closest('div').querySelector('.thanks').classList.remove('hidden'); $el.closest('.flex').classList.add('hidden')" class="text-green-600 hover:underline">👍 Yes</button>
                            <button @click="$el.closest('div').querySelector('.thanks').classList.remove('hidden'); $el.closest('.flex').classList.add('hidden')" class="text-red-600 hover:underline">👎 No</button>
                        </div>
                        <p class="thanks hidden text-xs text-green-600 mt-2">Thanks for your feedback!</p>
                    </div>
                </div>
                @endforeach
            </div>
        </div>
    </div>

    <div class="bg-gray-50 rounded-xl p-6 text-center">
        <p class="text-gray-700 mb-2">Still have questions?</p>
        <a href="{{ route('contact') }}" class="inline-block bg-[var(--division-primary)] text-white px-6 py-2 rounded-lg hover:opacity-90 transition">Contact Support</a>
    </div>
</div>
@endsection
