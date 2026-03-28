@extends('layouts.admin')

@section('title', 'Locations – BazarBD Admin')

@section('content')
<div class="space-y-6">
    <h1 class="text-2xl font-bold text-gray-900">Divisions & Districts</h1>

    @include('components.flash-message')

    <!-- Add Division -->
    <div class="bg-white rounded-xl shadow-sm border p-6" x-data="{ open: false }">
        <div class="flex items-center justify-between mb-4">
            <h2 class="font-bold text-gray-800">Add Division</h2>
            <button @click="open = !open" class="text-sm text-indigo-600 hover:underline" x-text="open ? 'Close' : '+ New Division'"></button>
        </div>
        <form method="POST" action="{{ route('admin.locations.divisions.store') }}" x-show="open" x-cloak class="flex gap-3">
            @csrf
            <input type="text" name="name" required placeholder="Division name" class="flex-1 border rounded-lg px-4 py-2.5 @error('name') border-red-500 @enderror">
            <input type="text" name="bn_name" placeholder="Bengali name" class="flex-1 border rounded-lg px-4 py-2.5">
            <input type="color" name="color" value="#E63946" class="w-12 h-10 rounded-lg border cursor-pointer">
            <button type="submit" class="bg-indigo-600 text-white px-6 py-2.5 rounded-lg text-sm font-semibold hover:bg-indigo-700 transition">Add</button>
        </form>
    </div>

    <!-- Divisions & Districts -->
    <div class="space-y-4">
        @forelse($divisions ?? [] as $division)
        <div class="bg-white rounded-xl shadow-sm border overflow-hidden" x-data="{ expanded: false, addDistrict: false }">
            <div class="p-4 flex items-center justify-between cursor-pointer hover:bg-gray-50" @click="expanded = !expanded">
                <div class="flex items-center gap-3">
                    <div class="w-4 h-4 rounded-full" style="background-color: {{ $division->color ?? '#E63946' }}"></div>
                    <span class="font-bold">{{ $division->name }}</span>
                    @if($division->bn_name) <span class="text-sm text-gray-500">({{ $division->bn_name }})</span> @endif
                    <span class="text-xs bg-gray-100 text-gray-600 px-2 py-0.5 rounded-full">{{ $division->districts->count() }} districts</span>
                </div>
                <svg class="w-5 h-5 text-gray-400 transition" :class="expanded && 'rotate-180'" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 9l-7 7-7-7"/></svg>
            </div>
            <div x-show="expanded" x-cloak class="border-t p-4">
                <div class="grid md:grid-cols-4 gap-2 mb-4">
                    @foreach($division->districts as $district)
                    <div class="flex items-center justify-between bg-gray-50 rounded-lg px-3 py-2">
                        <span class="text-sm">{{ $district->name }}</span>
                        <form method="POST" action="{{ route('admin.locations.districts.destroy', $district) }}" onsubmit="return confirm('Delete?')">
                            @csrf @method('DELETE')
                            <button class="text-red-400 text-xs hover:text-red-600">×</button>
                        </form>
                    </div>
                    @endforeach
                </div>
                <div class="flex gap-3">
                    <button @click="addDistrict = !addDistrict" class="text-sm text-indigo-600 hover:underline">+ Add District</button>
                    <form method="POST" action="{{ route('admin.locations.divisions.destroy', $division) }}" onsubmit="return confirm('Delete this division and all its districts?')">
                        @csrf @method('DELETE')
                        <button class="text-sm text-red-500 hover:underline">Delete Division</button>
                    </form>
                </div>
                <form method="POST" action="{{ route('admin.locations.districts.store') }}" x-show="addDistrict" x-cloak class="flex gap-3 mt-3">
                    @csrf
                    <input type="hidden" name="division_id" value="{{ $division->id }}">
                    <input type="text" name="name" required placeholder="District name" class="flex-1 border rounded-lg px-3 py-2 text-sm">
                    <input type="text" name="bn_name" placeholder="Bengali name" class="flex-1 border rounded-lg px-3 py-2 text-sm">
                    <button type="submit" class="bg-indigo-600 text-white px-4 py-2 rounded-lg text-sm hover:bg-indigo-700 transition">Add</button>
                </form>
            </div>
        </div>
        @empty
        <div class="bg-white rounded-xl shadow-sm border p-12 text-center text-gray-400">No divisions. Add one above.</div>
        @endforelse
    </div>
</div>
@endsection
