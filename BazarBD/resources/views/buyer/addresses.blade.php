@extends('layouts.buyer')

@section('title', 'My Addresses – BazarBD')

@section('content')
<div class="space-y-6">
    <div class="flex items-center justify-between">
        <h1 class="text-2xl font-bold text-gray-900">My Addresses</h1>
        <button @click="$dispatch('open-address-modal')" class="bg-[var(--division-primary)] text-white px-4 py-2 rounded-lg text-sm hover:opacity-90 transition">+ Add Address</button>
    </div>

    @if(isset($addresses) && $addresses->count())
    <div class="grid md:grid-cols-2 gap-4">
        @foreach($addresses as $address)
        <div class="bg-white rounded-xl shadow-sm border p-4 relative {{ $address->is_default ? 'ring-2 ring-[var(--division-primary)]' : '' }}">
            @if($address->is_default)
            <span class="absolute top-2 right-2 bg-[var(--division-primary)] text-white text-xs px-2 py-0.5 rounded-full">Default</span>
            @endif
            <div class="flex items-center gap-2 mb-2">
                <span class="text-lg">{{ $address->type === 'home' ? '🏠' : ($address->type === 'office' ? '🏢' : '📍') }}</span>
                <h3 class="font-bold text-gray-800">{{ ucfirst($address->type ?? 'Address') }}</h3>
            </div>
            <div class="text-sm text-gray-600 space-y-1 mb-4">
                <p class="font-medium text-gray-800">{{ $address->name }}</p>
                <p>{{ $address->address_line_1 }}</p>
                @if($address->address_line_2) <p>{{ $address->address_line_2 }}</p> @endif
                <p>{{ $address->district->name ?? $address->city }}, {{ $address->division->name ?? '' }}</p>
                <p>{{ $address->phone }}</p>
            </div>
            <div class="flex items-center gap-2">
                @unless($address->is_default)
                <form method="POST" action="{{ route('buyer.addresses.default', $address->id) }}">
                    @csrf @method('PATCH')
                    <button type="submit" class="text-xs text-[var(--division-primary)] hover:underline">Set as Default</button>
                </form>
                <span class="text-gray-300">|</span>
                @endunless
                <button onclick="editAddress({{ $address->id }})" class="text-xs text-gray-500 hover:underline">Edit</button>
                <span class="text-gray-300">|</span>
                <form method="POST" action="{{ route('buyer.addresses.destroy', $address->id) }}" onsubmit="return confirm('Delete this address?')">
                    @csrf @method('DELETE')
                    <button type="submit" class="text-xs text-red-500 hover:underline">Delete</button>
                </form>
            </div>
        </div>
        @endforeach
    </div>
    @else
        @include('components.empty-state', ['message' => 'No addresses saved yet. Add your first address!', 'icon' => '📍'])
    @endif
</div>

<!-- Add/Edit Address Modal -->
<div x-data="{ open: false, editing: null }" @open-address-modal.window="open = true; editing = null" x-show="open" x-cloak class="fixed inset-0 z-50">
    <div class="fixed inset-0 bg-black/50" @click="open = false"></div>
    <div class="fixed inset-0 flex items-center justify-center p-4">
        <div class="bg-white rounded-xl shadow-xl w-full max-w-lg max-h-[90vh] overflow-y-auto" @click.stop>
            <div class="flex items-center justify-between p-4 border-b">
                <h3 class="font-bold text-gray-800" x-text="editing ? 'Edit Address' : 'Add New Address'">Add New Address</h3>
                <button @click="open = false" class="text-gray-400 hover:text-gray-600">&times;</button>
            </div>
            <form method="POST" action="{{ route('buyer.addresses.store') }}" class="p-4 space-y-4">
                @csrf
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">Address Type</label>
                    <select name="type" class="w-full border rounded-lg px-3 py-2 text-sm">
                        <option value="home">Home</option>
                        <option value="office">Office</option>
                        <option value="other">Other</option>
                    </select>
                </div>
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">Full Name</label>
                    <input type="text" name="name" value="{{ old('name', auth()->user()->name) }}" required class="w-full border rounded-lg px-3 py-2 text-sm">
                </div>
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">Phone</label>
                    <input type="tel" name="phone" value="{{ old('phone', auth()->user()->phone) }}" required class="w-full border rounded-lg px-3 py-2 text-sm">
                </div>
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">Address Line 1</label>
                    <input type="text" name="address_line_1" value="{{ old('address_line_1') }}" required class="w-full border rounded-lg px-3 py-2 text-sm" placeholder="House/Flat, Road, Area">
                </div>
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">Address Line 2 (Optional)</label>
                    <input type="text" name="address_line_2" value="{{ old('address_line_2') }}" class="w-full border rounded-lg px-3 py-2 text-sm" placeholder="Landmark, etc.">
                </div>
                <div class="grid grid-cols-2 gap-3">
                    <div>
                        <label class="block text-sm font-medium text-gray-700 mb-1">Division</label>
                        <select name="division_id" id="addr_division" required class="w-full border rounded-lg px-3 py-2 text-sm">
                            <option value="">Select</option>
                            @foreach(['1' => 'Dhaka', '2' => 'Chattogram', '3' => 'Rajshahi', '4' => 'Khulna', '5' => 'Sylhet', '6' => 'Barishal', '7' => 'Rangpur', '8' => 'Mymensingh'] as $id => $name)
                            <option value="{{ $id }}">{{ $name }}</option>
                            @endforeach
                        </select>
                    </div>
                    <div>
                        <label class="block text-sm font-medium text-gray-700 mb-1">District</label>
                        <select name="district_id" id="addr_district" required class="w-full border rounded-lg px-3 py-2 text-sm">
                            <option value="">Select Division first</option>
                        </select>
                    </div>
                </div>
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">City</label>
                    <input type="text" name="city" value="{{ old('city') }}" required class="w-full border rounded-lg px-3 py-2 text-sm">
                </div>
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">Postal Code</label>
                    <input type="text" name="postal_code" value="{{ old('postal_code') }}" class="w-full border rounded-lg px-3 py-2 text-sm">
                </div>
                <label class="flex items-center gap-2">
                    <input type="checkbox" name="is_default" value="1" class="rounded border-gray-300 text-[var(--division-primary)]">
                    <span class="text-sm text-gray-600">Set as default address</span>
                </label>
                <button type="submit" class="w-full bg-[var(--division-primary)] text-white py-2.5 rounded-lg font-semibold hover:opacity-90 transition">Save Address</button>
            </form>
        </div>
    </div>
</div>

<script>
document.getElementById('addr_division')?.addEventListener('change', function() {
    const districtSelect = document.getElementById('addr_district');
    districtSelect.innerHTML = '<option value="">Loading...</option>';
    if (!this.value) { districtSelect.innerHTML = '<option value="">Select Division first</option>'; return; }
    fetch(`/api/districts/${this.value}`)
        .then(r => r.json())
        .then(districts => {
            districtSelect.innerHTML = '<option value="">Select</option>';
            districts.forEach(d => { const o = document.createElement('option'); o.value = d.id; o.textContent = d.name; districtSelect.appendChild(o); });
        })
        .catch(() => { districtSelect.innerHTML = '<option value="">Error loading</option>'; });
});
</script>
@endsection
