@extends('layouts.buyer')

@section('title', 'Account Settings – BazarBD')

@section('content')
<div class="space-y-6">
    <h1 class="text-2xl font-bold text-gray-900">Account Settings</h1>

    @include('components.flash-message')

    <!-- Profile Info -->
    <div class="bg-white rounded-xl shadow-sm border p-6">
        <h2 class="font-bold text-gray-800 mb-4">Profile Information</h2>
        <form method="POST" action="{{ route('buyer.settings.update') }}" enctype="multipart/form-data">
            @csrf @method('PUT')

            <div class="flex items-center gap-4 mb-6">
                <div class="w-20 h-20 rounded-full bg-gray-200 overflow-hidden flex-shrink-0">
                    @if(auth()->user()->avatar)
                        <img src="{{ asset('storage/' . auth()->user()->avatar) }}" class="w-full h-full object-cover">
                    @else
                        <div class="w-full h-full flex items-center justify-center text-3xl bg-[var(--division-primary)] text-white font-bold">{{ strtoupper(substr(auth()->user()->name, 0, 1)) }}</div>
                    @endif
                </div>
                <div>
                    <input type="file" name="avatar" accept="image/*" class="text-sm">
                    <p class="text-xs text-gray-400 mt-1">Max 2MB. JPG, PNG</p>
                </div>
            </div>

            <div class="grid md:grid-cols-2 gap-4">
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">Full Name</label>
                    <input type="text" name="name" value="{{ old('name', auth()->user()->name) }}" required
                        class="w-full border rounded-lg px-4 py-2.5 @error('name') border-red-500 @enderror">
                    @error('name') <p class="text-red-500 text-xs mt-1">{{ $message }}</p> @enderror
                </div>
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">Email</label>
                    <input type="email" name="email" value="{{ old('email', auth()->user()->email) }}" required
                        class="w-full border rounded-lg px-4 py-2.5 @error('email') border-red-500 @enderror">
                    @error('email') <p class="text-red-500 text-xs mt-1">{{ $message }}</p> @enderror
                </div>
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">Phone</label>
                    <input type="tel" name="phone" value="{{ old('phone', auth()->user()->phone) }}"
                        class="w-full border rounded-lg px-4 py-2.5 @error('phone') border-red-500 @enderror">
                    @error('phone') <p class="text-red-500 text-xs mt-1">{{ $message }}</p> @enderror
                </div>
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">Division</label>
                    <select name="division_id" class="w-full border rounded-lg px-4 py-2.5">
                        <option value="">Select</option>
                        @foreach(['1' => 'Dhaka', '2' => 'Chattogram', '3' => 'Rajshahi', '4' => 'Khulna', '5' => 'Sylhet', '6' => 'Barishal', '7' => 'Rangpur', '8' => 'Mymensingh'] as $id => $name)
                        <option value="{{ $id }}" {{ old('division_id', auth()->user()->division_id) == $id ? 'selected' : '' }}>{{ $name }}</option>
                        @endforeach
                    </select>
                </div>
            </div>

            <button type="submit" class="mt-4 bg-[var(--division-primary)] text-white px-6 py-2.5 rounded-lg hover:opacity-90 transition">Save Changes</button>
        </form>
    </div>

    <!-- Change Password -->
    <div class="bg-white rounded-xl shadow-sm border p-6">
        <h2 class="font-bold text-gray-800 mb-4">Change Password</h2>
        <form method="POST" action="{{ route('buyer.settings.password') }}">
            @csrf @method('PUT')

            <div class="space-y-4 max-w-md">
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">Current Password</label>
                    <input type="password" name="current_password" required class="w-full border rounded-lg px-4 py-2.5 @error('current_password') border-red-500 @enderror">
                    @error('current_password') <p class="text-red-500 text-xs mt-1">{{ $message }}</p> @enderror
                </div>
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">New Password</label>
                    <input type="password" name="password" required class="w-full border rounded-lg px-4 py-2.5 @error('password') border-red-500 @enderror" placeholder="Min 8 characters">
                    @error('password') <p class="text-red-500 text-xs mt-1">{{ $message }}</p> @enderror
                </div>
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">Confirm New Password</label>
                    <input type="password" name="password_confirmation" required class="w-full border rounded-lg px-4 py-2.5">
                </div>
            </div>

            <button type="submit" class="mt-4 bg-gray-800 text-white px-6 py-2.5 rounded-lg hover:bg-gray-700 transition">Update Password</button>
        </form>
    </div>

    <!-- Delete Account -->
    <div class="bg-white rounded-xl shadow-sm border border-red-200 p-6">
        <h2 class="font-bold text-red-700 mb-2">Danger Zone</h2>
        <p class="text-sm text-gray-500 mb-4">Once deleted, your account and all associated data will be permanently removed.</p>
        <form method="POST" action="{{ route('buyer.settings.delete') }}" onsubmit="return confirm('Are you absolutely sure? This action cannot be undone.')">
            @csrf @method('DELETE')
            <button type="submit" class="bg-red-600 text-white px-6 py-2.5 rounded-lg hover:bg-red-700 transition text-sm">Delete My Account</button>
        </form>
    </div>
</div>
@endsection
