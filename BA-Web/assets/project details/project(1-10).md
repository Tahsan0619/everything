# BabunToo Academy — AI-Powered Education Platform

> A production-grade Flutter application featuring **10 intelligent AI tools** built on top of a custom **RAG pipeline**, **vector database**, and **dynamic memory system**. Designed for teachers and students in the Bangladeshi education system with full English/Bangla bilingual support.

---

## Tech Stack at a Glance

| Layer | Technology |
|---|---|
| **Frontend** | Flutter (Dart) — Android, iOS, Web |
| **LLM Providers** | Groq (LLaMA 3.3 70B), OpenAI (GPT-4o-mini) — dual fallback |
| **Vector Database** | Supabase + pgvector (384-dim embeddings, IVFFlat index) |
| **Embedding Model** | all-MiniLM-L6-v2 (HuggingFace) via Supabase Edge Functions |
| **RAG Pipeline** | Custom-built — chunking, deduplication, hybrid search (vector + keyword) |
| **Memory System** | Dynamic long-term user memory with categories, confidence scoring & TTL |
| **Conversation History** | Per-tool session tracking with context window compression |
| **Backend** | Supabase (Auth, PostgreSQL, Row-Level Security, Edge Functions) |
| **Security** | API keys server-side only; JWT-based auth; RLS on every table |
| **Export** | PDF generation, sharing, and local storage |

---

## Architecture Overview

```
┌─────────────────────────────────────────────────────────┐
│                    Flutter App (UI)                      │
│         10 AI Tools  ·  Bilingual  ·  PDF Export         │
└──────────────┬──────────────────────────┬───────────────┘
               │                          │
        ┌──────▼──────┐          ┌────────▼────────┐
        │  RAG Mixin  │          │  AI Client Svc  │
        │ (drop-in)   │          │ (centralized)   │
        └──────┬──────┘          └────────┬────────┘
               │                          │
      ┌────────▼──────────────────────────▼────────┐
      │          Supabase Edge Functions            │
      │   ai-rag-query  ·  ai-embed  ·  ai-proxy   │
      └──────┬──────────────┬──────────────┬───────┘
             │              │              │
     ┌───────▼───┐   ┌─────▼─────┐  ┌─────▼──────┐
     │  pgvector  │   │  Memory   │  │  History   │
     │  384-dim   │   │  10 cats  │  │  Sessions  │
     │  IVFFlat   │   │  w/ TTL   │  │  Summaries │
     └───────────┘   └───────────┘  └────────────┘
```

Every AI tool in this app follows the same intelligent pipeline:

1. **User prompt** enters the system
2. **RAG Service** retrieves the most relevant document chunks from the vector database using cosine similarity search
3. **Memory Service** injects the user's long-term preferences, strengths, weaknesses, and goals
4. **Conversation Service** appends recent chat history for multi-turn context
5. **LLM** (Groq/OpenAI) generates a personalized response
6. **Auto-ingest** — the generated content is automatically chunked and stored back into the vector DB for future retrieval
7. **Memory extraction** — new facts about the user are automatically extracted and saved

---

## Feature 1 — Lesson Plan Generator

### What It Does
Generates complete, classroom-ready lesson plans tailored to any subject, grade level, and duration. Teachers input their topic, education level, learning objectives, and preferred pedagogical approach — the AI produces a structured lesson plan with hooks, teaching activities, assessments, and reflection prompts.

### How It Works Under the Hood

| Component | Details |
|---|---|
| **RAG** | Searches the vector DB for previously generated lesson plans, curriculum documents, and notes on the same subject/topic. Relevant chunks are injected into the LLM context so the AI builds on existing knowledge rather than starting from scratch. |
| **Vector DB** | Supabase pgvector with 384-dimensional embeddings (all-MiniLM-L6-v2). Uses cosine similarity with a 0.5 threshold. Every generated lesson plan is auto-ingested back as chunked documents for future retrieval. |
| **Memory** | Reads the teacher's long-term memory — preferred language (English/Bangla), teaching style, class size, previously used approaches. Personalizes output accordingly. |
| **Conversation** | Tracks the lesson plan generation session. If the teacher refines or asks follow-ups, full context is preserved. |
| **LLM** | Groq LLaMA 3.3 70B (primary) with OpenAI GPT-4o-mini fallback. Temperature: 0.7 for creative yet structured output. |
| **Output** | Structured JSON parsed into UI cards — objectives, hook, teaching steps, practice, assessment, reflection. Exportable as PDF. |

