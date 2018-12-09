package model.entities;

import controller.entities.Player;
import enumerators.EntityType;
import enumerators.PlayerCharacter;
import model.components.Attack;
import model.components.AttackImpl;
import model.components.ComandableMovement;
import model.components.Jump;
import model.components.JumpImpl;
import model.components.LifeImpl;
import model.components.Movement;
import model.physics.PhysicEntity;

/**
 * PlayerModel to be used inside a {@link Player}. Contain a
 * {@link ComandableMovement} by default.
 */
public class PlayerModel extends AbstractEntityModel {

    private static final EntityType TYPE = EntityType.PLAYER;
    private static final float DEFAULT_SPEED = 2;
    private static final float DEFAULT_JUMP = 70;
    private static final int DEFAULT_ATTACK = 1;
    private static final int DEFAULT_LIFE = 1;

    /**
     * PLayer model constructor.
     * 
     * @param character    the specific player character
     * @param physicEntity the physic body of the entity
     */
    public PlayerModel(final PlayerCharacter character, final PhysicEntity physicEntity) {
        super(TYPE, character, physicEntity);
    }

    /**
     * Add the {@link Movement} component with the default movement speed.
     */
    protected void addDefaultMovement() {
        add(new ComandableMovement(this, DEFAULT_SPEED));
    }

    /**
     * Add the {@link Jump} component with the default jump value.
     */
    protected void addDefaultJump() {
        add(new JumpImpl(this, DEFAULT_JUMP));
    }

    /**
     * Add the {@link Attack} component with the default attack value
     */
    protected void addDefaultAttack() {
        this.add(new AttackImpl(DEFAULT_ATTACK));
    }

    protected void addDefaultLife() {
        this.add(new LifeImpl(this, DEFAULT_LIFE, DEFAULT_LIFE, DEFAULT_LIFE));
    }

}
