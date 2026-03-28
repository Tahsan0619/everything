# Wiser — Learn Smarter, Teach Better

A modern, full-stack learning management platform built with **pure HTML, CSS, and JavaScript** on a **Supabase + Bunny.net** backend — 50 fully-designed pages across student, teacher, admin, and public segments with responsive layouts, AI-powered features, a 76-table PostgreSQL database, and 5 serverless edge functions.

| Tech | Details |
|------|---------|
| Frontend | Static HTML / CSS / JS (zero frameworks, zero build tools) |
| Backend | Supabase (Auth, Database, Realtime, Storage, Edge Functions) |
| AI | OpenAI GPT-4o via Deno edge functions (course generation, study planner) |
| Video CDN | Bunny.net Stream (TUS resumable uploads, HLS playback) |
| Database | PostgreSQL 17 — 76 tables with RLS policies |
| Pages | 50 HTML pages (16 student, 9 teacher, 6 admin, 3 auth, 16 public) |
| Font | Inter (Google Fonts, 300–900) |
| Colors | Green gradient (`#163300`, `#3d8b1c`, `#9fe870`, `#5ab82e`) |
| CSS | 6 stylesheets: `base.css`, `app.css`, `student.css`, `teacher.css`, `admin.css`, `landing.css` |
| JS | 8 scripts: `supabase-config.js`, `api.js`, `data.js`, `app.js`, `landing.js`, `admin.js`, `study-planner.js`, `cookie-consent.js` |
| Status | Frontend complete — Supabase backend integrated |

---

## Getting Started

