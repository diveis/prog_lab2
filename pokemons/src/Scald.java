import ru.ifmo.se.pokemon.*;
public class Scald extends PhysicalMove{
    public Scald() {
        super(Type.WATER, 80, 1);
    }

    @Override
    protected void applyOppEffects(Pokemon pokemon) {
        if (Math.random() < 0.3) {
            Effect.burn(pokemon);
        }
    }
    @Override
    protected String describe() {
        return ("применяет Scald");
    }

}
