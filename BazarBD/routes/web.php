<?php

use Illuminate\Support\Facades\Route;
use App\Http\Controllers\HomeController;
use App\Http\Controllers\ProductController;
use App\Http\Controllers\StoreController;
use App\Http\Controllers\CategoryController;
use App\Http\Controllers\SearchController;
use App\Http\Controllers\FlashDealController;
use App\Http\Controllers\DivisionController;
use App\Http\Controllers\DistrictController;
use App\Http\Controllers\BlogController;
use App\Http\Controllers\PageController;
use App\Http\Controllers\AuthController;
use App\Http\Controllers\CartController;
use App\Http\Controllers\CheckoutController;
use App\Http\Controllers\WishlistController;

/*
|--------------------------------------------------------------------------
| Public Routes
|--------------------------------------------------------------------------
*/

Route::get('/', [HomeController::class, 'index'])->name('home');

// Products
Route::get('/products', [ProductController::class, 'index'])->name('products.index');
Route::get('/products/{slug}', [ProductController::class, 'show'])->name('products.show')->middleware('track.product.view');

// Store
Route::get('/store/{slug}', [StoreController::class, 'show'])->name('vendors.show');

// Categories
Route::get('/categories', [CategoryController::class, 'index'])->name('categories.index');
Route::get('/category/{slug}', [CategoryController::class, 'show'])->name('categories.show');

// Search
Route::get('/search', [SearchController::class, 'index'])->name('search');
Route::get('/search/autocomplete', [SearchController::class, 'autocomplete'])->name('search.autocomplete');

// Flash Deals
Route::get('/deals', [FlashDealController::class, 'index'])->name('deals');

// Division & District
Route::get('/division/{slug}', [DivisionController::class, 'show'])->name('divisions.show');
Route::get('/district/{slug}', [DistrictController::class, 'show'])->name('districts.show');

// Blog
Route::get('/blog', [BlogController::class, 'index'])->name('blog.index');
Route::get('/blog/{slug}', [BlogController::class, 'show'])->name('blog.show');

// Static Pages
Route::get('/about', [PageController::class, 'about'])->name('about');
Route::get('/contact', [PageController::class, 'contact'])->name('contact');
Route::post('/contact', [PageController::class, 'contactSubmit'])->name('contact.submit');
Route::get('/terms', [PageController::class, 'terms'])->name('terms');
Route::get('/privacy', [PageController::class, 'privacy'])->name('privacy');
Route::get('/return-policy', [PageController::class, 'returnPolicy'])->name('return-policy');
Route::get('/faq', [PageController::class, 'faq'])->name('faq');
Route::get('/sitemap', [PageController::class, 'sitemap'])->name('sitemap');

// Cart (public view, auth for actions)
Route::get('/cart', [CartController::class, 'index'])->name('cart.index');

// API-style routes for AJAX
Route::get('/api/districts/{division}', [CheckoutController::class, 'getDistricts'])->name('api.districts');

/*
|--------------------------------------------------------------------------
| Auth Routes (Guest only)
|--------------------------------------------------------------------------
*/

Route::middleware('guest')->group(function () {
    Route::get('/login', [AuthController::class, 'showLogin'])->name('login');
    Route::post('/login', [AuthController::class, 'login']);
    Route::get('/register', [AuthController::class, 'showRegister'])->name('register');
    Route::post('/register', [AuthController::class, 'register']);
    Route::get('/become-vendor', [AuthController::class, 'showBecomeVendor'])->name('become-vendor');
    Route::post('/become-vendor', [AuthController::class, 'becomeVendor']);
    Route::get('/forgot-password', [AuthController::class, 'showForgotPassword'])->name('password.request');
    Route::post('/forgot-password', [AuthController::class, 'forgotPassword'])->name('password.email');
    Route::get('/reset-password/{token}', [AuthController::class, 'showResetPassword'])->name('password.reset');
    Route::post('/reset-password', [AuthController::class, 'resetPassword'])->name('password.update');
});

