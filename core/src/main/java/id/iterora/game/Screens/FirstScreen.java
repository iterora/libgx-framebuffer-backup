package id.iterora.game.Screens;

import id.iterora.game.ScreenManager.GameRender;
import id.iterora.game.ScreenManager.UIRender;
import id.iterora.game.Util.DataContainer;
import org.tinylog.Logger;

public class FirstScreen extends AbstractScreen {
    public FirstScreen(UIRender uiRender, GameRender gameRender, DataContainer container) {
        super(uiRender, gameRender, container);
    }

    public void actionListener() {
    }

    public void show() {
        Logger.debug((Object) "switch screen active");
    }
}
