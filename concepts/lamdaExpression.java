@FunctionalInterface  //only one methos exist in interface
interface I{
    //void show(int i);
    int add(int x, int y);
}

public class lamdaExpression {
    public static void main(String[] args) {
        // I obj = (int i) ->
        // {
        //     System.out.println("In show" + i);
        // };
        // obj.show(5);

        I obj = (i, j) -> i+ j;
        int result = obj.add(4,5);

        System.out.println(result);
    }
    
}
