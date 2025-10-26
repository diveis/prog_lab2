import ru.ifmo.se.pokemon.*;

public class AerialAce extends PhysicalMove{
    public AerialAce() {
        super(Type.FIGHTING, 60, 1);
    }

    @Override
    protected String describe() {
        return ("применяет AerialAce");
    }

}
