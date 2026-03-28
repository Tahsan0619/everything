@extends('layouts.auth')

@section('title', 'Verify Email – BazarBD')

@section('content')
<div class="min-h-screen flex items-center justify-center bg-gray-50 py-12 px-4">
    <div class="max-w-md w-full">
        <div class="text-center mb-8">
            <a href="{{ url('/') }}" class="text-3xl font-bold text-[var(--division-primary)]">Bazar<span class="text-gray-800">BD</span></a>
        </div>

        <div class="bg-white rounded-xl shadow-sm border p-6 md:p-8 text-center">
            @include('components.flash-message')

            <div class="w-20 h-20 bg-yellow-50 rounded-full flex items-center justify-center mx-auto mb-4">
                <svg class="w-10 h-10 text-yellow-500" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 19v-8.93a2 2 0 01.89-1.664l7-4.666a2 2 0 012.22 0l7 4.666A2 2 0 0121 10.07V19M3 19a2 2 0 002 2h14a2 2 0 002-2M3 19l6.75-4.5M21 19l-6.75-4.5M3 10l6.75 4.5M21 10l-6.75 4.5m0 0l-1.14.76a2 2 0 01-2.22 0l-1.14-.76"/></svg>
            </div>

            <h2 class="text-xl font-bold text-gray-800 mb-2">Verify Your Email</h2>
            <p class="text-gray-500 text-sm mb-6">We've sent a verification link to <strong>{{ auth()->user()->email ?? 'your email' }}</strong>. Please check your inbox and click the link to verify your account.</p>

            @if(session('status') == 'verification-link-sent')
                <div class="bg-green-50 border border-green-200 rounded-lg p-3 mb-4">
                    <p class="text-green-700 text-sm">A new verification link has been sent to your email!</p>
                </div>
            @endif

            <form method="POST" action="{{ route('verification.send') }}" class="mb-4">
                @csrf
                <button type="submit" class="w-full bg-[var(--division-primary)] text-white py-3 rounded-lg font-semibold hover:opacity-90 transition">
                    Resend Verification Email
                </button>
            </form>

            <div class="flex items-center gap-3 my-4">
                <div class="flex-1 border-t"></div>
                <span class="text-sm text-gray-400">OR</span>
                <div class="flex-1 border-t"></div>
            </div>

            <form method="POST" action="{{ route('logout') }}">
                @csrf
                <button type="submit" class="text-sm text-gray-500 hover:text-[var(--division-primary)] transition">
                    Log out and try a different account
                </button>
            </form>

            <div class="mt-6 bg-gray-50 rounded-lg p-4 text-left">
                <h3 class="font-medium text-gray-700 text-sm mb-2">Didn't receive the email?</h3>
                <ul class="text-xs text-gray-500 space-y-1">
                    <li>• Check your spam/junk folder</li>
                    <li>• Make sure you entered the correct email</li>
                    <li>• Wait a few minutes and try resending</li>
                    <li>• <a href="{{ route('contact') }}" class="text-[var(--division-primary)] hover:underline">Contact support</a> if the problem persists</li>
                </ul>
            </div>
        </div>
    </div>
</div>
@endsection
