interface BoardingService{
    void boardPassenger();
}
abstract class Passenger{
    protected int passID;
    protected String passName;
    protected int age;
    protected double lugWeight;
    static int totPass=0;
    public Passenger(int passID,String passName,int age,double lugWeight){
        this.passID=passID;
        this.passName=passName;
        this.age=age;
        this.lugWeight=lugWeight;
        totPass++;
    }
    abstract double calExtraLugFee();
    public void displayPass(){
        System.out.println("Pass id is "+passID);
        System.out.println("Pass name is "+passName);
        System.out.println("Pass age is "+age);
        System.out.println("Luggage weight is "+lugWeight);
    }
}
class VIP extends Passenger{
    public VIP(int passID,String passName,int age,double lugWeight){
        super(passID,passName,age,lugWeight);
    }
    @Override
    double calExtraLugFee(){
        if(lugWeight>25)
            return (lugWeight-25)*200;
        return 0;
    }
}
class Regular extends Passenger{
    public Regular(int passID,String passName,int age,double lugWeight){
        super(passID,passName,age,lugWeight);
    }
    @Override
    double calExtraLugFee(){
        if(lugWeight>15)
            return (lugWeight-15)*500;
        return 0;
    }
}
class Flight{
    private int flID;
    private String flName;
    private String dest;
//Simulate boarding process


    private double price;
    public Flight(int flID,String flName,String dest,double price){
        this.flID=flID;
        this.flName=flName;
        this.dest=dest;
        this.price=price;
    }
    public double getPrice(){
        return price;
    }
    public String getFlName(){
        return flName;
    }
    public int getFlID(){
        return flID;
    }
    public String getDest(){
        return dest;
    }
    public void displayFlight(){
        System.out.println("Flight name is "+flName);
        System.out.println("Flight ID is "+flID);
        System.out.println("Flight dest is "+dest);
        System.out.println("Flight price is "+price);
    }
}
class TicketBooking implements BoardingService{
    public Passenger p;
    public Flight f;
    static int totBooking=0;
    public TicketBooking(Passenger p,Flight f){
        this.p=p;
        this.f=f;
        totBooking++;
    }
    public double calFinalAmt(){
        return f.getPrice()+p.calExtraLugFee();
    }
    @Override
    public void boardPassenger(){
        System.out.println("Passenger boarded successfully");
    }
    public void genBoardPass(){
        System.out.println("------BOARDING PASS------");
        p.displayPass();
        f.displayFlight();
        System.out.println("Extra lug fee is Rs. "+p.calExtraLugFee());
        System.out.println("-------------------------");
    }
}
class AirportStats{
    public static void displayAirport(){
        System.out.println("-----AIRPORT STATS------");
        System.out.println("Total passengers are "+Passenger.totPass);
        System.out.println("Total bookings are "+TicketBooking.totBooking);
    }
}
class Main{
    public static void main(String[] args){
        Flight f1=new Flight(101,"INDIGO","Singapore",35000);
        Passenger p1=new VIP(1,"John",35,28);
        Passenger p2=new Regular(2,"Jake",25,16);
        TicketBooking t=new TicketBooking(p1,f1);
        t.genBoardPass();
        t.boardPassenger();
        AirportStats.displayAirport();
    }
}

