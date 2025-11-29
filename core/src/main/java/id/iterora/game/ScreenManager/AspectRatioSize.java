package id.iterora.game.ScreenManager;

public enum AspectRatioSize {
    RATIO_16_9(320.0f, 180.0f),
    RATIO_18_9(360.0f, 180.0f),
    RATIO_19_9(380.0f, 180.0f);
    
    public final float height;
    public final float width;

    private AspectRatioSize(float width2, float height2) {
        this.width = width2;
        this.height = height2;
    }
}
