{{-- Division Selector Strip — displayed above navbar on all public pages --}}
<div id="division-strip" class="bg-gray-900 text-white text-xs">
    <div class="max-w-7xl mx-auto px-4 flex items-center justify-between h-8">
        <div class="flex items-center gap-1 overflow-x-auto scrollbar-hide">
            <span class="text-gray-400 hidden sm:inline mr-2">📍 Division:</span>
            @php
                $divisions = \App\Models\Division::active()->orderBy('sort_order')->get();
            @endphp
            @foreach($divisions as $division)
                <button
                    type="button"
                    class="division-btn px-2 py-0.5 rounded-full whitespace-nowrap transition-all duration-300 hover:bg-gray-700"
                    data-division="{{ $division->slug }}"
                    data-primary="{{ $division->primary_color }}"
                    data-accent="{{ $division->accent_color }}"
                    data-name="{{ $division->name }}">
                    {{ $division->name }}
                </button>
            @endforeach
        </div>
        <div class="flex items-center gap-3 ml-4 shrink-0">
            {{-- Language Toggle --}}
            <a href="?lang={{ app()->getLocale() === 'en' ? 'bn' : 'en' }}"
               class="text-gray-400 hover:text-white transition-colors flex items-center gap-1">
                {{ app()->getLocale() === 'en' ? 'বাংলা' : 'English' }}
            </a>
            {{-- Track Order --}}
            <a href="{{ route('home') }}" class="text-gray-400 hover:text-white hidden sm:inline">Track Order</a>
        </div>
    </div>
</div>
