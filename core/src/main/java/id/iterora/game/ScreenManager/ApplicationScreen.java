package id.iterora.game.ScreenManager;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.FrameBuffer;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.ScreenUtils;
import id.iterora.game.Screens.AbstractScreen;
import id.iterora.game.TransitionManager.Transition.AbstractScreenTransition;
import id.iterora.game.TransitionManager.Transition.HorizontalTransition;
import id.iterora.game.TransitionManager.TransitionCallback;
import id.iterora.game.TransitionManager.TransitionManager;
import id.iterora.game.Util.DataContainer;
import org.tinylog.Logger;

public class ApplicationScreen implements ApplicationListener {
    protected float aspectRatioHeight;
    protected float aspectRatioWidth;
    protected float basicHeight = 180.0f;
    protected float basicWidth = 360.0f;
    protected SpriteBatch batch;
    protected AbstractScreen currentScreen;
    protected DataContainer dataContainer;
    protected Vector2 drawingPostion;
    private boolean flagDataContainerLoader = false;
    protected FrameBuffer frameBuffer;
    protected FrameBuffer frameBufferBox2d;
    protected GameRender gameRender;
    public HorizontalTransition horizontalTransition;
    protected OrthographicCamera mainCamera;
    protected AbstractScreen nextScreen;
    private final String textureNameForTransition = "button";
    private TransitionManager transitionManager;
    protected UIRender uiRender;
    protected float userScreenHeight;
    protected float userScreenWidth;
    protected OrthographicCamera virtualCamera;

    public void create() {
        Logger.info((Object) "Application started");
        this.batch = new SpriteBatch();
        this.gameRender = new GameRender(this.batch);
        this.uiRender = new UIRender(this.batch);
        this.transitionManager = new TransitionManager();
        this.dataContainer = new DataContainer();
        this.userScreenWidth = (float) Gdx.graphics.getBackBufferWidth();
        this.userScreenHeight = (float) Gdx.graphics.getBackBufferHeight();
        this.dataContainer.start();
        aspectRatioConfiguration();
        this.frameBuffer = new FrameBuffer(Pixmap.Format.RGBA8888, (int) this.basicWidth, (int) this.basicHeight, false);
        applyFullScreenMode();
        buildAspectRatioWithIntegerScaling();
        setupCamera();
        setDrawingPostion();
    }

    private void setDrawingPostion() {
        this.drawingPostion = new Vector2((((float) Gdx.graphics.getWidth()) - this.aspectRatioWidth) / 2.0f, (((float) Gdx.graphics.getHeight()) - this.aspectRatioHeight) / 2.0f);
    }

    private void aspectRatioConfiguration() {
        float userRatio = this.userScreenWidth / this.userScreenHeight;
        if (userRatio <= 1.7777778f) {
            this.basicWidth = AspectRatioSize.RATIO_16_9.width;
            this.basicHeight = AspectRatioSize.RATIO_16_9.height;
        } else if (userRatio <= 1.7777778f || userRatio > 2.1111112f) {
            this.basicWidth = AspectRatioSize.RATIO_19_9.width;
            this.basicHeight = AspectRatioSize.RATIO_19_9.height;
        } else {
            this.basicWidth = AspectRatioSize.RATIO_18_9.width;
            this.basicHeight = AspectRatioSize.RATIO_18_9.height;
        }
        Logger.debug("user basic aspect ratio is {} x {}", Float.valueOf(this.basicWidth), Float.valueOf(this.basicHeight));
    }

    /* access modifiers changed from: protected */
    public void setFirstScreen(AbstractScreen screen) {
        this.currentScreen = screen;
    }

    private void setupCamera() {
        this.virtualCamera = new OrthographicCamera(this.basicWidth, this.basicHeight);
        this.virtualCamera.position.set(this.basicWidth / 2.0f, this.basicHeight / 2.0f, 0.0f);
        this.virtualCamera.update();
        this.mainCamera = new OrthographicCamera(this.userScreenWidth, this.userScreenHeight);
        this.mainCamera.position.set(this.userScreenWidth / 2.0f, this.userScreenHeight / 2.0f, 0.0f);
        this.mainCamera.update();
        Logger.debug((Object) "success initialize camera");
    }

