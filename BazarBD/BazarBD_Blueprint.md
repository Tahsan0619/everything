# 🛒 BazarBD — Master Blueprint for Copilot
**Bangladesh Multi-Vendor Marketplace**
> Stack: Laravel 11 · Blade · Tailwind CSS · HTML · JavaScript · MySQL
> Version 1.0 — 2025

---

## 01 — PROJECT OVERVIEW

### Platform Identity

| Field | Value |
|---|---|
| **Name** | BazarBD (বাজারBD) |
| **Tagline** | Bangladesh-er Nijer Bazar — Your Local Marketplace |
| **Type** | Multi-vendor B2C eCommerce Marketplace |
| **Target Market** | All 64 districts of Bangladesh |
| **Primary Language** | English + Bangla (bilingual) |
| **Primary Audience** | Small & medium businesses + everyday Bangladeshi buyers |

### Core Mission

Give every small business in Bangladesh — from a tea shop in Sylhet to a handicraft maker in Rajshahi — a professional online storefront, reachable by buyers across the entire country, organized by geography, verified by the platform, and trusted by the community.

### Tech Stack

| Layer | Technology | Purpose |
|---|---|---|
| Backend Framework | Laravel 11 | Core application, routing, auth, APIs |
| Frontend Templating | Laravel Blade | All HTML views and components |
| CSS Framework | Tailwind CSS (CDN) | Utility-first styling |
| JavaScript | Vanilla JS + Alpine.js | Interactivity, AJAX, cart, modals |
| Database | MySQL 8 | Primary data storage |
| File Storage | Laravel Storage + Cloudinary | Product images, KYC docs |
| Authentication | Laravel Breeze / custom | Multi-role auth system |
| Payment | SSLCommerz + bKash API + Nagad | All payment methods |
| SMS | Twilio or BD SMS gateway | OTP, order notifications |
| Email | Laravel Mail + Mailgun | Transactional emails |
| Delivery API | Steadfast / Pathao Courier | Shipping & tracking |
| Charts | Chart.js | Vendor & admin analytics |
| Rich Text | TinyMCE or Quill.js | Product descriptions |

---

## 02 — USER ROLES & PERMISSIONS

### Role Overview

| Role | Access Level | Key Capabilities |
|---|---|---|
| Guest | Public only | Browse, search, view products & stores |
| Buyer | Buyer dashboard | Purchase, review, wishlist, track orders |
| Vendor | Vendor panel | Manage store, products, orders, payouts |
| Admin | Full platform | Approve vendors, moderate content, manage platform |
| Super Admin | System level | Settings, commissions, platform config |

### Role Assignment Logic

- User registers → default role: **Buyer**
- Buyer applies to become Vendor → role stays Buyer until KYC approved
- On KYC approval → role automatically upgraded to **Vendor**
- Admin & Super Admin are assigned manually in database
- A Vendor can also buy as a Buyer — roles are not mutually exclusive

---

## 03 — COMPLETE PAGE LIST & ROUTES

### 3.1 Public Pages

| # | Page Name | Route | Blade File |
|---|---|---|---|
| 1 | Homepage | `/` | `public/home.blade.php` |
| 2 | Product Listing | `/products` | `public/products/index.blade.php` |
| 3 | Product Detail | `/products/{id}` | `public/products/show.blade.php` |
| 4 | Vendor Storefront | `/store/{slug}` | `public/store/show.blade.php` |
| 5 | Category Page | `/category/{slug}` | `public/category/show.blade.php` |
| 6 | Search Results | `/search?q=` | `public/search.blade.php` |
| 7 | Flash Deals | `/deals` | `public/deals.blade.php` |
| 8 | Division Page | `/division/{slug}` | `public/division/show.blade.php` |
| 9 | District Page | `/district/{slug}` | `public/district/show.blade.php` |
| 10 | About Us | `/about` | `public/about.blade.php` |
| 11 | Contact | `/contact` | `public/contact.blade.php` |
| 12 | Blog Index | `/blog` | `public/blog/index.blade.php` |
| 13 | Blog Post | `/blog/{slug}` | `public/blog/show.blade.php` |
| 14 | Terms & Conditions | `/terms` | `public/terms.blade.php` |
| 15 | Privacy Policy | `/privacy` | `public/privacy.blade.php` |
| 16 | Return Policy | `/return-policy` | `public/return-policy.blade.php` |
| 17 | FAQ | `/faq` | `public/faq.blade.php` |
| 18 | Sitemap | `/sitemap` | `public/sitemap.blade.php` |

