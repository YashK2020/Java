public class Ternary {
    public static void main(String[] args){
        int num = 7;
        String msg;
        //msg = num > 4 ? "num is greater" : "num is not greater";
        msg = num > 10
                ?
                "num is greater" :
                "num is not greater";
        System.out.println(msg);
    }
}