    private void buildAspectRatioWithIntegerScaling() {
        int scaleInt = (int) Math.min(this.userScreenWidth / this.basicWidth, this.userScreenHeight / this.basicHeight);
        this.aspectRatioWidth = this.basicWidth * ((float) scaleInt);
        this.aspectRatioHeight = this.basicHeight * ((float) scaleInt);
        Logger.debug("user screen {} x {}", Float.valueOf(this.userScreenWidth), Float.valueOf(this.userScreenHeight));
        Logger.debug("integer scaling {}", Integer.valueOf(scaleInt));
        Logger.debug("result for aspect ratio size {} x {}", Float.valueOf(this.aspectRatioWidth), Float.valueOf(this.aspectRatioHeight));
    }

    private void applyFullScreenMode() {
        Gdx.graphics.setWindowedMode((int) this.userScreenWidth, (int) this.userScreenHeight);
        Gdx.graphics.setFullscreenMode(Gdx.app.getGraphics().getDisplayMode());
    }

    public void switchScreen(AbstractScreen screen, AbstractScreenTransition transition, float duration) {
        Logger.debug("switch screen to {}", screen.getClass());
        this.nextScreen = screen;
        this.currentScreen.hide();
        if (((double) duration) != 0.0d) {
            this.transitionManager.setTransitionDuration(duration);
        }
        this.transitionManager.startTransition(this.batch, transition, new TransitionCallback() {
            public void onTransitionComplete() {
                ApplicationScreen.this.renderCurrentScreen();
            }
        });
        Logger.debug((Object) "trigger system gc");
        System.gc();
    }

    public void render() {
        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            Gdx.app.exit();
        }
        if (!this.flagDataContainerLoader && this.dataContainer.assetLoadStatus()) {
            this.flagDataContainerLoader = true;
            this.currentScreen.show();
        }
        this.frameBuffer.begin();
        ScreenUtils.clear(Color.BLACK);
        this.batch.setProjectionMatrix(this.virtualCamera.combined);
        if (this.currentScreen != null) {
            this.currentScreen.getGameRender().render();
        }
        this.batch.begin();
        if (this.currentScreen != null && !this.uiRender.getListOfUi().isEmpty()) {
            this.currentScreen.getUiRender().render();
        }
        if (!this.transitionManager.isTransitioning()) {
            this.currentScreen.actionListener();
        }
        this.transitionManager.update(Gdx.graphics.getDeltaTime());
        this.batch.end();
        ((Texture) this.frameBuffer.getColorBufferTexture()).setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest);
        this.frameBuffer.end();
        ScreenUtils.clear(Color.BLACK);
        this.batch.setProjectionMatrix(this.mainCamera.combined);
        this.batch.begin();
        this.batch.draw((Texture) this.frameBuffer.getColorBufferTexture(), this.drawingPostion.x, this.drawingPostion.y, this.aspectRatioWidth, this.aspectRatioHeight, 0.0f, 0.0f, 1.0f, 1.0f);
        this.batch.end();
    }

    /* access modifiers changed from: protected */
    public void renderCurrentScreen() {
        Logger.info((Object) "render new screen");
        this.uiRender.clear();
        this.gameRender.clear();
        this.currentScreen.dispose();
        this.currentScreen = this.nextScreen;
        this.currentScreen.show();
        this.nextScreen = null;
    }

    private void initTransition() {
        this.horizontalTransition = new HorizontalTransition(this.dataContainer.getWidgetAtlas().findRegion("button"), new Vector2(this.basicWidth, this.basicHeight));
        Logger.debug((Object) "transition initialization finish");
    }

    public void pause() {
    }

    public void resize(int width, int height) {
    }

    public void resume() {
    }

    public void dispose() {
        this.batch.dispose();
        this.frameBuffer.dispose();
        this.dataContainer.dispose();
        if (this.currentScreen != null) {
            this.currentScreen.dispose();
        }
        if (this.nextScreen != null) {
            this.nextScreen.dispose();
        }
        Logger.debug((Object) "successfully perform dispose");
    }
}