### Key Highlights
- Bilingual generation (English & Bangla)
- Subject-aware prompts covering 20+ academic subjects
- Pedagogical approach selection (Inquiry-Based, Project-Based, Flipped Classroom, etc.)
- Education level support from Primary to University (with year selection)
- Auto-saves to local storage and Supabase for history

---

## Feature 2 — Script Generator

### What It Does
Creates a full, ready-to-speak classroom teaching script — complete with teacher dialogue, student prompts, differentiation paths, SEL (Social-Emotional Learning) elements, timing cues, and multimedia suggestions. Think of it as a complete "screenplay" for a lesson.

### How It Works Under the Hood

| Component | Details |
|---|---|
| **RAG** | Pulls relevant lesson plans, past teaching scripts, and uploaded curriculum documents via the `RagEnhancedMixin`. This grounds the script in the teacher's own previously created materials. |
| **Vector DB** | Same pgvector pipeline. Scripts are auto-ingested as `teaching_script` source type. Hybrid search (70% vector + 30% keyword) ensures concept-level and term-level matches. |
| **Memory** | Reads teacher preferences — tone (friendly, academic, primary-level), whether to include SEL, common student misconceptions the teacher has flagged before. |
| **Conversation** | Each script generation session is tracked. Teachers can iteratively refine: "Make the hook more engaging" or "Add more differentiation for struggling students." |
| **LLM** | Groq LLaMA 3.3 70B with structured prompting using tagged dialogue format: `[Teacher]`, `[StudentPrompt]`, `[Check]`, `[SEL-Empathy]`, `[Basic]`, `[Challenge]`, `[Visual]`, `[Activity]`, `[Timing]`. |
| **Output** | Rich tagged script with color-coded sections in the UI. Enhanced version supports multi-shot prompting with few-shot examples. PDF export with professional formatting. |

### Key Highlights
- Tagged dialogue system for easy classroom follow-along
- Built-in differentiation (Basic / Support / Challenge paths)
- SEL integration (empathy, emotional check-ins, reflection prompts)
- Timing annotations per section
- Activity and visual suggestions embedded in flow
- History screen to browse and reuse past scripts

---

## Feature 3 — Rubrics Generator

### What It Does
Generates professional assessment rubrics aligned with Bloom's Taxonomy. Teachers specify a learning objective, skill type, education level, and assessment type — the AI produces a detailed rubric with criteria, performance levels, point allocations, student-friendly examples, common mistakes, and feedback guidelines.

### How It Works Under the Hood

| Component | Details |
|---|---|
| **RAG** | Uses `RagEnhancedMixin` to pull existing rubrics, past assessments, and related lesson plans. If a teacher generated a lesson plan on "Photosynthesis" last week, the rubric generator already knows the context. |
| **Vector DB** | Stores rubrics as `rubric` source type. Deduplication via content hashing (MD5) prevents redundant ingestion. |
| **Memory** | Reads the teacher's grading preferences, preferred rubric template (Analytic, Holistic, Single-Point), common assessment patterns, and feedback style. |
| **LLM** | Multi-shot prompting — the system sends a system prompt, few-shot examples of high-quality rubrics, and then the user's request. This produces significantly more consistent output. Temperature: 0.65. |
| **Output** | Structured JSON with criteria, performance descriptors (4 levels), point distribution, examples, and actionable feedback guidelines. Rendered as an interactive table in the UI. |

### Key Highlights
- Bloom's Taxonomy alignment per criterion
- 3 rubric templates: Analytic, Holistic, Single-Point
- Skill type classification (Cognitive, Psychomotor, Affective, Digital, Communication, etc.)
- Common mistake detection per criterion
- Feedback guideline generation for each performance level
- Rubric history with search and reuse

