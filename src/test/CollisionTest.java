package test;

import static org.junit.Assert.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.jbox2d.common.Vec2;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import enumerators.Level;
import enumerators.PlatformType;
import enumerators.PlayerCharacter;
import factories.FactoryPlatform;
import factories.FactoryPlayer;
import model.CollisionHandler.CollisionSide;
import model.GameModel;
import model.components.CollisionImpl;
import model.entities.PlatformModel;
import model.entities.PlayerModel;

class CollisionTest {

    private GameModel gameModel = new GameModel(60);
    private final FactoryPlayer fp = new FactoryPlayer();
    private final FactoryPlatform fpp = new FactoryPlatform();
    private PlayerModel tux;

    @BeforeEach
    void setUp() {
        gameModel.init(Level.LEVEL_1);
        tux = (PlayerModel) fp.createModel(PlayerCharacter.TUX, new Vec2(100, 100));
    }

    @Test
    void test1() {
        assertNotNull(tux);
        PlatformModel plat = (PlatformModel) fpp.createModel(PlatformType.ONEJUMP, new Vec2(150, 250));
        assertNotNull(plat);

        tux.getComponent(CollisionImpl.class).applyCollisionEffect(plat, CollisionSide.BOTTOM);
        plat.getComponent(CollisionImpl.class).applyCollisionEffect(tux, CollisionSide.BOTTOM);

        // platform should die after one jump
        assertFalse(plat.isAlive());
        assertTrue(tux.isAlive());
        assertTrue(tux.getPhysicPosition().y <= 150);
    }

    @Test
    void test2() {
        assertNotNull(tux);
        PlatformModel plat = (PlatformModel) fpp.createModel(PlatformType.ONEJUMP, new Vec2(150, 250));
        assertNotNull(plat);

        tux.getComponent(CollisionImpl.class).applyCollisionEffect(plat, CollisionSide.OTHERS);
        plat.getComponent(CollisionImpl.class).applyCollisionEffect(tux, CollisionSide.OTHERS);

        // platform should not die
        assertFalse(plat.isAlive());
        assertTrue(tux.isAlive());
    }

}