Route::middleware('auth')->group(function () {
    Route::post('/logout', [AuthController::class, 'logout'])->name('logout');
    Route::get('/verify-email/{token}', [AuthController::class, 'showVerifyEmail'])->name('verification.verify');
    Route::post('/verify-email/send', [AuthController::class, 'sendVerificationEmail'])->name('verification.send');
    Route::get('/verify-otp', [AuthController::class, 'showOtp'])->name('otp.show');
    Route::post('/verify-otp', [AuthController::class, 'verifyOtp'])->name('otp.verify');
});

/*
|--------------------------------------------------------------------------
| Authenticated Cart & Wishlist Actions
|--------------------------------------------------------------------------
*/

Route::middleware('auth')->group(function () {
    Route::post('/cart/add', [CartController::class, 'add'])->name('cart.add');
    Route::post('/cart/apply-coupon', [CartController::class, 'applyCoupon'])->name('cart.apply-coupon');
    Route::patch('/cart/{cart}', [CartController::class, 'update'])->name('cart.update');
    Route::delete('/cart/{cart}', [CartController::class, 'remove'])->name('cart.remove');

    Route::post('/wishlist/toggle', [WishlistController::class, 'toggle'])->name('wishlist.toggle');
});

/*
|--------------------------------------------------------------------------
| Buyer Routes
|--------------------------------------------------------------------------
*/

Route::middleware(['auth', 'is.buyer'])->prefix('dashboard')->name('buyer.')->group(function () {
    Route::get('/', [App\Http\Controllers\Buyer\DashboardController::class, 'index'])->name('dashboard');

    // Orders
    Route::get('/orders', [App\Http\Controllers\Buyer\OrderController::class, 'index'])->name('orders.index');
    Route::get('/orders/{order}', [App\Http\Controllers\Buyer\OrderController::class, 'show'])->name('orders.show');
    Route::get('/orders/{order}/track', [App\Http\Controllers\Buyer\OrderController::class, 'track'])->name('orders.track');
    Route::match(['get', 'post'], '/orders/{order}/return', [App\Http\Controllers\Buyer\OrderController::class, 'returnRequest'])->name('orders.return');

    // Wishlist
    Route::get('/wishlist', [WishlistController::class, 'index'])->name('wishlist');

    // Reviews
    Route::get('/reviews', [App\Http\Controllers\Buyer\ReviewController::class, 'index'])->name('reviews.index');
    Route::post('/reviews', [App\Http\Controllers\Buyer\ReviewController::class, 'store'])->name('reviews.store');

    // Addresses
    Route::get('/addresses', [App\Http\Controllers\Buyer\AddressController::class, 'index'])->name('addresses.index');
    Route::post('/addresses', [App\Http\Controllers\Buyer\AddressController::class, 'store'])->name('addresses.store');
    Route::put('/addresses/{address}', [App\Http\Controllers\Buyer\AddressController::class, 'update'])->name('addresses.update');
    Route::delete('/addresses/{address}', [App\Http\Controllers\Buyer\AddressController::class, 'destroy'])->name('addresses.destroy');

    // Notifications
    Route::get('/notifications', [App\Http\Controllers\Buyer\NotificationController::class, 'index'])->name('notifications');
    Route::post('/notifications/read-all', [App\Http\Controllers\Buyer\NotificationController::class, 'readAll'])->name('notifications.read-all');

    // Loyalty Points
    Route::get('/points', [App\Http\Controllers\Buyer\LoyaltyPointController::class, 'index'])->name('points');

    // Settings
    Route::get('/settings', [App\Http\Controllers\Buyer\SettingsController::class, 'index'])->name('settings');
    Route::put('/settings', [App\Http\Controllers\Buyer\SettingsController::class, 'update'])->name('settings.update');
    Route::put('/settings/password', [App\Http\Controllers\Buyer\SettingsController::class, 'updatePassword'])->name('settings.password');
    Route::delete('/settings', [App\Http\Controllers\Buyer\SettingsController::class, 'destroy'])->name('settings.delete');
});

