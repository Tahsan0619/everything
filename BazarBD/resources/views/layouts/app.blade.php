<!DOCTYPE html>
<html lang="{{ str_replace('_', '-', app()->getLocale()) }}" dir="ltr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <meta name="csrf-token" content="{{ csrf_token() }}">
    <meta name="description" content="@yield('meta_description', 'BazarBD — Bangladesh-er Nijer Bazar. Your trusted multi-vendor marketplace connecting local businesses across all 64 districts.')">
    <meta property="og:title" content="@yield('og_title', 'BazarBD — Bangladesh-er Nijer Bazar')">
    <meta property="og:description" content="@yield('og_description', 'Your trusted multi-vendor marketplace for Bangladesh')">
    <meta property="og:image" content="@yield('og_image', asset('images/og-default.jpg'))">
    <title>@yield('title', 'BazarBD') — Bangladesh-er Nijer Bazar</title>
    <link rel="icon" href="{{ asset('favicon.ico') }}" type="image/x-icon">
    <script src="https://cdn.tailwindcss.com"></script>
    <script defer src="https://cdn.jsdelivr.net/npm/alpinejs@3.x.x/dist/cdn.min.js"></script>
    <style>
        :root {
            --division-primary: #F97316;
            --division-accent: #EA580C;
            --division-name: 'Default';
        }
        /* Smooth color transitions when division changes */
        *, *::before, *::after {
            transition-property: background-color, border-color, color, box-shadow;
            transition-duration: 0.4s;
            transition-timing-function: ease-in-out;
        }
        /* Exclude elements that shouldn't transition (inputs, animations) */
        input, textarea, select, [x-transition], .no-transition {
            transition: none !important;
        }
        [x-cloak] { display: none !important; }
        .scrollbar-hide::-webkit-scrollbar { display: none; }
        .scrollbar-hide { -ms-overflow-style: none; scrollbar-width: none; }
    </style>
    @stack('styles')
</head>
<body class="bg-gray-50 text-gray-800 font-sans antialiased min-h-screen flex flex-col">

    {{-- Division Selector Strip --}}
    @include('components.division-strip')

    {{-- Main Navbar --}}
    @include('components.navbar')

    {{-- Flash Messages --}}
    @include('components.flash-message')

    {{-- Main Content --}}
    <main class="flex-1">
        @yield('content')
    </main>

    {{-- Footer --}}
    @include('components.footer')

    {{-- Mobile Bottom Navigation --}}
    @include('components.mobile-bottom-nav')

    {{-- Global JS --}}
    <script src="{{ asset('js/app.js') }}"></script>
    <script src="{{ asset('js/division.js') }}"></script>
    <script src="{{ asset('js/cart.js') }}"></script>
    @stack('scripts')
</body>
</html>
