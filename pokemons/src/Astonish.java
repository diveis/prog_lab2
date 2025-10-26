import ru.ifmo.se.pokemon.*;
public class Astonish extends SpecialMove{
    int c = 0;
    public Astonish(){
        super(Type.FIGHTING, 30, 1);
    }
    @Override
    protected void applyOppEffects(Pokemon pokemon){
        if (Math.random() < 0.3 && pokemon.getLevel() >= 4){
            Effect.flinch(pokemon);
            c += 1;
        }
    }
    @Override
    protected String describe() {
        if (this.c == 1) {
            return "применяет Astoinish";
        }
        return "дерется без эфффектов";
    }
}
