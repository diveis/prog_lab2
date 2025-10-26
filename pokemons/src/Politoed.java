import ru.ifmo.se.pokemon.*;

public class Politoed extends Pokemon {
    public Politoed(String name, int level){
        super(name, level);
        setType(Type.WATER);
        setStats(90, 75, 75, 90, 100, 70);

    }
}
