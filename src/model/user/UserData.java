package model.user;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import common.Log;
import enumerators.Level;
import enumerators.PlayerCharacter;

/**
 * User's data that need to be reminded.
 */

public class UserData implements Serializable, UserDataInterface {

    private static final transient long serialVersionUID = -884046000480293330L;

    private static final String COIN = "Coin: ";
    private static final String MAX_HEIGHT = "Max Height: ";
    private static final String LEVELS = "Max level unlocked: ";
    private static final String CHARACTERS = "Characters unlocked: ";
    private static final String CURRENT_CHARACTERS = "Current character: ";

    private Level level;
    private int maxHeight;
    private int coin;
    private Set<PlayerCharacter> characters;
    private PlayerCharacter currentCharacter;

    /**
     * UserData constructor. Set default level and character
     */
    public UserData() {
        this.level = Level.LEVEL_1;
        this.maxHeight = 0;
        this.coin = 0;
        this.characters = new HashSet<PlayerCharacter>();
        characters.add(PlayerCharacter.BIRD);
        currentCharacter = PlayerCharacter.BIRD;
    }

    @Override
    public final Level getLevel() {
        return level;
    }

    @Override
    public final void setLevel(final Level level) {
        this.level = level;
    }

    @Override
    public final int getMaxHeight() {
        return maxHeight;
    }

    @Override
    public final void setMaxHeight(final int maxHeight) {
        this.maxHeight = Math.max(this.maxHeight, maxHeight);
    }

    @Override
    public final HashSet<PlayerCharacter> getCharacters() {
        return new HashSet<>(characters);
    }

    @Override
    public final PlayerCharacter getCurrentCharacter() {
        return currentCharacter;
    }

    @Override
    public final void setCurrentCharacter(final PlayerCharacter currentCharacter) {
        this.currentCharacter = currentCharacter;
    }

    @Override
    public final int getCoin() {
        return coin;
    }

    @Override
    public final void setCoin(final int coin) {
        this.coin = coin;
    }

    @Override
    public final void subtractCoin(final int coin) {
        if (coin >= 0 && coin <= this.coin) {
            this.coin -= coin;
        }
    }

    @Override
    public final void addCoin(final int coin) {
        if (coin >= 0) {
            this.coin += coin;
        }
    }

    @Override
    public final void setCharacters(final Set<PlayerCharacter> character) {
        this.characters = new HashSet<>(character);
    }

    @Override
    public final void addCharacter(final PlayerCharacter character) {
        this.characters.add(character);
    }

    @Override
    public final void deleteCharacter(final PlayerCharacter character) {
        this.characters.remove(character);
    }

    @Override
    public final String toString() {
        // TODO con lambda da getDataList
        return "level=" + level + ", MaxHeight=" + maxHeight + ", coin=" + coin + ", sprites=" + characters;
    }

    @Override
    public final List<String> getDataList() {
        final List<String> list = new ArrayList<>();
        list.add(COIN + coin);
        list.add(MAX_HEIGHT + maxHeight);
        list.add(LEVELS + level);
        list.add(CHARACTERS + characters.toString());
        list.add(CURRENT_CHARACTERS + currentCharacter.name());
        return list;
    }

    @Override
    public final void unlockNewLevel(final Level currentLevel) {
        final int unlockedLevel = currentLevel.ordinal();
        try {
            setLevel(Level.values()[unlockedLevel + 1]);
        } catch (ArrayIndexOutOfBoundsException ex) {
            Log.add("All levels are unlocked");
        }
    }

}
