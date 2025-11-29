package id.iterora.game.TransitionManager;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import org.hawk.TransitionManager.Transition.ScreenTransition;
import org.tinylog.Logger;

public class TransitionManager {
    private float currentTransitionTime = 0.0f;
    private boolean isTransitioning = false;
    private SpriteBatch spriteBatch;
    private ScreenTransition transition;
    private TransitionCallback transitionCallback;
    private float transitionDuration = 1.0f;

    public void startTransition(SpriteBatch batch, ScreenTransition transition2, TransitionCallback callBack) {
        if (!this.isTransitioning) {
            Logger.debug((Object) "start transition process");
            this.spriteBatch = batch;
            this.transition = transition2;
            this.transitionCallback = callBack;
            this.isTransitioning = true;
        }
    }

    public void setTransitionDuration(float transitionDuration2) {
        this.transitionDuration = transitionDuration2;
    }

    public void update(float delta) {
        if (this.isTransitioning) {
            this.currentTransitionTime += delta;
            float progress = Math.min(this.currentTransitionTime / this.transitionDuration, 1.0f);
            this.transition.render(this.spriteBatch, progress);
            if (progress >= 1.0f) {
                finishTransition();
            }
        }
    }

    private void finishTransition() {
        Logger.debug((Object) "finish transition, reset the value");
        this.isTransitioning = false;
        this.currentTransitionTime = 0.0f;
        if (this.transitionCallback != null) {
            this.transitionCallback.onTransitionComplete();
        }
        this.transitionDuration = 1.0f;
    }

    public boolean isTransitioning() {
        return this.isTransitioning;
    }
}
