public class string {
    public static void main(String[] args){
        //String str = new String("Ashok");
        String str = "Ashok";
        
        System.out.println("Hello " + str);
        System.out.println(str.concat(" Garje"));
        System.out.println(str.charAt(2));
        System.out.println(str.substring(3,5));
        System.out.println(str.contains("sho"));
        System.out.println(str.toUpperCase());
        System.out.println(str.toLowerCase());
        System.out.println(str.replace('A', 'a'));
        

        //StringBuffer and StringBuilder
        StringBuffer sb = new StringBuffer("Suraj");
        sb.append(" Balu"); //not work in String
        sb.insert(10, " Garje");
        sb.reverse();
        System.out.println(sb);

        /*
         * StrinBuilder and StringBuffer both are same,
         * the only differance is
         * StringBuffer is Thread safe
         * and StringBuilder is not.
         */
    }
}
