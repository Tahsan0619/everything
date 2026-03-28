@extends('layouts.admin')

@section('title', 'Payouts – BazarBD Admin')

@section('content')
<div class="space-y-6">
    <h1 class="text-2xl font-bold text-gray-900">Payout Requests</h1>

    @include('components.flash-message')

    <div class="bg-white rounded-xl shadow-sm border p-4">
        <form method="GET" class="flex gap-3 items-end">
            <select name="status" class="border rounded-lg px-3 py-2 text-sm">
                <option value="">All</option>
                <option value="pending" {{ request('status') == 'pending' ? 'selected' : '' }}>Pending</option>
                <option value="completed" {{ request('status') == 'completed' ? 'selected' : '' }}>Completed</option>
                <option value="rejected" {{ request('status') == 'rejected' ? 'selected' : '' }}>Rejected</option>
            </select>
            <button type="submit" class="bg-indigo-600 text-white px-4 py-2 rounded-lg text-sm">Filter</button>
        </form>
    </div>

    <div class="bg-white rounded-xl shadow-sm border overflow-hidden">
        <div class="overflow-x-auto">
            <table class="min-w-full">
                <thead class="bg-gray-50 border-b">
                    <tr>
                        <th class="px-4 py-3 text-left text-xs font-semibold text-gray-600">Vendor</th>
                        <th class="px-4 py-3 text-right text-xs font-semibold text-gray-600">Amount</th>
                        <th class="px-4 py-3 text-left text-xs font-semibold text-gray-600">Method</th>
                        <th class="px-4 py-3 text-left text-xs font-semibold text-gray-600">Account</th>
                        <th class="px-4 py-3 text-center text-xs font-semibold text-gray-600">Status</th>
                        <th class="px-4 py-3 text-left text-xs font-semibold text-gray-600">Requested</th>
                        <th class="px-4 py-3 text-center text-xs font-semibold text-gray-600">Actions</th>
                    </tr>
                </thead>
                <tbody class="divide-y">
                    @forelse($payouts ?? [] as $payout)
                    <tr class="hover:bg-gray-50">
                        <td class="px-4 py-3 font-semibold text-sm">{{ $payout->vendor->store_name ?? 'N/A' }}</td>
                        <td class="px-4 py-3 text-right font-bold text-sm">৳{{ number_format($payout->amount, 2) }}</td>
                        <td class="px-4 py-3 text-sm">{{ ucfirst($payout->method) }}</td>
                        <td class="px-4 py-3 text-sm text-gray-500 font-mono">{{ $payout->account_number ?? '–' }}</td>
                        <td class="px-4 py-3 text-center">
                            @php $pc = ['pending'=>'bg-yellow-100 text-yellow-700','completed'=>'bg-green-100 text-green-700','rejected'=>'bg-red-100 text-red-700']; @endphp
                            <span class="px-2 py-0.5 rounded-full text-xs font-semibold {{ $pc[$payout->status] ?? '' }}">{{ ucfirst($payout->status) }}</span>
                        </td>
                        <td class="px-4 py-3 text-sm text-gray-500">{{ $payout->created_at->format('M d, Y') }}</td>
                        <td class="px-4 py-3 text-center">
                            @if($payout->status === 'pending')
                            <div class="flex items-center justify-center gap-2">
                                <form method="POST" action="{{ route('admin.payouts.approve', $payout) }}">@csrf @method('PATCH')
                                    <button class="bg-green-600 text-white px-3 py-1 rounded-lg text-xs font-semibold hover:bg-green-700">Approve</button>
                                </form>
                                <form method="POST" action="{{ route('admin.payouts.reject', $payout) }}">@csrf @method('PATCH')
                                    <button class="bg-red-100 text-red-700 px-3 py-1 rounded-lg text-xs font-semibold hover:bg-red-200">Reject</button>
                                </form>
                            </div>
                            @else
                            <span class="text-xs text-gray-400">–</span>
                            @endif
                        </td>
                    </tr>
                    @empty
                    <tr><td colspan="7" class="px-4 py-12 text-center text-gray-400">No payout requests.</td></tr>
                    @endforelse
                </tbody>
            </table>
        </div>
        @if(isset($payouts) && $payouts->hasPages())
        <div class="px-4 py-3 border-t">{{ $payouts->withQueryString()->links() }}</div>
        @endif
    </div>
</div>
@endsection
