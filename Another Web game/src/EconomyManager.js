let money = 10000;
let totalIncome = 0;
let totalPopulation = 0;
let uiRef = null;
let intervalId = null;

export function initEconomy(uiManager) {
  uiRef = uiManager;
  money = 10000;
  totalIncome = 0;
  totalPopulation = 0;

  // Income tick every 10 seconds
  if (intervalId) clearInterval(intervalId);
  intervalId = setInterval(() => {
    if (totalIncome > 0) {
      money += totalIncome;
      uiRef.updateDisplay(money, totalIncome, totalPopulation);
    }
  }, 10000);
}

export function canAfford(amount) {
  return money >= amount;
}

export function spend(amount) {
  money -= amount;
  if (uiRef) uiRef.updateDisplay(money, totalIncome, totalPopulation);
}

export function refund(amount) {
  money += amount;
  if (uiRef) uiRef.updateDisplay(money, totalIncome, totalPopulation);
}

export function addIncome(n) {
  totalIncome += n;
  if (uiRef) uiRef.updateDisplay(money, totalIncome, totalPopulation);
}

export function removeIncome(n) {
  totalIncome -= n;
  if (totalIncome < 0) totalIncome = 0;
  if (uiRef) uiRef.updateDisplay(money, totalIncome, totalPopulation);
}

export function addPopulation(n) {
  totalPopulation += n;
  if (uiRef) uiRef.updateDisplay(money, totalIncome, totalPopulation);
}

export function removePopulation(n) {
  totalPopulation -= n;
  if (totalPopulation < 0) totalPopulation = 0;
  if (uiRef) uiRef.updateDisplay(money, totalIncome, totalPopulation);
}

export function getMoney() { return money; }
export function getIncome() { return totalIncome; }
export function getPopulation() { return totalPopulation; }
