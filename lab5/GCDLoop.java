public class GCDLoop {
    public static void main(String[] args) {
        int n1 = Integer.parseInt(args[0]);
        int n2 = Integer.parseInt(args[1]);
        int divisor;
        int result = 1;
        int small = n1;
        if(n2 < n1) small = n2;

        for(divisor = 1; divisor <= small; divisor++){
            if(n1 % divisor == 0 && n2 % divisor == 0){
                result = divisor;
            }
        }

        System.out.println("GCD of " + n1 + " and " + n2 + " = " + result);
    }
}
