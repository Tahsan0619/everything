@extends('layouts.auth')

@section('title', 'Register – BazarBD')

@section('content')
<div class="min-h-screen flex items-center justify-center bg-gray-50 py-12 px-4">
    <div class="max-w-md w-full">
        <!-- Logo -->
        <div class="text-center mb-8">
            <a href="{{ url('/') }}" class="text-3xl font-bold text-[var(--division-primary)]">Bazar<span class="text-gray-800">BD</span></a>
            <p class="text-gray-500 mt-2">Create your BazarBD account</p>
        </div>

        <div class="bg-white rounded-xl shadow-sm border p-6 md:p-8">
            @include('components.flash-message')

            <form method="POST" action="{{ route('register') }}">
                @csrf

                <!-- Name -->
                <div class="mb-4">
                    <label for="name" class="block text-sm font-medium text-gray-700 mb-1">Full Name</label>
                    <input type="text" name="name" id="name" value="{{ old('name') }}" required autofocus
                        class="w-full border rounded-lg px-4 py-2.5 focus:ring-2 focus:ring-[var(--division-primary)] focus:border-transparent @error('name') border-red-500 @enderror"
                        placeholder="Your full name">
                    @error('name')
                    <p class="text-red-500 text-xs mt-1">{{ $message }}</p>
                    @enderror
                </div>

                <!-- Email -->
                <div class="mb-4">
                    <label for="email" class="block text-sm font-medium text-gray-700 mb-1">Email Address</label>
                    <input type="email" name="email" id="email" value="{{ old('email') }}" required
                        class="w-full border rounded-lg px-4 py-2.5 focus:ring-2 focus:ring-[var(--division-primary)] focus:border-transparent @error('email') border-red-500 @enderror"
                        placeholder="you@example.com">
                    @error('email')
                    <p class="text-red-500 text-xs mt-1">{{ $message }}</p>
                    @enderror
                </div>

                <!-- Phone -->
                <div class="mb-4">
                    <label for="phone" class="block text-sm font-medium text-gray-700 mb-1">Phone Number</label>
                    <div class="flex">
                        <span class="inline-flex items-center px-3 border border-r-0 rounded-l-lg bg-gray-50 text-gray-500 text-sm">+880</span>
                        <input type="tel" name="phone" id="phone" value="{{ old('phone') }}" required
                            class="flex-1 border rounded-r-lg px-4 py-2.5 focus:ring-2 focus:ring-[var(--division-primary)] focus:border-transparent @error('phone') border-red-500 @enderror"
                            placeholder="1XXXXXXXXX" pattern="[0-9]{10,11}">
                    </div>
                    @error('phone')
                    <p class="text-red-500 text-xs mt-1">{{ $message }}</p>
                    @enderror
                </div>

                <!-- Division -->
                <div class="mb-4">
                    <label for="division_id" class="block text-sm font-medium text-gray-700 mb-1">Division</label>
                    <select name="division_id" id="division_id"
                        class="w-full border rounded-lg px-4 py-2.5 focus:ring-2 focus:ring-[var(--division-primary)] focus:border-transparent @error('division_id') border-red-500 @enderror">
                        <option value="">Select your division</option>
                        @if(isset($divisions))
                            @foreach($divisions as $division)
                            <option value="{{ $division->id }}" {{ old('division_id') == $division->id ? 'selected' : '' }}>{{ $division->name }}</option>
                            @endforeach
                        @else
                            @foreach(['1' => 'Dhaka', '2' => 'Chattogram', '3' => 'Rajshahi', '4' => 'Khulna', '5' => 'Sylhet', '6' => 'Barishal', '7' => 'Rangpur', '8' => 'Mymensingh'] as $id => $name)
                            <option value="{{ $id }}" {{ old('division_id') == $id ? 'selected' : '' }}>{{ $name }}</option>
                            @endforeach
                        @endif
                    </select>
                    @error('division_id')
                    <p class="text-red-500 text-xs mt-1">{{ $message }}</p>
                    @enderror
                </div>

                <!-- Password -->
                <div class="mb-4">
                    <label for="password" class="block text-sm font-medium text-gray-700 mb-1">Password</label>
                    <div class="relative" x-data="{ show: false }">
                        <input :type="show ? 'text' : 'password'" name="password" id="password" required
                            class="w-full border rounded-lg px-4 py-2.5 pr-10 focus:ring-2 focus:ring-[var(--division-primary)] focus:border-transparent @error('password') border-red-500 @enderror"
                            placeholder="Min 8 characters">
                        <button type="button" @click="show = !show" class="absolute right-3 top-1/2 -translate-y-1/2 text-gray-400 hover:text-gray-600">
                            <svg x-show="!show" class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 12a3 3 0 11-6 0 3 3 0 016 0z"/><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M2.458 12C3.732 7.943 7.523 5 12 5c4.478 0 8.268 2.943 9.542 7-1.274 4.057-5.064 7-9.542 7-4.477 0-8.268-2.943-9.542-7z"/></svg>
                            <svg x-show="show" class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13.875 18.825A10.05 10.05 0 0112 19c-4.478 0-8.268-2.943-9.543-7a9.97 9.97 0 011.563-3.029m5.858.908a3 3 0 114.243 4.243M9.878 9.878l4.242 4.242M9.88 9.88l-3.29-3.29m7.532 7.532l3.29 3.29M3 3l3.59 3.59m0 0A9.953 9.953 0 0112 5c4.478 0 8.268 2.943 9.543 7a10.025 10.025 0 01-4.132 5.411m0 0L21 21"/></svg>
                        </button>
                    </div>
                    @error('password')
                    <p class="text-red-500 text-xs mt-1">{{ $message }}</p>
                    @enderror
                    <div class="mt-2 text-xs text-gray-400 space-y-1" x-data="{ pw: '' }" x-init="$watch('pw', () => {})" x-effect="pw = document.getElementById('password').value">
                        <p>Password must contain at least 8 characters</p>
                    </div>
                </div>

                <!-- Confirm Password -->
                <div class="mb-4">
                    <label for="password_confirmation" class="block text-sm font-medium text-gray-700 mb-1">Confirm Password</label>
                    <input type="password" name="password_confirmation" id="password_confirmation" required
                        class="w-full border rounded-lg px-4 py-2.5 focus:ring-2 focus:ring-[var(--division-primary)] focus:border-transparent"
                        placeholder="Re-enter your password">
                </div>

                <!-- Terms -->
                <div class="mb-6">
                    <label class="flex items-start gap-2 cursor-pointer">
                        <input type="checkbox" name="terms" required class="mt-1 rounded border-gray-300 text-[var(--division-primary)] focus:ring-[var(--division-primary)]">
                        <span class="text-sm text-gray-600">
                            I agree to the <a href="{{ route('terms') }}" target="_blank" class="text-[var(--division-primary)] hover:underline">Terms & Conditions</a>
                            and <a href="{{ route('privacy') }}" target="_blank" class="text-[var(--division-primary)] hover:underline">Privacy Policy</a>
                        </span>
                    </label>
                    @error('terms')
                    <p class="text-red-500 text-xs mt-1">{{ $message }}</p>
                    @enderror
                </div>

                <!-- Submit -->
                <button type="submit" class="w-full bg-[var(--division-primary)] text-white py-3 rounded-lg font-semibold hover:opacity-90 transition">
                    Create Account
                </button>
            </form>
        </div>

        <!-- Login Link -->
        <p class="text-center text-sm text-gray-500 mt-6">
            Already have an account?
            <a href="{{ route('login') }}" class="text-[var(--division-primary)] font-semibold hover:underline">Sign in</a>
        </p>

        <p class="text-center text-sm text-gray-500 mt-2">
            Want to sell on BazarBD?
            <a href="{{ route('become-vendor') }}" class="text-[var(--division-primary)] font-semibold hover:underline">Become a Vendor</a>
        </p>
    </div>
</div>
@endsection
