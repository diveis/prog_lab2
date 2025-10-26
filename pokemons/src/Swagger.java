import ru.ifmo.se.pokemon.*;
public class Swagger extends PhysicalMove{
    public Swagger() {
        super(Type.NORMAL, 60, 0.85);
    }
    @Override
    protected void applyOppEffects(Pokemon pokemon) {
        pokemon.setMod(Stat.ATTACK, 2);
        Effect.confuse(pokemon);
    }
    @Override
    protected String describe() {
        return ("применяет Swagger");
    }

}