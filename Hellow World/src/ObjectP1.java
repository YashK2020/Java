public class ObjectP1 {
    private static String pName;

    public static void main(String [] args){
       // ClassPokeman p1 = new ClassPokeman();
        // Defined new Object for class Pokeman and assigned to P1
      //  p1.name = "pikachu";  // name and and level are defined in class pokeman
      //  p1.level = 10;
         //  //System.out.print(p1.name  + " " + p1.level);
     //   p1.attack();  //attack is method defined in class which ahs print stmt inside it
        ClassPokeman p1 = new ClassPokeman( "Yash",  25);
        System.out.println(p1.level);
        p1.attack();
        }
}
