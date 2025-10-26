import ru.ifmo.se.pokemon.*;

public class Stufful extends Pokemon{
    public Stufful(String name, int level){
        super(name, level);
        setType(Type.NORMAL, Type.FIGHTING);
        setStats(70, 75, 50, 45, 50, 50);
        setMove(new RockSlide(), new AerialAce(), new Swagger());
    }
}