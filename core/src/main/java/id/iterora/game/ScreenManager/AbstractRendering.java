package id.iterora.game.ScreenManager;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public abstract class AbstractRendering {
    protected SpriteBatch batch;

    public abstract void render();

    public AbstractRendering(SpriteBatch batch2) {
        this.batch = batch2;
    }
}
