public class CarClass
{

    String brand;
    String Colour;
    int maxSpeed;

    //Method for reusable
    void displaydetails()
    {
        System.out.println("Brand:" +brand);
        System.out.println("Colour:" +Colour);
        System.out.println("Colour:" +maxSpeed +"km/h");
    }
    public static void main (String[]Args)
    {
        //Creation of Object
          CarClass Car1 = new CarClass();
          Car1.maxSpeed =120;
          Car1.brand = "Toyoto";
          Car1.Colour ="Black";
          Car1.displaydetails();
          System.out.println();

        CarClass Car2 = new CarClass();
        Car2.maxSpeed =330;
        Car2.brand = "Tesla";
        Car2.Colour ="Silver";
        Car2.displaydetails();



    }
}
