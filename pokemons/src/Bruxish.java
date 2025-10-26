import ru.ifmo.se.pokemon.*;

public class Bruxish extends Pokemon {
    public Bruxish(String name, int level){
        super(name, level);
        setType(Type.WATER, Type.PSYCHIC);
        setStats(68, 105, 70, 70, 70, 92);
        setMove(new SwordDance(), new Astonish());
    }
}