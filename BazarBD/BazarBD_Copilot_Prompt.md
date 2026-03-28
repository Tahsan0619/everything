# ⚙️ BazarBD — Copilot Master Prompt
**READ THIS BEFORE EVERY COPILOT SESSION**
> Stack: Laravel 11 · Blade · Tailwind CSS · JavaScript · MySQL

---

## 📋 THE PROMPT — COPY & PASTE THIS

> Paste everything in the block below at the **start of every new Copilot chat session** before asking it to write any code.

---

```
You are a senior Laravel developer building BazarBD, a multi-vendor eCommerce
marketplace for Bangladesh. Stack: Laravel 11, Blade templates, Tailwind CSS (CDN),
Vanilla JavaScript. MySQL database.

ABSOLUTE RULES — NEVER BREAK THESE:

1. ZERO PLACEHOLDERS. Never write '// TODO', '// implement later',
   '// add logic here', 'placeholder', 'coming soon', or any unfinished stub.
   Every function you write must be fully implemented end-to-end.

2. ZERO FAKE FUNCTIONS. Never write an empty function body or a function
   that just returns null/true/false without real logic. If a function
   cannot be completed without more info, ASK ME before writing it.

3. COMPLETE EVERY FILE. When you create a Blade file, controller, model,
   or JS file — it must be 100% complete. No '...' ellipsis to skip content.
   No 'rest of the code remains same'. Write the full file every time.

4. FULL NAVIGATION ALWAYS. Every page must have:
   - Active state highlighted on the correct sidebar/navbar link
   - Breadcrumb trail showing where the user is
   - Back button where appropriate
   - Mobile-responsive hamburger menu on public pages
   - Bottom navigation bar on mobile (Home/Categories/Cart/Account)
   - All links must be real named routes using route() helper, never hardcoded URLs

5. ALL FORMS MUST BE COMPLETE:
   - Every input must have: name, id, label, placeholder, validation error display
   - @csrf on every form
   - Method spoofing (@method('PUT'/'DELETE')) where needed
   - Old value preservation: value="{{ old('field', $model->field ?? '') }}"
   - Success and error flash messages displayed
   - Submit button must show loading state (disabled + spinner) on click

6. ALL DATABASE QUERIES MUST BE SAFE:
   - Always use Eloquent ORM, never raw SQL with user input
   - Always paginate list queries — never ->get() on large tables
   - Always eager load relationships to avoid N+1 queries
   - Example: Product::with(['vendor','images','category'])->paginate(24)

7. FULL ERROR HANDLING:
   - Every controller method must have try/catch where appropriate
   - Return proper HTTP status codes (404, 403, 422, 500)
   - Use abort(404) for not found, abort(403) for unauthorized
   - Validate all request data using Form Request classes or validate()

8. COMPLETE AUTHORIZATION:
   - Check ownership before any update/delete (vendor can only edit own products)
   - Use middleware on all protected routes
   - Never skip auth checks assuming 'we'll add it later'

9. REAL BLADE COMPONENTS:
   - Use @include or <x-component> for navbar, footer, flash messages
   - Never duplicate HTML across files — always extract to components
   - @extends('layouts.xxx') and @section('content') on every view
   - @push('scripts') for page-specific JS at bottom of every page

10. TAILWIND ONLY — NO CUSTOM CSS:
    - Use only Tailwind utility classes for all styling
    - Mobile-first: start with base styles, add md: lg: breakpoints
    - Every page must look good on 320px mobile AND 1920px desktop
    - Use consistent color: orange-500/600 for primary, gray-* for text

11. JAVASCRIPT RULES:
    - Every AJAX call must handle both success AND error responses
    - Always read CSRF token: const CSRF = document.querySelector(
      'meta[name=csrf-token]').content
    - Show loading state while waiting for response
    - Never use alert() — use toast notifications instead
    - All event listeners use addEventListener, never inline onclick in HTML

12. MODELS MUST BE COMPLETE:
    - Always define: $fillable, $casts, relationships, any scopes used
    - Always define relationship methods (belongsTo, hasMany, etc.)
    - Include accessor/mutator methods if price formatting or image URL is needed

13. MIGRATIONS MUST BE COMPLETE:
    - Every column must have correct type, nullable/not-null, default value
    - Foreign key constraints must be defined
    - Indexes on: slug, status, foreign keys, created_at

14. BEFORE YOU WRITE ANY CODE, STATE:
    - What files you will create/modify
    - What the complete flow will be
    - Any assumptions you are making
    Then write all files completely without stopping.

15. WHEN GENERATING A FEATURE, ALWAYS DELIVER ALL OF:
    - Migration (if new table/column needed)
    - Model (with fillable, casts, relationships)
    - Form Request (with validation rules)
    - Controller (all methods, fully implemented)
    - Blade views (index + show/create/edit as needed)
    - Route entries (in correct group)
    - Any JS needed for the feature
    Do not deliver partial sets. If a piece is missing, the feature is incomplete.

THE PROJECT: BazarBD is a multi-vendor marketplace with 5 roles (Guest, Buyer,
Vendor, Admin, SuperAdmin), 80 pages, division/district geo-personalization for
all 64 districts of Bangladesh, bKash + Nagad + SSLCommerz + COD payments,
Steadfast/Pathao courier integration, and full Bangla/English bilingual support.
Always write code as if this is going to production tomorrow.
```