### 3.2 Auth Pages

| # | Page Name | Route | Blade File |
|---|---|---|---|
| 19 | Login | `/login` | `auth/login.blade.php` |
| 20 | Buyer Register | `/register` | `auth/register.blade.php` |
| 21 | Vendor Register | `/become-vendor` | `auth/become-vendor.blade.php` |
| 22 | Forgot Password | `/forgot-password` | `auth/forgot-password.blade.php` |
| 23 | Reset Password | `/reset-password/{token}` | `auth/reset-password.blade.php` |
| 24 | Email Verification | `/verify-email/{token}` | `auth/verify-email.blade.php` |
| 25 | OTP Verify | `/verify-otp` | `auth/otp.blade.php` |

### 3.3 Buyer Pages

| # | Page Name | Route | Blade File |
|---|---|---|---|
| 26 | Buyer Dashboard | `/dashboard` | `buyer/dashboard.blade.php` |
| 27 | My Orders | `/dashboard/orders` | `buyer/orders/index.blade.php` |
| 28 | Order Detail | `/dashboard/orders/{id}` | `buyer/orders/show.blade.php` |
| 29 | Order Tracking | `/dashboard/orders/{id}/track` | `buyer/orders/track.blade.php` |
| 30 | Return Request | `/dashboard/orders/{id}/return` | `buyer/orders/return.blade.php` |
| 31 | Wishlist | `/dashboard/wishlist` | `buyer/wishlist.blade.php` |
| 32 | My Reviews | `/dashboard/reviews` | `buyer/reviews.blade.php` |
| 33 | Saved Addresses | `/dashboard/addresses` | `buyer/addresses.blade.php` |
| 34 | Notifications | `/dashboard/notifications` | `buyer/notifications.blade.php` |
| 35 | Loyalty Points | `/dashboard/points` | `buyer/points.blade.php` |
| 36 | Profile Settings | `/dashboard/settings` | `buyer/settings.blade.php` |
| 37 | Cart | `/cart` | `public/cart.blade.php` |
| 38 | Checkout | `/checkout` | `checkout/index.blade.php` |
| 39 | Payment Success | `/checkout/success` | `checkout/success.blade.php` |
| 40 | Payment Failed | `/checkout/failed` | `checkout/failed.blade.php` |

### 3.4 Vendor Pages

| # | Page Name | Route | Blade File |
|---|---|---|---|
| 41 | Vendor Dashboard | `/vendor/dashboard` | `vendor/dashboard.blade.php` |
| 42 | My Products | `/vendor/products` | `vendor/products/index.blade.php` |
| 43 | Add Product | `/vendor/products/add` | `vendor/products/create.blade.php` |
| 44 | Edit Product | `/vendor/products/{id}/edit` | `vendor/products/edit.blade.php` |
| 45 | Bulk Upload | `/vendor/products/bulk` | `vendor/products/bulk.blade.php` |
| 46 | Orders Received | `/vendor/orders` | `vendor/orders/index.blade.php` |
| 47 | Order Detail | `/vendor/orders/{id}` | `vendor/orders/show.blade.php` |
| 48 | Inventory Manager | `/vendor/inventory` | `vendor/inventory.blade.php` |
| 49 | Earnings & Payouts | `/vendor/earnings` | `vendor/earnings.blade.php` |
| 50 | Payout Request | `/vendor/earnings/withdraw` | `vendor/earnings/withdraw.blade.php` |
| 51 | Coupons Manager | `/vendor/coupons` | `vendor/coupons.blade.php` |
| 52 | Flash Sale Manager | `/vendor/flash-sales` | `vendor/flash-sales.blade.php` |
| 53 | Analytics | `/vendor/analytics` | `vendor/analytics.blade.php` |
| 54 | Customer Reviews | `/vendor/reviews` | `vendor/reviews.blade.php` |
| 55 | KYC Verification | `/vendor/kyc` | `vendor/kyc.blade.php` |
| 56 | Store Profile | `/vendor/settings/profile` | `vendor/settings/profile.blade.php` |
| 57 | Store Settings | `/vendor/settings` | `vendor/settings/index.blade.php` |
| 58 | Support Tickets | `/vendor/support` | `vendor/support.blade.php` |
| 59 | Shipping Settings | `/vendor/shipping` | `vendor/shipping.blade.php` |

