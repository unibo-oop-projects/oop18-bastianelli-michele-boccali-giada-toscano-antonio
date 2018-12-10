package common;

import common.events.Event;

/**
 * Event generated when a coin is got by the player.
 */
public class CoinEvent implements Event {

    private int coinValue;

    public CoinEvent(int coinValue) {
        this.coinValue = coinValue;
    }

    public int getCoinValue() {
        return coinValue;
    }
}
