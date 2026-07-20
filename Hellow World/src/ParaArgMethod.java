public class ParaArgMethod {
    public static void main(String [] args){
        System.out.println("Calling Method ....");
        int area = parameterMethod(7, 3);
        System.out.println(area);
        System.out.println("Method finished");
    }
    public static int parameterMethod(int height, int width) {
        //int area = height * width;
        //System.out.println("Total area is: "  + area);
        return height * width;

    }
}
