import ru.ifmo.se.pokemon.*;
public class SwordDance extends PhysicalMove{
    public SwordDance() {
        super(Type.NORMAL, 0, 1);
    }
    @Override
    protected void applySelfEffects(Pokemon target) {
        target.setMod(Stat.ATTACK, 2);
    }
    @Override
    protected String describe(){
        return "использует Sword Dance";
    }
}