---

## Feature 4 — Question Paper Generator

### What It Does
Generates exam-quality question papers with Bloom's Taxonomy distribution, difficulty calibration, and integrity verification. Supports MCQ, short answer, structured, and essay-type questions across any subject.

### How It Works Under the Hood

| Component | Details |
|---|---|
| **RAG** | Searches for previously generated questions, lesson plans, and curriculum content on the same topic. Prevents question repetition and ensures alignment with taught material. |
| **Vector DB** | Questions are stored as `question_paper` source type. The vector search finds conceptually similar questions to avoid duplication while maintaining topic coverage. |
| **Memory** | Tracks the teacher's exam patterns — preferred question types, typical bloom distribution, difficulty preferences, past exam topics. |
| **Integrity Guard** | A dedicated `QuestionIntegrityGuard` service validates every generated question for: answer correctness, bloom level accuracy, difficulty calibration, and concept alignment. |
| **LLM** | Groq LLaMA 3.3 70B for generation with temperature 0.5 (lower for factual accuracy). Structured JSON output with: text, bloomLevel, difficulty, conceptFocus, thinkingSkill, modelAnswer. |
| **Output** | Fully formatted question paper with section headers, mark allocation, and model answers. PDF export with professional formatting. |

### Key Highlights
- Bloom's Taxonomy distribution control (specify % per level)
- Difficulty calibration (Easy / Medium / Hard / Mixed)
- Question Integrity Guard — AI validates its own output
- Batch generation — create multiple papers at once
- Expert Question Vault — save and organize the best AI-generated questions
- Progressive Questioning — adaptive follow-up questions based on student responses
- Full exam analysis with growth tracking

---

## Feature 5 — Bloom's Analyzer

### What It Does
Takes any teacher-written question or set of questions and performs a deep analysis against Bloom's Taxonomy. Returns a structured report showing which cognitive level each question targets, identifies gaps in coverage, and provides actionable upgrade suggestions.

### How It Works Under the Hood

| Component | Details |
|---|---|
| **RAG** | Uses `RagEnhancedMixin` to search for previous analysis results and related educational content. Over time, the system builds a knowledge base of analysis patterns specific to each teacher's subject area. |
| **Vector DB** | Analysis results are ingested back into the vector DB, enabling the system to provide increasingly relevant context for future analyses. |
| **Memory** | Remembers the teacher's subject expertise, preferred analysis language, common bloom-level patterns in their questions, and areas where they tend to have gaps. |
| **Rule Engine** | A dedicated `BloomRuleEngine` and `BloomTaxonomyParser` provide deterministic classification alongside the LLM analysis — giving a hybrid AI + rule-based approach for higher accuracy. |
| **LLM** | Groq LLaMA 3.3 70B with temperature 0.6 for precise analytical output. Bilingual support (English/Bangla). |
| **Output** | Markdown table report with: question text, detected bloom level, confidence score, action verbs identified, and specific suggestions to elevate questions to higher cognitive levels. |

### Key Highlights
- Hybrid analysis: LLM + rule-based taxonomy parser for higher accuracy
- Batch analysis — analyze an entire question paper at once
- Bloom coverage visualization showing gaps
- Actionable upgrade suggestions per question
- Historical trend tracking — see how your question quality improves over time
- Bilingual analysis (English & Bangla)

---

## Feature 6 — Smart Note Generator

### What It Does
Transforms raw input — text, chat transcripts, bullet points, or voice transcripts — into structured, well-organized study notes. Supports multiple output styles: Detailed, Concise, and Exam Revision.

### How It Works Under the Hood

