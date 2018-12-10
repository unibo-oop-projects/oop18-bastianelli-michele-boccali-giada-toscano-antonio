package controller;

import java.util.Iterator;
import java.util.Random;
import java.util.Set;

import org.jbox2d.common.Vec2;

import common.Log;
import controller.entities.Coin;
import controller.entities.Enemy;
import controller.entities.Platform;
import enumerators.CoinType;
import enumerators.Level;
import factories.AbstractFactory;
import utils.EntityCreationUtils;

public class CoinGenerator {
    
    private static final int MAX_COINS = 4;
    private static final Random RANDOM = new Random();
    private Level level;
    private CoinType coinType;

    public CoinGenerator() {
    }
    
    public void update() {
        final Set<Coin> coins = GameController.getInstance().getGameModel().getCoinSet();

        final Set<Platform> platforms = GameController.getInstance().getGameModel().getPlatformSet();
        if (coins.size() < MAX_COINS) {
            if (platforms.size() > 0) {
                 Platform platform = GameController.getInstance().getGameModel().getTopPlatform();
                 generateCoin(platform);
            }
        }
    }


    private void generateCoin(final Platform platform) {
        final Vec2 pos = EntityCreationUtils.getPositionOnPlatform(platform, coinType.getWidth(), coinType.getHeight());
        final Coin coin = AbstractFactory.createCoin(this.coinType, pos);
        GameController.getInstance().getGameModel().addEntityToMap(coin, coin.getBody());
        Log.add("generated coin on " + pos.x + "-" + pos.y);
    }

    public void init(final Level level, final CoinType coinType) {
        this.level = level;
        this.coinType = coinType;
    }
}
