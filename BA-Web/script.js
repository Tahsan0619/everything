(() => {
    'use strict';

    // ─── PRELOADER ───────────────────────────────────────────────
    window.addEventListener('load', () => {
        setTimeout(() => {
            document.getElementById('preloader').classList.add('hidden');
        }, 800);
    });

    // ─── YEAR ────────────────────────────────────────────────────
    document.getElementById('year').textContent = new Date().getFullYear();

    // ─── TYPED TEXT EFFECT ────────────────────────────────────────
    const prefersReducedMotion = window.matchMedia('(prefers-reduced-motion: reduce)').matches;
    const words = ['Experiences', 'Products', 'Solutions', 'Dreams'];
    const typedEl = document.getElementById('heroTyped');

    if (prefersReducedMotion) {
        // Static text for reduced motion preference
        typedEl.textContent = words[0];
    } else {
        let wordIndex = 0, charIndex = 0, isDeleting = false;

        function typeEffect() {
            const current = words[wordIndex];
            if (isDeleting) {
                typedEl.textContent = current.substring(0, charIndex--);
            } else {
                typedEl.textContent = current.substring(0, charIndex++);
            }

            let delay = isDeleting ? 50 : 120;

            if (!isDeleting && charIndex === current.length + 1) {
                delay = 2000;
                isDeleting = true;
            } else if (isDeleting && charIndex < 0) {
                isDeleting = false;
                wordIndex = (wordIndex + 1) % words.length;
                delay = 500;
            }
            setTimeout(typeEffect, delay);
        }
        typeEffect();
    }

    // ─── NAVBAR SCROLL ───────────────────────────────────────────
    const navbar = document.getElementById('navbar');
    window.addEventListener('scroll', () => {
        if (window.scrollY > 50) {
            navbar.classList.add('nav-scrolled');
        } else {
            navbar.classList.remove('nav-scrolled');
        }
    });

    // ─── SCROLL PROGRESS ─────────────────────────────────────────
    window.addEventListener('scroll', () => {
        const scrollTop = window.scrollY;
        const docHeight = document.documentElement.scrollHeight - window.innerHeight;
        const progress = (scrollTop / docHeight) * 100;
        document.getElementById('scrollProgress').style.width = progress + '%';
    });

    // ─── MOBILE MENU ─────────────────────────────────────────────
    const menuToggle = document.getElementById('menuToggle');
    const mobileMenu = document.getElementById('mobileMenu');

    menuToggle.addEventListener('click', () => {
        menuToggle.classList.toggle('open');
        const isOpen = menuToggle.classList.contains('open');
        menuToggle.setAttribute('aria-expanded', isOpen);
        if (mobileMenu.style.height === '0px' || !mobileMenu.style.height) {
            mobileMenu.style.height = mobileMenu.scrollHeight + 'px';
        } else {
            mobileMenu.style.height = '0px';
        }
    });

    document.querySelectorAll('.mobile-link').forEach(link => {
        link.addEventListener('click', () => {
            menuToggle.classList.remove('open');
            mobileMenu.style.height = '0px';
        });
    });

    // ─── SCROLL REVEAL ───────────────────────────────────────────
    const revealElements = document.querySelectorAll('.reveal, .reveal-left, .reveal-right, .reveal-scale');
    const observer = new IntersectionObserver((entries) => {
        entries.forEach(entry => {
            if (entry.isIntersecting) {
                entry.target.classList.add('active');
            }
        });
    }, { threshold: 0.1, rootMargin: '0px 0px -50px 0px' });

    revealElements.forEach(el => observer.observe(el));

    // ─── STAT COUNTER ────────────────────────────────────────────
    const statNumbers = document.querySelectorAll('.stat-number');
    const statsObserver = new IntersectionObserver((entries) => {
        entries.forEach(entry => {
            if (entry.isIntersecting) {
                const el = entry.target;
                const target = parseInt(el.getAttribute('data-count'));
                const prefix = el.getAttribute('data-prefix') || '';
                let current = 0;
                const increment = target / 50;
                const timer = setInterval(() => {
                    current += increment;
                    if (current >= target) {
                        el.textContent = prefix + target.toLocaleString() + '+';
                        clearInterval(timer);
                    } else {
                        el.textContent = prefix + Math.floor(current).toLocaleString() + '+';
                    }
                }, 30);
                statsObserver.unobserve(el);
            }
        });
    }, { threshold: 0.5 });

    statNumbers.forEach(el => statsObserver.observe(el));

    // ─── SMOOTH SCROLL ───────────────────────────────────────────
    document.querySelectorAll('a[href^="#"]').forEach(anchor => {
        anchor.addEventListener('click', function (e) {
            e.preventDefault();
            const target = document.querySelector(this.getAttribute('href'));
            if (target) {
                target.scrollIntoView({ behavior: 'smooth', block: 'start' });
            }
        });
    });

    // ─── CONTACT FORM → WHATSAPP ───────────────────────────────
    document.getElementById('contactForm').addEventListener('submit', function(e) {
        e.preventDefault();

        const name = document.getElementById('contactName').value.trim();
        const email = document.getElementById('contactEmail').value.trim();
        const serviceEl = document.getElementById('contactService');
        const service = serviceEl.options[serviceEl.selectedIndex].text;
        const details = document.getElementById('contactDetails').value.trim();

        if (!name || !email || !details) {
            alert('Please fill in your name, email, and project details.');
            return;
        }

        // Build a clean formatted message
        const message =
            `� *New Project Inquiry*\n` +
            `*BabunToo Academy*\n\n` +
            `👤 *Name:* ${name}\n` +
            `📧 *Email:* ${email}\n` +
            `🛠️ *Service:* ${service}\n\n` +
            `📝 *Project Details:*\n${details}`;

        const phone = '8801402061830';
        const url = `https://wa.me/${phone}?text=${encodeURIComponent(message)}`;

        const btn = document.getElementById('contactSubmit');
        const originalHTML = btn.innerHTML;

        // Disable button and show loading state
        btn.disabled = true;
        btn.setAttribute('aria-busy', 'true');
        btn.innerHTML = '<span class="relative z-10 flex items-center justify-center gap-2"><i class="fa-solid fa-spinner fa-spin" aria-hidden="true"></i> Sending...</span>';

        window.open(url, '_blank');

        // Show success then reset
        btn.innerHTML = '<span class="relative z-10 flex items-center justify-center gap-2"><i class="fa-brands fa-whatsapp" aria-hidden="true"></i> Opening WhatsApp...</span>';
        btn.style.background = '#25D366';

        setTimeout(() => {
            btn.innerHTML = originalHTML;
            btn.style.background = '';
            btn.disabled = false;
            btn.removeAttribute('aria-busy');
            this.reset();
        }, 3000);
    });

    // ─── MAGNETIC EFFECT ON BUTTONS ──────────────────────────────
    document.querySelectorAll('.magnetic-btn').forEach(btn => {
        btn.addEventListener('mousemove', (e) => {
            const rect = btn.getBoundingClientRect();
            const x = e.clientX - rect.left - rect.width / 2;
            const y = e.clientY - rect.top - rect.height / 2;
            btn.style.transform = `translate(${x * 0.2}px, ${y * 0.2}px)`;
        });
        btn.addEventListener('mouseleave', () => {
            btn.style.transform = '';
        });
    });

    // ─── ACTIVE NAV LINK HIGHLIGHT ───────────────────────────────
    const sections = document.querySelectorAll('section[id]');
    window.addEventListener('scroll', () => {
        let current = '';
        sections.forEach(section => {
            const top = section.offsetTop - 200;
            if (window.scrollY >= top) {
                current = section.getAttribute('id');
            }
        });
        document.querySelectorAll('.nav-link').forEach(link => {
            link.style.color = '';
            link.style.backgroundColor = '';
            if (link.getAttribute('href') === '#' + current) {
                link.style.color = '#1d4ed8';
                link.style.backgroundColor = '#eff6ff';
            }
        });
    });

    // ═══════════════════════════════════════════════════════════════
    //  PROJECT DETAILS DATA
    // ═══════════════════════════════════════════════════════════════
    const projectData = {
        'babuntoo-academy': {
            title: 'BabunToo Academy',
            subtitle: 'AI-Powered Education Platform',
            accent: '#1d4ed8',
            icon: 'fa-solid fa-robot',
            tags: ['Flutter', 'Dart', 'Supabase', 'RAG Pipeline', 'pgvector', 'Groq AI', 'Edge Functions'],
            overview: 'BabunToo Academy is a production-grade Flutter application featuring 10 AI-powered education tools built on a custom RAG (Retrieval-Augmented Generation) pipeline. It uses a vector database (pgvector) and a dynamic memory system so the AI remembers past interactions and delivers increasingly personalized results. Everything is bilingual (English & Bangla).',
            highlights: [
                { label: 'AI Tools', value: '10' },
                { label: 'Languages', value: 'EN + BN' },
                { label: 'Backend', value: 'Supabase + Edge' },
                { label: 'AI Engine', value: 'Groq + RAG' }
            ],
            features: [
                'Custom RAG pipeline with pgvector for semantic search across all content',
                'Dynamic memory system that personalizes AI responses over time',
                'Bilingual support (English & Bangla) across all 10 tools',
                'Edge functions for serverless AI processing at low latency',
                'Role-based access for students and teachers',
                'Offline-first architecture with Supabase real-time sync'
            ],
            tools: [
                { name: 'AI Lesson Planner', desc: 'Generates structured lesson plans for any topic and grade level. Teachers input subject, duration, and learning objectives; the AI produces a full lesson breakdown with activities, assessments, and resources. Uses RAG to pull from past lesson patterns.', client: 'Teachers & Educators' },
                { name: 'Script Generator', desc: 'Creates presentation scripts, lecture outlines, and speaking notes from minimal input. Supports both formal academic scripts and conversational teaching styles. Bilingual output with tone control.', client: 'Teachers & Presenters' },
                { name: 'Rubric Builder', desc: 'Automatically generates detailed assessment rubrics with criteria, point scales, and performance descriptors. Aligned to Bloom\'s Taxonomy levels. Customizable for any subject or assignment type.', client: 'Teachers & Administrators' },
                { name: 'Question Paper Generator', desc: 'Builds complete exam papers with MCQs, short answers, and essay questions. Supports difficulty grading, topic distribution, and automatic mark allocation. Can generate multiple variants of the same exam.', client: 'Teachers & Exam Boards' },
                { name: 'Bloom\'s Taxonomy Analyzer', desc: 'Analyzes any educational content, question, or learning objective and classifies it across Bloom\'s 6 cognitive levels (Remember → Create). Provides suggestions to elevate lower-order questions to higher-order thinking.', client: 'Curriculum Designers & Teachers' },
                { name: 'Smart Notes', desc: 'Summarizes lectures, textbook chapters, or any educational content into structured, easy-to-review notes. Supports key-point extraction, concept mapping, and spaced repetition scheduling. Memory-aware for personalized summaries.', client: 'Students' },
                { name: 'AI Study Planner', desc: 'Creates personalized study schedules based on exam dates, subject difficulty, and available time. Adapts dynamically as the student progresses. Integrates with the memory system to prioritize weak areas.', client: 'Students' },
                { name: 'Active Recall Tool', desc: 'Generates flashcard-style questions from any study material using AI. Implements spaced repetition algorithms. Tracks which concepts the student struggles with and resurfaces them at optimal intervals.', client: 'Students' },
                { name: 'Reverse Learning', desc: 'Flips the learning model: gives students the answer first and challenges them to construct the question or explain the reasoning. Builds deeper understanding through backward reasoning and metacognition.', client: 'Students & Advanced Learners' },
                { name: 'Coding Playground', desc: 'An integrated code editor with AI-assisted learning. Students write code, get real-time AI feedback, hints, and explanations. Supports multiple languages with syntax highlighting and error explanations in plain language.', client: 'Programming Students' }
            ]
        },
        'wiser': {
            title: 'Wiser LMS Platform',
            subtitle: 'Full-Stack Learning Management System',
            accent: '#1d4ed8',
            icon: 'fa-solid fa-graduation-cap',
            tags: ['HTML/CSS/JS', 'Supabase', 'PostgreSQL', 'OpenAI GPT-4o', 'Bunny.net', 'Zero Frameworks'],
            overview: 'Wiser is a comprehensive 50-page Learning Management System with separate portals for students, teachers, and administrators. Built entirely without frontend frameworks (pure HTML/CSS/JS), it features AI-powered course generation, video streaming via Bunny.net CDN, real-time notifications, and a 76-table PostgreSQL database schema on Supabase.',
            highlights: [
                { label: 'Pages', value: '50' },
                { label: 'DB Tables', value: '76' },
                { label: 'Portals', value: '3 (S/T/A)' },
                { label: 'AI Model', value: 'GPT-4o' }
            ],
            features: [
                '50 fully responsive pages across 3 portals (Student, Teacher, Admin)',
                '76-table PostgreSQL database with row-level security policies',
                'AI-powered course content generation using OpenAI GPT-4o',
                'Video streaming and management via Bunny.net CDN',
                'Real-time notifications with Supabase Realtime channels',
                'Payment integration, enrollment management, and analytics dashboards',
                'Certificate generation with custom templates',
                'Discussion forums, assignment submission, and grading workflows',
                'Built entirely without frontend frameworks for maximum performance',
                'Admin dashboard with revenue analytics, user management, and moderation tools'
            ]
        },
        'novasprite': {
            title: 'NovaSprite Engine',
            subtitle: 'Custom Visual Novel Game Engine',
            accent: '#1d4ed8',
            icon: 'fa-solid fa-wand-magic-sparkles',
            tags: ['Flutter', 'Dart', 'Custom Engine', 'YAML DSL', 'NovaScript', '6 Platforms'],
            overview: 'NovaSprite is a fully custom visual novel game engine built from scratch in Flutter. It features a proprietary scripting language called NovaScript (YAML-based DSL), a drag-and-drop editor, an animation engine with 8 easing functions, NVL mode, CG gallery, rich text formatting, and cross-platform deployment to 6 platforms.',
            highlights: [
                { label: 'Platforms', value: '6' },
                { label: 'Easing Functions', value: '8' },
                { label: 'Scripting', value: 'NovaScript' },
                { label: 'Type', value: 'Custom Engine' }
            ],
            features: [
                'Proprietary YAML-based scripting language (NovaScript) for story authoring',
                'Drag-and-drop visual editor for non-programmers',
                'Animation engine with 8 easing functions and sprite manipulation',
                'NVL (Novel) mode and ADV (Adventure) mode support',
                'CG Gallery, save/load system, and chapter management',
                'Rich text formatting with inline styling and effects',
                'Cross-platform deployment: Android, iOS, Web, Windows, macOS, Linux',
                'Custom asset pipeline with texture atlasing and lazy loading',
                'Branching dialogue with conditional logic and variable tracking',
                'Audio engine with BGM, SFX, and voice playback support'
            ]
        },
        'bonhisikha': {
            title: 'Bonhisikha',
            subtitle: 'AI-Driven Awareness Game for BRAC RHRN',
            accent: '#1d4ed8',
            icon: 'fa-solid fa-fire-flame-curved',
            tags: ['Flutter', 'Custom Engine', 'AI-Driven', 'BRAC RHRN', 'Gamification', 'Social Impact'],
            overview: 'Bonhisikha is the first AI-driven Flutter game, built in collaboration with BRAC\'s RHRN (Realising Human Rights of the Marginalised) wing. It uses a custom visual novel engine to create a gamified survey and awareness tool. Players navigate through narrative scenarios about social issues, and their choices generate real survey data while educating them on important topics.',
            highlights: [
                { label: 'Client', value: 'BRAC RHRN' },
                { label: 'Type', value: 'AI + Game' },
                { label: 'Impact', value: 'Social Awareness' },
                { label: 'Engine', value: 'Custom Built' }
            ],
            features: [
                'Built for BRAC RHRN, one of Bangladesh\'s largest NGO wings',
                'Gamified survey system disguised as an interactive visual novel',
                'AI-driven narrative branching based on player responses',
                'Real-time survey data collection from gameplay choices',
                'Custom visual novel engine with character animations and scene transitions',
                'Awareness content on health, rights, and social issues',
                'Pioneered the gamification-for-social-impact approach in Bangladesh',
                'Culturally localized with Bangla language support'
            ]
        },
        'smarthub': {
            title: 'SmartHub',
            subtitle: 'Multi-Role Student Marketplace',
            accent: '#1d4ed8',
            icon: 'fa-solid fa-building',
            tags: ['Flutter', 'Supabase', 'Multi-Role', 'Real-time', 'NID Verification'],
            overview: 'SmartHub is a student accommodation and services marketplace with 4 distinct user roles. It features real-time booking management, analytics dashboards for providers, NID-based identity verification, and a full review/rating system. Both mobile app and web admin panel.',
            highlights: [
                { label: 'User Roles', value: '4' },
                { label: 'Platform', value: 'App + Web' },
                { label: 'Auth', value: 'NID Verified' },
                { label: 'Data', value: 'Real-time' }
            ],
            features: [
                '4 user roles: Student, Provider, Admin, Moderator',
                'Real-time booking system with availability calendar',
                'NID (National ID) verification for trusted profiles',
                'Analytics dashboard for service providers',
                'Review and rating system with photo uploads',
                'Push notifications for booking updates',
                'Search with filters (price, location, amenities, ratings)',
                'Admin moderation panel for content and disputes'
            ]
        },
        'mindtrack': {
            title: 'MindTrack',
            subtitle: 'AI Cognitive Development Assessment',
            accent: '#1d4ed8',
            icon: 'fa-solid fa-brain',
            tags: ['Flutter', 'Groq LLM', 'Piaget\'s Theory', 'Multi-Role', 'Assessment'],
            overview: 'MindTrack evaluates children\'s cognitive development stages using Jean Piaget\'s developmental theory, powered by Groq LLM for AI-driven assessments. It provides role-based flows for parents, teachers, and students, with detailed developmental reports and recommendations.',
            highlights: [
                { label: 'Framework', value: 'Piaget\'s Theory' },
                { label: 'AI', value: 'Groq LLM' },
                { label: 'Roles', value: '3 (P/T/S)' },
                { label: 'Output', value: 'Reports' }
            ],
            features: [
                'AI assessments based on Piaget\'s 4 cognitive stages',
                'Groq LLM integration for intelligent question generation',
                'Role-based dashboards for parents, teachers, and students',
                'Detailed developmental stage reports with visualizations',
                'Progress tracking over time with milestone markers',
                'Age-appropriate assessment activities and games',
                'Recommendations for cognitive development activities',
                'Secure data handling for child information'
            ]
        },
        'smartroutine': {
            title: 'SmartRoutine',
            subtitle: 'EdTE Department Class Scheduler',
            accent: '#1d4ed8',
            icon: 'fa-solid fa-calendar-days',
            tags: ['Flutter', 'Offline-First', 'PDF Export', 'EdTE', 'UFT Bangladesh'],
            overview: 'SmartRoutine is a class schedule management app built specifically for the Education Technology (EdTE) department at UFT Bangladesh. It features separate portals for students and teachers, offline support, PDF export of timetables, and color-coded class visualization.',
            highlights: [
                { label: 'Client', value: 'UFT Bangladesh' },
                { label: 'Dept', value: 'EdTE' },
                { label: 'Export', value: 'PDF' },
                { label: 'Mode', value: 'Offline-First' }
            ],
            features: [
                'Built for Education Technology department at UFT Bangladesh',
                'Separate Student and Teacher portals',
                'Color-coded timetable visualization',
                'PDF export for printing and sharing',
                'Offline-first architecture with local storage',
                'Push notification reminders for upcoming classes',
                'Semester-based schedule management',
                'Room and faculty conflict detection'
            ]
        },
        'codm': {
            title: 'CODM Champions League',
            subtitle: 'Esports Tournament Platform',
            accent: '#1d4ed8',
            icon: 'fa-solid fa-trophy',
            tags: ['HTML/CSS/JS', 'Supabase', 'Real-time', 'Tournament', 'Esports'],
            overview: 'A full esports tournament website built for Call of Duty: Mobile competitive events. Features real-time scoreboard updates, team registration and management, bracket generation, match scheduling, and an admin panel for tournament organizers.',
            highlights: [
                { label: 'Game', value: 'CODM' },
                { label: 'Type', value: 'Esports' },
                { label: 'Scores', value: 'Real-time' },
                { label: 'Backend', value: 'Supabase' }
            ],
            features: [
                'Real-time scoreboard with live match updates',
                'Team registration with player roster management',
                'Automatic bracket generation (single/double elimination)',
                'Match scheduling with timezone support',
                'Admin panel for tournament organizers',
                'Player statistics and leaderboard tracking',
                'Discord webhook integration for match notifications',
                'Responsive design optimized for mobile viewing during matches'
            ]
        },
        'ai-tools': {
            title: '10 AI Education Tools',
            subtitle: 'The Complete BabunToo Academy AI Suite',
            accent: '#1d4ed8',
            icon: 'fa-solid fa-microchip',
            tags: ['RAG Pipeline', 'pgvector', 'Groq AI', 'Dynamic Memory', 'Bilingual', 'Edge Functions'],
            overview: 'The backbone of BabunToo Academy: 10 specialized AI tools, each designed for a specific education workflow. Built on a unified RAG pipeline with vector search (pgvector), dynamic memory that learns from every interaction, and bilingual support (English & Bangla). Every tool is powered by Groq AI through Supabase Edge Functions.',
            highlights: [
                { label: 'Tools', value: '10' },
                { label: 'Pipeline', value: 'RAG + pgvector' },
                { label: 'Memory', value: 'Dynamic' },
                { label: 'Languages', value: 'EN + BN' }
            ],
            toolsDetailed: [
                { name: '1. AI Lesson Planner', desc: 'Input subject, grade, and duration. Get a structured lesson plan with activities, assessments, timings, and resource links. RAG-enhanced with patterns from thousands of lesson structures.', client: 'Teachers & Educators', icon: 'fa-solid fa-chalkboard-user' },
                { name: '2. Script Generator', desc: 'Generate presentation scripts, lecture outlines, and speaking notes. Supports formal academic and conversational styles. Tone and complexity controls with bilingual output.', client: 'Teachers & Presenters', icon: 'fa-solid fa-file-lines' },
                { name: '3. Rubric Builder', desc: 'Auto-generate assessment rubrics with criteria, point scales, and descriptors aligned to Bloom\'s Taxonomy. Fully customizable per subject and assignment type.', client: 'Teachers & Administrators', icon: 'fa-solid fa-table-cells' },
                { name: '4. Question Paper Generator', desc: 'Build complete exams with MCQs, short answers, and essays. Difficulty grading, topic weighting, auto mark allocation. Generates multiple variants of the same paper.', client: 'Teachers & Exam Boards', icon: 'fa-solid fa-file-circle-question' },
                { name: '5. Bloom\'s Taxonomy Analyzer', desc: 'Classify any content across Bloom\'s 6 cognitive levels. Get suggestions to elevate lower-order questions to higher-order thinking. Visual distribution charts included.', client: 'Curriculum Designers', icon: 'fa-solid fa-layer-group' },
                { name: '6. Smart Notes', desc: 'Summarize lectures, chapters, or content into structured notes. Key-point extraction, concept mapping, and spaced repetition scheduling. Memory-aware for personalized summaries.', client: 'Students', icon: 'fa-solid fa-note-sticky' },
                { name: '7. AI Study Planner', desc: 'Personalized study schedules based on exam dates, difficulty, and free time. Dynamically adapts as progress is made. Prioritizes weak areas using the memory system.', client: 'Students', icon: 'fa-solid fa-calendar-check' },
                { name: '8. Active Recall Tool', desc: 'AI-generated flashcards from any material with spaced repetition. Tracks struggle concepts and resurfaces them at optimal intervals for maximum retention.', client: 'Students', icon: 'fa-solid fa-bolt' },
                { name: '9. Reverse Learning', desc: 'Gives the answer first, challenges students to construct the question or explain reasoning. Builds deep understanding through backward reasoning and metacognition.', client: 'Advanced Learners', icon: 'fa-solid fa-rotate-left' },
                { name: '10. Coding Playground', desc: 'Integrated code editor with real-time AI feedback, hints, and plain-language error explanations. Multi-language support with syntax highlighting.', client: 'Programming Students', icon: 'fa-solid fa-code' }
            ]
        }
    };

    // ═══════════════════════════════════════════════════════════════
    //  MODAL SYSTEM
    // ═══════════════════════════════════════════════════════════════
    const modal = document.getElementById('projectModal');
    const modalBody = document.getElementById('modalBody');
    const modalClose = document.getElementById('modalClose');
    const modalBackdrop = document.getElementById('modalBackdrop');
    const modalAccent = document.getElementById('modalAccent');

    function openProjectModal(projectKey) {
        const data = projectData[projectKey];
        if (!data) return;

        modalAccent.style.background = 'linear-gradient(90deg, #1d4ed8, #0ea5e9)';

        let html = '';

        // Header
        html += `<div class="flex items-start gap-4 mb-6">
            <div class="w-14 h-14 rounded-2xl flex items-center justify-center flex-shrink-0" style="background: ${data.accent}15; border: 1px solid ${data.accent}30;">
                <i class="${data.icon} text-2xl" style="color: ${data.accent};"></i>
            </div>
            <div class="flex-1 min-w-0">
                <h2 class="font-display font-bold text-2xl sm:text-3xl leading-tight" style="color: #0f172a;">${data.title}</h2>
                <p class="text-sm mt-1" style="color: ${data.accent};">${data.subtitle}</p>
            </div>
        </div>`;

        // Tags
        html += `<div class="flex flex-wrap gap-2 mb-6">`;
        data.tags.forEach(tag => {
            html += `<span class="modal-tag" style="background: ${data.accent}10; border: 1px solid ${data.accent}25; color: ${data.accent};">${tag}</span>`;
        });
        html += `</div>`;

        // Overview
        html += `<p class="text-[#4b5563] text-sm sm:text-base leading-relaxed mb-8">${data.overview}</p>`;

        // Highlights grid
        if (data.highlights && data.highlights.length) {
            html += `<div class="grid grid-cols-2 sm:grid-cols-4 gap-3 mb-8">`;
            data.highlights.forEach(h => {
                html += `<div class="text-center p-3 rounded-xl" style="background: ${data.accent}08; border: 1px solid ${data.accent}15;">
                    <p class="font-display font-bold text-lg sm:text-xl" style="color: ${data.accent};">${h.value}</p>
                    <p class="text-[#6b7280] text-[10px] sm:text-xs font-mono mt-1">${h.label}</p>
                </div>`;
            });
            html += `</div>`;
        }

        // Features list
        if (data.features && data.features.length) {
            html += `<div class="mb-8">
                <p class="modal-section-title" style="color: ${data.accent};">Key Features</p>
                <div class="space-y-2">`;
            data.features.forEach(f => {
                html += `<div class="flex items-start gap-3 text-sm text-[#4b5563]">
                    <i class="fa-solid fa-check mt-1 text-[10px] flex-shrink-0" style="color: ${data.accent};"></i>
                    <span>${f}</span>
                </div>`;
            });
            html += `</div></div>`;
        }

        // 10 AI Tools detailed cards (only for babuntoo-academy and ai-tools)
        const toolsList = data.tools || data.toolsDetailed;
        if (toolsList && toolsList.length) {
            html += `<div class="mb-4">
                <p class="modal-section-title" style="color: ${data.accent};">${data.toolsDetailed ? 'All 10 AI Tools' : 'AI Tools Suite'}</p>
                <div class="space-y-3">`;
            toolsList.forEach(tool => {
                const iconHtml = tool.icon ? `<i class="${tool.icon} text-sm flex-shrink-0" style="color: ${data.accent};"></i>` : '';
                html += `<div class="modal-tool-card">
                    <div class="flex items-center gap-2 mb-2">
                        ${iconHtml}
                        <h4 class="font-display font-semibold text-sm" style="color: #0f172a;">${tool.name}</h4>
                    </div>
                    <p class="text-[#6b7280] text-xs leading-relaxed mb-2">${tool.desc}</p>
                    <div class="flex items-center gap-1.5">
                        <i class="fa-solid fa-user text-[9px]" style="color: ${data.accent}40;"></i>
                        <span class="text-[10px] font-mono" style="color: ${data.accent};">${tool.client}</span>
                    </div>
                </div>`;
            });
            html += `</div></div>`;
        }

        modalBody.innerHTML = html;

        // Show modal
        modal.classList.remove('hidden');
        requestAnimationFrame(() => {
            modal.classList.add('show');
            document.body.classList.add('modal-open');
        });
    }

    function closeProjectModal() {
        modal.classList.remove('show');
        document.body.classList.remove('modal-open');
        setTimeout(() => {
            modal.classList.add('hidden');
            modalBody.innerHTML = '';
        }, 400);
    }

    // Bind click to all project cards
    document.querySelectorAll('.project-card[data-project]').forEach(card => {
        card.addEventListener('click', () => {
            openProjectModal(card.getAttribute('data-project'));
        });
    });

    // Close handlers
    modalClose.addEventListener('click', closeProjectModal);
    modalBackdrop.addEventListener('click', closeProjectModal);
    document.addEventListener('keydown', (e) => {
        if (e.key === 'Escape') {
            if (!cvModal.classList.contains('hidden')) {
                closeCvModal();
            } else if (!modal.classList.contains('hidden')) {
                closeProjectModal();
            }
        }
    });

    // ═══════════════════════════════════════════════════════════════
    //  CV VIEWER SYSTEM
    // ═══════════════════════════════════════════════════════════════
    const cvModal = document.getElementById('cvModal');
    const cvFrame = document.getElementById('cvFrame');
    const cvBackdrop = document.getElementById('cvBackdrop');
    const cvCloseBtn = document.getElementById('cvClose');
    const cvZoomIn = document.getElementById('cvZoomIn');
    const cvZoomOut = document.getElementById('cvZoomOut');
    const cvZoomReset = document.getElementById('cvZoomReset');
    const cvZoomLevel = document.getElementById('cvZoomLevel');
    const cvModalTitle = document.getElementById('cvModalTitle');
    let currentZoom = 100;

    function openCvModal(cvPath, name) {
        // Set title
        cvModalTitle.textContent = name + ' - CV';
        // Load PDF with toolbar disabled to prevent download
        cvFrame.src = cvPath + '#toolbar=0&navpanes=0&scrollbar=1';
        // Reset zoom
        currentZoom = 100;
        cvZoomLevel.textContent = '100%';
        cvFrame.style.transform = '';
        cvFrame.style.transformOrigin = 'top left';
        // Show modal
        cvModal.classList.remove('hidden');
        requestAnimationFrame(() => {
            cvModal.classList.add('show');
            document.body.classList.add('modal-open');
        });
    }

    function closeCvModal() {
        cvModal.classList.remove('show');
        document.body.classList.remove('modal-open');
        setTimeout(() => {
            cvModal.classList.add('hidden');
            cvFrame.src = '';
        }, 300);
    }

    function setCvZoom(level) {
        currentZoom = Math.min(300, Math.max(50, level));
        cvZoomLevel.textContent = currentZoom + '%';
        const scale = currentZoom / 100;
        cvFrame.style.transform = 'scale(' + scale + ')';
        cvFrame.style.width = (100 / scale) + '%';
        cvFrame.style.height = (100 / scale) + '%';
    }

    cvZoomIn.addEventListener('click', () => setCvZoom(currentZoom + 25));
    cvZoomOut.addEventListener('click', () => setCvZoom(currentZoom - 25));
    cvZoomReset.addEventListener('click', () => {
        currentZoom = 100;
        cvZoomLevel.textContent = '100%';
        cvFrame.style.transform = '';
        cvFrame.style.width = '';
        cvFrame.style.height = '';
    });

    // Bind View CV buttons
    document.querySelectorAll('.cv-view-btn[data-cv]').forEach(btn => {
        btn.addEventListener('click', (e) => {
            e.stopPropagation();
            openCvModal(btn.getAttribute('data-cv'), btn.getAttribute('data-name'));
        });
    });

    // Close handlers for CV modal
    cvCloseBtn.addEventListener('click', closeCvModal);
    cvBackdrop.addEventListener('click', closeCvModal);

})();
