public class TollDevice {
    private String name;
    private double inside;


    public TollDevice(String name, double inside){
        this.name=name;
        this.inside=inside;
    }
    

    //PROSTHHKH POSOU  
    public void addAmount(double addMoney){
        if(addMoney>0){
            inside= inside + addMoney;
            System.out.println("Prostethhkan:"+ addMoney);
            System.out.println("Yparxoun" + inside);
        }
        else{
            System.err.println("Den einai egkuro");
        }
    }


    //PLHRWMH 
    public boolean pay(double payMoney){
        if(payMoney<=0 || inside<payMoney){
            System.err.println("Den eiani egkuro");
            return false;
        }

        if(inside>=payMoney){
            inside=inside-payMoney;
            System.out.println("To poso pou plhrwse einai:" + payMoney);
            System.out.println("To poso pou sou exei apomeinei einai:" + inside);
            return true;
        }
        else{
            System.out.println("Den einai egkuro");
            return false;
        }
    }


    public String getName(){
        return name;
    }

    public double getInside(){
        return inside;
    }

}
