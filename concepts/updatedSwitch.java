public class updatedSwitch {
    public static void main(String[] args){
        int day = 4;
    
        String result = switch(day){
            case 1 -> "Sunday";
            case 2 -> "Monday";
            case 3 -> "Tuesday";
            case 4 -> {
                System.out.println("Middle of the week.");
                yield "Wednesday";         
            }
            case 5 -> "Thursday";
            case 6 -> "Friday";
            case 7 -> "Saturday";
            default -> "Invalid number";
        };

        System.out.println(result);
    }
}
