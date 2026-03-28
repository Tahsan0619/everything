@extends('layouts.admin')

@section('title', 'SEO Settings – BazarBD Admin')

@section('content')
<div class="space-y-6">
    <h1 class="text-2xl font-bold text-gray-900">SEO Settings</h1>

    @include('components.flash-message')

    <form method="POST" action="{{ route('admin.seo.update') }}" class="space-y-6">
        @csrf
        @method('PUT')

        <!-- Global Meta -->
        <div class="bg-white rounded-xl shadow-sm border p-6">
            <h2 class="font-bold text-gray-800 mb-4">Global Meta Tags</h2>
            <div class="space-y-4">
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">Site Title</label>
                    <input type="text" name="site_title" value="{{ old('site_title', $seo['site_title'] ?? 'BazarBD – Bangladesh\'s Multi-Vendor Marketplace') }}" class="w-full border rounded-lg px-4 py-2.5 @error('site_title') border-red-500 @enderror">
                    @error('site_title') <p class="text-red-500 text-xs mt-1">{{ $message }}</p> @enderror
                </div>
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">Site Description</label>
                    <textarea name="site_description" rows="2" maxlength="160" class="w-full border rounded-lg px-4 py-2.5">{{ old('site_description', $seo['site_description'] ?? 'Shop from thousands of local vendors across all 8 divisions of Bangladesh. Authentic products, fast delivery.') }}</textarea>
                    <p class="text-xs text-gray-400 mt-1">Max 160 characters recommended for search results.</p>
                </div>
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">Site Keywords</label>
                    <input type="text" name="site_keywords" value="{{ old('site_keywords', $seo['site_keywords'] ?? 'bazarbd, bangladesh marketplace, online shopping, local vendors') }}" class="w-full border rounded-lg px-4 py-2.5">
                    <p class="text-xs text-gray-400 mt-1">Comma-separated.</p>
                </div>
            </div>
        </div>

        <!-- Open Graph -->
        <div class="bg-white rounded-xl shadow-sm border p-6">
            <h2 class="font-bold text-gray-800 mb-4">Open Graph (Social Sharing)</h2>
            <div class="space-y-4">
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">OG Title</label>
                    <input type="text" name="og_title" value="{{ old('og_title', $seo['og_title'] ?? '') }}" class="w-full border rounded-lg px-4 py-2.5" placeholder="Defaults to Site Title if empty">
                </div>
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">OG Description</label>
                    <textarea name="og_description" rows="2" class="w-full border rounded-lg px-4 py-2.5" placeholder="Defaults to Site Description if empty">{{ old('og_description', $seo['og_description'] ?? '') }}</textarea>
                </div>
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">OG Image URL</label>
                    <input type="url" name="og_image" value="{{ old('og_image', $seo['og_image'] ?? '') }}" class="w-full border rounded-lg px-4 py-2.5" placeholder="https://bazarbd.com/images/og-image.jpg">
                    <p class="text-xs text-gray-400 mt-1">1200x630px recommended.</p>
                </div>
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">Facebook App ID</label>
                    <input type="text" name="fb_app_id" value="{{ old('fb_app_id', $seo['fb_app_id'] ?? '') }}" class="w-full border rounded-lg px-4 py-2.5">
                </div>
            </div>
        </div>

        <!-- Page-Level Overrides -->
        <div class="bg-white rounded-xl shadow-sm border p-6">
            <h2 class="font-bold text-gray-800 mb-4">Page-Level Meta Overrides</h2>
            <p class="text-sm text-gray-500 mb-4">Override meta tags for specific pages. Leave blank to use the global defaults.</p>

            @php
                $pages = [
                    'home' => 'Homepage',
                    'products' => 'Products Listing',
                    'deals' => 'Deals & Flash Sales',
                    'about' => 'About Us',
                    'contact' => 'Contact Us',
                    'blog' => 'Blog',
                    'faq' => 'FAQ',
                ];
            @endphp

            <div class="space-y-6" x-data="{ active: null }">
                @foreach($pages as $key => $label)
                <div class="border rounded-lg overflow-hidden">
                    <button type="button" @click="active = active === '{{ $key }}' ? null : '{{ $key }}'" class="w-full flex items-center justify-between px-4 py-3 bg-gray-50 hover:bg-gray-100 text-sm font-medium text-gray-700">
                        {{ $label }}
                        <svg class="w-4 h-4 transform transition-transform" :class="active === '{{ $key }}' && 'rotate-180'" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 9l-7 7-7-7"/></svg>
                    </button>
                    <div x-show="active === '{{ $key }}'" x-cloak class="p-4 space-y-3">
                        <div>
                            <label class="block text-xs text-gray-500 mb-1">Meta Title</label>
                            <input type="text" name="pages[{{ $key }}][meta_title]" value="{{ old("pages.{$key}.meta_title", $seo['pages'][$key]['meta_title'] ?? '') }}" class="w-full border rounded-lg px-3 py-2 text-sm">
                        </div>
                        <div>
                            <label class="block text-xs text-gray-500 mb-1">Meta Description</label>
                            <textarea name="pages[{{ $key }}][meta_description]" rows="2" class="w-full border rounded-lg px-3 py-2 text-sm">{{ old("pages.{$key}.meta_description", $seo['pages'][$key]['meta_description'] ?? '') }}</textarea>
                        </div>
                    </div>
                </div>
                @endforeach
            </div>
        </div>

        <!-- Sitemap & Robots -->
        <div class="bg-white rounded-xl shadow-sm border p-6">
            <h2 class="font-bold text-gray-800 mb-4">Sitemap & Robots</h2>
            <div class="space-y-4">
                <div class="flex items-center justify-between">
                    <div>
                        <p class="text-sm font-medium text-gray-700">Auto-generate Sitemap</p>
                        <p class="text-xs text-gray-400">Includes all products, categories, divisions, and blog posts.</p>
                    </div>
                    <label class="relative inline-flex items-center cursor-pointer">
                        <input type="checkbox" name="auto_sitemap" value="1" {{ old('auto_sitemap', $seo['auto_sitemap'] ?? true) ? 'checked' : '' }} class="sr-only peer">
                        <div class="w-11 h-6 bg-gray-200 peer-focus:ring-2 peer-focus:ring-indigo-300 rounded-full peer peer-checked:bg-indigo-600 after:content-[''] after:absolute after:top-[2px] after:left-[2px] after:bg-white after:rounded-full after:h-5 after:w-5 after:transition-all peer-checked:after:translate-x-full"></div>
                    </label>
                </div>
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">Custom Robots.txt Content</label>
                    <textarea name="robots_txt" rows="5" class="w-full border rounded-lg px-4 py-2.5 font-mono text-sm">{{ old('robots_txt', $seo['robots_txt'] ?? "User-agent: *\nAllow: /\nSitemap: " . url('/sitemap.xml')) }}</textarea>
                </div>
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">Google Analytics Tracking ID</label>
                    <input type="text" name="ga_tracking_id" value="{{ old('ga_tracking_id', $seo['ga_tracking_id'] ?? '') }}" class="w-full border rounded-lg px-4 py-2.5" placeholder="G-XXXXXXXXXX">
                </div>
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">Google Search Console Verification</label>
                    <input type="text" name="gsc_verification" value="{{ old('gsc_verification', $seo['gsc_verification'] ?? '') }}" class="w-full border rounded-lg px-4 py-2.5" placeholder="Meta tag content value">
                </div>
            </div>
        </div>

        <!-- Structured Data -->
        <div class="bg-white rounded-xl shadow-sm border p-6">
            <h2 class="font-bold text-gray-800 mb-4">Structured Data (JSON-LD)</h2>
            <div class="space-y-4">
                <div class="flex items-center justify-between">
                    <div>
                        <p class="text-sm font-medium text-gray-700">Enable Organization Schema</p>
                        <p class="text-xs text-gray-400">Adds Organization structured data to the homepage.</p>
                    </div>
                    <label class="relative inline-flex items-center cursor-pointer">
                        <input type="checkbox" name="schema_org" value="1" {{ old('schema_org', $seo['schema_org'] ?? true) ? 'checked' : '' }} class="sr-only peer">
                        <div class="w-11 h-6 bg-gray-200 peer-focus:ring-2 peer-focus:ring-indigo-300 rounded-full peer peer-checked:bg-indigo-600 after:content-[''] after:absolute after:top-[2px] after:left-[2px] after:bg-white after:rounded-full after:h-5 after:w-5 after:transition-all peer-checked:after:translate-x-full"></div>
                    </label>
                </div>
                <div class="flex items-center justify-between">
                    <div>
                        <p class="text-sm font-medium text-gray-700">Enable Product Schema</p>
                        <p class="text-xs text-gray-400">Adds Product structured data on product detail pages.</p>
                    </div>
                    <label class="relative inline-flex items-center cursor-pointer">
                        <input type="checkbox" name="schema_product" value="1" {{ old('schema_product', $seo['schema_product'] ?? true) ? 'checked' : '' }} class="sr-only peer">
                        <div class="w-11 h-6 bg-gray-200 peer-focus:ring-2 peer-focus:ring-indigo-300 rounded-full peer peer-checked:bg-indigo-600 after:content-[''] after:absolute after:top-[2px] after:left-[2px] after:bg-white after:rounded-full after:h-5 after:w-5 after:transition-all peer-checked:after:translate-x-full"></div>
                    </label>
                </div>
                <div class="flex items-center justify-between">
                    <div>
                        <p class="text-sm font-medium text-gray-700">Enable Breadcrumb Schema</p>
                        <p class="text-xs text-gray-400">Adds BreadcrumbList structured data for navigation.</p>
                    </div>
                    <label class="relative inline-flex items-center cursor-pointer">
                        <input type="checkbox" name="schema_breadcrumb" value="1" {{ old('schema_breadcrumb', $seo['schema_breadcrumb'] ?? true) ? 'checked' : '' }} class="sr-only peer">
                        <div class="w-11 h-6 bg-gray-200 peer-focus:ring-2 peer-focus:ring-indigo-300 rounded-full peer peer-checked:bg-indigo-600 after:content-[''] after:absolute after:top-[2px] after:left-[2px] after:bg-white after:rounded-full after:h-5 after:w-5 after:transition-all peer-checked:after:translate-x-full"></div>
                    </label>
                </div>
            </div>
        </div>

        <div class="flex justify-end">
            <button type="submit" class="bg-indigo-600 text-white px-8 py-3 rounded-lg text-sm font-semibold hover:bg-indigo-700 transition">Save SEO Settings</button>
        </div>
    </form>
</div>
@endsection
