@extends('layouts.app')

@section('title', 'Payment Failed – BazarBD')

@section('content')
<div class="max-w-2xl mx-auto px-4 py-16 text-center">
    <div class="bg-white rounded-xl shadow-sm border p-8">
        <div class="w-20 h-20 bg-red-100 rounded-full flex items-center justify-center mx-auto mb-4">
            <svg class="w-10 h-10 text-red-500" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12"/></svg>
        </div>

        <h1 class="text-3xl font-bold text-gray-900 mb-2">Payment Failed</h1>
        <p class="text-gray-500 mb-6">Your payment could not be processed. Don't worry – no money has been charged.</p>

        @if(isset($error))
        <div class="bg-red-50 border border-red-200 rounded-lg p-3 mb-6">
            <p class="text-red-700 text-sm">{{ $error }}</p>
        </div>
        @endif

        <div class="bg-gray-50 rounded-lg p-4 mb-6 text-left text-sm text-gray-600">
            <p class="font-medium text-gray-800 mb-2">What you can try:</p>
            <ul class="space-y-1">
                <li>• Check your payment details and try again</li>
                <li>• Use a different payment method</li>
                <li>• Make sure you have sufficient balance</li>
                <li>• Contact your bank if the issue persists</li>
            </ul>
        </div>

        <div class="flex flex-col sm:flex-row gap-3 justify-center">
            <a href="{{ route('checkout.index') }}" class="bg-[var(--division-primary)] text-white px-6 py-2.5 rounded-lg hover:opacity-90 transition">Try Again</a>
            <a href="{{ route('cart.index') }}" class="bg-gray-100 text-gray-700 px-6 py-2.5 rounded-lg hover:bg-gray-200 transition">Back to Cart</a>
        </div>

        <p class="text-sm text-gray-400 mt-6">Need help? <a href="{{ route('contact') }}" class="text-[var(--division-primary)] hover:underline">Contact Support</a></p>
    </div>
</div>
@endsection