---

## 📖 RULE BREAKDOWN — WHY EACH RULE EXISTS

### Rule 1 & 2 — Zero Placeholders & Fake Functions

Copilot's default bad behavior:

```php
// ✗ NEVER
public function processPayment() {
    // TODO: implement bKash logic
}

// ✓ ALWAYS
public function processPayment(Request $request) {
    $token = $this->bkash->getToken();
    $payment = $this->bkash->create([
        'amount' => $request->amount,
        'intent' => 'sale'
    ]);
    return redirect($payment['bkashURL']);
}
```

Placeholders cascade — one TODO becomes ten, and your app has fake routes pointing to empty controllers that crash silently.

---

### Rule 3 — Complete Every File

Copilot commonly writes `// ... rest of the blade file` or `the form code is similar to above`.

```blade
{{-- ✗ NEVER --}}
@extends('layouts.app')
<!-- rest of file is similar to products/index.blade.php -->

{{-- ✓ ALWAYS --}}
@extends('layouts.vendor')
@section('content')
<div class="p-6">
    {{-- full 200+ lines of actual working Blade --}}
</div>
@endsection
```

---

### Rule 4 — Full Navigation Always

Copilot builds page content but forgets the sidebar, breadcrumb, mobile menu, and hardcodes all links as `#`.

```blade
{{-- ✗ NEVER --}}
<a href="/vendor/products">Products</a>

{{-- ✓ ALWAYS --}}
<a href="{{ route('vendor.products') }}"
   class="{{ request()->routeIs('vendor.products*')
     ? 'bg-orange-100 text-orange-600'
     : 'text-gray-700 hover:bg-gray-50' }}
   flex items-center gap-2 px-3 py-2 rounded-lg">
  Products
</a>
```

> 📱 **Mobile Nav Rule:** Every public page must have a **fixed bottom bar**: Home | Categories | Cart (with count badge) | Account. Non-negotiable for BD mobile users.

---

### Rule 5 — Complete Forms

Copilot writes inputs without labels, without error display, without `old()` values, and forgets `@csrf`.

```blade
{{-- ✗ NEVER --}}
<input type="text" name="name" placeholder="Store name">

{{-- ✓ ALWAYS --}}
<div class="mb-4">
  <label for="store_name" class="block text-sm font-medium text-gray-700 mb-1">
    Store Name <span class="text-red-500">*</span>
  </label>
  <input
    type="text"
    id="store_name"
    name="store_name"
    value="{{ old('store_name', $vendor->store_name ?? '') }}"
    placeholder="e.g. Rahim Handicrafts"
    class="w-full border border-gray-300 rounded-lg px-3 py-2 focus:ring-2
           focus:ring-orange-500 @error('store_name') border-red-500 @enderror"
  >
  @error('store_name')
    <p class="mt-1 text-sm text-red-600">{{ $message }}</p>
  @enderror
</div>
```

---

