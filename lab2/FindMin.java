public class FindMin {
    public static void main(String[] args){
        int value1 = Integer.parseInt(args[0]);
        int value2 = Integer.parseInt(args[1]);
        int value3 = Integer.parseInt(args[2]);

        int result = Math.min(value1, value2);
        result = Math.min(result, value3);
        System.out.println(result);
    }
}