### 3.5 Admin Pages

| # | Page Name | Route | Blade File |
|---|---|---|---|
| 60 | Admin Dashboard | `/admin` | `admin/dashboard.blade.php` |
| 61 | Manage Vendors | `/admin/vendors` | `admin/vendors/index.blade.php` |
| 62 | Vendor Detail | `/admin/vendors/{id}` | `admin/vendors/show.blade.php` |
| 63 | KYC Approvals | `/admin/kyc` | `admin/kyc/index.blade.php` |
| 64 | All Products | `/admin/products` | `admin/products/index.blade.php` |
| 65 | Product Moderation | `/admin/products/{id}/review` | `admin/products/review.blade.php` |
| 66 | All Orders | `/admin/orders` | `admin/orders/index.blade.php` |
| 67 | All Buyers | `/admin/users` | `admin/users/index.blade.php` |
| 68 | Categories Manager | `/admin/categories` | `admin/categories/index.blade.php` |
| 69 | Division/District Mgr | `/admin/locations` | `admin/locations/index.blade.php` |
| 70 | Commission Settings | `/admin/commissions` | `admin/commissions.blade.php` |
| 71 | Payout Approvals | `/admin/payouts` | `admin/payouts/index.blade.php` |
| 72 | Dispute Manager | `/admin/disputes` | `admin/disputes/index.blade.php` |
| 73 | Banner/Ads Manager | `/admin/banners` | `admin/banners/index.blade.php` |
| 74 | Coupon Manager | `/admin/coupons` | `admin/coupons/index.blade.php` |
| 75 | Reports & Analytics | `/admin/reports` | `admin/reports/index.blade.php` |
| 76 | Notification Sender | `/admin/notifications` | `admin/notifications.blade.php` |
| 77 | Blog Manager | `/admin/blog` | `admin/blog/index.blade.php` |
| 78 | SEO Manager | `/admin/seo` | `admin/seo/index.blade.php` |
| 79 | Site Settings | `/admin/settings` | `admin/settings/index.blade.php` |
| 80 | Email Templates | `/admin/emails` | `admin/emails/index.blade.php` |

---

## 04 — DIVISION & DISTRICT LOCATION SYSTEM

> 💡 This is BazarBD's most unique feature — a geo-personalized UI that no other Bangladeshi platform has.

### 4.1 Division Color Palette System

When a user selects their division, the entire site UI repaints dynamically using CSS variables injected into `:root` — no page reload.

| Division | Primary Color | Accent Color | Cultural Inspiration |
|---|---|---|---|
| Dhaka | `#E63946` Deep Red | `#FFD700` Gold | Urban energy, rickshaw art |
| Chattogram | `#0077B6` Ocean Blue | `#00B4D8` Teal | Sea port, Bay of Bengal |
| Rajshahi | `#FF6B35` Mango Orange | `#4CAF50` Silk Green | Mango capital, silk heritage |
| Khulna | `#2D6A4F` Sundarbans Green | `#8B6914` Brown | Mangrove forest, tigers |
| Sylhet | `#52B788` Tea Green | `#F4A261` Amber | Tea gardens, hills |
| Barishal | `#4895EF` River Blue | `#CAF0F8` Soft White | River delta, launch culture |
| Rangpur | `#FFBE0B` Harvest Yellow | `#C1440E` Earthy Red | Agricultural heartland |
| Mymensingh | `#40916C` Forest Green | `#E9C46A` Mustard | Brahmaputra, rural beauty |

**What changes when a division is selected:**
- Navbar accent color and hover states
- Hero banner gradient background
- Button colors, active link indicators
- Category section border accents
- Footer color strip
- Subtle background texture pattern (division-specific SVG)
- Division badge displayed in header next to logo
- Homepage feed filtered to show that division's vendors first
- Preference saved in `localStorage` AND user profile (if logged in)

### 4.2 District Uniqueness System

Each of Bangladesh's 64 districts has its own identity layer:

