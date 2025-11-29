package id.iterora.game.Util;

import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.utils.NinePatchDrawable;

public class TextureUtil {
    public static NinePatchDrawable getDrawable(String name, TextureAtlas atlas) {
        return new NinePatchDrawable((NinePatchDrawable) new Skin(atlas).getDrawable(name));
    }
}
