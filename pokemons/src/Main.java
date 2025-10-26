import ru.ifmo.se.pokemon.*;
public class Main{
    public static void main(String[] args) {
        Battle b = new Battle();
        Bruxish p1 = new Bruxish("Bruxish", 3);
        Bewear p2 = new Bewear("Bewear", 5);
        Stufful p3 = new Stufful("Stufful", 5);
        Poliwag p4 = new Poliwag("Poliwag", 5);
        Poliwhirl p5 = new Poliwhirl("Poliwhirl", 5);
        Politoed p6 = new Politoed("Politoed", 5);
        b.addAlly(p1);
        b.addAlly(p2);
        b.addAlly(p3);
        b.addFoe(p4);
        b.addFoe(p5);
        b.addFoe(p6);
        b.go();
    }
}