@extends('layouts.admin')

@section('title', 'KYC Verifications – BazarBD Admin')

@section('content')
<div class="space-y-6">
    <h1 class="text-2xl font-bold text-gray-900">KYC Verifications</h1>

    @include('components.flash-message')

    <div class="bg-white rounded-xl shadow-sm border p-4">
        <form method="GET" class="flex gap-3 items-end">
            <select name="status" class="border rounded-lg px-3 py-2 text-sm">
                <option value="">All</option>
                <option value="submitted" {{ request('status') == 'submitted' ? 'selected' : '' }}>Pending Review</option>
                <option value="verified" {{ request('status') == 'verified' ? 'selected' : '' }}>Verified</option>
                <option value="rejected" {{ request('status') == 'rejected' ? 'selected' : '' }}>Rejected</option>
            </select>
            <button type="submit" class="bg-indigo-600 text-white px-4 py-2 rounded-lg text-sm">Filter</button>
        </form>
    </div>

    <div class="space-y-4">
        @forelse($vendors ?? [] as $vendor)
        <div class="bg-white rounded-xl shadow-sm border p-6">
            <div class="flex items-start justify-between mb-4">
                <div>
                    <h3 class="font-bold text-gray-800">{{ $vendor->store_name }}</h3>
                    <p class="text-sm text-gray-500">{{ $vendor->user->name ?? '' }} • {{ $vendor->user->email ?? '' }}</p>
                    <p class="text-xs text-gray-400">Submitted: {{ $vendor->kyc_submitted_at ? $vendor->kyc_submitted_at->format('M d, Y h:i A') : 'N/A' }}</p>
                </div>
                @php $kc = ['submitted'=>'bg-yellow-100 text-yellow-700','verified'=>'bg-green-100 text-green-700','rejected'=>'bg-red-100 text-red-700']; @endphp
                <span class="px-3 py-1 rounded-full text-xs font-semibold {{ $kc[$vendor->kyc_status] ?? 'bg-gray-100 text-gray-600' }}">{{ ucfirst($vendor->kyc_status) }}</span>
            </div>

            <!-- Documents -->
            <div class="grid md:grid-cols-3 gap-4 mb-4">
                @if($vendor->nid_front)
                <div>
                    <p class="text-xs text-gray-500 mb-1">NID Front</p>
                    <a href="{{ asset('storage/' . $vendor->nid_front) }}" target="_blank">
                        <img src="{{ asset('storage/' . $vendor->nid_front) }}" class="w-full h-36 object-cover rounded-lg border hover:opacity-80 transition">
                    </a>
                </div>
                @endif
                @if($vendor->nid_back)
                <div>
                    <p class="text-xs text-gray-500 mb-1">NID Back</p>
                    <a href="{{ asset('storage/' . $vendor->nid_back) }}" target="_blank">
                        <img src="{{ asset('storage/' . $vendor->nid_back) }}" class="w-full h-36 object-cover rounded-lg border hover:opacity-80 transition">
                    </a>
                </div>
                @endif
                @if($vendor->trade_license)
                <div>
                    <p class="text-xs text-gray-500 mb-1">Trade License</p>
                    <a href="{{ asset('storage/' . $vendor->trade_license) }}" target="_blank">
                        <img src="{{ asset('storage/' . $vendor->trade_license) }}" class="w-full h-36 object-cover rounded-lg border hover:opacity-80 transition">
                    </a>
                </div>
                @endif
            </div>

            @if($vendor->kyc_status === 'submitted')
            <div class="flex gap-3">
                <form method="POST" action="{{ route('admin.kyc.approve', $vendor) }}">
                    @csrf @method('PATCH')
                    <button type="submit" class="bg-green-600 text-white px-5 py-2 rounded-lg text-sm font-semibold hover:bg-green-700 transition">Approve</button>
                </form>
                <form method="POST" action="{{ route('admin.kyc.reject', $vendor) }}" class="flex-1 flex gap-2" x-data>
                    @csrf @method('PATCH')
                    <input type="text" name="reason" required placeholder="Rejection reason" class="flex-1 border rounded-lg px-3 py-2 text-sm">
                    <button type="submit" class="bg-red-600 text-white px-5 py-2 rounded-lg text-sm font-semibold hover:bg-red-700 transition">Reject</button>
                </form>
            </div>
            @endif

            @if($vendor->kyc_status === 'rejected' && $vendor->kyc_rejection_reason)
            <p class="text-sm text-red-600 mt-2">Rejection reason: {{ $vendor->kyc_rejection_reason }}</p>
            @endif
        </div>
        @empty
        <div class="bg-white rounded-xl shadow-sm border p-12 text-center text-gray-400">No KYC submissions yet.</div>
        @endforelse
    </div>

    @if(isset($vendors) && $vendors->hasPages())
    <div>{{ $vendors->withQueryString()->links() }}</div>
    @endif
</div>
@endsection
