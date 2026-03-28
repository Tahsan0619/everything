@extends('layouts.app')

@section('title', 'Terms & Conditions – BazarBD')

@section('content')
<div class="max-w-4xl mx-auto px-4 py-8">
    @include('components.breadcrumb', ['items' => [['label' => 'Home', 'url' => '/'], ['label' => 'Terms & Conditions']]])

    <div class="bg-white rounded-xl shadow-sm border p-6 md:p-10">
        <h1 class="text-3xl font-bold text-gray-900 mb-2">Terms & Conditions</h1>
        <p class="text-sm text-gray-500 mb-8">Last updated: {{ now()->format('F d, Y') }}</p>

        <div x-data="{ open: null }" class="space-y-4">
            @php
            $sections = [
                ['title' => '1. Acceptance of Terms', 'content' => 'By accessing and using BazarBD ("the Platform"), you agree to be bound by these Terms & Conditions. If you do not agree, please do not use the Platform. BazarBD reserves the right to modify these terms at any time. Continued use after changes constitutes acceptance.'],
                ['title' => '2. Account Registration', 'content' => 'Users must provide accurate, current, and complete information during registration. You are responsible for maintaining the confidentiality of your account credentials. You must be at least 18 years old or have parental/guardian consent. Each person may maintain only one buyer account. BazarBD reserves the right to suspend or terminate accounts that violate these terms.'],
                ['title' => '3. Buyer Responsibilities', 'content' => 'Buyers agree to use the Platform only for lawful purposes. You must provide accurate shipping addresses and contact information. Payment must be completed through approved payment methods (bKash, Nagad, SSLCommerz, COD). Buyers are responsible for examining products upon receipt and reporting issues within 7 days.'],
                ['title' => '4. Vendor Responsibilities', 'content' => 'Vendors must complete KYC verification before selling. All product listings must be accurate, including descriptions, images, and pricing. Vendors are responsible for order fulfillment, product quality, and timely shipping. Commission rates are set by BazarBD and may vary by category. Vendors must comply with all applicable Bangladesh laws and regulations.'],
                ['title' => '5. Product Listings', 'content' => 'All products must comply with Bangladesh laws. Prohibited items include illegal goods, counterfeit products, weapons, and restricted substances. BazarBD reserves the right to remove any listing that violates these policies. Product images must accurately represent the item being sold.'],
                ['title' => '6. Pricing & Payments', 'content' => 'All prices are listed in Bangladeshi Taka (BDT). Vendors set their own prices, and BazarBD is not responsible for pricing errors by vendors. Payment processing is handled through secure third-party providers. Cash on Delivery is available for select areas within Bangladesh.'],
                ['title' => '7. Shipping & Delivery', 'content' => 'Delivery is facilitated through our courier partners: Steadfast, Pathao, Paperfly, and RedX. Delivery times vary by location and vendor. Shipping costs are calculated based on weight, dimensions, and destination. BazarBD is not liable for delays caused by courier partners or force majeure.'],
                ['title' => '8. Returns & Refunds', 'content' => 'Returns are accepted within 7 days of delivery for eligible products. Products must be unused and in original packaging. Refunds are processed to the original payment method within 5-10 business days. Return shipping costs may apply unless the return is due to vendor error. See our Return Policy page for detailed procedures.'],
                ['title' => '9. Reviews & Ratings', 'content' => 'Only verified buyers can leave reviews. Reviews must be honest, relevant, and not contain offensive content. BazarBD reserves the right to remove reviews that violate community guidelines. Vendors may respond to reviews professionally.'],
                ['title' => '10. Intellectual Property', 'content' => 'All BazarBD branding, logos, and website content are proprietary. Vendors retain ownership of their product content but grant BazarBD a license to display and promote their listings. Users may not copy, reproduce, or distribute Platform content without permission.'],
                ['title' => '11. Limitation of Liability', 'content' => 'BazarBD acts as a marketplace facilitator and is not a party to transactions between buyers and vendors. We are not liable for product quality, vendor misrepresentation, or delivery issues beyond our reasonable control. Our maximum liability is limited to the fees paid by the user for the specific transaction in question.'],
                ['title' => '12. Dispute Resolution', 'content' => 'Disputes between buyers and vendors should first be resolved through our Support Ticket system. BazarBD may mediate disputes at its discretion. Unresolved disputes shall be governed by Bangladesh law and subject to the jurisdiction of courts in Dhaka.'],
                ['title' => '13. Privacy', 'content' => 'Your use of BazarBD is also governed by our Privacy Policy. By using the Platform, you consent to the collection and use of information as described in our Privacy Policy.'],
                ['title' => '14. Contact Information', 'content' => 'For questions or concerns regarding these Terms & Conditions, please contact us through our Contact page or email support@bazarbd.com.'],
            ];
            @endphp

            @foreach($sections as $index => $section)
            <div class="border rounded-lg overflow-hidden">
                <button @click="open === {{ $index }} ? open = null : open = {{ $index }}" class="w-full flex items-center justify-between p-4 text-left hover:bg-gray-50 transition">
                    <span class="font-semibold text-gray-800">{{ $section['title'] }}</span>
                    <svg :class="open === {{ $index }} && 'rotate-180'" class="w-5 h-5 text-gray-400 transition-transform" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 9l-7 7-7-7"/></svg>
                </button>
                <div x-show="open === {{ $index }}" x-collapse class="px-4 pb-4">
                    <p class="text-gray-600 leading-relaxed">{{ $section['content'] }}</p>
                </div>
            </div>
            @endforeach
        </div>

        <div class="mt-8 text-center">
            <button onclick="window.print()" class="text-[var(--division-primary)] hover:underline text-sm">🖨️ Print this page</button>
        </div>
    </div>
</div>
@endsection
