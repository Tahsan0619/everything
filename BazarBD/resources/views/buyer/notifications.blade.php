@extends('layouts.buyer')

@section('title', 'Notifications – BazarBD')

@section('content')
<div class="space-y-6">
    <div class="flex items-center justify-between">
        <h1 class="text-2xl font-bold text-gray-900">Notifications</h1>
        @if(isset($notifications) && $notifications->count())
        <form method="POST" action="{{ route('buyer.notifications.read-all') }}">
            @csrf
            <button type="submit" class="text-sm text-[var(--division-primary)] hover:underline">Mark all as read</button>
        </form>
        @endif
    </div>

    @if(isset($notifications) && $notifications->count())
    <div class="bg-white rounded-xl shadow-sm border divide-y">
        @foreach($notifications as $notification)
        <a href="{{ $notification->url ?? '#' }}" class="flex items-start gap-4 p-4 hover:bg-gray-50 transition {{ $notification->read_at ? '' : 'bg-blue-50' }}"
           @if(!$notification->read_at) onclick="fetch('{{ route('buyer.notifications.read', $notification->id) }}', {method: 'POST', headers: {'X-CSRF-TOKEN': '{{ csrf_token() }}'}})" @endif>
            <div class="flex-shrink-0 w-10 h-10 rounded-full flex items-center justify-center text-lg
                {{ match($notification->type ?? 'info') { 'order' => 'bg-blue-100', 'payment' => 'bg-green-100', 'promo' => 'bg-yellow-100', 'review' => 'bg-purple-100', default => 'bg-gray-100' } }}">
                {{ match($notification->type ?? 'info') { 'order' => '📦', 'payment' => '💰', 'promo' => '🎉', 'review' => '⭐', 'shipping' => '🚚', default => '🔔' } }}
            </div>
            <div class="flex-1 min-w-0">
                <p class="text-sm text-gray-800 {{ $notification->read_at ? '' : 'font-semibold' }}">{{ $notification->message }}</p>
                <p class="text-xs text-gray-400 mt-1">{{ $notification->created_at->diffForHumans() }}</p>
            </div>
            @unless($notification->read_at)
            <div class="w-2 h-2 rounded-full bg-[var(--division-primary)] flex-shrink-0 mt-2"></div>
            @endunless
        </a>
        @endforeach
    </div>
    <div class="mt-4">{{ $notifications->links() }}</div>
    @else
        @include('components.empty-state', ['message' => 'No notifications yet.', 'icon' => '🔔'])
    @endif
</div>
@endsection