- Unique hero banner with district landmark photo or illustration
- District tagline (e.g., *"Rajshahi — Land of Sweet Mangoes and Silk"*)
- Local specialty badge shown on all vendor cards from that district
- District-specific featured categories (auto-ranked by most products)
- `Local Pride` ribbon on products made/sourced in that district
- District stats: population, total vendors, total products, avg rating

### 4.3 District Store Preview Page `/district/{slug}`

```
┌─────────────────────────────────────────────┐
│  DISTRICT HERO BANNER                       │
│  [Landmark image + District name + tagline] │
│  "Rajshahi District — 47 Active Startups"   │
├─────────────────────────────────────────────┤
│  STATS ROW                                  │
│  Total Vendors | Products | Categories      │
│  Avg Rating | Orders This Month             │
├─────────────────────────────────────────────┤
│  FEATURED LOCAL CATEGORIES                  │
│  (top 6 categories most active here)        │
├─────────────────────────────────────────────┤
│  VENDOR / STARTUP GRID                      │
│  Filter: All | Verified | New | Top Rated   │
│  [Vendor Card] [Vendor Card] [Vendor Card]  │
├─────────────────────────────────────────────┤
│  TOP PRODUCTS FROM THIS DISTRICT            │
├─────────────────────────────────────────────┤
│  MAP VIEW TOGGLE (vendor pins)              │
└─────────────────────────────────────────────┘
```

### 4.4 Startup Verification Tier System

| Badge | Icon | Criteria |
|---|---|---|
| Verified Business | ✅ Blue checkmark | KYC approved + trade license uploaded |
| Active Startup | 🚀 Green rocket | 1–3 years old, 10+ products, 5+ orders |
| New Business | 🆕 Orange badge | Joined less than 6 months ago |
| Top Rated Local | ⭐ Gold star | 4.5+ stars avg, 50+ reviews |
| Community Favorite | ❤️ Red heart | Most wishlisted vendor in their district |

### 4.5 Location-Aware Smart Features

**Auto-Detection Flow:**
1. First visit → `Where are you from?` division/district picker modal
2. If user allows geolocation → auto-suggest nearest district
3. Guest users see location prompt banner on homepage
4. Logged-in users have location saved to profile permanently

**Homepage Personalization:**
- `Businesses Near You` — same-district vendors first
- `From Your Division` — division vendors section
- Default product sort: same district → same division → national
- `Support Local` banner encourages buying from same district

---

## 05 — COMPLETE FEATURE MODULES

### 5.1 Authentication System

| Feature | Details |
|---|---|
| Registration | Name, email, phone (BD format +880), password, division/district |
| Login | Email/phone + password OR OTP login via SMS |
| OTP Verification | 6-digit OTP sent via SMS on register and login |
| Email Verification | Verification link sent on registration |
| Forgot Password | Reset via email link OR SMS OTP |
| Remember Me | 30-day persistent session via secure cookie |
| Social Login | Facebook Login (essential for BD market) |
| Role Guard | Middleware: IsAdmin, IsVendor, IsApprovedVendor, IsBuyer |
| Session Security | CSRF tokens, rate limiting (5 attempts → 15min lockout) |

### 5.2 Product System

**Product Creation (Vendor):**
- Name, slug (auto-generated), short description, full rich-text description
- Category + subcategory (up to 3 levels deep)
- Up to 8 product images (drag-and-drop, reorderable, primary image selector)
- Variant builder: create custom attributes (Size, Color, Material, etc.)
- Each variant combination has own price, sale price, and stock count
- SKU, barcode, weight, dimensions
- Regular price, sale price, sale schedule (start + end date)
- Stock quantity + low stock alert threshold
- Shipping: free toggle, custom cost, weight-based
- SEO: meta title, meta description, OG image
- Status: Draft / Pending (awaits admin approval) / Published / Inactive

**Product Discovery (Buyer):**
- Multi-level category navigation with breadcrumb
- Full-text search with autocomplete (name, tags, description, store name)
- Filter by: price range, rating, division, district, category, in-stock, has discount
- Sort by: relevance, price low→high, price high→low, newest, top rated, most reviewed
- Grid / List view toggle
- Pagination: 24 / 48 / 96 items per page
- Compare up to 4 products side-by-side