| Component | Details |
|---|---|
| **RAG** | Searches the vector DB for existing notes and lesson plans on the same subject/topic. The generated notes build on and reference existing knowledge rather than being created in isolation. |
| **Vector DB** | Generated notes are auto-ingested as `study_note` source type. This creates a growing personal knowledge base that improves all other tools over time. |
| **Memory** | Reads the student's learning style (visual learner, prefers examples, struggles with specific concepts). Adapts note structure and emphasis accordingly. |
| **Input Processing** | Supports 4 input types: plain text, chat transcripts (parses conversation format), bullet points (expands into full explanations), and voice transcripts (cleans up spoken language). |
| **LLM** | Groq LLaMA 3.3 70B. The prompt adapts based on selected note style — Detailed (comprehensive with examples), Concise (key points only), Exam Revision (focused on likely exam topics). |
| **Output** | Formatted markdown notes with headers, bullet points, key terms highlighted, and concept connections. Saved to the study dashboard with tags for easy retrieval. PDF export available. |

### Key Highlights
- 4 input types: Text, Chat Transcript, Bullet Points, Voice Transcript
- 3 output styles: Detailed, Concise, Exam Revision
- Auto-saves to Study Dashboard with tagging
- Builds personal knowledge base — every note improves future AI responses
- PDF export and share functionality
- Subject and topic tagging for organization

---

## Feature 7 — Study Plan & TODO

### What It Does
An AI-powered study planner that generates personalized study schedules with task management. Students input their subject, focus topics, available hours, and exam timeline — the AI creates a day-by-day study plan with prioritized tasks, estimated durations, and Bloom's level tagging.

### How It Works Under the Hood

| Component | Details |
|---|---|
| **RAG** | Searches for the student's existing notes, lesson plans, and past study plans. Uses this context to identify which topics need more revision time and which have already been well-covered. |
| **Vector DB** | Study plans are ingested into the knowledge base. Over time, the system learns which study patterns work best for each student. |
| **Memory** | Reads the student's goals (e.g., "Preparing for SSC 2025 Physics"), strengths, weaknesses, preferred study hours, and learning pace. Memory categories: `goal`, `weakness`, `strength`, `preference`. |
| **Task Engine** | Dedicated `StudyPlanService` handles task CRUD, scheduling, completion tracking, daily/weekly views, and progress statistics. |
| **LLM** | Generates the study plan structure. Each task is tagged with: subject, type (Practice, Revision, Project, ReverseTeaching), duration, Bloom level, and related concept. |
| **Persistence** | Tasks are stored locally via `StudyDataStore` with full persistence across sessions. Supports completion toggling, rescheduling, and streak tracking. |

### Key Highlights
- AI-generated personalized study schedules
- Day-by-day and week-by-week views
- Task types: Practice, Revision, Project, Reverse Teaching
- Bloom's level tagging per task
- Progress statistics and completion tracking
- Smart prioritization based on student's weakness areas
- Configurable study duration and exam timeline

---

## Feature 8 — Active Practice & Recall

### What It Does
A spaced repetition flashcard system powered by AI. Students can create flashcards manually in bulk, or paste their notes and let the AI automatically generate flashcards. The system uses spaced repetition scheduling to optimize review timing for long-term retention.

### How It Works Under the Hood

| Component | Details |
|---|---|
| **RAG** | When generating flashcards from notes, the AI pulls additional context from the vector DB to ensure flashcards cover related concepts and connections the student might have missed. |
| **Vector DB** | Flashcard content enriches the knowledge base. If a student creates flashcards on "Newton's Laws", future lesson plans and study plans on Physics will reference this content. |
| **Memory** | Tracks which concepts the student finds difficult (based on recall performance), preferred flashcard complexity, and study session patterns. |
| **Spaced Repetition** | Custom scheduling algorithm — cards are shown based on difficulty rating (Easy, Medium, Hard). Hard cards reappear sooner; Easy cards are spaced further apart. |
| **LLM** | Groq LLaMA 3.3 70B generates flashcards from raw notes. Produces front (question/prompt) and back (answer/explanation) pairs with concept tagging. |
| **Persistence** | Full local storage via `StudyDataStore`. Cards track: creation date, last reviewed, difficulty level, review count, and next review date. |

### Key Highlights
- AI-powered flashcard generation from any notes
- Manual bulk card creation (paste-friendly format)
- Spaced repetition scheduling for optimal retention
- Difficulty-based card scheduling (Easy / Medium / Hard)
- Session statistics — cards reviewed, accuracy rate
- Full card library with search and management
- Cross-tool integration — notes from Smart Note Generator can feed directly into flashcards

