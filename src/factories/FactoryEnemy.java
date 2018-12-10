package factories;

import org.jbox2d.common.Vec2;

import controller.entities.Enemy;
import controller.entities.Entity;
import enumerators.EnemyCharacter;
import enumerators.SpecificType;
import model.components.AttackImpl;
import model.entities.EnemyModel;
import model.entities.EntityModel;
import model.physics.BodyBuilderImpl;
import model.physics.Size2D;
import view.entities.EntityView;

public class FactoryEnemy extends GenericFactory {

    private static final float DEFAULT_ENEMY_GRAVITY = 0;
    private static final float DEFAULT_ENEMY_RESTITUTION = 0;

    @Override
    protected final Entity createEntity(final SpecificType type, final Vec2 position) {
        final EnemyModel model = (EnemyModel) createModel(type, position);
        final EntityView view = createView(model);
        return new Enemy(model, view);
    }

    @Override
    protected final EntityModel createModel(final SpecificType type, final Vec2 position) {
        if (type instanceof EnemyCharacter) {
            final EnemyCharacter c = EnemyCharacter.class.cast(type);
            switch (c) {
            case GOOMBA:
                return new Goomba(position);
            case FROSTY:
                return new Frosty(position);
            case BOMB:
                return new Bomb(position);
            case PARABEETLE:
                return new Parabeetle(position);
            default:
                throwErrorBadCharacter(c.toString());
            }
        } else {
            throwErrorBadClass(type.getClass());
        }
        return null;
    }

    /**
     * Goomba model class. Specialization of the EnemyModel class
     */
    private static final class Goomba extends EnemyModel {

        private static final EnemyCharacter E_TYPE = EnemyCharacter.GOOMBA;

        Goomba(final Vec2 position) {
            super(E_TYPE,
                    BodyBuilderImpl.getInstance().position(position)
                            .size(new Size2D(E_TYPE.getWidth(), E_TYPE.getHeight())).gravity(DEFAULT_ENEMY_GRAVITY)
                            .moveable(true).solid(true).build());
            this.addDefaultLife();
            this.addDefaultCollisionEffect();
            this.add(new AttackImpl(1));
        }
    }

    /**
     * Frosty model class. Specialization of the EnemyModel class
     */
    private static final class Frosty extends EnemyModel {

        private static final EnemyCharacter E_TYPE = EnemyCharacter.FROSTY;

        Frosty(final Vec2 position) {
            super(E_TYPE,
                    BodyBuilderImpl.getInstance().position(position)
                            .size(new Size2D(E_TYPE.getWidth(), E_TYPE.getHeight())).moveable(false).solid(true)
                            .restitution(DEFAULT_ENEMY_RESTITUTION).gravity(DEFAULT_ENEMY_GRAVITY).build());
            this.addDefaultLife();
            this.addDefaultCollisionEffect();
            this.add(new AttackImpl(2));
        }
    }

    private static final class Bomb extends EnemyModel {

        private static final EnemyCharacter E_TYPE = EnemyCharacter.BOMB;

        Bomb(final Vec2 position) {
            super(E_TYPE,
                    BodyBuilderImpl.getInstance().position(position)
                            .size(new Size2D(E_TYPE.getWidth(), E_TYPE.getHeight())).moveable(false).solid(true)
                            .restitution(DEFAULT_ENEMY_RESTITUTION).gravity(DEFAULT_ENEMY_GRAVITY).build());
            this.addDefaultLife();
            this.addDefaultCollisionEffect();
            this.add(new AttackImpl(1));
        }

    }

    private static final class Parabeetle extends EnemyModel {

        private static final EnemyCharacter E_TYPE = EnemyCharacter.PARABEETLE;

        Parabeetle(final Vec2 position) {
            super(E_TYPE,
                    BodyBuilderImpl.getInstance().position(position)
                            .size(new Size2D(E_TYPE.getWidth(), E_TYPE.getHeight())).moveable(false).solid(true)
                            .restitution(DEFAULT_ENEMY_RESTITUTION).gravity(DEFAULT_ENEMY_GRAVITY).build());
            this.addDefaultLife();
            this.addDefaultCollisionEffect();
            this.add(new AttackImpl(1));
        }

    }
}
