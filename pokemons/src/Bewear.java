import ru.ifmo.se.pokemon.*;

public class Bewear extends Pokemon{
    public Bewear(String name, int level){
        super(name, level);
        setType(Type.NORMAL, Type.FIGHTING);
        setStats(120, 125, 80, 55, 60,60);
    }
}