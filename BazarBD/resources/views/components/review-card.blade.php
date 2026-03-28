@props(['review'])

<div class="border-b border-gray-100 pb-4 mb-4 last:border-b-0 last:pb-0 last:mb-0">
    <div class="flex items-start gap-3">
        {{-- Avatar --}}
        <div class="shrink-0 w-10 h-10 rounded-full bg-gray-200 overflow-hidden">
            @if($review->user->avatar)
                <img src="{{ asset('storage/' . $review->user->avatar) }}" alt="{{ $review->user->name }}" class="w-full h-full object-cover">
            @else
                <div class="w-full h-full flex items-center justify-center bg-[var(--division-primary)] text-white text-sm font-bold">
                    {{ strtoupper(substr($review->user->name, 0, 1)) }}
                </div>
            @endif
        </div>

        <div class="flex-1 min-w-0">
            {{-- Header --}}
            <div class="flex items-center justify-between gap-2">
                <div>
                    <span class="text-sm font-semibold text-gray-800">{{ $review->user->name }}</span>
                    @if($review->is_verified_purchase)
                        <span class="ml-1 inline-flex items-center gap-0.5 text-xs text-green-600">
                            <svg class="w-3 h-3" fill="currentColor" viewBox="0 0 20 20"><path fill-rule="evenodd" d="M6.267 3.455a3.066 3.066 0 001.745-.723 3.066 3.066 0 013.976 0 3.066 3.066 0 001.745.723 3.066 3.066 0 012.812 2.812c.051.643.304 1.254.723 1.745a3.066 3.066 0 010 3.976 3.066 3.066 0 00-.723 1.745 3.066 3.066 0 01-2.812 2.812 3.066 3.066 0 00-1.745.723 3.066 3.066 0 01-3.976 0 3.066 3.066 0 00-1.745-.723 3.066 3.066 0 01-2.812-2.812 3.066 3.066 0 00-.723-1.745 3.066 3.066 0 010-3.976 3.066 3.066 0 00.723-1.745 3.066 3.066 0 012.812-2.812zm7.44 5.252a1 1 0 00-1.414-1.414L9 10.586 7.707 9.293a1 1 0 00-1.414 1.414l2 2a1 1 0 001.414 0l4-4z" clip-rule="evenodd"/></svg>
                            Verified Purchase
                        </span>
                    @endif
                </div>
                <span class="text-xs text-gray-400 shrink-0">{{ $review->created_at->diffForHumans() }}</span>
            </div>

            {{-- Rating --}}
            <div class="mt-1">
                <x-star-rating :rating="$review->rating" size="xs" />
            </div>

            {{-- Review Text --}}
            <p class="mt-2 text-sm text-gray-600 leading-relaxed">{{ $review->comment }}</p>

            {{-- Review Images --}}
            @if($review->images && count($review->images) > 0)
            <div class="mt-2 flex gap-2 overflow-x-auto">
                @foreach($review->images as $image)
                <img src="{{ asset('storage/' . $image) }}" alt="Review image" class="w-16 h-16 rounded-lg object-cover border border-gray-200 cursor-pointer hover:opacity-80 transition-opacity" loading="lazy">
                @endforeach
            </div>
            @endif

            {{-- Helpful --}}
            <div class="mt-2 flex items-center gap-4 text-xs text-gray-400">
                <button class="flex items-center gap-1 hover:text-gray-600 transition-colors">
                    <svg class="w-3.5 h-3.5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M14 10h4.764a2 2 0 011.789 2.894l-3.5 7A2 2 0 0115.263 21h-4.017c-.163 0-.326-.02-.485-.06L7 20m7-10V5a2 2 0 00-2-2h-.095c-.5 0-.905.405-.905.905 0 .714-.211 1.412-.608 2.006L7 11v9m7-10h-2M7 20H5a2 2 0 01-2-2v-6a2 2 0 012-2h2.5"/></svg>
                    Helpful ({{ $review->helpful_count ?? 0 }})
                </button>
            </div>

            {{-- Vendor Reply --}}
            @if($review->vendor_reply)
            <div class="mt-3 ml-4 pl-4 border-l-2 border-[var(--division-primary)]/30 bg-gray-50 rounded-r-lg p-3">
                <div class="flex items-center gap-1 mb-1">
                    <span class="text-xs font-semibold text-[var(--division-primary)]">Seller Response</span>
                    @if($review->vendor_reply_at)
                    <span class="text-xs text-gray-400">{{ $review->vendor_reply_at->diffForHumans() }}</span>
                    @endif
                </div>
                <p class="text-sm text-gray-600">{{ $review->vendor_reply }}</p>
            </div>
            @endif
        </div>
    </div>
</div>
