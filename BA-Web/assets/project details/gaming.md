<div align="center">

  <br />

  <h1>🎮 Babuntoo Presents — CODM Champions League</h1>

  <p><strong>Season 1 • Search & Destroy Tournament</strong></p>

  <p>
    A fully featured esports tournament website for <strong>Call of Duty: Mobile</strong> — built with HTML, CSS, JavaScript, and <strong>Supabase</strong> as the backend.
    <br />
    Features real-time score updates, an admin panel, team registration, player statistics, and bracket tracking for 12 competitive teams.
  </p>

  <p>
    <img src="https://img.shields.io/badge/Game-Call%20of%20Duty%3A%20Mobile-brightgreen?style=for-the-badge" alt="CODM">
    <img src="https://img.shields.io/badge/Mode-Search%20%26%20Destroy-orange?style=for-the-badge" alt="SND">
    <img src="https://img.shields.io/badge/Season-1%20(Completed)-blue?style=for-the-badge" alt="Season 1">
    <img src="https://img.shields.io/badge/Teams-12-purple?style=for-the-badge" alt="12 Teams">
  </p>

  <p>🏆 <strong>Season 1 Champion: Ascends</strong> — Higher Bracket Final 3 : 0 vs GG_XPredators</p>

</div>

---

## 📖 Table of Contents