**Product Detail Page:**
- Image gallery with thumbnails, zoom on hover, lightbox on click
- Variant selector updates price, stock, and main image via JS
- Real-time stock indicator (In Stock / Only 3 left / Out of Stock)
- Add to Cart + Buy Now buttons
- Facebook share + WhatsApp share buttons (essential for BD)
- Vendor mini-card with Visit Store button
- WhatsApp chat with vendor button (deep link)
- Report Product button
- Tabs: Description | Specifications | Reviews | Shipping Info
- Related products carousel

### 5.3 Cart & Checkout System

**Cart:**
- Persisted in database for logged-in users (survives logout)
- Session/localStorage for guests — merges with user cart on login
- Coupon code input with real-time discount display
- Price breakdown: subtotal, delivery charge per vendor, discount, grand total
- Estimated delivery time shown per vendor
- Out of stock warning if stock changes before checkout

**Checkout (Multi-Step):**
1. **Delivery Address** — saved addresses OR new with Division → District → Upazila cascade
2. **Delivery Method** — Standard (3–5 days) / Express (1–2 days) per vendor with cost
3. **Payment Method** — bKash / Nagad / Card via SSLCommerz / Cash on Delivery
4. **Order Review** — full summary before placing

- Single checkout auto-splits into per-vendor sub-orders
- Order confirmation: email + SMS sent immediately

### 5.4 Order Lifecycle

| Status | Who Sets It | Trigger |
|---|---|---|
| Pending | System | Order placed, payment pending |
| Payment Confirmed | System / Gateway webhook | Payment confirmed |
| Processing | Vendor | Vendor confirms order |
| Shipped | Vendor | Tracking number entered |
| Out for Delivery | Courier API | Courier updates status |
| Delivered | System / Buyer | Courier marks delivered |
| Return Requested | Buyer | Within 7 days of delivery |
| Return Approved | Vendor / Admin | Return verified |
| Refunded | Admin | Refund processed |
| Cancelled | Buyer / Vendor / Admin | Before shipping only |

### 5.5 Vendor Management System

**KYC Documents Required:**
- National ID front + back photo
- Trade license (optional — earns Verified Business badge)
- bKash number / bank account for payouts

**Vendor Dashboard Stats:**
- Total Sales (৳), Total Orders, Pending Orders, Total Products, Balance
- Revenue chart: daily/weekly/monthly toggle (Chart.js)
- Low stock alerts, top 5 performing products, recent reviews feed

**Payout System:**
- Earnings = Order Total minus Platform Commission (default 10%)
- Vendor requests withdrawal to bKash or bank
- Admin approves → manual transfer → marks as paid
- Full payout history with transaction IDs

### 5.6 Review & Rating System

- Only buyers who purchased AND received the item can review
- Star rating 1–5 + written comment + up to 3 photos
- Vendor can publicly reply to reviews (one reply per review)
- Rating breakdown shown as bar chart (5★ through 1★ with percentages)
- Admin can hide/remove reviews after investigation

### 5.7 Notification System

| Event | Buyer | Vendor | Admin | Channel |
|---|---|---|---|---|
| Order placed | ✅ | ✅ | — | Email + SMS + In-app |
| Payment confirmed | ✅ | ✅ | — | Email + SMS |
| Order shipped | ✅ | — | — | Email + SMS |
| Order delivered | ✅ | ✅ | — | Email + In-app |
| New review received | — | ✅ | — | Email + In-app |
| KYC approved/rejected | — | ✅ | — | Email + SMS |
| Payout processed | — | ✅ | — | Email + SMS |
| Low stock alert | — | ✅ | — | Email + In-app |
| Price drop (wishlist) | ✅ | — | — | Email + In-app |
| Return requested | — | ✅ | ✅ | Email + In-app |

### 5.8 Coupon & Promotions System

**Coupon Types:** Percentage discount · Fixed amount · Free shipping · Buy X Get Y · First order discount

**Coupon Rules:**
- Set by admin (sitewide) or vendor (own store only)
- Minimum order value, maximum discount cap
- Usage limit (total + per-user), expiry date
- Applicable to specific products / categories / all products

**Flash Sales:**
- Vendor sets: product, sale price, stock limit, start time, end time
- Countdown timer on product card and product detail page
- Flash deals page aggregates all active sales
- Sold-out badge when flash sale stock is exhausted

### 5.9 Loyalty Points System

