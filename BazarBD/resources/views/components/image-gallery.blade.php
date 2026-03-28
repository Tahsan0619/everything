@props(['images' => [], 'productName' => ''])

<div x-data="imageGallery()" class="flex flex-col gap-3">
    {{-- Main Image --}}
    <div class="relative aspect-square bg-gray-100 rounded-lg overflow-hidden group">
        <img :src="currentImage" alt="{{ $productName }}" class="w-full h-full object-contain transition-transform duration-300" id="gallery-main-image"
             x-on:mousemove="zoom($event)" x-on:mouseleave="resetZoom()" :style="zoomStyle">

        {{-- Navigation Arrows --}}
        <button x-show="images.length > 1" @click="prev()" class="absolute left-2 top-1/2 -translate-y-1/2 bg-white/80 hover:bg-white rounded-full p-2 shadow-sm opacity-0 group-hover:opacity-100 transition-opacity">
            <svg class="w-5 h-5 text-gray-700" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 19l-7-7 7-7"/></svg>
        </button>
        <button x-show="images.length > 1" @click="next()" class="absolute right-2 top-1/2 -translate-y-1/2 bg-white/80 hover:bg-white rounded-full p-2 shadow-sm opacity-0 group-hover:opacity-100 transition-opacity">
            <svg class="w-5 h-5 text-gray-700" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 5l7 7-7 7"/></svg>
        </button>

        {{-- Counter --}}
        <div x-show="images.length > 1" class="absolute bottom-2 right-2 bg-black/50 text-white text-xs px-2 py-1 rounded">
            <span x-text="currentIndex + 1"></span> / <span x-text="images.length"></span>
        </div>
    </div>

    {{-- Thumbnails --}}
    <div x-show="images.length > 1" class="flex gap-2 overflow-x-auto pb-1 scrollbar-thin">
        <template x-for="(img, index) in images" :key="index">
            <button @click="goTo(index)" class="shrink-0 w-16 h-16 rounded-lg overflow-hidden border-2 transition-colors duration-200"
                    :class="currentIndex === index ? 'border-[var(--division-primary)]' : 'border-gray-200 hover:border-gray-300'">
                <img :src="img" :alt="'{{ $productName }} - Image ' + (index + 1)" class="w-full h-full object-cover">
            </button>
        </template>
    </div>
</div>

<script>
    function imageGallery() {
        return {
            images: @json($images),
            currentIndex: 0,
            zoomStyle: '',
            get currentImage() {
                return this.images[this.currentIndex] || '{{ asset("images/placeholder-product.png") }}';
            },
            prev() {
                this.currentIndex = (this.currentIndex - 1 + this.images.length) % this.images.length;
            },
            next() {
                this.currentIndex = (this.currentIndex + 1) % this.images.length;
            },
            goTo(index) {
                this.currentIndex = index;
            },
            zoom(event) {
                const rect = event.target.getBoundingClientRect();
                const x = ((event.clientX - rect.left) / rect.width) * 100;
                const y = ((event.clientY - rect.top) / rect.height) * 100;
                this.zoomStyle = `transform: scale(2); transform-origin: ${x}% ${y}%;`;
            },
            resetZoom() {
                this.zoomStyle = '';
            }
        }
    }
</script>