---

## Feature 9 — Reverse Learning Copilot

### What It Does
A conversational AI copilot with 3 learning modes that flip the traditional learning paradigm:
- **Teach Me This Topic** — The AI becomes a curious student. The user teaches it, and the AI asks probing questions to deepen understanding.
- **Exam Simulator** — Real-time exam practice with instant feedback and concept-level evaluation.
- **Fix My Understanding** — The student explains what they think they know; the AI identifies misconceptions and fills gaps.

### How It Works Under the Hood

| Component | Details |
|---|---|
| **RAG** | Uses `RagEnhancedMixin` in the `ReverseTeachingService`. Pulls topic-specific context from the vector DB to evaluate the student's explanation against comprehensive source material. |
| **Vector DB** | Evaluation results (comprehension scores, identified gaps) are stored. Over time, the system tracks conceptual growth per topic. |
| **Memory** | Tracks the student's comprehension patterns, common misconceptions, and areas of strength. Memory categories: `weakness`, `strength`, `subject_history`. The AI adjusts its questioning style based on what it knows. |
| **Conversation** | Full multi-turn conversation tracking. Each mode maintains its own conversation context. The AI remembers what was discussed earlier in the session. |
| **Evaluation Engine** | The `ReverseTeachingService` returns structured JSON: evaluation text, missing concepts, demonstrated strengths, comprehension score (0-100), and next steps. |
| **LLM** | Dual provider: Groq (primary) + OpenAI (fallback). Mode-specific system prompts shape the AI's behavior for each learning mode. |

### Key Highlights
- 3 distinct learning modes in one tool
- Real-time comprehension scoring (0-100)
- Missing concept detection
- Strength identification and reinforcement
- Multi-turn conversational interface
- Topic tracking within sessions
- Structured evaluation reports with actionable next steps

---

## Feature 10 — Coding Playground

### What It Does
An interactive programming learning environment covering **13 C programming topics** — from basics to memory management. Each topic contains visual explanations, interactive code examples, and hands-on practice problems. Students learn through doing, not just reading.

### How It Works Under the Hood

| Component | Details |
|---|---|
| **Structure** | A comprehensive topic menu system with dedicated pages for each concept: Basics, Loops, Operators, Conditionals, Arrays, Strings, Functions, Recursion, Pointers, Structs/Enums/Unions, Memory Management, File I/O, and Problem Solving Practice. |
| **Interactive Learning** | Each topic page features: concept explanations, code visualizations, step-by-step walkthroughs, and interactive exercises. Students can see code execution flow visually. |
| **Code Visualization** | Uses Flutter-native rendering for flowcharts and code execution diagrams. Memory layout visualizations for pointer and memory management topics. |
| **Problem Solving** | Dedicated problem-solving practice section with curated challenges per topic. Progressive difficulty from basic syntax to complex algorithmic problems. |
| **AI Integration** | The coding playground feeds into the broader RAG pipeline — if a student struggles with "pointers", this context informs the Study Plan, flashcard generation, and Reverse Learning sessions. |
| **Cross-Tool Sync** | Performance in the coding playground updates the student's Memory profile (strengths/weaknesses in specific programming concepts), which personalizes responses across all 10 tools. |

### Key Highlights
- 13 comprehensive C programming topics
- Visual code execution and memory layout diagrams
- Interactive practice problems per topic
- Progressive difficulty system
- Cross-tool integration with Memory and RAG
- Problem-solving practice section
- Concept-by-concept mastery tracking

---

## RAG Pipeline — Deep Dive

The Retrieval-Augmented Generation system is the backbone that makes every tool smarter over time.

### Document Ingestion Flow
```
User generates content (lesson plan, notes, rubric, etc.)
        │
        ▼
   Content Hashing (MD5) — skip if already ingested
        │
        ▼
   Supabase Edge Function: ai-embed
        │
        ▼
   Text Chunking (~500 tokens, overlapping)
        │
        ▼
   Embedding Generation (all-MiniLM-L6-v2, 384-dim)
        │
        ▼
   Store in ai_document_chunks with vector embedding
```