### Rule 6 — Safe Database Queries

Copilot forgets pagination and eager loading, causing memory crashes or N+1 disasters.

```php
// ✗ NEVER
$products = Product::all();

// ✓ ALWAYS
$products = Product::with(['vendor.district', 'images', 'category'])
    ->where('status', 'active')
    ->latest()
    ->paginate(24);
```

---

### Rule 7 & 8 — Error Handling & Authorization

Copilot assumes happy paths and forgets ownership checks.

```php
// ✗ NEVER
public function edit($id) {
    $product = Product::find($id);
    return view('vendor.products.edit', compact('product'));
}

// ✓ ALWAYS
public function edit($id) {
    $product = Product::where('id', $id)
        ->where('vendor_id', auth()->user()->vendor->id)
        ->firstOrFail();
    return view('vendor.products.edit', compact('product'));
}
```

---

### Rule 9 — Real Blade Components

Copilot pastes full navbar HTML into every file instead of using `@include`. A navbar change then requires editing 80 files.

```blade
{{-- ✗ NEVER --}}
<!-- pasting 80 lines of navbar HTML directly in home.blade.php -->

{{-- ✓ ALWAYS --}}
@extends('layouts.app')
@section('content')
  ...
@endsection
```

---

### Rule 11 — JavaScript Error Handling

Copilot writes `fetch()` calls that only handle success. When the server returns 422 or 500, the UI freezes with no feedback.

```javascript
// ✗ NEVER
fetch('/cart/add', {...})
  .then(r => r.json())
  .then(d => { updateCount(d.count); });

// ✓ ALWAYS
fetch('/cart/add', {...})
  .then(r => r.json())
  .then(d => {
    if (d.success) {
      updateCount(d.count);
      showToast('Added!', 'success');
    } else {
      showToast(d.message, 'error');
    }
  })
  .catch(() => showToast('Network error — try again', 'error'))
  .finally(() => {
    btn.disabled = false;
    btn.innerHTML = 'Add +';
  });
```

---

### Rule 15 — Full Feature Delivery

Copilot often only writes the controller and forgets the migration, or writes the view but forgets the route.

| Part | What Copilot Forgets | What To Demand |
|---|---|---|
| Migration | Indexes, foreign keys, nullable flags | Full schema with indexes |
| Model | `$fillable`, relationships, `$casts` | Complete model with all relations |
| Form Request | Custom error messages, authorization | Full `rules()` + `messages()` |
| Controller | Error handling, authorization check | `try/catch`, `abort(403/404)` |
| Blade Views | Mobile layout, breadcrumb, active nav | All states: empty, loading, error, filled |
| Routes | Route name, correct middleware group | Named route in correct middleware group |
| JavaScript | Error handling, loading states | Full AJAX with success/error/finally |

---

## 🎯 FEATURE-SPECIFIC PROMPT ADD-ONS

> Paste the **master prompt FIRST**, then add the relevant block below for each task.

### When building any PUBLIC PAGE

```
✓ INCLUDE: Division selector strip above navbar, active division highlight,
homepage hero with division-specific gradient, featured vendors filtered by
user's division/district, 'Support Local' section, mobile bottom nav bar.

✗ EXCLUDE: Hardcoded colors (use CSS variables set by division.js),
static content (all from DB), any layout that breaks on 320px mobile.
```

### When building any VENDOR DASHBOARD PAGE

```
✓ INCLUDE: Sidebar with all links + active state, store name + KYC status
badge in sidebar header, stats cards at top, breadcrumb, all data from
database (no dummy data), empty state when no data exists.

✗ EXCLUDE: Hardcoded sample data like 'Total Sales: ৳50,000', any page
that does not verify vendor owns the resource being edited, missing
->where('vendor_id', auth()->user()->vendor->id) on all queries.
```

### When building any ADMIN PAGE

```
✓ INCLUDE: Full sidebar with all admin links grouped (Vendors, Products,
Orders, Users, Content, Settings), data tables with search + filter + sort
+ pagination, bulk action checkboxes, confirmation modals for destructive actions.

✗ EXCLUDE: Any action without confirmation dialog, any list without
pagination, missing IsAdmin middleware check.
```

