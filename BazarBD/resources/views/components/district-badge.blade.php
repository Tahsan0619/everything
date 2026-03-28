@props(['district'])

<a href="{{ route('districts.show', $district->slug) }}" class="inline-flex items-center gap-1.5 px-3 py-1.5 rounded-full text-sm font-medium transition-all duration-200 hover:shadow-md"
   style="background-color: {{ $district->division->color ?? 'var(--division-primary)' }}15; color: {{ $district->division->color ?? 'var(--division-primary)' }}; border: 1px solid {{ $district->division->color ?? 'var(--division-primary)' }}30;">
    <svg class="w-3.5 h-3.5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17.657 16.657L13.414 20.9a1.998 1.998 0 01-2.827 0l-4.244-4.243a8 8 0 1111.314 0z"/><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 11a3 3 0 11-6 0 3 3 0 016 0z"/></svg>
    {{ $district->name }}
    @if($district->vendors_count ?? false)
    <span class="text-xs opacity-70">({{ $district->vendors_count }})</span>
    @endif
</a>