- [About the Project](#-about-the-project)
- [Tournament Format](#-tournament-format)
- [Tech Stack](#️-tech-stack)
- [Project Structure](#-project-structure)
- [Pages Overview](#-pages-overview)
- [Features](#-features)
- [Database Schema](#️-database-schema)
- [JavaScript Architecture](#-javascript-architecture)
- [Getting Started](#-getting-started)
- [Environment & Configuration](#-environment--configuration)
- [Role-Based Access](#-role-based-access)
- [Scoring System](#-scoring-system)
- [Screenshots](#-screenshots)
- [Roadmap](#-roadmap)
- [Credits & License](#-credits--license)

---

## 🎯 About the Project

**Babuntoo Presents CODM Champions League** is an esports tournament platform organized by **The Broken Empire** for the Call of Duty: Mobile community. The site covers the full lifecycle of a competitive SND tournament — from team registration through group stages and brackets to crowning a champion.

The platform provides:
- **Public-facing pages** for fans to follow standings, match results, player rankings, and bracket progression
- **A team leader portal** for registered captains to manage their roster
- **A full admin panel** for organizers to manage tournaments, teams, players, matches, announcements, and site settings — all backed by Supabase

> **Season 1 Status:** Completed — **Ascends** are the champions!

---

## 🏟️ Tournament Format

| Attribute | Details |
|---|---|
| **Game** | Call of Duty: Mobile (CODM) |
| **Mode** | Search & Destroy (SND) |
| **Teams** | 12 teams split into Group A (6) & Group B (6) |
| **Group Stage** | Round-robin — Best of 5 (BO5) |
| **Bracket Stage** | Higher & Lower bracket — Best of 3 (BO3) |
| **Bracket Flow** | Quarter-Finals → Semi-Finals → Higher Bracket Final / Lower Bracket Semi → Lower Final |

---

## 🛠️ Tech Stack

| Layer | Technology |
|---|---|
| **Markup** | HTML5 (semantic, accessible) |
| **Styling** | CSS3 — Custom Properties, Grid, Flexbox, Clip-path, Animations |
| **Scripting** | Vanilla JavaScript (ES6+) |
| **Backend (BaaS)** | [Supabase](https://supabase.com) — PostgreSQL, Auth, Realtime, Storage |
| **Database** | PostgreSQL (via Supabase) with Row Level Security (RLS) |
| **Authentication** | Supabase Auth (email + password) |
| **Real-time** | Supabase Realtime (WebSocket subscriptions) |
| **Icons** | [Ionicons](https://ionic.io/ionicons) v5.5.2 |
| **Fonts** | [Google Fonts](https://fonts.google.com) — Oxanium & Work Sans |
| **SDK** | `@supabase/supabase-js` v2 (via jsDelivr CDN) |
| **Build System** | None — static HTML/CSS/JS (no bundler required) |

---

## 📁 Project Structure

```
Gaming Tournament/
├── index.html                        # Homepage — hero, champion banner, teams, matches
├── Group_Stage.html                  # Group A & B standings tables
├── Player_Ranking.html               # Player leaderboard / rankings
├── Higher_Lower_Bracket.html         # Higher & Lower bracket visualization
├── Match_Details.html                # Group stage match details (per-day)
├── Match_Details_Second_Round.html   # Bracket stage match details
├── Fixture.html                      # Match fixture view
├── Player_Profile.html              # Individual player profile
├── Team_1.html … Team_12.html       # Individual team profile pages (×12)
├── Signin.html                       # Team leader login
├── Login.html                        # Team leader registration
├── BackendSignin.html                # Backend admin sign-in
├── admin.html                        # Full admin panel (protected)
├── team-dashboard.html               # Team leader dashboard (protected)
├── NoTouchOnlyForTesting.html        # Development / testing page
│
├── assets/
│   ├── css/
│   │   └── style.css                 # Single comprehensive stylesheet (3,500+ lines)
│   ├── js/
│   │   ├── supabase-client.js        # Supabase client init + auth/data helpers (410 lines)
│   │   ├── admin.js                  # Admin panel logic — full CRUD (1,666 lines)
│   │   ├── auth.js                   # Login & registration form handling (178 lines)
│   │   ├── realtime.js               # Live updates & subscriptions (158 lines)
│   │   ├── script.js                 # UI interactions — navbar, scroll, cursor (104 lines)
│   │   └── admin-v1.js               # Legacy admin script (v1)
│   ├── images/                       # Logos, hero banners, icons
│   └── Team-Images/                  # Team logo images (.webp)
│
├── supabase-final.sql                # Complete DB schema v3.0 (idempotent, run once)
├── supabase-schema.sql               # Earlier schema versions
├── supabase-schema-v1.sql
├── supabase-migration.sql
│
├── style-guide.md                    # Design tokens — colors, fonts, spacing, clip-paths
├── FEATURE_SUGGESTIONS.md            # 60 feature ideas organized by priority
├── FRONTEND_AUDIT.md                 # Comprehensive frontend audit report
├── index.txt                         # Original template content reference
├── LICENSE                           # MIT License
└── README.md                         # This file
```

---

## 📄 Pages Overview

### Public Pages

| Page | Description |
|---|---|
| **Homepage** (`index.html`) | Hero banner, champion announcement (Ascends), 12-team grid, recent match results, footer |
| **Group Stage** (`Group_Stage.html`) | Group A & B standings tables with W/L/D/Points |
| **Player Rankings** (`Player_Ranking.html`) | Leaderboard sorted by total points (kills, assists, bomb actions) |
| **Brackets** (`Higher_Lower_Bracket.html`) | Higher & Lower bracket visualization with match results |
| **Match Details** (`Match_Details.html`) | Detailed group stage results organized by match day (1,600+ lines) |
| **Bracket Matches** (`Match_Details_Second_Round.html`) | Bracket stage match details |
| **Fixture** (`Fixture.html`) | Match fixture / schedule view |
| **Player Profile** (`Player_Profile.html`) | Individual player stats and match history |
| **Team Pages** (`Team_1.html` – `Team_12.html`) | Team profile, roster, and per-player stats for each of the 12 teams |

### Auth Pages

| Page | Description |
|---|---|
| **Login** (`Signin.html`) | Email + password sign-in for team leaders |
| **Register** (`Login.html`) | Team registration — display name, email, password, team name, logo upload, dynamic player roster fields |
| **Backend Sign-in** (`BackendSignin.html`) | Admin/super-admin authentication |

### Protected Pages

| Page | Description |
|---|---|
| **Admin Panel** (`admin.html`) | Full tournament management — sidebar navigation with tabs for Dashboard, Tournaments, Teams, Players, Matches, Stats, Announcements, Page Content, Site Settings, Users, Audit Log |
| **Team Dashboard** (`team-dashboard.html`) | Team leader view — team info, roster management, upcoming matches |

---

## ✨ Features

### 🏆 Tournament Management
- Create and manage tournaments with status tracking (upcoming / ongoing / completed)
- Group stage standings with automatic point calculation
- Higher & Lower bracket system with progression tracking
- Match scheduling with date, time, group, and round information
- Winner determination and champion announcement

### 📊 Statistics & Rankings
- **Player Stats:** Kills, assists, bomb plants, bomb defuses, total points, matches played
- **Match-level Stats:** Per-player stats for each match (`match_player_stats` table)
- **Leaderboard:** Sortable player rankings across the tournament
- **Team Records:** Wins, losses, draws, and total points per team

### 🔴 Real-Time Updates
- Live match score updates via Supabase Realtime WebSocket subscriptions
- Auto-refreshing team and player data on changes
- Live match ticker on the homepage
- Dynamic announcement bar system
- Registration status live toggle
- CMS page content live updates

### 🔐 Authentication & Roles
- Email + password authentication via Supabase Auth
- Three-tier role system: **Super Admin**, **Admin**, **Team Leader**
- Role-based route protection and UI rendering
- Team leader registration with team creation flow

### 🛡️ Admin Panel
- **Dashboard** — overview of tournament state
- **Tournament CRUD** — create, edit, delete tournaments
- **Team Management** — manage teams, rosters, group assignments
- **Player Management** — add/edit/remove players, update stats
- **Match Management** — schedule matches, update scores, set winners
- **Match Stats** — record per-player per-match statistics
- **Announcements** — create real-time alerts (info, warning, success, live)
- **Page Content CMS** — edit homepage sections without touching code
- **Site Settings** — key-value configuration (registration status, etc.)
- **User Management** — view and manage registered users & roles
- **Audit Log** — track every admin action with user, timestamp, and details

### 🎨 UI/UX
- Dark esports theme — purple gradients, Oxford blue backgrounds, clip-path shapes
- Fully responsive design with mobile hamburger menu
- Scroll-reveal animations on page sections
- Button hover ripple effects
- Custom cursor on desktop
- Toast notification system
- Winner highlighting on match cards (gold accent for winners)
- Accessibility: skip links, ARIA attributes, semantic HTML

---

## 🗄️ Database Schema

The project uses **Supabase (PostgreSQL)** with 10 tables, Row Level Security, and database indexes.

```
┌─────────────────┐     ┌──────────────────┐     ┌─────────────────┐
│   tournaments    │────▶│     teams         │────▶│    players       │
│                  │     │  (group A/B)      │     │  (kills, assists,│
│  name, status,   │     │  wins, losses,    │     │   bombs, points) │
│  dates, rules    │     │  points, leader   │     └────────┬────────┘
└─────────────────┘     └────────┬──────────┘              │
                                 │                          │
                        ┌────────▼──────────┐     ┌────────▼────────┐
                        │     matches        │────▶│match_player_stats│
                        │  scores, bracket,  │     │ per-player stats │
                        │  status, winner    │     │  per match       │
                        └───────────────────┘     └─────────────────┘

┌─────────────────┐     ┌──────────────────┐     ┌─────────────────┐
│    profiles      │     │  announcements    │     │  site_settings   │
│  (auth.users)    │     │  title, message,  │     │  key-value store │
│  role, team_id   │     │  type, is_active  │     │                  │
└─────────────────┘     └──────────────────┘     └─────────────────┘

┌─────────────────┐     ┌──────────────────┐
│  page_content    │     │   audit_log       │
│  CMS sections    │     │  admin action     │
│  (JSONB)         │     │  tracking         │
└─────────────────┘     └──────────────────┘
```

> **Schema file:** `supabase-final.sql` (v3.0) — fully idempotent, safe to re-run.

---

## 🧩 JavaScript Architecture

| Module | Lines | Responsibility |
|---|---|---|
| `supabase-client.js` | 410 | Supabase client initialization, auth helpers (`signIn`, `signUp`, `signOut`, `getProfile`, `isAdmin`), data fetch/mutation functions (`fetchTeams`, `fetchPlayers`, `fetchMatches`, `updateMatch`, etc.) |
| `admin.js` | 1,666 | Complete admin panel logic — tab navigation, CRUD operations for all entities, form generation, role-based UI, audit logging, modal dialogs |
| `auth.js` | 178 | Login form handler, registration with dynamic player fields, password strength indicator, team logo preview/upload, role-based redirect after login |
| `realtime.js` | 158 | Supabase Realtime subscriptions — live match scores, team/player data auto-refresh, announcement bar, match ticker, CMS content updates, registration status sync |
| `script.js` | 104 | UI interactions — mobile navbar toggle, header scroll behavior, button hover ripple, scroll-reveal animations, custom cursor |

**Loading order:** Supabase SDK (CDN) → `supabase-client.js` → page-specific modules (`auth.js` / `admin.js` / `realtime.js`) → `script.js` → Ionicons

---

## 🚀 Getting Started

### Prerequisites

- A modern web browser (Chrome, Firefox, Edge, Safari)
- [Git](https://git-scm.com/downloads) installed
- A [Supabase](https://supabase.com) account (free tier works)
- Any local web server (VS Code Live Server, Python `http.server`, etc.)

### Installation

1. **Clone the repository:**

   ```bash
   git clone https://github.com/YOUR_USERNAME/gaming-tournament.git
   cd gaming-tournament
   ```

2. **Set up Supabase:**
   - Create a new project at [supabase.com](https://supabase.com)
   - Go to **SQL Editor** and run the contents of `supabase-final.sql`
   - This creates all 10 tables, indexes, Row Level Security policies, and seed data

3. **Configure the client:**
   - Open `assets/js/supabase-client.js`
   - Replace `SUPABASE_URL` and `SUPABASE_ANON_KEY` with your project's credentials (found in Supabase Dashboard → Settings → API)

   ```javascript
   const SUPABASE_URL = 'https://YOUR_PROJECT.supabase.co';
   const SUPABASE_ANON_KEY = 'your-anon-key-here';
   ```

4. **Serve locally:**

   ```bash
   # Using Python
   python -m http.server 8000

   # Or use VS Code Live Server extension
   # Right-click index.html → "Open with Live Server"
   ```

5. **Open in browser:**
   ```
   http://localhost:8000
   ```

---

## ⚙️ Environment & Configuration

| Setting | Location | Description |
|---|---|---|
| Supabase URL | `assets/js/supabase-client.js` | Your Supabase project URL |
| Supabase Anon Key | `assets/js/supabase-client.js` | Public anonymous API key |
| Site Settings | `site_settings` table | Key-value config (registration status, announcement banner, etc.) |
| Page Content | `page_content` table | CMS-editable sections (JSONB) managed from admin panel |

> ⚠️ **Note:** The Supabase anon key is safe to expose in client-side code — Row Level Security (RLS) policies control data access at the database level.

---

## 👥 Role-Based Access

| Role | Access Level |
|---|---|
| **Super Admin** | Full access — all admin features + user role management + audit log |
| **Admin** | Tournament, team, player, match, announcement, and settings management |
| **Team Leader** | Team dashboard — view team info, manage roster, see upcoming matches |
| **Public (unauthenticated)** | View all public pages — standings, rankings, brackets, match details, team profiles |

After login:
- **Admins** are redirected to `admin.html`
- **Team Leaders** are redirected to `team-dashboard.html`

---

## 🎯 Scoring System

| Action | Points |
|---|---|
| Kill | 3 pts |
| Assist | 1 pt |
| Bomb Plant | 5 pts |
| Bomb Defuse | 5 pts |

Player `total_points` = `(kills × 3) + (assists × 1) + (bomb_plants × 5) + (bomb_defuses × 5)`

---

## 📸 Screenshots

> *Screenshots can be added to a `/readme-images` directory and referenced here.*

```
TODO: Add screenshots of:
- Homepage with champion announcement
- Group Stage standings
- Player Rankings leaderboard
- Higher/Lower Bracket view
- Match Details page
- Team Profile page
- Admin Panel dashboard
- Team Registration form
- Mobile responsive views
```

---

## 🗺️ Roadmap

The project has extensive documentation for future improvements:

- 📄 See [FEATURE_SUGGESTIONS.md](FEATURE_SUGGESTIONS.md) for **60 feature ideas** organized by priority
- 🔍 See [FRONTEND_AUDIT.md](FRONTEND_AUDIT.md) for a **comprehensive audit** of UI/UX, accessibility, SEO, performance, and code quality

### Highlights from the roadmap:

- [ ] Dynamic team pages (single `Team.html` with query params instead of 12 separate files)
- [ ] Rules & Format page
- [ ] Full searchable player leaderboard
- [ ] Search functionality
- [ ] Social media integration (Discord, YouTube, Instagram)
- [ ] SVG bracket connector lines
- [ ] PWA support with offline mode
- [ ] Multi-season support
- [ ] Dark/Light theme toggle
- [ ] SEO optimization (Open Graph, sitemap, JSON-LD)
- [ ] Build system (Vite/Webpack) with CSS/JS minification

---

## 🎨 Design System

The project uses a consistent design token system documented in [style-guide.md](style-guide.md):

- **Color Palette:** Dark purple (`#1a0a2e`), Oxford blue (`#0d1240`), Purple accent (`#7B2FFF`), gradient overlays
- **Typography:** Oxanium (headings, gaming aesthetic) + Work Sans (body text)
- **Spacing:** 60px section spacing, responsive padding
- **Effects:** Clip-path polygons, gradient borders, button ripples, scroll-reveal animations
- **Theme:** Dark esports aesthetic with purple/blue gradient accents

---

## 📝 Credits & License

### Credits

- **Original Template:** [Unigine](https://github.com/codewithsadee/unigine) by [codewithsadee](https://github.com/codewithsadee) — the HTML/CSS foundation was adapted and heavily extended
- **Tournament Organizer:** The Broken Empire / Babuntoo
- **Backend:** [Supabase](https://supabase.com) — open-source Firebase alternative
- **Icons:** [Ionicons](https://ionic.io/ionicons) by Ionic
- **Fonts:** [Google Fonts](https://fonts.google.com) — Oxanium & Work Sans

### License

This project is licensed under the **MIT License** — see the [LICENSE](LICENSE) file for details.

```
MIT License — Copyright (c) 2022 Sadee
```

---

<div align="center">
  <p>Made with ❤️ for the CODM competitive community</p>
  <p><strong>© 2026 The Broken Empire. All Rights Reserved.</strong></p>
</div>
