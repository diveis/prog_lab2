import ru.ifmo.se.pokemon.*;
public class WaterGun extends PhysicalMove{
    public WaterGun() {
        super(Type.WATER, 40, 1);
    }

    @Override
    protected String describe() {
        return ("применяет Water Gun");
    }

}
