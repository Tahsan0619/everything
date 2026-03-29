let buildingConfig = null;
let selectedType = null;
let selectedCategory = null;
let activeCategory = 'buildings';
let isDemolishMode = false;
let messageTimer = null;

export function initUI(config) {
  buildingConfig = config;

  // Tab buttons
  const tabBtns = document.querySelectorAll('.tab-btn');
  tabBtns.forEach((btn) => {
    btn.addEventListener('click', () => {
      const cat = btn.dataset.category;
      setCategory(cat);
    });
  });

  // Initial render
  renderBuildPanel();
}

export function setCategory(cat) {
  activeCategory = cat;
  isDemolishMode = cat === 'demolish';

  // Update tab highlights
  const tabBtns = document.querySelectorAll('.tab-btn');
  tabBtns.forEach((btn) => {
    btn.classList.toggle('tab-active', btn.dataset.category === cat);
  });

  // Clear selection when switching categories
  selectedType = null;
  selectedCategory = null;

  renderBuildPanel();
}

function renderBuildPanel() {
  const panel = document.getElementById('build-panel');
  panel.innerHTML = '';

  if (isDemolishMode) {
    const info = document.createElement('div');
    info.style.color = '#ff6666';
    info.style.fontSize = '14px';
    info.style.fontFamily = 'sans-serif';
    info.style.padding = '8px 16px';
    info.textContent = '🔨 Click on a tile to demolish it. Right-click to cancel.';
    panel.appendChild(info);
    return;
  }

  const catItems = buildingConfig[activeCategory];
  if (!catItems) return;

  for (const [key, cfg] of Object.entries(catItems)) {
    const btn = document.createElement('button');
    btn.className = 'build-btn';
    btn.dataset.type = key;
    btn.dataset.category = activeCategory;

    const isActive = selectedType === key && selectedCategory === activeCategory;
    if (isActive) btn.classList.add('btn-active');

    btn.innerHTML = `
      <span class="emoji">${cfg.emoji}</span>
      <span class="label">${cfg.label}</span>
      <span class="cost">$${cfg.cost}</span>
    `;

    btn.addEventListener('click', () => {
      if (selectedType === key && selectedCategory === activeCategory) {
        // Deselect
        selectedType = null;
        selectedCategory = null;
      } else {
        selectedType = key;
        selectedCategory = activeCategory;
      }
      // Update active states
      panel.querySelectorAll('.build-btn').forEach((b) => {
        b.classList.toggle(
          'btn-active',
          b.dataset.type === selectedType && b.dataset.category === selectedCategory
        );
      });
    });

    panel.appendChild(btn);
  }
}

export function getSelectedType() {
  return selectedType;
}

export function getSelectedCategory() {
  return selectedCategory;
}

export function isDemolish() {
  return isDemolishMode;
}

export function clearSelection() {
  selectedType = null;
  selectedCategory = null;
  isDemolishMode = false;

  // Reset tab to buildings
  setCategory('buildings');
}

export function updateDisplay(money, income, population) {
  const moneyEl = document.getElementById('money-display');
  const incomeEl = document.getElementById('income-display');
  const popEl = document.getElementById('population-display');
  if (moneyEl) moneyEl.textContent = money.toLocaleString();
  if (incomeEl) incomeEl.textContent = income.toLocaleString();
  if (popEl) popEl.textContent = population.toLocaleString();
}

export function showMessage(text, color = 'white') {
  const el = document.getElementById('message-overlay');
  if (!el) return;

  el.textContent = text;
  el.style.color = color;
  el.classList.add('message-visible');

  if (messageTimer) clearTimeout(messageTimer);
  messageTimer = setTimeout(() => {
    el.classList.remove('message-visible');
  }, 2000);
}