- Buyers earn points on every purchase (1 point per ৳10 spent)
- Redeemable at checkout (100 points = ৳10 discount)
- Bonus points: writing reviews, completing profile, first purchase
- Points leaderboard per district (gamification)
- Points history and expiry in buyer dashboard

### 5.10 Additional Recommended Features

| Feature | Why Needed | Priority |
|---|---|---|
| OTP Login via SMS | Many BD users don't remember passwords | Critical |
| Facebook Login | 50M+ BD Facebook users — reduces friction | Critical |
| Cash on Delivery | 70%+ of BD orders are COD | Critical |
| WhatsApp Chat Button | Trust factor — buyers chat before buying | Critical |
| Bangla Language Toggle | Large portion of BD users prefer Bangla UI | Critical |
| Mobile Bottom Nav Bar | 70%+ traffic is mobile | Critical |
| Guest Checkout | Don't force registration to buy | High |
| Product Compare Tool | Side-by-side comparison increases conversion | High |
| Voice Search (Mobile) | Captures low-literacy users via browser API | High |
| Price Drop Alerts | Wishlist + alert = buyers return to buy | High |
| Bulk Product CSV Upload | Vendors with many products need this | High |
| Invoice PDF Download | Legal requirement, builds trust | High |
| Return Request System | Buyer protection — needed to compete with Daraz | High |
| Reorder Button | One-click reorder improves repeat purchase rate | Medium |
| Share to Facebook/WhatsApp | BD's primary sharing channels — free viral distribution | Medium |
| Dark Mode | Increasingly expected | Low |
| Progressive Web App (PWA) | Install to home screen, offline recent pages | Low |

---

## 06 — DATABASE SCHEMA

### Core Tables

| Table | Key Columns | Relationships |
|---|---|---|
| `users` | id, name, email, phone, role, avatar, division_id, district_id, is_active | has_one Vendor, has_many Orders, Reviews |
| `vendors` | id, user_id, store_name, slug, logo, banner, kyc_status, status, commission_rate, balance | belongs_to User, has_many Products, OrderItems |
| `divisions` | id, name, slug, primary_color, accent_color, tagline, banner_image | has_many Districts |
| `districts` | id, division_id, name, slug, tagline, landmark_image, description | belongs_to Division, has_many Vendors |
| `categories` | id, parent_id, name, slug, icon, image, sort_order, is_active | self-referential parent/children, has_many Products |
| `products` | id, vendor_id, category_id, name, slug, price, sale_price, stock, status, thumbnail, views | belongs_to Vendor, Category; has_many Images, Variants |
| `product_images` | id, product_id, image_url, is_primary, sort_order | belongs_to Product |
| `product_variants` | id, product_id, name, options (JSON), price, sale_price, stock, sku | belongs_to Product |
| `orders` | id, order_number, user_id, address_id, subtotal, delivery_charge, discount, total, status, payment_method, payment_status, transaction_id | belongs_to User; has_many OrderItems |
| `order_items` | id, order_id, product_id, vendor_id, product_name, variant (JSON), quantity, price, total, status | belongs_to Order, Product, Vendor |
| `addresses` | id, user_id, name, phone, division, district, upazila, address_line, is_default | belongs_to User |
| `reviews` | id, product_id, user_id, order_id, rating, comment, images (JSON), vendor_reply, is_approved | belongs_to Product, User |
| `wishlists` | id, user_id, product_id | belongs_to User, Product |
| `coupons` | id, vendor_id (nullable), code, type, value, min_order, max_discount, usage_limit, used_count, expires_at | belongs_to Vendor (nullable = admin coupon) |
| `payouts` | id, vendor_id, amount, status, method, account_number, transaction_id, processed_at | belongs_to Vendor |
| `banners` | id, image_url, link, position, is_active, division_id (nullable) | belongs_to Division (nullable = sitewide) |
| `notifications` | id, user_id, type, title, message, data (JSON), is_read, read_at | belongs_to User |
| `loyalty_points` | id, user_id, points, action, description, expires_at | belongs_to User |
| `flash_sales` | id, product_id, vendor_id, sale_price, stock_limit, sold_count, starts_at, ends_at, is_active | belongs_to Product |
| `support_tickets` | id, user_id, vendor_id (nullable), subject, message, status, admin_reply | belongs_to User |

---

## 07 — BLADE COMPONENTS & LAYOUTS

