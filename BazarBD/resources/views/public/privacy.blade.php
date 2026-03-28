@extends('layouts.app')

@section('title', 'Privacy Policy – BazarBD')

@section('content')
<div class="max-w-4xl mx-auto px-4 py-8">
    @include('components.breadcrumb', ['items' => [['label' => 'Home', 'url' => '/'], ['label' => 'Privacy Policy']]])

    <div class="bg-white rounded-xl shadow-sm border p-6 md:p-10">
        <h1 class="text-3xl font-bold text-gray-900 mb-2">Privacy Policy</h1>
        <p class="text-sm text-gray-500 mb-8">Last updated: {{ now()->format('F d, Y') }}</p>

        <div x-data="{ open: null }" class="space-y-4">
            @php
            $sections = [
                ['title' => '1. Information We Collect', 'content' => '<strong>Personal Information:</strong> Name, email address, phone number, shipping/billing addresses, date of birth, and profile information you provide during registration.<br><br><strong>Transaction Data:</strong> Order details, payment information (processed securely through bKash, Nagad, SSLCommerz), shipping preferences, and purchase history.<br><br><strong>Device & Usage Data:</strong> IP address, browser type, device information, operating system, pages visited, time spent on pages, and referring URLs.<br><br><strong>Location Data:</strong> With your consent, approximate geographic location based on IP address or browser geolocation to provide division-specific shopping experiences.'],
                ['title' => '2. How We Use Your Information', 'content' => 'We use collected information to: process and fulfill orders; provide customer support; personalize your shopping experience based on your division/district; send order updates and delivery notifications; improve our platform and services; detect and prevent fraud; comply with legal obligations; send promotional communications (with your consent).'],
                ['title' => '3. Information Sharing', 'content' => 'We share information with: <strong>Vendors</strong> – necessary order details for fulfillment; <strong>Courier Partners</strong> (Steadfast, Pathao, Paperfly, RedX) – shipping addresses and contact info for delivery; <strong>Payment Processors</strong> (bKash, Nagad, SSLCommerz) – payment transaction data; <strong>Service Providers</strong> – hosting, analytics, and email service providers. We do NOT sell your personal information to third parties.'],
                ['title' => '4. Data Security', 'content' => 'We implement industry-standard security measures including: SSL/TLS encryption for all data transmission; secure password hashing; regular security audits; access controls for employee data access; PCI-compliant payment processing through third-party providers. Despite our efforts, no method of electronic transmission or storage is 100% secure.'],
                ['title' => '5. Cookie Policy', 'content' => '<strong>Essential Cookies:</strong> Required for platform functionality (authentication, cart, CSRF protection).<br><br><strong>Preference Cookies:</strong> Store your division preference, language setting, and display preferences (stored for 365 days).<br><br><strong>Analytics Cookies:</strong> Help us understand how visitors interact with the platform.<br><br>You can manage cookies through your browser settings. Disabling essential cookies may affect platform functionality.'],
                ['title' => '6. Your Rights', 'content' => 'You have the right to: access your personal data; correct inaccurate information; request deletion of your account and data; opt out of marketing communications; export your data; withdraw consent for location tracking. To exercise these rights, visit your Account Settings or contact our support team.'],
                ['title' => '7. Data Retention', 'content' => 'We retain personal data for as long as your account is active or as needed to provide services. Order history is retained for 3 years for legal and accounting purposes. After account deletion, data is anonymized or deleted within 30 days, except where retention is required by law.'],
                ['title' => '8. Children\'s Privacy', 'content' => 'BazarBD is not intended for children under 18. We do not knowingly collect personal information from children. If we discover that a child under 18 has provided personal data, we will promptly delete it.'],
                ['title' => '9. Third-Party Links', 'content' => 'Our platform may contain links to third-party websites. We are not responsible for the privacy practices of other sites. We encourage you to read the privacy policies of any external sites you visit.'],
                ['title' => '10. Changes to This Policy', 'content' => 'We may update this Privacy Policy periodically. Changes will be posted on this page with an updated "Last updated" date. Significant changes will be communicated via email or platform notification. Continued use after changes constitutes acceptance.'],
                ['title' => '11. Contact Us', 'content' => 'For privacy-related inquiries, contact us at:<br>Email: privacy@bazarbd.com<br>Phone: +880 1XXX-XXXXXX<br>Or visit our <a href="/contact" class="text-[var(--division-primary)] hover:underline">Contact Page</a>.'],
            ];
            @endphp

            @foreach($sections as $index => $section)
            <div class="border rounded-lg overflow-hidden">
                <button @click="open === {{ $index }} ? open = null : open = {{ $index }}" class="w-full flex items-center justify-between p-4 text-left hover:bg-gray-50 transition">
                    <span class="font-semibold text-gray-800">{{ $section['title'] }}</span>
                    <svg :class="open === {{ $index }} && 'rotate-180'" class="w-5 h-5 text-gray-400 transition-transform" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 9l-7 7-7-7"/></svg>
                </button>
                <div x-show="open === {{ $index }}" x-collapse class="px-4 pb-4">
                    <div class="text-gray-600 leading-relaxed">{!! $section['content'] !!}</div>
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
