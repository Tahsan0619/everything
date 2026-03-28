# MindTrack: Piaget Assessment

A cross-platform Flutter application that evaluates children's cognitive development based on **Jean Piaget's theory of cognitive development**. The app uses AI-powered assessments (via the Groq API) to identify a child's cognitive stage, provide detailed feedback, and suggest age-appropriate learning activities.

---

## Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Piaget's Cognitive Stages](#piagets-cognitive-stages)
- [Architecture](#architecture)
- [Tech Stack](#tech-stack)
- [Getting Started](#getting-started)
  - [Prerequisites](#prerequisites)
  - [Installation](#installation)
  - [Environment Setup](#environment-setup)
  - [Running the App](#running-the-app)
- [Project Structure](#project-structure)
- [Screens](#screens)
- [How It Works](#how-it-works)
- [Configuration](#configuration)
- [License](#license)

---

## Overview

MindTrack is designed for **parents**, **teachers**, and **students** to assess cognitive development across Piaget's four stages. The app presents stage-appropriate questions, evaluates responses using Groq's LLM API (LLaMA 3.3 70B), and generates personalized reports with strengths, development areas, and suggested activities.

---

## Features

- **Role-Based Access** — Separate flows for parents, teachers, and students
- **AI-Powered Assessment** — Questions evaluated in real-time by Groq's LLaMA 3.3 70B model
- **Stage Identification** — Automatically identifies the child's Piagetian cognitive stage
- **Comprehensive Question Bank** — Multiple question types (Yes/No, Multiple Choice, Short Answer) covering all four stages
- **Detailed Results** — Per-criterion scoring with status tracking (Achieved / Developing / Not Yet Achieved)
- **Personalized Suggestions** — AI-generated learning activities, materials, and guidance tailored to the child's age and development areas
- **Responsive Design** — Adaptive layouts for mobile, tablet, and desktop
- **Animated UI** — Smooth transitions and polished Material 3 interface
- **Offline-Friendly Auth** — Local authentication that works without a network connection

---

## Piaget's Cognitive Stages

The app assesses children across all four of Piaget's stages:

| Stage | Age Range | Key Indicators |
|---|---|---|
| **Sensorimotor** | 0–2 years | Object Permanence, Cause-Effect Understanding, Imitation |
| **Preoperational** | 2–7 years | Symbolic Thinking, Egocentrism, Animistic Thinking, Conservation |
| **Concrete Operational** | 7–11 years | Classification, Seriation, Transitive Inference, Reversibility |
| **Formal Operational** | 11+ years | Abstract Thinking, Hypothetical Reasoning, Metacognition |

---

## Architecture

```
lib/
├── main.dart                  # App entry point & route definitions
├── config/
│   ├── constants.dart         # API & UI constants
│   └── theme.dart             # Material 3 theme & color palette
├── models/
│   ├── assessment_model.dart  # Question, Response, Result models
│   ├── cognitive_stage.dart   # Piaget stage enum & metadata
│   └── user_model.dart        # UserProfile & LearnerProfile
├── providers/
│   ├── auth_provider.dart     # Authentication state management
│   └── assessment_provider.dart # Assessment flow state management
├── screens/
│   ├── auth/
│   │   ├── role_selection_screen.dart
│   │   └── login_screen.dart
│   ├── dashboard/
│   │   └── dashboard_screen.dart
│   ├── assessment/
│   │   └── assessment_screen.dart
│   └── results/
│       └── results_screen.dart
├── services/
│   ├── assessment_service.dart # Question bank & scoring logic
│   └── groq_service.dart       # Groq LLM API integration
├── utils/
│   ├── helpers.dart
│   └── responsive.dart         # Responsive layout breakpoints
└── widgets/
    ├── animations.dart
    ├── custom_widgets.dart
    └── enhanced_widgets.dart
```

**State Management:** [Provider](https://pub.dev/packages/provider)

---

## Tech Stack

| Layer | Technology |
|---|---|
| Framework | Flutter 3.x (Dart ^3.8.1) |
| State Management | Provider |
| AI / LLM | Groq API — LLaMA 3.3 70B Versatile |
| HTTP Client | `http` package |
| Environment Config | `flutter_dotenv` |
| Unique IDs | `uuid` |
| Date Formatting | `intl` |
| Design System | Material 3 |

---

## Getting Started

### Prerequisites

- [Flutter SDK](https://docs.flutter.dev/get-started/install) (3.x or later)
- Dart SDK ^3.8.1
- A [Groq API key](https://console.groq.com/) (free tier available)
- Android Studio / VS Code with Flutter extension
- An Android emulator, iOS simulator, or physical device

### Installation

```bash
# Clone the repository
git clone https://github.com/<your-username>/piaget.git
cd piaget

# Install dependencies
flutter pub get
```

### Environment Setup

Create a `.env` file in the project root:

```env
GROQ_API_KEY=your_groq_api_key_here
```

> **Note:** The `.env` file is bundled as a Flutter asset. Make sure it exists before building.

### Running the App

```bash
# Run on connected device / emulator
flutter run

# Run on a specific platform
flutter run -d chrome    # Web
flutter run -d windows   # Windows desktop
flutter run -d android   # Android
```

---

## Screens

### 1. Role Selection
Choose your role — **Parent**, **Teacher**, or **Student** — each providing a tailored experience.

### 2. Login
Enter your name and optional email. Authentication is handled locally.

### 3. Dashboard
Enter the learner's name, age, and class. Start an assessment appropriate for their developmental stage.

### 4. Assessment
Answer stage-appropriate questions (Yes/No, Multiple Choice, or Short Answer). Each response is evaluated in real-time by the Groq AI.

### 5. Results
View a detailed report including:
- **Overall score** and identified cognitive stage
- **Per-criterion breakdown** with achieved/developing/not-yet-achieved status
- **Strengths** and **areas for development**
- **AI-generated suggested activities** and materials

---

## How It Works

1. **Learner profile** is created with name and age.
2. The app selects the **appropriate Piaget stage** based on age and loads matching questions from the question bank.
3. Each response is sent to the **Groq API** for evaluation against Piagetian cognitive markers.
4. Scores are aggregated into a **comprehensive assessment result**.
5. The AI generates **personalized learning suggestions** based on identified development areas.

---

## Configuration

Key constants can be adjusted in `lib/config/constants.dart`:

| Constant | Default | Description |
|---|---|---|
| `defaultQuestionsPerAssessment` | 10 | Number of questions per session |
| `minLearnAge` / `maxLearnAge` | 0 / 18 | Accepted age range |
| `groqMaxTokens` | 1024 | Max tokens per API request |
| `groqTemperature` | 0.7 | LLM creativity (lower = more deterministic) |

---

## License

This project is for educational/research purposes.
