@extends('layouts.admin')

@section('title', 'Disputes – BazarBD Admin')

@section('content')
<div class="space-y-6">
    <h1 class="text-2xl font-bold text-gray-900">Disputes</h1>

    @include('components.flash-message')

    <div class="bg-white rounded-xl shadow-sm border p-4">
        <form method="GET" class="flex gap-3 items-end">
            <select name="status" class="border rounded-lg px-3 py-2 text-sm">
                <option value="">All</option>
                <option value="open" {{ request('status') == 'open' ? 'selected' : '' }}>Open</option>
                <option value="in_progress" {{ request('status') == 'in_progress' ? 'selected' : '' }}>In Progress</option>
                <option value="resolved" {{ request('status') == 'resolved' ? 'selected' : '' }}>Resolved</option>
                <option value="closed" {{ request('status') == 'closed' ? 'selected' : '' }}>Closed</option>
            </select>
            <button type="submit" class="bg-indigo-600 text-white px-4 py-2 rounded-lg text-sm">Filter</button>
        </form>
    </div>

    <div class="space-y-4">
        @forelse($disputes ?? [] as $dispute)
        <div class="bg-white rounded-xl shadow-sm border p-6">
            <div class="flex items-start justify-between mb-3">
                <div>
                    <h3 class="font-bold text-gray-800">{{ $dispute->subject }}</h3>
                    <div class="flex gap-3 text-xs text-gray-400 mt-1">
                        <span>#{{ $dispute->id }}</span>
                        <span>Order: #{{ $dispute->order->order_number ?? 'N/A' }}</span>
                        <span>Buyer: {{ $dispute->user->name ?? 'N/A' }}</span>
                        <span>Vendor: {{ $dispute->vendor->store_name ?? 'N/A' }}</span>
                        <span>{{ $dispute->created_at->diffForHumans() }}</span>
                    </div>
                </div>
                @php $dc = ['open'=>'bg-red-100 text-red-700','in_progress'=>'bg-yellow-100 text-yellow-700','resolved'=>'bg-green-100 text-green-700','closed'=>'bg-gray-100 text-gray-600']; @endphp
                <span class="px-3 py-1 rounded-full text-xs font-semibold {{ $dc[$dispute->status] ?? '' }}">{{ str_replace('_', ' ', ucfirst($dispute->status)) }}</span>
            </div>
            <p class="text-sm text-gray-600 mb-4">{{ $dispute->description }}</p>

            @if($dispute->attachment)
            <div class="mb-4">
                <a href="{{ asset('storage/' . $dispute->attachment) }}" target="_blank" class="text-sm text-indigo-600 hover:underline">📎 View Attachment</a>
            </div>
            @endif

            <!-- Resolution -->
            @if($dispute->status === 'open' || $dispute->status === 'in_progress')
            <form method="POST" action="{{ route('admin.disputes.resolve', $dispute) }}" class="flex gap-3 items-end border-t pt-4">
                @csrf @method('PATCH')
                <div class="flex-1">
                    <select name="status" class="w-full border rounded-lg px-3 py-2 text-sm">
                        <option value="in_progress">In Progress</option>
                        <option value="resolved">Resolved (Buyer Wins)</option>
                        <option value="closed">Closed (Vendor Wins)</option>
                    </select>
                </div>
                <div class="flex-1">
                    <input type="text" name="resolution" placeholder="Resolution note" class="w-full border rounded-lg px-3 py-2 text-sm">
                </div>
                <button type="submit" class="bg-indigo-600 text-white px-5 py-2 rounded-lg text-sm font-semibold hover:bg-indigo-700 transition">Update</button>
            </form>
            @endif

            @if($dispute->resolution)
            <div class="mt-3 p-3 bg-gray-50 rounded-lg">
                <p class="text-xs text-gray-500 mb-1">Resolution:</p>
                <p class="text-sm text-gray-700">{{ $dispute->resolution }}</p>
            </div>
            @endif
        </div>
        @empty
        <div class="bg-white rounded-xl shadow-sm border p-12 text-center text-gray-400">No disputes.</div>
        @endforelse
    </div>

    @if(isset($disputes) && $disputes->hasPages())
    <div>{{ $disputes->withQueryString()->links() }}</div>
    @endif
</div>
@endsection