### Prerequisites
- A modern browser (Chrome, Firefox, Safari, Edge)
- (Optional) [Supabase CLI](https://supabase.com/docs/guides/cli) for local backend development
- (Optional) OpenAI API key for AI features

### Setup

1. **Clone the repo**
   ```bash
   git clone https://github.com/WISER101/wiser_main.git
   cd wiser_main
   ```

2. **Open `index.html`** in any browser or serve with a local dev server (e.g., VS Code Live Server).

3. **(Optional) Start the Supabase backend**
   ```bash
   supabase start          # starts local Supabase stack
   psql < main.sql         # seed the 76-table schema
   supabase functions serve # run edge functions locally
   ```

---

## Landing Page — `index.html`

The public-facing marketing page with 12 distinct sections:

| Section | Description |
|---------|-------------|
| **Navbar** | Desktop links (Courses, Schools, Marketplace, Features, How It Works, Reviews, Pricing) + Log In + "Get Started Free" CTA + hamburger mobile drawer |
| **Hero** | Typed text animation cycling taglines, 3 floating stat badges (50K+ learners, 1,200+ courses, 4.9 rating), 2 CTAs, browser mockup with floating cards |
| **Why Choose Us** | Timeline of 4 animated counters (scroll-triggered): 500+ learners, 800+ courses, 1,000+ certified students, 100+ enrolls |
| **How It Works** | Tabbed view (Students / Teachers), each with 3-step process and visual connectors |
| **Features** | 6 feature cards: AI-Powered Learning, Interactive Courses, Learning Analytics, Vibrant Community, Schools & Marketplace, Certificates & Rewards |
| **Popular Courses** | Dynamic grid from `WiserData.getCourses()` (top 6 by students) — thumbnail image, price, discount %, instructor, category, level, rating, lessons, students |
| **Popular Schools** | Dynamic grid from `WiserData.getSchools()` (6 schools) — logo image, name, description, tags, rating, stats, price, featured badge |
| **Live Demo** | 3 tabbed interactive mockups: Student Dashboard, Course Player, Teacher Analytics |
| **Teacher Promo** | Earnings showcase ($3.2K avg monthly, 85% revenue share, 2hr setup) + "Start Teaching" CTA |
| **Testimonials** | Two-row infinite marquee of testimonial cards scrolling left & right |
| **Pricing** | Student/Teacher toggle + Monthly/Yearly toggle (Save 20%), 4 plans |
| **Footer** | 5-column grid: Brand + social links, For Students, For Teachers, Company, Support + © 2026 |

---

## Authentication (3 Pages)

### Login — `auth/login.html`
- Split layout: gradient left panel with feature bullets, form on the right
- Email + Password fields with icons, password visibility toggle
- "Remember me" checkbox, "Forgot password" link
- Social login buttons (Google, GitHub) via `WiserAuth.socialLogin()`
- Role-based redirect on success (student → student dashboard, teacher → teacher dashboard, admin → admin dashboard)

### Register — `auth/register.html`
- Matching split layout
- Role selector: Student ("I want to learn") / Teacher ("I want to teach") toggle cards
- Form: First Name, Last Name, Email, Password (with 4-level strength meter), Terms checkbox
- Social signup buttons (Google, GitHub)
- Auto-creates profile, default preferences, and teacher store (if teacher role) via `WiserAuth.register()`
- Redirects to the appropriate dashboard based on selected role

### Forgot Password — `auth/forgot-password.html`
- Matching split layout with "Don't Worry, We've Got You!" left panel
- 5 security feature bullets (Secure Reset, Instant Link, Data Protection, Strong Password, Get Back to Learning)
- Email input with icon, "Send Reset Link" button
- Success state: email confirmation with check-your-inbox message, resend functionality
- Anti-enumeration: always shows success message regardless of email existence
- Calls `WiserAuth.resetPassword()` via Supabase

---

## Student Segment (16 Pages)

All student pages share a common layout:
- **Top navbar** — Home, Courses, Dashboard, Schools, Learning Hub, AI Study Planner, Community, Marketplace + Search, Notifications (badge), Cart (badge), "Enroll Now" CTA
- **Profile banner** — Cover photo, profile photo, name, stats (dynamic via `WiserAuth.getProfile()`)
- **Left sidebar** — Dashboard, My Profile, Enrolled Courses, Wishlist, Reviews, My Quiz Attempts, Order History | Settings, Logout
- **Footer** — 4-column layout: Brand + social, Useful Links, Our Company, Get in Touch (phone, email, newsletter) + © 2026

---

### 1. Dashboard — `student/dashboard.html`

| Component | Details |
|-----------|---------|
| Streak Widget | Current streak counter with 7-day history dots |
| Stats Grid | Courses Enrolled, Completed, Study Time, XP Earned — dynamic from `WiserData.getStudentProfile()` |
| Weekly Study Hours | CSS bar chart (Mon–Sun) |
| Recommended for You | 3 course cards with AI reason badge, thumbnail image, rating, students, level |
| Continue Learning | In-progress courses with progress bar and percentage |
| Daily Tasks | Tasks from `WiserData.getDailyTasks()` (check off, XP rewards) |

---

### 2. Explore — `student/explore.html`

| Component | Details |
|-----------|---------|
| Category Pills | All, Web Dev, Data Science, Design, Mobile, Marketing, Finance, Creative — filters both videos and courses |
| Trending Videos | Grid from `WiserData.getExploreVideos()` — thumbnail, teacher avatar photo, follow/unfollow, like, save, free badges |
| Browse Courses | Grid from `WiserData.getCourses()` — thumbnail image, bookmark, price, rating, level |
| AI Picks | 3 cards with AI reason badge, instructor, price |
| Search | Real-time filtering of videos and courses |

---

### 3. Enrolled Courses — `student/enrolled-courses.html`
- **3 tabs**: All Enrolled, Active (in-progress), Completed
- Course cards with thumbnail images, progress bars, percentage
- Certificate download button for completed courses (canvas-generated PNG with gradient, borders, student name, course title, date, instructor)

### 4. Wishlist — `student/wishlist.html`
- Wishlist grid (up to 6 non-enrolled courses) with thumbnail images
- Bookmark toggle with Toast notification on removal
- Price display with original price strikethrough

### 5. Learning Hub — `student/learning-hub.html`

| Component | Details |
|-----------|---------|
| Stats Grid | Courses Active, Avg Quiz Score, Total Study Time, Certificates |
| Weekly Study Hours | Chart |
| Recent Quiz Results | Color-coded scores from `WiserData.getQuizResults()` |
| Topics to Review | AI-identified weak areas from `WiserData.getWeakTopics()` |
| Learning Goals | Tracker from `WiserData.getLearningGoals()` (goals with progress) |
| Course Progress | Table with thumbnail, instructor, progress bar, status pills |
| Upcoming Tests | Grid from `WiserData` — date, time, questions, duration, difficulty, Set Reminder |
| Revision Reminders | Spaced repetition — retention %, urgency, Review Now |
| Suggested Next Course | AI-powered recommendation |

---

### 6. Course Player — `student/course-player.html`

| Component | Details |
|-----------|---------|
| Video Player | Play/pause, prev/next, speed (0.5x–2x), volume, subtitles toggle (12 cues), fullscreen |
| Actions | Bookmark, Complete, Share buttons |
| Notes tab | Timestamped notes from `WiserData.getNotes()` with add/delete |
| Q&A tab | Questions from `WiserData.getQnA()` with answers |
| Comments tab | Comments from `WiserData.getComments()` with student avatar photo |
| Lesson Sidebar | Collapsible sections from `WiserData.getCurriculum()` (sections + lessons) |
| Completion Modal | Confetti animation, +500 XP, badge unlock, certificate preview, 5-star instructor rating, share to LinkedIn, next course suggestion |

---

### 7. Course Details — `student/course-details.html`

| Component | Details |
|-----------|---------|
| Dark Hero | Breadcrumb, category badge, course title, description, meta row (level, students, rating, reviews, updated date), instructor row with avatar |
| Sticky Sidebar Card | Thumbnail with play preview, price display (free/paid/discounted), Enroll/Continue Learning button, feature list (lessons, quizzes, level, pace, certificate) |
| Curriculum Tab | Expandable sections with lessons — video/quiz/assignment/resource types, free preview badges, lock icons |
| About Tab | Full description, tags, schools offering the course |
| Reviews Tab | Star ratings, avatars, comments |
| Public Access | Auth optional — public viewing allowed; login required only for enrollment (redirects with return URL) |
| URL Params | Supports `courseId`, `slug`, and `id` (fallback) |

---

### 8. Schools — `student/schools.html`
- Category pills (All, Technology, Design, Business, Creative)
- Featured School banner (AI & ML Academy)
- Schools grid from `WiserData.getSchools()` — logo image, banner image, name, tags, rating, stats, trending badge
- Sort dropdown (Default, Trending, Rating, Most Students, Most Courses)
- **School Detail Modal** — tabs: Teachers, Reviews, Free Lessons, Courses
- **Compare feature** — FAB button, select schools, comparison grid modal

### 9. Community — `student/community.html`

| Component | Details |
|-----------|---------|
| Sidebar | "Your Course Communities" from enrolled courses, group icons, unread badges, member counts, "Private Tutoring" section with "Request Private Lesson" button |
| Main Feed | Group header (title, description, member count), compose box, post feed with avatars, timestamps |
| Post Features | Like/unlike toggle, reply/thread system with nested replies, instructor badge, delete own posts |
| Private Lesson Modal | Subject/topic, date/time pickers, message → `WiserAPI.privateLessons.book()` |
| Realtime | Supabase realtime subscription via `subscribeCommunityPosts` for live post updates |

---

### 10. Marketplace — `student/shop.html`

| Component | Details |
|-----------|---------|
| Three Tabs | Stores, Products, Bundles (with filter buttons) |
| Search + Coupon | Inline search, coupon code input with Apply button |
| Store Cards | Grid — banner, logo, name + verified badge, tagline, owner avatar, stats (rating, students, product count) |
| Product Cards | Grid — image, type badge, name, description, meta, price (current + original), Add to Cart |
| Bundle Cards | Grid — save badge, icon, name, description, included courses list, pricing |
| Cart Sidebar | Slide-in panel (380px), items with icons/info/price, subtotal/discount/total, "Proceed to Checkout" |
| Store Detail Modal | Full overlay with banner, logo, owner info, bio, coupons (copy-to-clipboard), products grid, bundles |
| Product Detail Modal | Image, type badge, title, description, seller info, rating/sales, price + Add to Cart |
| Realtime | Listens on `teacher_stores`, `store_products`, `store_bundles` tables |

---

### 11. AI Study Planner — `student/study-planner.html`

| Component | Details |
|-----------|---------|
| Header | AI brain icon, "Motivate Me" (AI-generated quote), "New Plan" button |
| Plan Stats | 4 cards: Days, Total Hours, Completed %, Sessions |
| View Tabs | Daily View, Weekly Overview, Techniques, Milestones |
| Empty State | Large illustration, AI features list, "Generate My Study Plan" CTA |
| 4-Step Wizard | **Step 1**: Education level, age group, learning pace, language, academic confidence (emoji radio), 8 study challenge checkboxes · **Step 2**: Dynamic course items with priority/difficulty/chapters, exams/deadlines, weak/strong areas · **Step 3**: Duration (3 days–3 months), daily hours (0.5–10h range slider), preferred time, break frequency (Pomodoro–Deep work), busy days, commitments · **Step 4**: Study style, difficulty, session length, exam prep style, goals, AI instructions, 5 toggles |
| AI Integration | Calls `ai-study-planner` edge function (GPT-4o), AI Adjust modal for plan modifications |
| Export | PDF export via jsPDF 2.5.2 |
| Persistence | Plans saved in `localStorage` key `wiser_study_plan` |

---

### 12. My Profile — `student/my-profile.html`
- Read-only profile display: Registration Date, First/Last Name, Username, Email, Phone, Skill/Occupation, Biography

### 13. Settings — `student/settings.html`
- **5 tabs**: Profile (cover/avatar upload, form), Password (change password, 2FA toggle, Delete Account with confirmation), Social Share (6 platform URLs), Notifications (6 email toggles), Preferences

### 14. Order History — `student/order-history.html`
- Table: Order ID, Course Name, Date, Price, Status (Completed / Pending / Refunded)
- Color-coded status badges

### 15. Reviews — `student/reviews.html`
- Table: Course Name, Rating (stars), Review text, Date, Actions
- Inline edit (textarea) and delete (Toast notification)

### 16. Quiz Attempts — `student/quiz-attempts.html`
- Table: Date, Quiz Title, Questions, Total Marks, Correct Answers, Result, Actions
- View Details modal (score %, progress bar, correct/wrong counts) and Delete

---

## Teacher Segment (9 Pages)

All teacher pages share a common layout:
- **Top navbar** — Dashboard, Schools, My Courses, Analytics, Community, Payout + "Create a New Course" button
- **Cover banner** — Gradient background with instructor branding
- **Profile bar** — Avatar photo, name, rating, reviews (dynamic via `WiserAuth.getProfile()`)
- **Left sidebar** — Dashboard, Schools, Analytics, Payout | My Courses, Course Builder, Community, Store Manager | Settings, Logout
- **Footer** — 4-column layout with brand, links (Invite Teachers → schools.html), company info, newsletter

---

### 1. Dashboard — `teacher/dashboard.html`

| Component | Details |
|-----------|---------|
| Stat cards | Total Revenue, Total Students, Active Courses, Avg Rating — with trend indicators |
| My Courses table | Course name, enrolled count, star rating from `WiserData.getTeacherCourses()` |
| Revenue Overview | CSS bar chart with time range selector (7 days, 30 days, 90 days, This year) |
| Recent Activity | New enrollment, 5-star review, payout processed, Q&A question, milestone reached |
| Quick Actions | 4 cards: Create Course, View Analytics, Community, Payout |

---

### 2. Schools — `teacher/schools.html`

- **My Schools** — Create School button + owned school cards from `WiserData.getTeacherSchools()`. Each card: logo, name, description, 6 stats, 4 action buttons (View Profile, Hire Teachers, Edit, Delete)
- **Joined Schools** — Schools applied to from `WiserData.getSchoolApplications()`. Status badges (accepted / pending / rejected)
- **Browse Schools** — Discoverable schools with "Apply to Join" buttons
- **6 Modals**: Create/Edit School, Hire Teacher, Teacher Profile, Assign Course, Apply to Join, Share Course

---

### 3. Creator Hub — `teacher/creator-hub.html`
- Tab filters: All Courses, Published, Pending, Draft
- Course cards from `WiserData.getTeacherCourses()` — thumbnail, status badge, rating, title, lessons, students, price, Edit, Bookmark
- Content Overview: 5 stat cards (Total Lessons, Videos, Quizzes, Assignments, Resources)

### 4. Analytics — `teacher/analytics.html`

| Component | Details |
|-----------|---------|
| Stat cards | Total Students, Total Revenue, Courses Sold, Avg Rating — with trend indicators |
| Revenue Over Time | CSS bar chart (7 months), Week/Month/Year toggle |
| Sales by Category | Horizontal bars — Web Dev 42%, Data Science 28%, Design 18%, Mobile 12% |
| Student Retention | Vertical bar chart — Week 1 (100%) → Week 8 (45%) |
| Recent Reviews | Student name, stars, review text, course, time ago |
| Top Lessons | Table from curriculum data |
| Extra Stats | Completion Rate (72%), Watch Time (12,450 hrs), Active Students (1,256) |

### 5. Community — `teacher/community.html`
- Post composer with photo/document upload
- Posts feed from `WiserData.getCommunityPosts()` — avatar, author, badge, timestamp, Like/Reply/Share
- Own post controls (Edit/Delete on own posts)

### 6. Payout — `teacher/payout.html`

| Component | Details |
|-----------|---------|
| Earnings | Available Balance + Withdraw, Total Earned, This Month |
| Payment Methods | Stripe (Primary), Bank Transfer, Payoneer + Add Method |
| Schedule | Frequency dropdown, Minimum Threshold, Next payout date |
| Tax Info | W-9 status, Tax ID, Filing Status, Country, YTD earnings, Download 1099 |
| History | Table from `WiserData.getPayoutHistory()` |

### 7. Store Manager — `teacher/store-manager.html`
- 4 theme cards (Classic Orange, Midnight Pro, Ocean Blue, Royal Purple)
- Store customization (name, tagline, bio, brand color, custom domain)
- Store stats (visitors, conversion, products sold, bounce rate)
- Live-updating preview card
- Digital products from `WiserData` + Add Product
- Discount coupons table + Create Coupon

### 8. Course Builder — `teacher/course-builder.html`
- **Left column**: Title, Description, Category (13 options), Level (3), Price, Thumbnail upload (drag-and-drop), Tags
- **Right column**: Collapsible sections from `WiserData.getCurriculum()`, type selector (video/quiz/assignment/resource), drag-and-drop reorder
- AI Course Assistant — topic input → calls `ai-generate-course` edge function (GPT-4o) to generate full curriculum, quizzes, objectives, prerequisites
- Save Draft / Publish Course buttons

### 9. Settings — `teacher/settings.html`
- **4 tabs**: Profile (cover/avatar upload, name, email, bio, location, speciality, website, social links), Account (password change, 2FA, connected accounts, Danger Zone), Notifications (6 email + 2 push toggles), Privacy (visibility toggles, analytics tracking, data export)

---

## Admin Segment (6 Pages)

All admin pages share a common layout:
- **Sidebar** — Logo (links to dashboard), Dashboard, Users | Courses, Reports | Revenue | Settings + Admin avatar (Super Admin)
- **Top bar** — Search, Notification bell (badge), Profile dropdown

---

### 1. Dashboard — `admin/dashboard.html`

| Component | Details |
|-----------|---------|
| Welcome Banner | Greeting with current date |
| KPI Stats | Total Users (52,847), Active Courses (1,284), Monthly Revenue ($284,590), Platform Uptime (94%) |
| Revenue Chart | Canvas bar chart with 7d/30d/90d toggle |
| User Growth Chart | Canvas chart, Students vs Teachers legend |
| Recent Users | Table: User, Role, Joined, Status |
| Top Courses | Table: Course, Instructor, Students, Revenue |
| Quick Actions | Add User, Review Course, Announcement, Export Report |
| Recent Activity | Feed with timestamps |
| Pending Approvals | Badge count (5) |
| **3 Modals** | Add User (name/email/role), Review Course (ID/decision/notes), Send Announcement (audience/title/message) |

---

### 2. Users — `admin/users.html`
- Stats: Total Users (52,847), Students (48,210), Teachers (4,584), Admins (53)
- Search + Filters (role, status)
- Users table: Checkbox, Avatar+Name, Email, Role badge, Joined, Status pill, Actions (Edit/Suspend)
- Edit User modal (name/email/role/status), toggle suspend/reactivate, select-all checkbox
- Pagination (1–20 of 52,847)

### 3. Courses — `admin/courses.html`
- Stats: Total Courses (1,284), Published (1,041), Pending Review (87), Draft (156)
- Search + Filters (category, status)
- Course table: Checkbox, Course, Instructor, Category, Students, Rating, Revenue, Status, Actions
- Add Course modal (title/instructor/category/price/description), inline approve/suspend
- Pagination (1–10 of 87)

### 4. Revenue — `admin/revenue.html`
- KPI: Monthly Revenue ($284,590), Annual ($3,241,820), Avg Order ($47), Refund Requests (1,847)
- Revenue chart (canvas, 12-month bars, Revenue vs Expenses legend)
- Revenue by Source: Course Sales 70%, Subscriptions 19%, Certificates 8%, Sponsorships 3%
- Payout Summary (5 instructors)
- Recent Transactions table (8 transactions) + Export CSV

### 5. Reports — `admin/reports.html`
- Date range selector (7d / 30d / 90d / Year)
- KPI: New Registrations (6,842), Course Completions (3,219), Avg Session (42 min), Avg Course Rating (4.7)
- Enrollment Trends chart (14-week bars)
- Completion Rate chart (14-week area)
- Top Categories: Development 38%, Data Science 24%, Design 18%, Business 12%, Marketing 8%
- User Demographics: US 32%, India 21%, UK 14%, Brazil 9%, Germany 7%, Others 17%
- Course Engagement Report table (7 courses) + Export CSV

### 6. Settings — `admin/settings.html`
- **5 tabs**: General (name, tagline, email, language, timezone, maintenance mode), Email (SMTP config, 4 notification toggles, test email), Payments (gateway selection, Stripe keys, commission split 20/80, min payout, auto payouts), Security (2FA, strong passwords, session timeout, max login attempts, IP whitelisting, audit logging), API (API key copy/regenerate, webhook URL, connected services: Mailchimp, Analytics, Slack, Vimeo)

---

## Public Pages (16 Pages)

### Landing — `index.html`
See [Landing Page](#landing-page--indexhtml) above.

### All Courses — `courses.html`
- Hero: "500+ Expert-Led Courses" badge, search input, category dropdown (dynamic from `WiserAPI.categories.getAll()`), level filter, sort (Most Popular / Highest Rated / Newest / Price)
- Results count + responsive course card grid (3-col → 2-col → 1-col)
- Course cards: banner/thumbnail, discount badge, instructor avatar, rating, title, level, description, price, "View Course →" link
- "Ready to Start Learning?" CTA section

### All Schools — `schools.html`
- Hero: "Learn From The Best Schools" badge, search + sort dropdown (Most Popular / Highest Rated / Most Courses / Most Teachers)
- Schools grid (3-col responsive, dynamically rendered)
- "Want to Build Your Own School?" CTA with "Start Teaching Today" button
- Auth-aware: adapts "Join School" link behavior based on user role

### About — `about.html`
- Our Story section (founded 2023, mission narrative)
- Stats grid: 10,000+ Active Students, 500+ Courses, 200+ Expert Instructors, 30+ Countries
- Our Values: Accessibility, Community, Excellence (3 cards)
- Leadership Team: 4 members (CEO, CTO, Head of Product, Head of Education)
- Join Us CTA → register page

### Blog — `blog.html`
- 6 blog cards with `data-dynamic-source="blog"` attribute for future Supabase-driven content
- Articles: "5 Study Techniques Backed by Science", "How Wiser Schools Are Changing Online Learning", "Introducing AI-Powered Quiz Generation", "From Side Hustle to Full-Time: Teacher Success Stories", "How to Get the Most Out of Your Wiser Subscription", "Wiser Hits 50,000 Active Learners"

### Careers — `careers.html`
- Perks grid: Remote-First, Health Benefits, Learning Budget, Equity (4 cards)
- 5 open positions: Senior Frontend Engineer, Product Designer, Content Marketing Manager, Machine Learning Engineer, Customer Success Lead — all Remote, Full-time
- Apply via careers@wiser.com

### Contact — `contact.html`
- Two-column layout: info panel + contact form
- Contact info: hello@wiser.com, support@wiser.com, 123 Learning Lane SF CA 94105, Mon–Fri 9AM–6PM PST
- Form: Name, Email, Subject dropdown (General / Support / Partnership / Press / Feedback), Message
- Backend: `supabaseClient.from('contact_messages').insert()`

### Help Center — `help.html`
- Hero search bar for filtering FAQs and categories
- 6 category cards: Getting Started, Courses & Learning, Billing & Payments, Teaching on Wiser, Account & Security, Troubleshooting
- 6 FAQ accordions covering enrollment, refunds (30-day guarantee), teaching, certificates, payment methods, offline access
- "Still need help?" CTA → Contact Support

### Product Details — `product-details.html`
- Minimal nav: Logo + Cart + "Browse Marketplace" link
- Two-column layout: main (thumbnail, type badge, title, meta, description) + sticky sidebar (purchase card)
- Purchase card: price (original/discount), "Add to Cart" + "Buy Now", seller info, features (instant download, lifetime access, free updates, 30-day guarantee)
- "More from this store" related products grid
- Cart sidebar (slide-in panel, items, total, checkout)
- Data from `WiserAPI.teacherStores.getProductById(id)`

### Store Page — `store.html`
- Minimal nav: Logo + Cart + "Browse Marketplace" link
- Full-width store banner (220px), overlapping header card with logo, name + verified badge, tagline, stats
- Store bio, products grid, bundles section, coupons section (dashed border, monospace code, discount %, min purchase, expiry)
- Cart sidebar
- Data from `WiserAPI.teacherStores.getBySlug(slug)` with parallel loads for products/bundles/coupons

### Privacy Policy — `privacy.html`
- 9 sections: Information We Collect, How We Use It, Information Sharing, Data Security, Your Rights (GDPR-style: access/correct/delete/export/opt-out), Cookies, Children's Privacy, Changes, Contact
- Contact: privacy@wiser.com · Effective: Feb 1, 2026

### Terms of Service — `terms.html`
- 11 sections: Acceptance, Account Registration, Use of Platform, IP & Content, Payments & Refunds (30-day guarantee), Teacher Terms, Termination, Disclaimer, Limitation of Liability, Changes, Contact
- Contact: legal@wiser.com · Effective: Feb 1, 2026

### Cookie Policy — `cookies.html`
- Cookie table: Essential (30 days), Preferences (1 year), Analytics (2 years), Marketing (90 days)
- Browser-specific management instructions
- Local storage usage: theme preference and auth state · Effective: Feb 1, 2026

### Accessibility — `accessibility.html`
- WCAG 2.1 Level AA compliance target
- 4 WCAG principles: Perceivable, Operable, Understandable, Robust (icon cards)
- 8 accessibility features: Keyboard Navigation, Screen Reader Support, Dark Mode, Responsive Design, Focus Indicators, Alt Text, Color Contrast, Resizable Text
- Known limitations: third-party content, older courses missing captions
- Contact: accessibility@wiser.com

### 404 — `404.html`
- Minimalist centered layout (standalone, no nav/footer)
- Large "404" gradient text
- "Go Home" (primary) + "Browse Courses" (secondary) buttons

### Diagnostics — `diagnose.html` *(dev only)*
- `noindex, nofollow` — developer tool only
- Dark terminal aesthetic, 6 automated tests: Supabase project reachable, Auth endpoint, Profiles table, Categories table, Courses table, Auth signup endpoint
- Pass/fail/warn status with detail text
- Diagnoses broken auth triggers with copyable SQL fix block

---

## Data Layer

### `js/supabase-config.js` — Core Auth, Storage & Sanitization (494 lines)

| Service | Details |
|---------|---------|
| **supabaseClient** | Supabase JS SDK v2.49.2 — `window.supabase.createClient()` |
| **WiserAuth** | `getSession()` (auto-refresh, 5s cache, proactive refresh 60s before expiry), `getUser()` (cached with retry), `getProfile()` (30+ fields), `register()` (upserts profile + preferences + teacher store; privilege escalation prevention), `login()`, `socialLogin()` (OAuth), `resetPassword()`, `updatePassword()`, `logout()`, `requireAuth()` (fast-path JWT check, role validation), `deleteAccount()` (soft-delete, clears PII), `onAuthStateChange()` |
| **WiserStorage** | Per-bucket upload limits: avatars 5MB, covers 10MB, thumbnails 5MB, store-assets 10MB, school-assets 10MB, attachments 25MB, products 100MB, certificates 5MB. Methods: `upload()`, `uploadAvatar()`, `uploadCover()`, `uploadThumbnail()`, `uploadStoreAsset()`, `uploadSchoolAsset()`, `uploadAttachment()`, `uploadProductFile()`, `getBunnyVideoUrl()`, `getBunnyEmbedUrl()` |
| **WiserSanitize** | `escapeHtml()` / `e()` for XSS prevention, `url()` blocks `javascript:`, `data:`, `vbscript:`, `blob:` protocols |

### `js/api.js` — Complete API Service Layer (2,962 lines)

| Domain | Key Methods |
|--------|-------------|
| **Profiles** | get, getCurrent, update, updateCurrent, getTeachers, getAvailableTeachers, search, getAll, suspend, activate |
| **Categories** | getAll, create, update, delete |
| **Courses** | getAll (10+ filters + sorting), getById, getBySlug, getByInstructor, create (auto-slug), update, publish |
| **Curriculum** | Sections & lessons CRUD |
| **Assessments** | Quiz questions, quiz attempts |
| **Enrollments** | Enrollment CRUD + lesson progress tracking |
| **Social** | Reviews, notes, Q&A, comments, follows, community posts/replies/likes, chat messages |
| **Commerce** | Orders, payments (Stripe & PayPal), cart, wishlist, subscriptions |
| **Marketplace** | Teacher stores, products, bundles, coupons |
| **Earnings** | Teacher earnings, payouts, payout settings |
| **Schools** | Full school CRUD + memberships, applications, reviews, free lessons, teacher management |
| **Learning** | Streaks, study logs, daily tasks, learning goals, upcoming tests, revision reminders, weak topics |
| **Content** | Blog posts, job listings, FAQs, explore videos |
| **System** | Notifications, preferences, contact messages, newsletter, admin operations, teacher analytics |
| **Realtime** | Supabase realtime subscriptions for live updates |

### `js/data.js` — Backward-Compatible Data Proxy (450 lines)

| Feature | Details |
|---------|---------|
| **WiserData** | Fetch-and-cache proxy wrapping `WiserAPI` calls |
| **Cache** | `_load(key, fetcher, ttl)` helper with 5-minute default TTL |
| **Methods** | getCourses, getCourseById, getCourseBySlug, getEnrolledCourses, getSchools, getExploreVideos, getTestimonials, getTeacherAnalytics, getNotifications, getDailyTasks, getQuizResults, getWeakTopics, getLearningGoals, getCurriculum, getNotes, getQnA, getComments, getCommunityPosts, getCommunityGroups, getChatMessages, getTeacherSchools, getSchoolApplications, getTeacherCourses, getPayoutHistory, getCategories, getStudentProfile |
| **getPricing** | Hardcoded 3 tiers: Starter $9/mo, Pro $29/mo, Business $79/mo |

### Other Scripts

| File | Purpose |
|------|---------|
| `js/app.js` | Shared utilities — Toast notifications, UI components, rendering helpers |
| `js/landing.js` | Landing page rendering logic, typed text animation, scroll-triggered counters |
| `js/admin.js` | Admin panel logic, chart rendering, modal management |
| `js/study-planner.js` | `StudyPlanner` singleton — 4-step wizard, AI plan generation via edge function, daily/weekly/techniques/milestones views, AI adjustments, PDF export (jsPDF), localStorage persistence |
| `js/cookie-consent.js` | IIFE cookie consent banner — fixed bottom slide-up, "Accept All" / "Essential Only", `localStorage` key `wiser_cookie_consent` (365-day consent), `role="dialog"` accessibility |

---

## Backend — Supabase

### Configuration — `supabase/config.toml`

| Setting | Value |
|---------|-------|
| Project ID | `wiser-main` |
| API | Port 54321, schemas `["public", "graphql_public"]`, max_rows 1000 |
| Database | Port 54322, PostgreSQL 17 |
| Realtime | Enabled |
| Studio | Enabled, port 54323 |
| Inbucket | Enabled (email testing) |

### Edge Functions (Deno)

| Function | Purpose | AI Model |
|----------|---------|----------|
| `ai-generate-course` | Generates full course curriculum, quizzes, objectives, prerequisites, and metadata from a topic prompt | GPT-4o |
| `ai-study-planner` | Generates personalized study plans based on student context, goals, schedule, and constraints | GPT-4o |
| `bunny-webhook` | Receives Bunny.net video encoding status webhooks, updates lesson `encoding_status` (HMAC SHA-256 signature verification) | — |
| `upload-file` | Uploads non-video files (PDFs, images, docs) to Bunny.net Storage Zone (max 50MB, MIME validation) | — |
| `upload-video` | Creates video entry in Bunny.net Stream API, returns TUS upload authorization for client-side resumable upload (1-hour expiry) | — |

### Database Schema — `main.sql` (76 Tables)

| Category | Tables |
|----------|--------|
| **Core** | `profiles`, `courses`, `categories`, `course_sections`, `lessons`, `enrollments`, `lesson_progress` |
| **Assessment** | `quiz_questions`, `quiz_attempts`, `certificates` |
| **Social** | `comments`, `comment_likes`, `community_groups`, `community_posts`, `community_replies`, `post_likes`, `follows`, `chat_messages`, `group_memberships` |
| **Commerce** | `cart_items`, `orders`, `order_items`, `earnings`, `payouts`, `payout_settings`, `coupons`, `course_bundles`, `transactions`, `subscriptions` |
| **Marketplace** | `teacher_stores`, `store_products`, `affiliate_products`, `ad_campaigns` |
| **Learning** | `daily_tasks`, `learning_goals`, `learning_preferences`, `streaks`, `study_logs`, `revision_reminders`, `weak_topics`, `upcoming_tests`, `video_bookmarks`, `video_likes`, `saved_videos` |
| **Schools** | `schools`, `school_memberships`, `school_courses`, `school_course_shares`, `school_applications`, `school_reviews`, `school_free_lessons`, `school_teachers` |
| **Content** | `blog_posts`, `explore_videos`, `faqs`, `help_articles`, `help_categories`, `job_listings`, `testimonials`, `team_members` |
| **System** | `audit_log`, `contact_messages`, `newsletter_subscribers`, `notification_preferences`, `notifications`, `platform_settings`, `platform_stats`, `privacy_preferences`, `private_lessons`, `live_classes`, `live_class_enrollments`, `notes`, `qna_questions`, `qna_answers`, `reviews`, `wishlists` |

---

## Assets

```
assets/
  Courses/         1.png – 4.png    Course thumbnail images
  Teacher-Student/ 1.png – 3.png    Profile photos (teacher & student avatars)
  Cover-Photo/     1.png – 3.png    Banner/cover photos
```

---

## Project Structure

```
index.html                  Landing page (12 sections)
about.html                  About Us (story, stats, values, team)
accessibility.html          Accessibility statement (WCAG 2.1 AA)
blog.html                   Blog articles (6 posts)
careers.html                Careers page (perks, 5 open positions)
contact.html                Contact form + info
cookies.html                Cookie policy
courses.html                All Courses browse page
diagnose.html               Supabase diagnostic tool (dev only)
help.html                   Help center (FAQs, categories)
privacy.html                Privacy policy
product-details.html        Marketplace product detail page
schools.html                All Schools browse page
store.html                  Individual teacher store page
terms.html                  Terms of service
404.html                    Page not found
main.sql                    Database schema (76 tables)
auth/
  login.html                Login form (email/password + social)
  register.html             Registration form (role selector)
  forgot-password.html      Password reset flow
student/                    16 pages
  dashboard.html            Stats, streaks, recommended, continue learning, daily tasks
  explore.html              Video feed, course browse, AI picks, category filters
  enrolled-courses.html     Enrolled/active/completed tabs, certificate download
  wishlist.html             Saved courses grid
  learning-hub.html         Analytics, quizzes, goals, tests, revision, suggestions
  course-player.html        Video player, notes, Q&A, comments, curriculum sidebar
  course-details.html       Full course detail page (hero, curriculum, reviews)
  schools.html              Browse schools, detail modal, compare feature
  community.html            Course communities, posts, replies, private lessons
  shop.html                 Marketplace (stores, products, bundles, cart)
  study-planner.html        AI Study Planner (4-step wizard, GPT-4o)
  my-profile.html           Read-only profile display
  settings.html             Profile, password, social, notifications, preferences
  order-history.html        Order table with status badges
  reviews.html              Review table with inline edit/delete
  quiz-attempts.html        Quiz table with detail modal
teacher/                    9 pages
  dashboard.html            Stats, revenue chart, activity, quick actions
  schools.html              Own/joined/browse schools, 6 modals
  creator-hub.html          Course management, tab filters
  analytics.html            Charts, retention, reviews, top lessons
  community.html            Post feed, compose, like/reply/share
  payout.html               Earnings, methods, tax, history
  store-manager.html        Themes, products, coupons, live preview
  course-builder.html       Curriculum editor, AI assistant (GPT-4o), drag-and-drop
  settings.html             Profile, account, notifications, privacy
admin/                      6 pages
  dashboard.html            KPI stats, charts, tables, 3 modals
  users.html                User management, search/filter, edit modal
  courses.html              Course management, approve/suspend
  revenue.html              Revenue charts, payouts, transactions
  reports.html              Enrollment trends, demographics, engagement
  settings.html             General, email, payments, security, API
css/
  base.css                  CSS variables, reset, design tokens
  landing.css               Landing page styles
  app.css                   Shared component styles (teacher + student)
  student.css               Student-specific styles + responsive breakpoints
  teacher.css               Teacher-specific styles
  admin.css                 Admin panel styles
js/
  supabase-config.js        Supabase client, WiserAuth, WiserStorage, WiserSanitize
  api.js                    Complete API service layer (2,962 lines, 30+ domains)
  data.js                   Backward-compatible data proxy with caching
  app.js                    Shared utilities (Toast, UI components, rendering)
  landing.js                Landing page rendering logic
  admin.js                  Admin panel logic
  study-planner.js          AI Study Planner logic (wizard, AI, PDF export)
  cookie-consent.js         Cookie consent banner (IIFE)
supabase/
  config.toml               Supabase project configuration
  functions/
    ai-generate-course/     AI course generation edge function (GPT-4o)
    ai-study-planner/       AI study planner edge function (GPT-4o)
    bunny-webhook/          Bunny.net video encoding webhook handler
    upload-file/            Non-video file upload to Bunny.net Storage
    upload-video/           Video upload to Bunny.net Stream (TUS)
assets/
  Courses/                  Course thumbnail images (4)
  Teacher-Student/          Profile photos (3)
  Cover-Photo/              Banner images (3)
```

---

## Architecture

```
Browser (Static HTML/CSS/JS)
    │
    ├── HTML Pages (50 pages across 5 segments)
    ├── CSS Stylesheets (6 files — responsive design)
    ├── JavaScript (8 files — auth, API, data, UI, AI planner, cookie consent)
    │       │
    │       ├── WiserAuth ──────┐
    │       ├── WiserAPI ───────┤
    │       ├── WiserStorage ───┤
    │       └── WiserSanitize   │
    │                           ▼
    ├──────────── Supabase (Backend-as-a-Service)
    │               ├── Auth (email/password, OAuth, JWT)
    │               ├── PostgreSQL 17 (76 tables, RLS policies)
    │               ├── Realtime (live subscriptions)
    │               ├── Storage (file uploads)
    │               └── Edge Functions (Deno)
    │                       ├── ai-generate-course (GPT-4o)
    │                       ├── ai-study-planner (GPT-4o)
    │                       ├── bunny-webhook
    │                       ├── upload-file
    │                       └── upload-video
    │
    └──────────── Bunny.net (CDN & Video)
                    ├── Stream (HLS video, TUS upload)
                    └── Storage (files, thumbnails)
```

---

## Browser Support

Works in all modern browsers (Chrome, Firefox, Safari, Edge). No polyfills required. Fully responsive from 320px to 3840px+ (4K) via CSS media queries at 480px, 768px, 1024px, 1200px, 1440px, 1920px, 2560px, and 3840px breakpoints.

---

## License

All rights reserved. This project is proprietary.
