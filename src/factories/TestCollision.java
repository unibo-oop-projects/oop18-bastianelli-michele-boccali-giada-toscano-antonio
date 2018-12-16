package factories;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import org.jbox2d.common.Vec2;
import org.junit.Before;
import org.junit.Test;

import enumerators.EnemyCharacter;
import enumerators.Level;
import enumerators.PlatformType;
import enumerators.PlayerCharacter;
import model.CollisionHandler.CollisionSide;
import model.GameModel;
import model.GameModelImpl;
import model.components.CollisionImpl;
import model.entities.EnemyModel;
import model.entities.PlatformModel;
import model.entities.PlayerModel;

public class TestCollision {

    private static final long FPS = 60;
    private GameModel gameModel = new GameModelImpl(FPS);
    private final FactoryPlayer fp = new FactoryPlayer();
    private final FactoryPlatform fpp = new FactoryPlatform();
    private final FactoryEnemy fEnemy = new FactoryEnemy();
    private PlayerModel tux;

    @Before
    public void setUp() {
        gameModel.init(Level.LEVEL_1);
        tux = fp.createPlayerModel(PlayerCharacter.TUX, new Vec2(100, 100));
    }

    @Test
    public void test1() {
        assertNotNull(tux);
        PlatformModel plat = fpp.createPlatformModel(PlatformType.ONEJUMP, new Vec2(150, 250));
        assertNotNull(plat);

        tux.getComponent(CollisionImpl.class).applyCollisionEffect(plat, CollisionSide.BOTTOM);
        plat.getComponent(CollisionImpl.class).applyCollisionEffect(tux, CollisionSide.BOTTOM);
        // platform should die after one jump
        assertFalse(plat.isAlive());
        assertTrue(tux.isAlive());
        assertTrue(tux.getPhysicPosition().y <= 150);
    }

    @Test
    public void test2() {
        PlatformModel plat = fpp.createPlatformModel(PlatformType.ONEJUMP, new Vec2(150, 250));
        assertNotNull(plat);

        tux.getComponent(CollisionImpl.class).applyCollisionEffect(plat, CollisionSide.OTHERS);
        plat.getComponent(CollisionImpl.class).applyCollisionEffect(tux, CollisionSide.OTHERS);
        // platform should not die
        assertTrue(plat.isAlive());
        assertTrue(tux.isAlive());
    }

    @Test
    public void test3() {
        EnemyModel enemy = fEnemy.createEnemyModel(EnemyCharacter.FROSTY, new Vec2(100, 100));
        assertNotNull(enemy);
        tux.getComponent(CollisionImpl.class).applyCollisionEffect(enemy, CollisionSide.BOTTOM);
        enemy.getComponent(CollisionImpl.class).applyCollisionEffect(tux, CollisionSide.BOTTOM);
        assertFalse(enemy.isAlive());
        assertTrue(tux.isAlive());
    }

    @Test
    public void test4() {
        EnemyModel enemy = fEnemy.createEnemyModel(EnemyCharacter.FROSTY, new Vec2(100, 100));
        assertNotNull(enemy);
        tux.getComponent(CollisionImpl.class).applyCollisionEffect(enemy, CollisionSide.OTHERS);
        enemy.getComponent(CollisionImpl.class).applyCollisionEffect(tux, CollisionSide.OTHERS);
        assertTrue(enemy.isAlive());
        assertFalse(tux.isAlive());
    }

    @Test
    public void test5() {
        EnemyModel enemy1 = fEnemy.createEnemyModel(EnemyCharacter.FROSTY, new Vec2(100, 100));
        EnemyModel enemy2 = fEnemy.createEnemyModel(EnemyCharacter.FROSTY, new Vec2(100, 100));

        enemy1.getComponent(CollisionImpl.class).applyCollisionEffect(enemy2, CollisionSide.BOTTOM);
        enemy2.getComponent(CollisionImpl.class).applyCollisionEffect(enemy1, CollisionSide.OTHERS);
        assertTrue(enemy1.isAlive());
        assertTrue(enemy2.isAlive());
    }

    @Test
    public void test6() {
        EnemyModel bomb = fEnemy.createEnemyModel(EnemyCharacter.BOMB, new Vec2(100, 100));
        tux.getComponent(CollisionImpl.class).applyCollisionEffect(bomb, CollisionSide.BOTTOM);
        assertTrue(tux.isAlive());
        assertFalse(bomb.isAlive());

        bomb.getComponent(CollisionImpl.class).applyCollisionEffect(tux, CollisionSide.BOTTOM);
        assertFalse(tux.isAlive());
    }
}
