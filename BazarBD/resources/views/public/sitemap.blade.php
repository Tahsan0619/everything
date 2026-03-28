@extends('layouts.app')

@section('title', 'Sitemap – BazarBD')

@section('content')
<div class="max-w-7xl mx-auto px-4 py-8">
    @include('components.breadcrumb', ['items' => [['label' => 'Home', 'url' => '/'], ['label' => 'Sitemap']]])

    <h1 class="text-3xl font-bold text-gray-900 mb-8">Sitemap</h1>

    <div class="grid md:grid-cols-2 lg:grid-cols-4 gap-8">
        <!-- Main Pages -->
        <div>
            <h2 class="font-bold text-gray-800 text-lg mb-4 border-b pb-2">Main Pages</h2>
            <ul class="space-y-2">
                <li><a href="{{ url('/') }}" class="text-gray-600 hover:text-[var(--division-primary)] transition">Home</a></li>
                <li><a href="{{ route('products.index') }}" class="text-gray-600 hover:text-[var(--division-primary)] transition">All Products</a></li>
                <li><a href="{{ route('deals') }}" class="text-gray-600 hover:text-[var(--division-primary)] transition">Deals & Flash Sales</a></li>
                <li><a href="{{ route('blog.index') }}" class="text-gray-600 hover:text-[var(--division-primary)] transition">Blog</a></li>
                <li><a href="{{ route('about') }}" class="text-gray-600 hover:text-[var(--division-primary)] transition">About Us</a></li>
                <li><a href="{{ route('contact') }}" class="text-gray-600 hover:text-[var(--division-primary)] transition">Contact Us</a></li>
                <li><a href="{{ route('faq') }}" class="text-gray-600 hover:text-[var(--division-primary)] transition">FAQ</a></li>
            </ul>
        </div>

        <!-- Divisions -->
        <div>
            <h2 class="font-bold text-gray-800 text-lg mb-4 border-b pb-2">Divisions</h2>
            <ul class="space-y-2">
                @if(isset($divisions) && $divisions->count())
                    @foreach($divisions as $division)
                    <li>
                        <a href="{{ route('division.show', $division->slug) }}" class="text-gray-600 hover:text-[var(--division-primary)] transition font-medium">{{ $division->name }}</a>
                        @if($division->districts->count())
                        <ul class="ml-4 mt-1 space-y-1">
                            @foreach($division->districts as $district)
                            <li><a href="{{ route('district.show', [$division->slug, $district->slug]) }}" class="text-sm text-gray-500 hover:text-[var(--division-primary)] transition">{{ $district->name }}</a></li>
                            @endforeach
                        </ul>
                        @endif
                    </li>
                    @endforeach
                @else
                    @foreach(['Dhaka', 'Chattogram', 'Rajshahi', 'Khulna', 'Sylhet', 'Barishal', 'Rangpur', 'Mymensingh'] as $div)
                    <li><span class="text-gray-600">{{ $div }}</span></li>
                    @endforeach
                @endif
            </ul>
        </div>

        <!-- Categories -->
        <div>
            <h2 class="font-bold text-gray-800 text-lg mb-4 border-b pb-2">Categories</h2>
            <ul class="space-y-2">
                @if(isset($categories) && $categories->count())
                    @foreach($categories as $category)
                    <li>
                        <a href="{{ route('category.show', $category->slug) }}" class="text-gray-600 hover:text-[var(--division-primary)] transition font-medium">{{ $category->name }}</a>
                        @if($category->children && $category->children->count())
                        <ul class="ml-4 mt-1 space-y-1">
                            @foreach($category->children as $child)
                            <li><a href="{{ route('category.show', $child->slug) }}" class="text-sm text-gray-500 hover:text-[var(--division-primary)] transition">{{ $child->name }}</a></li>
                            @endforeach
                        </ul>
                        @endif
                    </li>
                    @endforeach
                @else
                    <li class="text-gray-500 text-sm">Categories will appear here once products are listed.</li>
                @endif
            </ul>
        </div>

        <!-- Legal & Account -->
        <div>
            <h2 class="font-bold text-gray-800 text-lg mb-4 border-b pb-2">Legal</h2>
            <ul class="space-y-2 mb-8">
                <li><a href="{{ route('terms') }}" class="text-gray-600 hover:text-[var(--division-primary)] transition">Terms & Conditions</a></li>
                <li><a href="{{ route('privacy') }}" class="text-gray-600 hover:text-[var(--division-primary)] transition">Privacy Policy</a></li>
                <li><a href="{{ route('return-policy') }}" class="text-gray-600 hover:text-[var(--division-primary)] transition">Return Policy</a></li>
            </ul>

            <h2 class="font-bold text-gray-800 text-lg mb-4 border-b pb-2">Account</h2>
            <ul class="space-y-2">
                <li><a href="{{ route('login') }}" class="text-gray-600 hover:text-[var(--division-primary)] transition">Login</a></li>
                <li><a href="{{ route('register') }}" class="text-gray-600 hover:text-[var(--division-primary)] transition">Register</a></li>
                <li><a href="{{ route('become-vendor') }}" class="text-gray-600 hover:text-[var(--division-primary)] transition">Become a Vendor</a></li>
            </ul>

            <h2 class="font-bold text-gray-800 text-lg mb-4 border-b pb-2 mt-8">Buyer Dashboard</h2>
            <ul class="space-y-2">
                <li><a href="{{ route('buyer.dashboard') }}" class="text-gray-600 hover:text-[var(--division-primary)] transition">Dashboard</a></li>
                <li><a href="{{ route('buyer.orders.index') }}" class="text-gray-600 hover:text-[var(--division-primary)] transition">My Orders</a></li>
                <li><a href="{{ route('buyer.wishlist') }}" class="text-gray-600 hover:text-[var(--division-primary)] transition">Wishlist</a></li>
                <li><a href="{{ route('buyer.addresses.index') }}" class="text-gray-600 hover:text-[var(--division-primary)] transition">Addresses</a></li>
            </ul>
        </div>
    </div>
</div>
@endsection
