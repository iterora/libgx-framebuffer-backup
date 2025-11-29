package id.iterora.game.ScreenManager;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.Array;
import org.tinylog.Logger;

public class GameRender extends AbstractRendering {
    private Array<CallableRender> listOfUi = new Array<>();

    public GameRender(SpriteBatch batch) {
        super(batch);
    }

    public void render() {
        for (int i = 0; i <= this.listOfUi.size - 1; i++) {
            this.listOfUi.get(i).draw(this.batch);
        }
    }

    public void appendUI(CallableRender callableRender) {
        this.listOfUi.add(callableRender);
    }

    public Array<CallableRender> getListOfUi() {
        return this.listOfUi;
    }

    public void clear() {
        Logger.debug((Object) "clearing ui list");
        this.listOfUi.clear();
    }
}