### Retrieval Flow
```
User query enters any AI tool
        │
        ▼
   Query → Embedding (all-MiniLM-L6-v2)
        │
        ▼
   pgvector cosine similarity search (threshold > 0.5)
        │
        ▼
   Top-K chunks retrieved (filtered by user, subject, source type)
        │
        ▼
   Injected into LLM context alongside Memory + History
```

### Hybrid Search
The system supports **hybrid search** — combining 70% vector similarity with 30% keyword matching for optimal retrieval across both conceptual and terminological queries.

---

## Memory System — Deep Dive

Dynamic long-term memory that makes the AI truly personalized.

### Memory Categories
| Category | Example |
|---|---|
| `preference` | "Prefers Bangla explanations" |
| `learning_style` | "Visual learner, prefers diagrams" |
| `strength` | "Strong in algebra and geometry" |
| `weakness` | "Struggles with quadratic equations" |
| `goal` | "Preparing for SSC 2025 Physics" |
| `context` | "Class 10 student, Dhaka" |
| `subject_history` | "Completed Photosynthesis unit" |
| `exam_pattern` | "Prefers MCQ + Short Answer format" |
| `feedback_pattern` | "Responds well to encouraging tone" |
| `general` | "Studies best in the morning" |

### Memory Lifecycle
- **Automatic extraction** — After every AI interaction, new facts are extracted and stored with confidence scores
- **Confidence scoring** — Each memory has a confidence value (0.0 to 1.0) that increases with repeated confirmation
- **TTL support** — Temporary context (e.g., "working on Chapter 5 right now") can have expiration dates
- **Usage tracking** — Memories track how often they're used, prioritizing frequently relevant facts
- **In-memory caching** — 5-minute TTL cache prevents redundant database reads within a session

---

## Security Architecture

| Layer | Implementation |
|---|---|
| **API Key Protection** | All LLM API keys (Groq, OpenAI) are stored server-side in Supabase Edge Functions — never exposed to the client |
| **Authentication** | Supabase Auth with JWT tokens. Every API call includes the user's access token |
| **Row-Level Security** | Every database table (documents, chunks, conversations, messages, memory) has RLS policies ensuring users can only access their own data |
| **Admin Access** | Separate admin policies via `is_admin()` function for content management |
| **Curriculum Sharing** | Special RLS policy allows all authenticated users to read `curriculum` type documents uploaded by admins |

---

## What Makes This Different

| Traditional AI Apps | BabunToo Academy |
|---|---|
| Stateless — every request starts fresh | **Stateful** — RAG + Memory makes every response build on history |
| One-size-fits-all responses | **Personalized** — adapts to learning style, strengths, weaknesses |
| Single tool, single purpose | **10 interconnected tools** sharing one knowledge graph |
| No feedback loop | **Self-improving** — generated content feeds back into the vector DB |
| English only | **Bilingual** — full English & Bangla support |
| Cloud-dependent | **Graceful fallback** — works with direct API calls if Edge Functions are down |

---

## Tech Specs

- **Embedding Dimensions:** 384 (all-MiniLM-L6-v2)
- **Vector Index:** IVFFlat with 100 lists (cosine distance)
- **Chunk Size:** ~500 tokens with overlap
- **Search Threshold:** 0.5 cosine similarity
- **Default Top-K:** 5 chunks per query
- **Memory Cache TTL:** 5 minutes
- **LLM Max Tokens:** 2,000–4,000 per request (tool-dependent)
- **Supported Models:** LLaMA 3.3 70B (Groq), GPT-4o-mini (OpenAI), Mixtral 8x7B (Groq)
- **Database:** Supabase PostgreSQL with pgvector extension
- **Edge Functions:** Deno-based (ai-rag-query, ai-embed, ai-proxy)

---

> Built with Flutter, Supabase, pgvector, Groq, and OpenAI.
> Designed and developed by **Tahsan** — BabunToo Academy.
