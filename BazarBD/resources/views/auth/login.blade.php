@extends('layouts.auth')

@section('title', 'Login – BazarBD')

@section('content')
<div class="min-h-screen flex items-center justify-center bg-gray-50 py-12 px-4">
    <div class="max-w-md w-full">
        <!-- Logo -->
        <div class="text-center mb-8">
            <a href="{{ url('/') }}" class="text-3xl font-bold text-[var(--division-primary)]">Bazar<span class="text-gray-800">BD</span></a>
            <p class="text-gray-500 mt-2">Welcome back! Sign in to your account.</p>
        </div>

        <div class="bg-white rounded-xl shadow-sm border p-6 md:p-8">
            @include('components.flash-message')

            <form method="POST" action="{{ route('login') }}">
                @csrf

                <!-- Email -->
                <div class="mb-4">
                    <label for="email" class="block text-sm font-medium text-gray-700 mb-1">Email Address</label>
                    <input type="email" name="email" id="email" value="{{ old('email') }}" required autofocus
                        class="w-full border rounded-lg px-4 py-2.5 focus:ring-2 focus:ring-[var(--division-primary)] focus:border-transparent @error('email') border-red-500 @enderror"
                        placeholder="you@example.com">
                    @error('email')
                    <p class="text-red-500 text-xs mt-1">{{ $message }}</p>
                    @enderror
                </div>

                <!-- Password -->
                <div class="mb-4">
                    <label for="password" class="block text-sm font-medium text-gray-700 mb-1">Password</label>
                    <div class="relative" x-data="{ show: false }">
                        <input :type="show ? 'text' : 'password'" name="password" id="password" required
                            class="w-full border rounded-lg px-4 py-2.5 pr-10 focus:ring-2 focus:ring-[var(--division-primary)] focus:border-transparent @error('password') border-red-500 @enderror"
                            placeholder="••••••••">
                        <button type="button" @click="show = !show" class="absolute right-3 top-1/2 -translate-y-1/2 text-gray-400 hover:text-gray-600">
                            <svg x-show="!show" class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 12a3 3 0 11-6 0 3 3 0 016 0z"/><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M2.458 12C3.732 7.943 7.523 5 12 5c4.478 0 8.268 2.943 9.542 7-1.274 4.057-5.064 7-9.542 7-4.477 0-8.268-2.943-9.542-7z"/></svg>
                            <svg x-show="show" class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13.875 18.825A10.05 10.05 0 0112 19c-4.478 0-8.268-2.943-9.543-7a9.97 9.97 0 011.563-3.029m5.858.908a3 3 0 114.243 4.243M9.878 9.878l4.242 4.242M9.88 9.88l-3.29-3.29m7.532 7.532l3.29 3.29M3 3l3.59 3.59m0 0A9.953 9.953 0 0112 5c4.478 0 8.268 2.943 9.543 7a10.025 10.025 0 01-4.132 5.411m0 0L21 21"/></svg>
                        </button>
                    </div>
                    @error('password')
                    <p class="text-red-500 text-xs mt-1">{{ $message }}</p>
                    @enderror
                </div>

                <!-- Remember Me & Forgot Password -->
                <div class="flex items-center justify-between mb-6">
                    <label class="flex items-center gap-2 cursor-pointer">
                        <input type="checkbox" name="remember" {{ old('remember') ? 'checked' : '' }} class="rounded border-gray-300 text-[var(--division-primary)] focus:ring-[var(--division-primary)]">
                        <span class="text-sm text-gray-600">Remember me</span>
                    </label>
                    <a href="{{ route('password.request') }}" class="text-sm text-[var(--division-primary)] hover:underline">Forgot password?</a>
                </div>

                <!-- Submit -->
                <button type="submit" class="w-full bg-[var(--division-primary)] text-white py-3 rounded-lg font-semibold hover:opacity-90 transition">
                    Sign In
                </button>
            </form>

            <!-- Divider -->
            <div class="flex items-center gap-3 my-6">
                <div class="flex-1 border-t"></div>
                <span class="text-sm text-gray-400">OR</span>
                <div class="flex-1 border-t"></div>
            </div>

            <!-- OTP Login -->
            <a href="{{ route('otp.show') }}" class="block w-full text-center border border-gray-300 py-3 rounded-lg text-gray-700 font-medium hover:bg-gray-50 transition">
                📱 Login with OTP
            </a>
        </div>

        <!-- Register Link -->
        <p class="text-center text-sm text-gray-500 mt-6">
            Don't have an account?
            <a href="{{ route('register') }}" class="text-[var(--division-primary)] font-semibold hover:underline">Create one</a>
        </p>

        <p class="text-center text-sm text-gray-500 mt-2">
            Want to sell on BazarBD?
            <a href="{{ route('become-vendor') }}" class="text-[var(--division-primary)] font-semibold hover:underline">Become a Vendor</a>
        </p>
    </div>
</div>
@endsection
