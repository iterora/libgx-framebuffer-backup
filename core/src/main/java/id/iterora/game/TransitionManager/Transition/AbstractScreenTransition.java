package id.iterora.game.TransitionManager.Transition;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.GdxRuntimeException;

public abstract class AbstractScreenTransition implements ScreenTransition {
    protected Vector2 sizeScreen;
    protected TextureRegion texture;

    public AbstractScreenTransition(TextureRegion texture2, Vector2 sizeScreen2) {
        if (texture2 == null || texture2.getTexture() == null) {
            throw new GdxRuntimeException("Texture for transition is null");
        }
        this.texture = texture2;
        this.sizeScreen = sizeScreen2;
    }
}
