@extends('layouts.admin')

@section('title', 'Notifications – BazarBD Admin')

@section('content')
<div class="space-y-6">
    <h1 class="text-2xl font-bold text-gray-900">Notifications</h1>

    @include('components.flash-message')

    <!-- Send Notification -->
    <div class="bg-white rounded-xl shadow-sm border p-6">
        <h2 class="font-bold text-gray-800 mb-4">Send Notification</h2>
        <form method="POST" action="{{ route('admin.notifications.send') }}" class="space-y-4">
            @csrf
            <div class="grid md:grid-cols-2 gap-4">
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">Audience</label>
                    <select name="audience" class="w-full border rounded-lg px-4 py-2.5">
                        <option value="all" {{ old('audience') == 'all' ? 'selected' : '' }}>All Users</option>
                        <option value="buyers" {{ old('audience') == 'buyers' ? 'selected' : '' }}>All Buyers</option>
                        <option value="vendors" {{ old('audience') == 'vendors' ? 'selected' : '' }}>All Vendors</option>
                    </select>
                </div>
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">Type</label>
                    <select name="type" class="w-full border rounded-lg px-4 py-2.5">
                        <option value="info" {{ old('type') == 'info' ? 'selected' : '' }}>Information</option>
                        <option value="promo" {{ old('type') == 'promo' ? 'selected' : '' }}>Promotional</option>
                        <option value="alert" {{ old('type') == 'alert' ? 'selected' : '' }}>Alert/Important</option>
                    </select>
                </div>
            </div>
            <div>
                <label class="block text-sm font-medium text-gray-700 mb-1">Title</label>
                <input type="text" name="title" value="{{ old('title') }}" required class="w-full border rounded-lg px-4 py-2.5 @error('title') border-red-500 @enderror" placeholder="Notification title">
                @error('title') <p class="text-red-500 text-xs mt-1">{{ $message }}</p> @enderror
            </div>
            <div>
                <label class="block text-sm font-medium text-gray-700 mb-1">Message</label>
                <textarea name="message" rows="4" required class="w-full border rounded-lg px-4 py-2.5 @error('message') border-red-500 @enderror" placeholder="Notification message">{{ old('message') }}</textarea>
                @error('message') <p class="text-red-500 text-xs mt-1">{{ $message }}</p> @enderror
            </div>
            <div>
                <label class="block text-sm font-medium text-gray-700 mb-1">Action URL (Optional)</label>
                <input type="url" name="action_url" value="{{ old('action_url') }}" class="w-full border rounded-lg px-4 py-2.5" placeholder="https://...">
            </div>
            <div class="flex items-center gap-4">
                <button type="submit" class="bg-indigo-600 text-white px-6 py-2.5 rounded-lg text-sm font-semibold hover:bg-indigo-700 transition">Send Notification</button>
                <label class="flex items-center gap-2 text-sm text-gray-600">
                    <input type="checkbox" name="send_email" value="1" {{ old('send_email') ? 'checked' : '' }} class="rounded border-gray-300">
                    Also send via email
                </label>
            </div>
        </form>
    </div>

    <!-- Notification History -->
    <div class="bg-white rounded-xl shadow-sm border overflow-hidden">
        <h2 class="font-bold text-gray-800 px-6 pt-6 pb-3">Notification History</h2>
        <div class="overflow-x-auto">
            <table class="w-full text-sm">
                <thead class="bg-gray-50 text-gray-500 text-xs uppercase">
                    <tr>
                        <th class="px-6 py-3 text-left">Title</th>
                        <th class="px-6 py-3 text-left">Audience</th>
                        <th class="px-6 py-3 text-left">Type</th>
                        <th class="px-6 py-3 text-left">Recipients</th>
                        <th class="px-6 py-3 text-left">Sent At</th>
                        <th class="px-6 py-3 text-left">Sent By</th>
                    </tr>
                </thead>
                <tbody class="divide-y">
                    @forelse($notifications ?? [] as $notif)
                    <tr class="hover:bg-gray-50">
                        <td class="px-6 py-4">
                            <div class="font-medium">{{ $notif->title }}</div>
                            <div class="text-xs text-gray-400 mt-0.5">{{ Str::limit($notif->message, 60) }}</div>
                        </td>
                        <td class="px-6 py-4">
                            <span class="px-2 py-0.5 rounded-full text-xs bg-indigo-100 text-indigo-700">{{ ucfirst($notif->audience) }}</span>
                        </td>
                        <td class="px-6 py-4">
                            @php
                                $colors = ['info' => 'bg-blue-100 text-blue-700', 'promo' => 'bg-green-100 text-green-700', 'alert' => 'bg-red-100 text-red-700'];
                            @endphp
                            <span class="px-2 py-0.5 rounded-full text-xs {{ $colors[$notif->type] ?? 'bg-gray-100 text-gray-600' }}">{{ ucfirst($notif->type) }}</span>
                        </td>
                        <td class="px-6 py-4">{{ number_format($notif->recipients_count ?? 0) }}</td>
                        <td class="px-6 py-4 text-xs text-gray-500">{{ $notif->created_at->format('d M Y, h:i A') }}</td>
                        <td class="px-6 py-4 text-xs text-gray-500">{{ $notif->sender->name ?? 'System' }}</td>
                    </tr>
                    @empty
                    <tr><td colspan="6" class="px-6 py-12 text-center text-gray-400">No notifications sent yet.</td></tr>
                    @endforelse
                </tbody>
            </table>
        </div>
        @if(isset($notifications) && $notifications->hasPages())
        <div class="px-6 py-4 border-t">{{ $notifications->links() }}</div>
        @endif
    </div>
</div>
@endsection
