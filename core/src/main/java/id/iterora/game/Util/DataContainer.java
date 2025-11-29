package id.iterora.game.Util;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.assets.AssetDescriptor;
import com.badlogic.gdx.assets.AssetErrorListener;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.utils.Disposable;
import org.tinylog.Logger;

public class DataContainer implements Disposable {
    public static final String widgetTextureAtlas = "widget.atlas";
    private AssetManager assetManager;
    private TextureAtlas widgetAtlas;

    public void start() {
        Logger.debug((Object) "start to load asset");
        this.assetManager = new AssetManager();
        this.assetManager.setErrorListener(new AssetErrorListener() {
            public void error(AssetDescriptor assetDescriptor, Throwable throwable) {
                Logger.warn("error when loading asset {}", throwable, assetDescriptor.fileName);
                Logger.error("error message :  {} ", throwable.getMessage());
                Gdx.app.exit();
            }
        });
    }

    public boolean assetLoadStatus() {
        if (!this.assetManager.update()) {
            return false;
        }
        Logger.debug((Object) "asset already loaded and injected to variable");
        return true;
    }

    private void injectToVariable() {
    }

    public TextureAtlas getWidgetAtlas() {
        return this.widgetAtlas;
    }

    public void dispose() {
        this.assetManager.dispose();
        Logger.debug((Object) "successfully perform dispose");
    }
}
