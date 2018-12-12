package model.user;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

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

    public UserData() {
        this.level = Level.LEVEL_1;
        this.maxHeight = 0;
        this.coin = 0;
        this.characters = new HashSet<PlayerCharacter>();
        characters.add(PlayerCharacter.BIRD);
        currentCharacter = PlayerCharacter.BIRD;
    }

    public Level getLevel() {
        return level;
    }

    public void setLevel(final Level level) {
        this.level = level;
    }

    @Override
    public int getMaxHeight() {
        return maxHeight;
    }

    @Override
    public void setMaxHeight(final int MaxHeight) {
        this.maxHeight = MaxHeight;
    }

    @Override
    public HashSet<PlayerCharacter> getCharacters() {
        return new HashSet<>(characters);
    }

    @Override
    public PlayerCharacter getCurrentCharacter() {
        return currentCharacter;
    }

    @Override
    public void setCurrentCharacter(final PlayerCharacter currentCharacter) {
        this.currentCharacter = currentCharacter;
    }

    @Override
    public int getCoin() {
        return coin;
    }

    @Override
    public void setCoin(final int coin) {
        this.coin = coin;
    }

    @Override
    public void subtractCoin(final int coin) {
        if (coin >= 0 && coin <= this.coin) {
            this.coin -= coin;
        }
    }

    @Override
    public void addCoin(final int coin) {
        if (coin >= 0) {
            this.coin += coin;
        }
    }

    @Override
    public void setCharacters(final Set<PlayerCharacter> character) {
        this.characters = new HashSet<>(character);
    }

    @Override
    public void addCharacter(final PlayerCharacter character) {
        this.characters.add(character);
    }

    @Override
    public void deleteCharacter(final PlayerCharacter character) {
        this.characters.remove(character);
    }

    @Override
    public String toString() {
        //TODO con lambda da getDataList
        return "level=" + level + ", MaxHeight=" + maxHeight + ", coin=" + coin + ", sprites=" + characters;
    }

    public List<String> getDataList() {
        final List<String> list = new ArrayList<>();
        list.add(COIN + coin);
        list.add(MAX_HEIGHT + maxHeight);
        list.add(LEVELS + level);
        list.add(CHARACTERS + characters.toString());
        list.add(CURRENT_CHARACTERS + currentCharacter.name());
        return list;
    }
}
