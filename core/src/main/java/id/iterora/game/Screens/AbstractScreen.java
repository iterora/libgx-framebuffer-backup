package id.iterora.game.Screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.math.Vector2;
import id.iterora.game.Main;
import id.iterora.game.ScreenManager.GameRender;
import id.iterora.game.ScreenManager.UIRender;
import id.iterora.game.Util.DataContainer;

public abstract class AbstractScreen implements Screen {
    protected DataContainer container;
    protected GameRender gameRender;
    protected Main main = ((Main) Gdx.app.getApplicationListener());
    private byte margin = 5;
    protected int safeHeight = (180 - (this.margin * 2));
    protected int safeWidth = (320 - (this.margin * 2));
    protected UIRender uiRender;

    public abstract void actionListener();

    /* access modifiers changed from: protected */
    public Vector2 position(int x, int y) {
        Vector2 vector2 = new Vector2();
        vector2.x = (float) (this.margin + x);
        vector2.y = (float) (this.margin + y);
        return vector2;
    }

    /* access modifiers changed from: protected */
    public Vector2 centerXPosition(float uiWidth, float y) {
        Vector2 vector2 = new Vector2();
        vector2.x = ((float) this.margin) + ((((float) this.safeWidth) - uiWidth) / 2.0f);
        vector2.y = ((float) this.margin) + y;
        return vector2;
    }

    public AbstractScreen(UIRender uiRender2, GameRender gameRender2, DataContainer container2) {
        this.uiRender = uiRender2;
        this.gameRender = gameRender2;
        this.container = container2;
    }

    public UIRender getUiRender() {
        return this.uiRender;
    }

    public GameRender getGameRender() {
        return this.gameRender;
    }

    public void render(float delta) {
    }

    public void resize(int width, int height) {
    }

    public void pause() {
    }

    public void resume() {
    }

    public void hide() {
    }

    public void dispose() {
    }
}
