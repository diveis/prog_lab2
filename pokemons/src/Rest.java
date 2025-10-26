import ru.ifmo.se.pokemon.*;
public class Rest extends PhysicalMove{
    public Rest() {
        super(Type.PSYCHIC, 0, Math.random());
    }

    @Override
    protected void applySelfEffects(Pokemon pokemon) {
        Effect healing = new Effect().turns(2).stat(Stat.HP, 10000);
    }

    @Override
    protected String describe() {
        return ("использует Rest и восстанавливает hp");
    }

}
