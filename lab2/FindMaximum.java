public class FindMaximum {

	public static void main(String[] args){
        if(args.length > 0){
            int result;
            int value1 = Integer.parseInt(args[0]);
            int value2 = Integer.parseInt(args[1]);
            result = value1 > value2 ? value1 : value2;
            System.out.println(result);
        }





	}
}