// Checkout
Route::middleware(['auth'])->prefix('checkout')->name('checkout.')->group(function () {
    Route::get('/', [CheckoutController::class, 'index'])->name('index');
    Route::post('/', [CheckoutController::class, 'store'])->name('store');
    Route::get('/success/{order}', [CheckoutController::class, 'success'])->name('success');
    Route::get('/failed/{order}', [CheckoutController::class, 'failed'])->name('failed');
});

/*
|--------------------------------------------------------------------------
| Vendor Routes
|--------------------------------------------------------------------------
*/

Route::middleware(['auth', 'is.vendor'])->prefix('vendor')->name('vendor.')->group(function () {
    Route::get('/dashboard', [App\Http\Controllers\Vendor\DashboardController::class, 'index'])->name('dashboard');

    // KYC (available even if not approved)
    Route::get('/kyc', [App\Http\Controllers\Vendor\KycController::class, 'index'])->name('kyc');
    Route::post('/kyc', [App\Http\Controllers\Vendor\KycController::class, 'store'])->name('kyc.store');

    // Approved vendor routes
    Route::middleware('is.approved.vendor')->group(function () {
        // Products
        Route::get('/products', [App\Http\Controllers\Vendor\ProductController::class, 'index'])->name('products.index');
        Route::get('/products/add', [App\Http\Controllers\Vendor\ProductController::class, 'create'])->name('products.create');
        Route::post('/products', [App\Http\Controllers\Vendor\ProductController::class, 'store'])->name('products.store');
        Route::get('/products/{product}/edit', [App\Http\Controllers\Vendor\ProductController::class, 'edit'])->name('products.edit');
        Route::put('/products/{product}', [App\Http\Controllers\Vendor\ProductController::class, 'update'])->name('products.update');
        Route::get('/products/bulk', [App\Http\Controllers\Vendor\ProductController::class, 'bulk'])->name('products.bulk');
        Route::post('/products/bulk', [App\Http\Controllers\Vendor\ProductController::class, 'bulkStore'])->name('products.bulk.store');

        // Orders
        Route::get('/orders', [App\Http\Controllers\Vendor\OrderController::class, 'index'])->name('orders.index');
        Route::get('/orders/{order}', [App\Http\Controllers\Vendor\OrderController::class, 'show'])->name('orders.show');
        Route::patch('/orders/{order}/status', [App\Http\Controllers\Vendor\OrderController::class, 'updateStatus'])->name('orders.status');

        // Inventory
        Route::get('/inventory', [App\Http\Controllers\Vendor\InventoryController::class, 'index'])->name('inventory');
        Route::patch('/inventory/{product}/stock', [App\Http\Controllers\Vendor\InventoryController::class, 'updateStock'])->name('inventory.stock');

        // Earnings
        Route::get('/earnings', [App\Http\Controllers\Vendor\EarningsController::class, 'index'])->name('earnings');
        Route::match(['get', 'post'], '/earnings/withdraw', [App\Http\Controllers\Vendor\EarningsController::class, 'withdraw'])->name('earnings.withdraw');

        // Coupons
        Route::get('/coupons', [App\Http\Controllers\Vendor\CouponController::class, 'index'])->name('coupons');
        Route::post('/coupons', [App\Http\Controllers\Vendor\CouponController::class, 'store'])->name('coupons.store');
        Route::delete('/coupons/{coupon}', [App\Http\Controllers\Vendor\CouponController::class, 'destroy'])->name('coupons.destroy');

        // Flash Sales
        Route::get('/flash-sales', [App\Http\Controllers\Vendor\FlashSaleController::class, 'index'])->name('flash-sales');
        Route::post('/flash-sales', [App\Http\Controllers\Vendor\FlashSaleController::class, 'store'])->name('flash-sales.store');

        // Analytics
        Route::get('/analytics', [App\Http\Controllers\Vendor\AnalyticsController::class, 'index'])->name('analytics');

        // Reviews
        Route::get('/reviews', [App\Http\Controllers\Vendor\ReviewController::class, 'index'])->name('reviews');
        Route::post('/reviews/{review}/reply', [App\Http\Controllers\Vendor\ReviewController::class, 'reply'])->name('reviews.reply');

        // Settings
        Route::get('/settings', [App\Http\Controllers\Vendor\SettingsController::class, 'index'])->name('settings');
        Route::get('/settings/profile', [App\Http\Controllers\Vendor\SettingsController::class, 'profile'])->name('settings.profile');
        Route::put('/settings/profile', [App\Http\Controllers\Vendor\SettingsController::class, 'updateProfile'])->name('settings.profile.update');

        // Support
        Route::get('/support', [App\Http\Controllers\Vendor\SupportController::class, 'index'])->name('support');
        Route::post('/support', [App\Http\Controllers\Vendor\SupportController::class, 'store'])->name('support.store');

        // Shipping
        Route::get('/shipping', [App\Http\Controllers\Vendor\ShippingController::class, 'index'])->name('shipping');
        Route::put('/shipping', [App\Http\Controllers\Vendor\ShippingController::class, 'update'])->name('shipping.update');
        Route::post('/shipping/couriers', [App\Http\Controllers\Vendor\ShippingController::class, 'updateCouriers'])->name('shipping.couriers');
        Route::post('/shipping/zones', [App\Http\Controllers\Vendor\ShippingController::class, 'updateZones'])->name('shipping.zones');
        Route::post('/shipping/free', [App\Http\Controllers\Vendor\ShippingController::class, 'updateFreeShipping'])->name('shipping.free');
    });
});

