package id.iterora.game;

import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import id.iterora.game.ScreenManager.ApplicationScreen;
import id.iterora.game.Screens.FirstScreen;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */

public class Main extends ApplicationScreen {
    FirstScreen splashScreen;

    public void create() {
        super.create();
        this.splashScreen = new FirstScreen(this.uiRender, this.gameRender, this.dataContainer);
        setFirstScreen(this.splashScreen);
    }

    public OrthographicCamera getVirtualCamera() {
        return this.virtualCamera;
    }

    public OrthographicCamera getMainCamera() {
        return this.mainCamera;
    }

    public SpriteBatch getSpriteBatch() {
        return this.batch;
    }
}
