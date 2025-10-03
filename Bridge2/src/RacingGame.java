public class RacingGame extends Game {
    public RacingGame(GameEngine engine) {
        super(engine);
    }

    @Override
    public void play() {
        engine.render("Racing Game");
    }
}
