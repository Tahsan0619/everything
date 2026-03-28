@extends('layouts.app')

@section('title', 'Contact Us – BazarBD')

@section('content')
<div class="max-w-7xl mx-auto px-4 py-12">
    @include('components.breadcrumb', ['items' => [['label' => 'Home', 'url' => '/'], ['label' => 'Contact']]])

    <h1 class="text-3xl font-bold text-gray-900 mb-8">Contact Us</h1>

    <div class="grid lg:grid-cols-2 gap-12">
        <!-- Contact Form -->
        <div class="bg-white rounded-xl shadow-sm border p-6">
            @include('components.flash-message')

            <form method="POST" action="{{ route('contact.submit') }}">
                @csrf
                <div class="space-y-4">
                    <div class="grid sm:grid-cols-2 gap-4">
                        <div>
                            <label for="name" class="block text-sm font-medium text-gray-700 mb-1">Full Name *</label>
                            <input type="text" id="name" name="name" value="{{ old('name') }}" required class="w-full px-4 py-2 border rounded-lg focus:ring-2 focus:ring-[var(--division-primary)] focus:border-transparent @error('name') border-red-500 @enderror">
                            @error('name') <p class="text-red-500 text-xs mt-1">{{ $message }}</p> @enderror
                        </div>
                        <div>
                            <label for="email" class="block text-sm font-medium text-gray-700 mb-1">Email *</label>
                            <input type="email" id="email" name="email" value="{{ old('email') }}" required class="w-full px-4 py-2 border rounded-lg focus:ring-2 focus:ring-[var(--division-primary)] focus:border-transparent @error('email') border-red-500 @enderror">
                            @error('email') <p class="text-red-500 text-xs mt-1">{{ $message }}</p> @enderror
                        </div>
                    </div>
                    <div class="grid sm:grid-cols-2 gap-4">
                        <div>
                            <label for="phone" class="block text-sm font-medium text-gray-700 mb-1">Phone</label>
                            <input type="tel" id="phone" name="phone" value="{{ old('phone') }}" placeholder="+880" class="w-full px-4 py-2 border rounded-lg focus:ring-2 focus:ring-[var(--division-primary)] focus:border-transparent">
                        </div>
                        <div>
                            <label for="subject" class="block text-sm font-medium text-gray-700 mb-1">Subject *</label>
                            <select id="subject" name="subject" required class="w-full px-4 py-2 border rounded-lg focus:ring-2 focus:ring-[var(--division-primary)] focus:border-transparent">
                                <option value="">Select Subject</option>
                                <option value="general" {{ old('subject') === 'general' ? 'selected' : '' }}>General Inquiry</option>
                                <option value="order" {{ old('subject') === 'order' ? 'selected' : '' }}>Order Issue</option>
                                <option value="vendor" {{ old('subject') === 'vendor' ? 'selected' : '' }}>Vendor Support</option>
                                <option value="partnership" {{ old('subject') === 'partnership' ? 'selected' : '' }}>Partnership</option>
                                <option value="feedback" {{ old('subject') === 'feedback' ? 'selected' : '' }}>Feedback</option>
                            </select>
                        </div>
                    </div>
                    <div>
                        <label for="message" class="block text-sm font-medium text-gray-700 mb-1">Message *</label>
                        <textarea id="message" name="message" rows="5" required class="w-full px-4 py-2 border rounded-lg focus:ring-2 focus:ring-[var(--division-primary)] focus:border-transparent @error('message') border-red-500 @enderror">{{ old('message') }}</textarea>
                        @error('message') <p class="text-red-500 text-xs mt-1">{{ $message }}</p> @enderror
                    </div>
                    <button type="submit" class="w-full bg-[var(--division-primary)] text-white py-3 rounded-lg font-semibold hover:opacity-90 transition">
                        Send Message
                    </button>
                </div>
            </form>
        </div>

        <!-- Contact Info -->
        <div class="space-y-8">
            <div class="bg-white rounded-xl shadow-sm border p-6">
                <h3 class="font-bold text-gray-800 mb-4">Get in Touch</h3>
                <div class="space-y-4">
                    <div class="flex items-start gap-3">
                        <span class="text-xl">📍</span>
                        <div>
                            <h4 class="font-medium text-gray-800">Office Address</h4>
                            <p class="text-gray-600 text-sm">Dhaka, Bangladesh</p>
                        </div>
                    </div>
                    <div class="flex items-start gap-3">
                        <span class="text-xl">📞</span>
                        <div>
                            <h4 class="font-medium text-gray-800">Phone</h4>
                            <p class="text-gray-600 text-sm">+880 1XXX-XXXXXX</p>
                            <p class="text-xs text-gray-400">Sat-Thu, 9AM-6PM</p>
                        </div>
                    </div>
                    <div class="flex items-start gap-3">
                        <span class="text-xl">✉️</span>
                        <div>
                            <h4 class="font-medium text-gray-800">Email</h4>
                            <p class="text-gray-600 text-sm">support@bazarbd.com</p>
                        </div>
                    </div>
                </div>
            </div>

            <div class="bg-white rounded-xl shadow-sm border p-6">
                <h3 class="font-bold text-gray-800 mb-4">Follow Us</h3>
                <div class="flex gap-4">
                    <a href="#" class="w-10 h-10 bg-blue-600 text-white rounded-full flex items-center justify-center hover:opacity-90 transition">f</a>
                    <a href="#" class="w-10 h-10 bg-green-500 text-white rounded-full flex items-center justify-center hover:opacity-90 transition">W</a>
                    <a href="#" class="w-10 h-10 bg-pink-500 text-white rounded-full flex items-center justify-center hover:opacity-90 transition">I</a>
                </div>
            </div>

            <div class="bg-gray-100 rounded-xl p-4 text-center">
                <p class="text-gray-600 text-sm">Looking for answers? Check our <a href="{{ route('faq') }}" class="text-[var(--division-primary)] hover:underline font-medium">FAQ page</a> first.</p>
            </div>
        </div>
    </div>
</div>
@endsection
