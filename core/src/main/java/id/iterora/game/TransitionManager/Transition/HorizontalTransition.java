package id.iterora.game.TransitionManager.Transition;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Vector2;
import org.tinylog.Logger;

public class HorizontalTransition extends AbstractScreenTransition {
    public HorizontalTransition(TextureRegion texture, Vector2 sizeScreen) {
        super(texture, sizeScreen);
        Logger.debug((Object) "success initialize horizontal transition");
    }

    public void render(SpriteBatch batch, float progress) {
        batch.draw(this.texture, (-this.sizeScreen.x) + (this.sizeScreen.x * progress), 0.0f, this.sizeScreen.x, this.sizeScreen.y);
    }
}
