document.addEventListener("DOMContentLoaded", () => {
  initCountdown();
  initContactForm();
  initNavActiveState();
  initFadeInAnimations();
});

function initCountdown() {
  const countdownEl = document.getElementById("countdown");
  if (!countdownEl) return;

  const targetDate = countdownEl.dataset.targetDate;
  const target = new Date(targetDate).getTime();

  if (Number.isNaN(target)) return;

  const updateCountdown = () => {
    const now = Date.now();
    const diff = target - now;

    if (diff <= 0) {
      setCountdownValues(0, 0, 0, 0);
      return;
    }

    const days = Math.floor(diff / (1000 * 60 * 60 * 24));
    const hours = Math.floor((diff / (1000 * 60 * 60)) % 24);
    const minutes = Math.floor((diff / (1000 * 60)) % 60);
    const seconds = Math.floor((diff / 1000) % 60);

    setCountdownValues(days, hours, minutes, seconds);
  };

  updateCountdown();
  setInterval(updateCountdown, 1000);
}

function setCountdownValues(days, hours, minutes, seconds) {
  const d = document.getElementById("days");
  const h = document.getElementById("hours");
  const m = document.getElementById("minutes");
  const s = document.getElementById("seconds");

  if (d) d.textContent = String(days).padStart(2, "0");
  if (h) h.textContent = String(hours).padStart(2, "0");
  if (m) m.textContent = String(minutes).padStart(2, "0");
  if (s) s.textContent = String(seconds).padStart(2, "0");
}

function initContactForm() {
  const form = document.getElementById("contactForm");
  const status = document.getElementById("formStatus");

  if (!form || !status) return;

  form.addEventListener("submit", (event) => {
    event.preventDefault();

    status.textContent = "Message sent successfully. We will get back to you soon.";
    form.reset();

    setTimeout(() => {
      status.textContent = "";
    }, 3500);
  });
}

function initNavActiveState() {
  const sections = document.querySelectorAll("main section[id]");
  const navLinks = document.querySelectorAll(".navbar .nav-link");

  if (!sections.length || !navLinks.length) return;

  const updateActiveLink = () => {
    const scrollPos = window.scrollY + 120;
    let activeId = "";

    sections.forEach((section) => {
      const top = section.offsetTop;
      const height = section.offsetHeight;
      if (scrollPos >= top && scrollPos < top + height) {
        activeId = section.id;
      }
    });

    navLinks.forEach((link) => {
      const href = link.getAttribute("href");
      link.classList.toggle("active", href === `#${activeId}`);
    });
  };

  window.addEventListener("scroll", updateActiveLink);
  updateActiveLink();
}

function initFadeInAnimations() {
  const revealItems = document.querySelectorAll(
    ".feature-card, .panel-box, .about-card, .install-guide, .gallery-grid img"
  );

  if (!revealItems.length) return;

  const observer = new IntersectionObserver(
    (entries, obs) => {
      entries.forEach((entry) => {
        if (!entry.isIntersecting) return;

        entry.target.classList.add("fade-in");
        obs.unobserve(entry.target);
      });
    },
    { threshold: 0.15 }
  );

  revealItems.forEach((item) => observer.observe(item));
}