### Layouts

| Layout File | Used By | Key Sections |
|---|---|---|
| `layouts/app.blade.php` | All public pages | Division selector strip, navbar, flash messages, footer, Tailwind CDN, CSRF meta |
| `layouts/buyer.blade.php` | Buyer dashboard pages | Sidebar nav, top bar, notifications bell |
| `layouts/vendor.blade.php` | Vendor panel pages | Sidebar with store name, stats bar, main content |
| `layouts/admin.blade.php` | Admin pages | Full sidebar, breadcrumb, user menu |
| `layouts/auth.blade.php` | Login/register pages | Centered card layout, logo only |

### Reusable Components

| Component | Props | Usage |
|---|---|---|
| `components/navbar.blade.php` | cart_count, user | Top nav on all public pages |
| `components/division-strip.blade.php` | active_division | Division selector above navbar |
| `components/footer.blade.php` | — | Sitewide footer |
| `components/product-card.blade.php` | product | Product grid everywhere |
| `components/vendor-card.blade.php` | vendor | Vendor grid on district & home pages |
| `components/flash-message.blade.php` | — | Session flash success/error toasts |
| `components/star-rating.blade.php` | rating, count | Star display on cards and pages |
| `components/breadcrumb.blade.php` | items[] | Navigation trail |
| `components/modal.blade.php` | id, title, slot | Reusable modal wrapper |
| `components/badge.blade.php` | type, text | Verified/New/Top Rated badges |
| `components/countdown.blade.php` | ends_at | Flash sale countdown timer |
| `components/district-badge.blade.php` | district | Clickable local business badge |
| `components/image-gallery.blade.php` | images[] | Product image gallery with zoom |
| `components/review-card.blade.php` | review | Single review with reply |
| `components/empty-state.blade.php` | icon, message, action | Empty list placeholder |

---

## 08 — JAVASCRIPT FILE STRUCTURE

| File | Responsibility |
|---|---|
| `public/js/app.js` | Global init: CSRF setup, flash message auto-dismiss, mobile menu toggle, sticky navbar |
| `public/js/division.js` | Division selector — CSS `:root` variable injection, localStorage persistence |
| `public/js/cart.js` | `addToCart()`, `removeFromCart()`, `updateQuantity()`, cart count badge, toast notifications |
| `public/js/wishlist.js` | `toggleWishlist()` via AJAX, heart icon animation, guest redirect prompt |
| `public/js/product.js` | Image gallery, thumbnail switching, zoom, variant selection → price/stock update |
| `public/js/checkout.js` | Multi-step form navigation, address cascade dropdowns, real-time total update |
| `public/js/search.js` | Autocomplete dropdown with debounce, search history, clear button |
| `public/js/vendor-dashboard.js` | Chart.js revenue charts, inventory inline edit, flash sale timer |
| `public/js/admin.js` | Bulk select/action, confirm dialogs, live order feed polling |
| `public/js/countdown.js` | Flash sale countdown timers — multiple instances, auto-hide on expiry |
| `public/js/location.js` | Browser geolocation API, nearest district detection, location prompt modal |
| `public/js/image-upload.js` | Drag-drop upload, preview, reorder, delete, primary image selection |

---

## 09 — PAYMENT & DELIVERY INTEGRATIONS

### Payment Gateways

| Gateway | Integration | Credentials Needed | Notes |
|---|---|---|---|
| SSLCommerz | PHP SDK `sslcommerz-laravel` | Store ID, Store Password | Cards, internet banking, all mobile banking |
| bKash PGW | REST API (OAuth2) | App Key, App Secret, Username, Password | Most used payment in BD — essential |
| Nagad | REST API | Merchant ID, Merchant Key | Second most popular, growing fast |
| Cash on Delivery | No integration | — | Default option — highest trust in BD |

### Courier Integrations

| Courier | API Features | Coverage |
|---|---|---|
| Steadfast | Create consignment, tracking, cancel, balance | Nationwide — SME-friendly |
| Pathao Courier | Create order, tracking, price calc, bulk | Nationwide — large network |
| Paperfly | Create shipment, tracking, pickup scheduling | Nationwide |
| RedX | Create order, tracking, return management | Nationwide |

---

## 10 — MIDDLEWARE, SECURITY & PERFORMANCE

### Custom Middleware

