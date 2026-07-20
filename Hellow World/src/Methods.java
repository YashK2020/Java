public class Methods {
    public static void main(String[] args){
        System.out.println("Calling Method");
        Yash();
        System.out.println("Finshed Method");
    }

    public static void Yash(){
        for (int i = 1; i < 10 ; i ++){
            if (i==5){
                return;
            }
            System.out.println(i);
        }
    }
}
