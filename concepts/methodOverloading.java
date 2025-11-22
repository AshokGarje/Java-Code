class Calculator{
    int add(int n1, int n2){
        return n1+n2;
    }

    int add(int n1, int n2, int n3){
        return n1+n2+n3;
    }

    double add(double n1, int n2){
        return n1+n2;
    }
}

public class methodOverloading {
    public static void main(String[] args){

        Calculator calc = new Calculator();
        int res = calc.add(5, 6);

        System.out.println(res);
    }
}