| Middleware | Applied To |
|---|---|
| `IsAdmin` | All `/admin/*` routes |
| `IsVendor` | All `/vendor/*` routes |
| `IsApprovedVendor` | Vendor product/order actions |
| `IsBuyer` | All `/dashboard/*` routes |
| `SetLocale` | All routes — en/bn language toggle |
| `TrackProductView` | Product show route — increments view count |

### Security Measures

- CSRF protection on all forms (`@csrf`)
- Passwords hashed with bcrypt
- SQL injection prevention via Eloquent ORM only
- XSS: Blade `{{ }}` auto-escaping; `{!! !!}` only for sanitized rich text
- File uploads: type whitelist (jpg/png/pdf), max 5MB, stored outside `public/`
- Rate limiting on: login, registration, checkout, API endpoints
- KYC documents stored in private disk (not publicly accessible)
- HTTPS enforced via HSTS header

### Performance Rules

- Always eager-load relationships to avoid N+1 queries
- Index: foreign keys, slug columns, status columns, `created_at`
- Compress images on upload via Intervention Image (max 800px wide, quality 80%)
- Always paginate — never `->get()` on large tables
- Cache: categories tree, division/district list, homepage banners
- `loading="lazy"` on all product images

---

## 11 — COPILOT BUILD ORDER (12 Sprints)

| Sprint | Weeks | Tasks | Deliverable |
|---|---|---|---|
| 1 — Foundation | 1–2 | Laravel install, Tailwind CDN, MySQL config, base layouts, navbar, footer, division strip HTML | Working homepage shell with division color switching |
| 2 — Auth | 2–3 | User/Vendor registration, login, OTP, email verify, role middleware, Facebook login | Full auth system with role-based redirects |
| 3 — Location System | 3–4 | Divisions & districts DB seed (all 64), CSS variable palette switcher, district pages, location modal | Full geo-personalization working |
| 4 — Categories & Products | 4–6 | Category CRUD (admin), product CRUD (vendor), image upload, variant builder, listing + detail pages, search | Vendor can add products, buyer can browse |
| 5 — Cart & Checkout | 6–7 | Cart logic (session+DB), cart page, multi-step checkout, address cascade, COD flow, order confirmation | End-to-end purchase flow working |
| 6 — Payments | 7–8 | SSLCommerz, bKash PGW, Nagad, webhooks, order status updates | All payment methods live |
| 7 — Dashboards | 8–10 | Buyer dashboard (orders, wishlist, reviews, addresses), Vendor dashboard (products, orders, earnings, charts) | Both dashboards fully functional |
| 8 — Admin Panel | 10–11 | Admin dashboard, vendor approval, KYC, product moderation, category manager, banner manager, payouts | Admin can manage entire platform |
| 9 — Advanced Features | 11–13 | Reviews, coupons, flash sales, loyalty points, wishlist alerts, vendor follow, notification system | All engagement features working |
| 10 — Delivery & Tracking | 13–14 | Steadfast/Pathao API, tracking page, delivery cost calculation | Real shipping integration |
| 11 — Polish & SEO | 14–15 | Meta tags, OG images, sitemap.xml, structured data, Bangla toggle, performance audit, mobile QA | Production-ready |
| 12 — Launch Prep | 15–16 | Security audit, load testing, vendor onboarding, soft launch with 50 vendors | Go live 🚀 |

---

## 12 — QUICK REFERENCE

| Category | Count |
|---|---|
| Total Pages | 80 unique pages/views |
| User Roles | 5 (Guest, Buyer, Vendor, Admin, Super Admin) |
| Blade Layouts | 5 |
| Reusable Components | 15 Blade components |
| JavaScript Files | 12 modular JS files |
| Database Tables | 21 tables |
| Custom Middleware | 6 files |
| Service Classes | 4 (Payment, Delivery, Notification, Cart) |
| Payment Gateways | 4 (SSLCommerz, bKash, Nagad, COD) |
| Courier Integrations | 4 (Steadfast, Pathao, Paperfly, RedX) |
| Divisions | 8 (all Bangladesh divisions with unique palettes) |
| Districts | 64 (all Bangladesh districts with unique pages) |
| Build Sprints | 12 (approx 16 weeks to full launch) |

---

*BazarBD — Built for Bangladesh. Powered by Local Business.*