/*
|--------------------------------------------------------------------------
| Admin Routes
|--------------------------------------------------------------------------
*/

Route::middleware(['auth', 'is.admin'])->prefix('admin')->name('admin.')->group(function () {
    Route::get('/', [App\Http\Controllers\Admin\DashboardController::class, 'index'])->name('dashboard');

    // Vendors
    Route::get('/vendors', [App\Http\Controllers\Admin\VendorController::class, 'index'])->name('vendors.index');
    Route::get('/vendors/{vendor}', [App\Http\Controllers\Admin\VendorController::class, 'show'])->name('vendors.show');
    Route::patch('/vendors/{vendor}/status', [App\Http\Controllers\Admin\VendorController::class, 'updateStatus'])->name('vendors.status');

    // KYC
    Route::get('/kyc', [App\Http\Controllers\Admin\KycController::class, 'index'])->name('kyc.index');
    Route::post('/kyc/{vendor}/approve', [App\Http\Controllers\Admin\KycController::class, 'approve'])->name('kyc.approve');
    Route::post('/kyc/{vendor}/reject', [App\Http\Controllers\Admin\KycController::class, 'reject'])->name('kyc.reject');

    // Products
    Route::get('/products', [App\Http\Controllers\Admin\ProductController::class, 'index'])->name('products.index');
    Route::get('/products/{product}/review', [App\Http\Controllers\Admin\ProductController::class, 'review'])->name('products.review');
    Route::post('/products/{product}/approve', [App\Http\Controllers\Admin\ProductController::class, 'approve'])->name('products.approve');
    Route::post('/products/{product}/reject', [App\Http\Controllers\Admin\ProductController::class, 'reject'])->name('products.reject');

    // Orders
    Route::get('/orders', [App\Http\Controllers\Admin\OrderController::class, 'index'])->name('orders.index');
    Route::patch('/orders/{order}/status', [App\Http\Controllers\Admin\OrderController::class, 'updateStatus'])->name('orders.status');

    // Users
    Route::get('/users', [App\Http\Controllers\Admin\UserController::class, 'index'])->name('users.index');
    Route::patch('/users/{user}/toggle', [App\Http\Controllers\Admin\UserController::class, 'toggleActive'])->name('users.toggle');

    // Categories
    Route::get('/categories', [App\Http\Controllers\Admin\CategoryController::class, 'index'])->name('categories.index');
    Route::post('/categories', [App\Http\Controllers\Admin\CategoryController::class, 'store'])->name('categories.store');
    Route::put('/categories/{category}', [App\Http\Controllers\Admin\CategoryController::class, 'update'])->name('categories.update');
    Route::delete('/categories/{category}', [App\Http\Controllers\Admin\CategoryController::class, 'destroy'])->name('categories.destroy');

    // Locations
    Route::get('/locations', [App\Http\Controllers\Admin\LocationController::class, 'index'])->name('locations.index');
    Route::put('/locations/division/{division}', [App\Http\Controllers\Admin\LocationController::class, 'updateDivision'])->name('locations.division.update');
    Route::put('/locations/district/{district}', [App\Http\Controllers\Admin\LocationController::class, 'updateDistrict'])->name('locations.district.update');

    // Commissions
    Route::get('/commissions', [App\Http\Controllers\Admin\CommissionController::class, 'index'])->name('commissions');
    Route::patch('/commissions/{vendor}', [App\Http\Controllers\Admin\CommissionController::class, 'update'])->name('commissions.update');
    Route::post('/commissions/default', [App\Http\Controllers\Admin\CommissionController::class, 'updateDefault'])->name('commissions.updateDefault');

    // Payouts
    Route::get('/payouts', [App\Http\Controllers\Admin\PayoutController::class, 'index'])->name('payouts.index');
    Route::post('/payouts/{payout}/approve', [App\Http\Controllers\Admin\PayoutController::class, 'approve'])->name('payouts.approve');
    Route::post('/payouts/{payout}/reject', [App\Http\Controllers\Admin\PayoutController::class, 'reject'])->name('payouts.reject');

    // Disputes
    Route::get('/disputes', [App\Http\Controllers\Admin\DisputeController::class, 'index'])->name('disputes.index');
    Route::post('/disputes/{order}/resolve', [App\Http\Controllers\Admin\DisputeController::class, 'resolve'])->name('disputes.resolve');

    // Banners
    Route::get('/banners', [App\Http\Controllers\Admin\BannerController::class, 'index'])->name('banners.index');
    Route::post('/banners', [App\Http\Controllers\Admin\BannerController::class, 'store'])->name('banners.store');
    Route::put('/banners/{banner}', [App\Http\Controllers\Admin\BannerController::class, 'update'])->name('banners.update');
    Route::delete('/banners/{banner}', [App\Http\Controllers\Admin\BannerController::class, 'destroy'])->name('banners.destroy');

    // Coupons
    Route::get('/coupons', [App\Http\Controllers\Admin\CouponController::class, 'index'])->name('coupons.index');
    Route::post('/coupons', [App\Http\Controllers\Admin\CouponController::class, 'store'])->name('coupons.store');
    Route::delete('/coupons/{coupon}', [App\Http\Controllers\Admin\CouponController::class, 'destroy'])->name('coupons.destroy');

    // Reports
    Route::get('/reports', [App\Http\Controllers\Admin\ReportController::class, 'index'])->name('reports.index');

    // Notifications
    Route::get('/notifications', [App\Http\Controllers\Admin\NotificationController::class, 'index'])->name('notifications');
    Route::post('/notifications/send', [App\Http\Controllers\Admin\NotificationController::class, 'send'])->name('notifications.send');

    // Blog
    Route::get('/blog', [App\Http\Controllers\Admin\BlogController::class, 'index'])->name('blog.index');
    Route::post('/blog', [App\Http\Controllers\Admin\BlogController::class, 'store'])->name('blog.store');
    Route::put('/blog/{blog}', [App\Http\Controllers\Admin\BlogController::class, 'update'])->name('blog.update');
    Route::delete('/blog/{blog}', [App\Http\Controllers\Admin\BlogController::class, 'destroy'])->name('blog.destroy');

    // SEO
    Route::get('/seo', [App\Http\Controllers\Admin\SeoController::class, 'index'])->name('seo.index');
    Route::put('/seo', [App\Http\Controllers\Admin\SeoController::class, 'update'])->name('seo.update');

    // Settings
    Route::get('/settings', [App\Http\Controllers\Admin\SettingsController::class, 'index'])->name('settings.index');
    Route::put('/settings', [App\Http\Controllers\Admin\SettingsController::class, 'update'])->name('settings.update');

    // Emails
    Route::get('/emails', [App\Http\Controllers\Admin\EmailController::class, 'index'])->name('emails.index');
    Route::put('/emails', [App\Http\Controllers\Admin\EmailController::class, 'update'])->name('emails.update');
});
