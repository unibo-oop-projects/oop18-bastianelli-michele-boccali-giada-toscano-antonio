package model.user;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import enumerators.Level;
import enumerators.PlayerCharacter;

/**
 * User model. It access to the currentUser singleton instance.
 *
 */
public class UserModel implements UserData, CurrentUser, UserProfile, User {

    @Override
    public final UserProfile getUserProfile() {
        return CurrentUserImpl.getInstance().getUser().getUserProfile();
    }

    @Override
    public final void setUserProfile(final UserProfile userProfile) {
        CurrentUserImpl.getInstance().getUser().setUserProfile(userProfile);
    }

    @Override
    public final List<String> getPublicInfo() {
        return CurrentUserImpl.getInstance().getUser().getPublicInfo();
    }

    @Override
    public final String getUsername() {
        return CurrentUserImpl.getInstance().getUser().getUserProfile().getUsername();
    }

    @Override
    public final void setUsername(final String username) {
        CurrentUserImpl.getInstance().getUser().getUserProfile().setUsername(username);
    }

    @Override
    public final String getPassword() {
        return CurrentUserImpl.getInstance().getUser().getUserProfile().getPassword();
    }

    @Override
    public final void setPassword(final String password) {
        CurrentUserImpl.getInstance().getUser().getUserProfile().setPassword(password);
    }

    @Override
    public final String usernameToString() {
        return CurrentUserImpl.getInstance().getUser().getUserProfile().usernameToString();
    }

    @Override
    public final String passwordToString() {
        return CurrentUserImpl.getInstance().getUser().getUserProfile().passwordToString();
    }

    @Override
    public final UserImpl getUser() {
        return CurrentUserImpl.getInstance().getUser();
    }

    @Override
    public final void setUser(final UserImpl user) {
        CurrentUserImpl.getInstance().setUser(user);
    }

    @Override
    public final Optional<Level> getCurrentLevel() {
        return CurrentUserImpl.getInstance().getCurrentLevel();
    }

    @Override
    public final void setCurrentLevel(final Level currentLevel) {
        CurrentUserImpl.getInstance().setCurrentLevel(currentLevel);
    }

    @Override
    public final void setNextCurrentLevel() {
        CurrentUserImpl.getInstance().setNextCurrentLevel();
    }

    @Override
    public final Level getMaxLevel() {
        return CurrentUserImpl.getInstance().getUser().getMaxLevel();
    }

    @Override
    public final void unlockNewLevel(final Level currentLevel) {
        CurrentUserImpl.getInstance().getUser().unlockNewLevel(currentLevel);
    }

    @Override
    public final void setMaxLevel(final Level level) {
        CurrentUserImpl.getInstance().getUser().setMaxLevel(level);
    }

    @Override
    public final int getMaxHeight() {
        return CurrentUserImpl.getInstance().getUser().getMaxHeight();
    }

    @Override
    public final void setMaxHeight(final int maxHeight) {
        CurrentUserImpl.getInstance().getUser().setMaxHeight(maxHeight);
    }

    @Override
    public final Set<PlayerCharacter> getCharacters() {
        return CurrentUserImpl.getInstance().getUser().getCharacters();
    }

    @Override
    public final PlayerCharacter getCurrentCharacter() {
        return CurrentUserImpl.getInstance().getUser().getCurrentCharacter();
    }

    @Override
    public final void setCurrentCharacter(final PlayerCharacter currentCharacter) {
        CurrentUserImpl.getInstance().getUser().setCurrentCharacter(currentCharacter);
    }

    @Override
    public final int getCoin() {
        return CurrentUserImpl.getInstance().getUser().getCoin();
    }

    @Override
    public final void setCoin(final int coin) {
        CurrentUserImpl.getInstance().getUser().setCoin(coin);
    }

    @Override
    public final void addCoin(final int coin) {
        CurrentUserImpl.getInstance().getUser().addCoin(coin);
    }

    @Override
    public final void subtractCoin(final int coin) {
        CurrentUserImpl.getInstance().getUser().subtractCoin(coin);
    }

    @Override
    public final void setCharacters(final Set<PlayerCharacter> character) {
        CurrentUserImpl.getInstance().getUser().setCharacters(character);
    }

    @Override
    public final void addCharacter(final PlayerCharacter character) {
        CurrentUserImpl.getInstance().getUser().addCharacter(character);
    }

    @Override
    public final void deleteCharacter(final PlayerCharacter character) {
        CurrentUserImpl.getInstance().getUser().deleteCharacter(character);
    }

    @Override
    public final List<String> getDataList() {
        return CurrentUserImpl.getInstance().getUser().getDataList();
    }

}
