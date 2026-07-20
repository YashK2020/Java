public class ClassPokeman {
    String name;
    int level;
    ClassPokeman(){   // this is Constructor
        level = 1;
    }
    ClassPokeman(String pName, int pLevel) { // another Constructor
        name = pName;
        level = pLevel;
    }
        void attack() {
        System.out.print(name + "  attack!");
    }


}
