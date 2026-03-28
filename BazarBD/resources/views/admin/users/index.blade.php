@extends('layouts.admin')

@section('title', 'Users – BazarBD Admin')

@section('content')
<div class="space-y-6">
    <h1 class="text-2xl font-bold text-gray-900">Users</h1>

    @include('components.flash-message')

    <div class="bg-white rounded-xl shadow-sm border p-4">
        <form method="GET" class="flex flex-wrap gap-3 items-end">
            <div>
                <label class="text-xs text-gray-500">Role</label>
                <select name="role" class="border rounded-lg px-3 py-2 text-sm">
                    <option value="">All</option>
                    <option value="buyer" {{ request('role') == 'buyer' ? 'selected' : '' }}>Buyer</option>
                    <option value="vendor" {{ request('role') == 'vendor' ? 'selected' : '' }}>Vendor</option>
                    <option value="admin" {{ request('role') == 'admin' ? 'selected' : '' }}>Admin</option>
                </select>
            </div>
            <div>
                <label class="text-xs text-gray-500">Search</label>
                <input type="text" name="q" value="{{ request('q') }}" placeholder="Name, email, or phone" class="border rounded-lg px-3 py-2 text-sm">
            </div>
            <button type="submit" class="bg-indigo-600 text-white px-4 py-2 rounded-lg text-sm">Filter</button>
            <a href="{{ route('admin.users.index') }}" class="text-sm text-gray-500 hover:underline">Clear</a>
        </form>
    </div>

    <div class="bg-white rounded-xl shadow-sm border overflow-hidden">
        <div class="overflow-x-auto">
            <table class="min-w-full">
                <thead class="bg-gray-50 border-b">
                    <tr>
                        <th class="px-4 py-3 text-left text-xs font-semibold text-gray-600">User</th>
                        <th class="px-4 py-3 text-left text-xs font-semibold text-gray-600">Email</th>
                        <th class="px-4 py-3 text-left text-xs font-semibold text-gray-600">Phone</th>
                        <th class="px-4 py-3 text-center text-xs font-semibold text-gray-600">Role</th>
                        <th class="px-4 py-3 text-center text-xs font-semibold text-gray-600">Status</th>
                        <th class="px-4 py-3 text-left text-xs font-semibold text-gray-600">Joined</th>
                        <th class="px-4 py-3 text-center text-xs font-semibold text-gray-600">Actions</th>
                    </tr>
                </thead>
                <tbody class="divide-y">
                    @forelse($users ?? [] as $user)
                    <tr class="hover:bg-gray-50">
                        <td class="px-4 py-3">
                            <div class="flex items-center gap-3">
                                <div class="w-9 h-9 rounded-full bg-indigo-100 flex items-center justify-center text-indigo-600 font-bold text-sm">{{ strtoupper(substr($user->name, 0, 1)) }}</div>
                                <span class="font-semibold text-sm">{{ $user->name }}</span>
                            </div>
                        </td>
                        <td class="px-4 py-3 text-sm">{{ $user->email }}</td>
                        <td class="px-4 py-3 text-sm text-gray-500">{{ $user->phone ?? '–' }}</td>
                        <td class="px-4 py-3 text-center">
                            @php $rc = ['buyer'=>'bg-blue-100 text-blue-700','vendor'=>'bg-purple-100 text-purple-700','admin'=>'bg-red-100 text-red-700','superadmin'=>'bg-gray-900 text-white']; @endphp
                            <span class="px-2 py-0.5 rounded-full text-xs font-semibold {{ $rc[$user->role] ?? 'bg-gray-100' }}">{{ ucfirst($user->role) }}</span>
                        </td>
                        <td class="px-4 py-3 text-center">
                            @if($user->is_banned)
                            <span class="px-2 py-0.5 rounded-full text-xs font-semibold bg-red-100 text-red-700">Banned</span>
                            @else
                            <span class="px-2 py-0.5 rounded-full text-xs font-semibold bg-green-100 text-green-700">Active</span>
                            @endif
                        </td>
                        <td class="px-4 py-3 text-sm text-gray-500">{{ $user->created_at->format('M d, Y') }}</td>
                        <td class="px-4 py-3 text-center">
                            <div class="flex items-center justify-center gap-2">
                                @if(!$user->is_banned)
                                <form method="POST" action="{{ route('admin.users.ban', $user) }}" onsubmit="return confirm('Ban this user?')">
                                    @csrf @method('PATCH')
                                    <button class="text-red-500 text-sm hover:underline">Ban</button>
                                </form>
                                @else
                                <form method="POST" action="{{ route('admin.users.unban', $user) }}">
                                    @csrf @method('PATCH')
                                    <button class="text-green-600 text-sm hover:underline">Unban</button>
                                </form>
                                @endif
                            </div>
                        </td>
                    </tr>
                    @empty
                    <tr><td colspan="7" class="px-4 py-12 text-center text-gray-400">No users found.</td></tr>
                    @endforelse
                </tbody>
            </table>
        </div>
        @if(isset($users) && $users->hasPages())
        <div class="px-4 py-3 border-t">{{ $users->withQueryString()->links() }}</div>
        @endif
    </div>
</div>
@endsection
