public class inheritance {
    public static void main(String[] args){
        scientificCalc obj = new scientificCalc();
        int add = obj.add(5, 10);
        int sub = obj.sub(45, 20);
        int mul = obj.multi(7, 8);
        int div = obj.div(81, 9);
        double pow = obj.pow(4,6);

        System.out.println(add +" " + sub +" " + " " + mul +" " + div + " "+ pow);
    }
}
