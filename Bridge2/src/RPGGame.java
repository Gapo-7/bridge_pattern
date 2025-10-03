public class RPGGame extends Game {
    public RPGGame(GameEngine engine) {
        super(engine);
    }

    @Override
    public void play() {
        engine.render("RPG Game");
    }
}
