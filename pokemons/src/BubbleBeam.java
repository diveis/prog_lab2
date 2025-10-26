import ru.ifmo.se.pokemon.*;
public class BubbleBeam extends PhysicalMove{
    public BubbleBeam() {
        super(Type.WATER, 80, 1);
    }

    @Override
    protected void applyOppEffects(Pokemon pokemon) {
        if (Math.random() < 0.1) {
            pokemon.setMod(Stat.SPEED, -1);
        }
    }
    @Override
    protected String describe() {
        return ("применяет Scald");
    }

}
