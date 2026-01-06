class Factorial{
    public static void manin(String[] args){
        int n = Integer.parseInt(args[0]);
        int result =0;
        for (int i=1;i<=n;i++){
            result=result*i;
        }
        System.out.println("Factorial of"+n+"="+result);

    }
}