<!DOCTYPE html>
<html lang="{{ str_replace('_', '-', app()->getLocale()) }}" dir="ltr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <meta name="csrf-token" content="{{ csrf_token() }}">
    <title>@yield('title', 'BazarBD')</title>
    <link rel="icon" href="{{ asset('favicon.ico') }}" type="image/x-icon">
    <script src="https://cdn.tailwindcss.com"></script>
    <script defer src="https://cdn.jsdelivr.net/npm/alpinejs@3.x.x/dist/cdn.min.js"></script>
    <style>[x-cloak] { display: none !important; }</style>
</head>
<body class="bg-gray-100 text-gray-800 font-sans antialiased min-h-screen flex items-center justify-center">

    <div class="w-full max-w-md mx-auto px-4 py-8">
        {{-- Logo --}}
        <div class="text-center mb-8">
            <a href="{{ route('home') }}" class="inline-block">
                <h1 class="text-3xl font-extrabold text-orange-600">BazarBD</h1>
                <p class="text-sm text-gray-500 mt-1">Bangladesh-er Nijer Bazar</p>
            </a>
        </div>

        {{-- Flash Messages --}}
        @include('components.flash-message')

        {{-- Auth Card --}}
        <div class="bg-white rounded-xl shadow-lg p-6 md:p-8">
            @yield('content')
        </div>

        {{-- Footer Link --}}
        <div class="text-center mt-6 text-sm text-gray-500">
            @yield('footer-link')
        </div>
    </div>

    <script src="{{ asset('js/app.js') }}"></script>
    @stack('scripts')
</body>
</html>
