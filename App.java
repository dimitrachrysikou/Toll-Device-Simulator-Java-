public class App {
    public static void main(String[] args){

        TollDevice t1=new TollDevice(("ABC123"),25);

        t1.addAmount(10);

        t1.pay(2.5);


       System.out.println("   To teliko poso pou sou exei apomeinei einai:" + t1.getInside());
    }
}
