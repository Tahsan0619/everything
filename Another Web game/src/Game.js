import * as SceneManager from './SceneManager.js';
import * as UIManager from './UIManager.js';
import * as GridManager from './GridManager.js';
import * as EconomyManager from './EconomyManager.js';
import * as BuildingManager from './BuildingManager.js';
import * as InputManager from './InputManager.js';
import { loadAllAssets } from './AssetLoader.js';
import { BUILDING_CONFIG } from './BuildingManager.js';

async function init() {
  // 1. Scene
  const { scene, camera, renderer, controls } = SceneManager.init();

  // 2. UI
  UIManager.initUI(BUILDING_CONFIG);

  // 3. Load assets
  console.log('⏳ Loading assets...');
  const assetMap = await loadAllAssets();

  // 4. Grid
  GridManager.init(scene);

  // 5. Economy
  EconomyManager.initEconomy(UIManager);

  // 6. Building Manager
  BuildingManager.init(scene, GridManager, EconomyManager, UIManager, assetMap);

  // 7. Input
  InputManager.initInput(scene, camera, renderer, GridManager, BuildingManager, UIManager);

  // 8. Initial display
  UIManager.updateDisplay(10000, 0, 0);

  // 9. Render loop
  function animate() {
    requestAnimationFrame(animate);
    controls.update();
    renderer.render(scene, camera);
  }
  animate();

  // 10. Welcome message
  UIManager.showMessage('🏙️ Welcome to House Tycoon! Start building!', '#66ff88');
}

export default { init };
