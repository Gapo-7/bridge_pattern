public class FPSGame extends Game {
    public FPSGame(GameEngine engine) {
        super(engine);
    }

    @Override
    public void play() {
        engine.render("FPS Game");
    }
}
