package controller;

import common.CommonStrings;

/**
 * HUD implementation. Must be initialized.
 */
public class HUDImpl implements HUD {

    private int coins;
    private int maxHeight;

    @Override
    public final void init(final int maxHeight, final int coins) {
        this.maxHeight = maxHeight;
        this.coins = coins;
    }

    @Override
    public final void addCoins(final int coins) {
        this.coins += coins;
    }

    @Override
    public final void removeCoins(final int coins) {
        this.coins -= coins;
    }

    @Override
    public final int getCoins() {
        return this.coins;
    }

    @Override
    public final int getMaxHeight() {
        return maxHeight;
    }

    @Override
    public final void setMaxHeight(final int maxHeight) {
        if (maxHeight + CommonStrings.WINDOW_HEIGHT > this.maxHeight) {
            this.maxHeight = maxHeight + CommonStrings.WINDOW_HEIGHT;
        }
    }

}