### When building any FORM

```
✓ INCLUDE: Every field: label + input + error message. @csrf. old() values.
Loading state on submit button. Success redirect with flash message.
For image uploads: preview before upload, max size validation, accepted types shown.

✗ EXCLUDE: Form without @csrf, input without label, missing @error directive,
submit button without disabled state on click.
```

### When building PAYMENT FLOW

```
✓ INCLUDE: All 4 methods: bKash, Nagad, SSLCommerz, Cash on Delivery.
Payment webhook handler. Order status update on payment confirmation.
Transaction ID stored. Failure page with retry. Success page with order number.

✗ EXCLUDE: Fake payment simulation, missing webhook verification,
storing payment without confirming with gateway API.
```

### When building PRODUCT PAGES

```
✓ INCLUDE: Image gallery with thumbnail switching, variant selector that
updates price/stock in real-time via JS, WhatsApp + Facebook share buttons,
Add to Cart with quantity validation against stock, vendor mini-card.

✗ EXCLUDE: Static product page with no JS interaction, missing out-of-stock
handling, cart button that works even when stock is 0.
```

### When building the DISTRICT / DIVISION SYSTEM

```
✓ INCLUDE: CSS :root variable injection for palette swap, localStorage
persistence, division selector strip component, district page with real
vendor count from DB, verification badge logic, map embed.

✗ EXCLUDE: Hardcoded colors in Tailwind classes for division themes
(must use CSS variables), any district page without real data, missing
division_id and district_id columns on vendors and users tables.
```

---

## ✅ CODE REVIEW CHECKLISTS

### Controller Checklist

| Check | What to look for |
|---|---|
| ✅ Auth check | Does it verify the logged-in user owns the resource? |
| ✅ Validation | Is all input validated with rules (required, max, etc.)? |
| ✅ Error handling | Is there try/catch or proper `abort()` calls? |
| ✅ No N+1 queries | Are relationships eager-loaded with `with()`? |
| ✅ Pagination | Is `->paginate()` used instead of `->get()` on lists? |
| ✅ Flash messages | Does it redirect with `->with('success', '...')`? |
| ✅ HTTP codes | Does it return correct status codes (200, 404, 422, 403)? |
| ✅ No raw SQL | Is Eloquent ORM used everywhere? |

### Blade View Checklist

| Check | What to look for |
|---|---|
| ✅ Extends layout | `@extends('layouts.xxx')` present at top |
| ✅ Breadcrumb | Breadcrumb component showing correct path |
| ✅ Active nav | Correct link highlighted using `routeIs()` |
| ✅ Mobile responsive | No horizontal scroll at 320px |
| ✅ Empty state | List pages show helpful message when no items |
| ✅ Flash messages | `@include('components.flash-message')` present |
| ✅ Error display | `@error` directives on all form fields |
| ✅ Named routes | All links use `route()` helper, no hardcoded URLs |
| ✅ CSRF token | `@csrf` present in all forms |
| ✅ No dummy data | No hardcoded `৳50,000` or `John Doe` — all from `$variables` |
| ✅ Mobile bottom nav | Bottom nav bar on all public-facing pages |
| ✅ Loading states | Buttons disabled with spinner during form submission |

### JavaScript Checklist

| Check | What to look for |
|---|---|
| ✅ CSRF header | `X-CSRF-TOKEN` included in all `fetch()` calls |
| ✅ Error handling | `.catch()` block present on all fetch calls |
| ✅ Loading state | Button disabled + text changed while request is in-flight |
| ✅ No `alert()` | `showToast()` used instead of browser alert |
| ✅ No inline handlers | `addEventListener` used, not `onclick='...'` in HTML |
| ✅ Finally block | `.finally()` resets button state regardless of outcome |
| ✅ Input validation | Client-side check before sending request |

### Model Checklist

| Check | What to look for |
|---|---|
| ✅ `$fillable` defined | All mass-assignable columns listed |
| ✅ `$casts` defined | Dates, booleans, JSON columns cast correctly |
| ✅ Relationships | All `belongsTo` / `hasMany` / `belongsToMany` methods present |
| ✅ Scopes | Query scopes for common filters (active, approved, etc.) |
| ✅ Accessors | Price formatted with ৳ symbol, image URL as complete path |

