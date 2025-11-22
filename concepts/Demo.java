class Computer{
    public void playMusic(){
        System.err.println("Music playing...");
    }

    public String getPen(int cost){
        if(cost >= 10){
            return "Pen";
        }
        return "Nothing";
    }
}

public class Demo {
    public static void main(String[] args){
        
        Computer comp = new Computer();
        comp.playMusic();
        String str = comp.getPen(10);
        System.out.println(str);

    }
}
