import ru.ifmo.se.pokemon.*;
public class DragonClaw extends PhysicalMove{
    public DragonClaw() {
        super(Type.FIGHTING, 80, 1);
    }

    @Override
    protected String describe() {
        return ("применяет Dragon Claw");
    }

}
