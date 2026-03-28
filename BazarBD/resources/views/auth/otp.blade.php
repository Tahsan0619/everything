@extends('layouts.auth')

@section('title', 'OTP Login – BazarBD')

@section('content')
<div class="min-h-screen flex items-center justify-center bg-gray-50 py-12 px-4">
    <div class="max-w-md w-full">
        <div class="text-center mb-8">
            <a href="{{ url('/') }}" class="text-3xl font-bold text-[var(--division-primary)]">Bazar<span class="text-gray-800">BD</span></a>
            <p class="text-gray-500 mt-2">Login with One-Time Password</p>
        </div>

        <div class="bg-white rounded-xl shadow-sm border p-6 md:p-8" x-data="{ step: '{{ session('otp_sent') ? 'verify' : 'send' }}', phone: '{{ old('phone') }}' }">
            @include('components.flash-message')

            <!-- Step 1: Enter Phone -->
            <div x-show="step === 'send'">
                <div class="text-center mb-6">
                    <div class="w-16 h-16 bg-green-50 rounded-full flex items-center justify-center mx-auto mb-3">
                        <span class="text-3xl">📱</span>
                    </div>
                    <p class="text-sm text-gray-600">Enter your phone number to receive a one-time password.</p>
                </div>

                <form method="POST" action="{{ route('otp.verify') }}" @submit="step = 'verify'">
                    @csrf

                    <div class="mb-4">
                        <label for="phone" class="block text-sm font-medium text-gray-700 mb-1">Phone Number</label>
                        <div class="flex">
                            <span class="inline-flex items-center px-3 border border-r-0 rounded-l-lg bg-gray-50 text-gray-500 text-sm">+880</span>
                            <input type="tel" name="phone" id="phone" x-model="phone" value="{{ old('phone') }}" required autofocus
                                class="flex-1 border rounded-r-lg px-4 py-2.5 focus:ring-2 focus:ring-[var(--division-primary)] focus:border-transparent @error('phone') border-red-500 @enderror"
                                placeholder="1XXXXXXXXX" pattern="[0-9]{10,11}">
                        </div>
                        @error('phone')
                        <p class="text-red-500 text-xs mt-1">{{ $message }}</p>
                        @enderror
                    </div>

                    <button type="submit" class="w-full bg-[var(--division-primary)] text-white py-3 rounded-lg font-semibold hover:opacity-90 transition">
                        Send OTP
                    </button>
                </form>
            </div>

            <!-- Step 2: Verify OTP -->
            <div x-show="step === 'verify'" x-cloak>
                <div class="text-center mb-6">
                    <div class="w-16 h-16 bg-blue-50 rounded-full flex items-center justify-center mx-auto mb-3">
                        <span class="text-3xl">🔐</span>
                    </div>
                    <p class="text-sm text-gray-600">Enter the 6-digit code sent to your phone.</p>
                    <p class="text-xs text-gray-400 mt-1">+880 <span x-text="phone"></span></p>
                </div>

                <form method="POST" action="{{ route('otp.verify') }}">
                    @csrf
                    <input type="hidden" name="phone" :value="phone">

                    <div class="mb-4">
                        <label for="otp" class="block text-sm font-medium text-gray-700 mb-1">OTP Code</label>
                        <div class="flex gap-2 justify-center" x-data="{ otp: ['','','','','',''], focusNext(i) { if(i < 5 && this.otp[i]) this.$refs['otp'+(i+1)].focus(); } }">
                            @for($i = 0; $i < 6; $i++)
                            <input type="text" maxlength="1" x-model="otp[{{ $i }}]" x-ref="otp{{ $i }}"
                                @input="focusNext({{ $i }}); document.getElementById('otp_full').value = otp.join('')"
                                @keydown.backspace="if(!otp[{{ $i }}] && {{ $i }} > 0) $refs['otp'+({{ $i }}-1)].focus()"
                                class="w-12 h-12 text-center text-xl font-bold border rounded-lg focus:ring-2 focus:ring-[var(--division-primary)] focus:border-transparent"
                                inputmode="numeric" pattern="[0-9]">
                            @endfor
                            <input type="hidden" name="otp" id="otp_full">
                        </div>
                        @error('otp')
                        <p class="text-red-500 text-xs mt-1 text-center">{{ $message }}</p>
                        @enderror
                    </div>

                    <button type="submit" class="w-full bg-[var(--division-primary)] text-white py-3 rounded-lg font-semibold hover:opacity-90 transition">
                        Verify & Login
                    </button>
                </form>

                <!-- Resend -->
                <div class="text-center mt-4" x-data="{ timer: 60, canResend: false }" x-init="let interval = setInterval(() => { timer--; if(timer <= 0) { canResend = true; clearInterval(interval); } }, 1000)">
                    <p x-show="!canResend" class="text-sm text-gray-400">Resend OTP in <span x-text="timer" class="font-medium"></span>s</p>
                    <form x-show="canResend" method="POST" action="{{ route('otp.verify') }}" class="inline">
                        @csrf
                        <input type="hidden" name="phone" :value="phone">
                        <button type="submit" class="text-sm text-[var(--division-primary)] hover:underline font-medium">Resend OTP</button>
                    </form>
                </div>

                <button @click="step = 'send'" class="block mx-auto text-sm text-gray-400 hover:text-gray-600 mt-3">
                    ← Change phone number
                </button>
            </div>
        </div>

        <p class="text-center text-sm text-gray-500 mt-6">
            <a href="{{ route('login') }}" class="text-[var(--division-primary)] font-semibold hover:underline">← Login with Email</a>
        </p>
    </div>
</div>
@endsection
