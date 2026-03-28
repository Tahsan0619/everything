@extends('layouts.app')

@section('title', 'About Us – BazarBD')

@section('content')
<div class="max-w-7xl mx-auto px-4 py-12">
    @include('components.breadcrumb', ['items' => [['label' => 'Home', 'url' => '/'], ['label' => 'About Us']]])

    <!-- Mission -->
    <section class="text-center mb-16">
        <h1 class="text-4xl font-bold text-gray-900 mb-4">About BazarBD</h1>
        <p class="text-xl text-gray-600 max-w-3xl mx-auto">
            BazarBD is Bangladesh's premier multi-vendor marketplace, connecting local businesses across all 8 divisions with buyers who care about supporting local commerce.
        </p>
    </section>

    <!-- Value Propositions -->
    <section class="grid md:grid-cols-3 gap-8 mb-16">
        <div class="text-center p-6">
            <div class="w-16 h-16 bg-[var(--division-primary)]/10 rounded-full flex items-center justify-center mx-auto mb-4">
                <span class="text-3xl">🇧🇩</span>
            </div>
            <h3 class="text-lg font-bold text-gray-800 mb-2">Support Local</h3>
            <p class="text-gray-600">Every purchase directly supports a local Bangladeshi business in your division.</p>
        </div>
        <div class="text-center p-6">
            <div class="w-16 h-16 bg-[var(--division-primary)]/10 rounded-full flex items-center justify-center mx-auto mb-4">
                <span class="text-3xl">✅</span>
            </div>
            <h3 class="text-lg font-bold text-gray-800 mb-2">Verified Vendors</h3>
            <p class="text-gray-600">All vendors undergo KYC verification to ensure trust and authenticity.</p>
        </div>
        <div class="text-center p-6">
            <div class="w-16 h-16 bg-[var(--division-primary)]/10 rounded-full flex items-center justify-center mx-auto mb-4">
                <span class="text-3xl">🚚</span>
            </div>
            <h3 class="text-lg font-bold text-gray-800 mb-2">Fast Delivery</h3>
            <p class="text-gray-600">Express delivery across Bangladesh with Steadfast, Pathao, Paperfly & RedX.</p>
        </div>
    </section>

    <!-- Timeline -->
    <section class="mb-16">
        <h2 class="text-2xl font-bold text-gray-900 text-center mb-8">Our Journey</h2>
        <div class="max-w-2xl mx-auto space-y-8">
            <div class="flex gap-4">
                <div class="flex flex-col items-center">
                    <div class="w-10 h-10 bg-[var(--division-primary)] text-white rounded-full flex items-center justify-center font-bold text-sm">1</div>
                    <div class="w-0.5 flex-1 bg-gray-200 mt-2"></div>
                </div>
                <div class="pb-8">
                    <h4 class="font-bold text-gray-800">Foundation</h4>
                    <p class="text-gray-600 text-sm">BazarBD was founded with the vision of empowering local businesses across Bangladesh.</p>
                </div>
            </div>
            <div class="flex gap-4">
                <div class="flex flex-col items-center">
                    <div class="w-10 h-10 bg-[var(--division-primary)] text-white rounded-full flex items-center justify-center font-bold text-sm">2</div>
                    <div class="w-0.5 flex-1 bg-gray-200 mt-2"></div>
                </div>
                <div class="pb-8">
                    <h4 class="font-bold text-gray-800">All 8 Divisions</h4>
                    <p class="text-gray-600 text-sm">Expanded coverage to all 8 divisions and 64 districts of Bangladesh.</p>
                </div>
            </div>
            <div class="flex gap-4">
                <div class="flex flex-col items-center">
                    <div class="w-10 h-10 bg-[var(--division-primary)] text-white rounded-full flex items-center justify-center font-bold text-sm">3</div>
                </div>
                <div>
                    <h4 class="font-bold text-gray-800">Growing Together</h4>
                    <p class="text-gray-600 text-sm">Thousands of vendors and buyers connecting every day to build stronger local economies.</p>
                </div>
            </div>
        </div>
    </section>

    <!-- CTA -->
    <section class="bg-gradient-to-r from-[var(--division-primary)] to-[var(--division-accent)] rounded-2xl p-8 text-center text-white">
        <h2 class="text-3xl font-bold mb-4">Ready to Sell on BazarBD?</h2>
        <p class="text-lg opacity-90 mb-6 max-w-2xl mx-auto">Join thousands of local vendors and reach buyers in your division and beyond.</p>
        <a href="{{ route('become-vendor') }}" class="inline-block bg-white text-[var(--division-primary)] px-8 py-3 rounded-lg font-semibold hover:bg-gray-100 transition">
            Become a Vendor
        </a>
    </section>
</div>
@endsection
