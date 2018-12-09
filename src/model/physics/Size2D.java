package model.physics;

import org.jbox2d.common.Vec2;

@SuppressWarnings("serial")
public class Size2D extends Vec2 {

    public Size2D(final int width, final int height) {
        super((float) width, (float) height);
    }

}