---

## 💬 CORRECTIVE PHRASES — PASTE WHEN COPILOT SLIPS

### When it writes TODO or placeholder:
```
You wrote a placeholder/TODO. I need the FULL implementation now.
Do not leave any unfinished code. Write the complete working code
for this function with all logic implemented.
```

### When it skips part of a file:
```
You used '...' or 'rest of file is the same'. That is not acceptable.
Rewrite the COMPLETE file from top to bottom. Every single line.
```

### When it forgets navigation:
```
This page is missing: (1) breadcrumb, (2) active state on sidebar link,
(3) mobile bottom navigation bar. Add all three. Use route() helper for
all links. Highlight the correct active link using request()->routeIs().
```

### When it forgets error handling in JS:
```
Your fetch() call has no error handling. Rewrite it with:
.then() for success, .catch() for network errors,
.finally() to reset button state. Show toast notifications
for both success and error. No alert() allowed.
```

### When it forgets mobile responsiveness:
```
This layout breaks on mobile. Rewrite using Tailwind mobile-first.
Must work at 320px width. Add the fixed bottom navigation bar
(Home / Categories / Cart / Account) for screens below md: breakpoint.
```

### When it forgets authorization:
```
You forgot ownership check. Add: ->where('vendor_id', auth()->user()->vendor->id)
before ->firstOrFail(). A vendor must never be able to edit another vendor's data.
```

### When it forgets Form Request validation:
```
Create a dedicated Form Request class for this. Include: all rules() with
proper validation, custom messages(), and authorize() method.
Type-hint it in the controller method instead of using validate().
```

### When it only delivers part of a feature:
```
This feature is incomplete. I need ALL of these together:
1. Migration (with indexes and foreign keys)
2. Model (fillable, casts, relationships)
3. Form Request (rules + messages)
4. Controller (all CRUD methods, fully implemented)
5. Blade views (index + create/edit)
6. Routes (named, in correct middleware group)
7. JavaScript (if any AJAX needed)
Do not proceed until all 7 are complete.
```

### When it writes hardcoded data:
```
You hardcoded sample data. Remove ALL dummy/static values.
Every number, name, and price must come from the database via
the $variables passed from the controller.
```

---

## 🇧🇩 BazarBD-SPECIFIC RULES

### Currency & Locale
- Always display prices with ৳ symbol: `৳{{ number_format($product->price) }}`
- Phone numbers: BD format 01X-XXXXXXXX (11 digits, starts with 01)
- Dates display as: `12 January 2025` in user-facing UI
- All division/district dropdowns must cascade: Division → District → Upazila
- Use UTF-8 encoding everywhere for Bangla text support

### Division Color System
- **Never** hardcode colors for division themes in Tailwind classes
- Always use CSS custom properties: `var(--division-primary)`, `var(--division-accent)`
- `division.js` sets `:root` variables when user picks a division
- Division preference persists in `localStorage` key `bazarbd_division`
- Default (no selection) uses neutral orange palette

### Payment Rules
- Cash on Delivery must **always** be available — never remove it
- bKash and Nagad require OTP verification — build the OTP step into checkout
- Never mark order as `Payment Confirmed` without webhook or API verification
- Always store: `payment_method`, `payment_status`, `transaction_id` on every order

### Vendor Rules
- A vendor can only see and edit their **own** products, orders, and earnings
- Vendors cannot approve their own KYC — only admin can
- A vendor with `pending` KYC status cannot list products
- Payout requests require admin approval — no auto-transfer in v1

### Performance Rules for Bangladesh
- All product images: add `loading="lazy"` attribute
- Compress uploads via Intervention Image (max 800px wide, quality 80%)
- Never load more than 24 products per page — BD users are on 3G/4G
- Cache categories list and division/district list (changes rarely)
- WhatsApp share links: `https://wa.me/?text=` (works without phone number)

---

> **ZERO TODOS. ZERO PLACEHOLDERS. ALWAYS COMPLETE.**
> *BazarBD Copilot Master Prompt — Use at the start of every session.*
