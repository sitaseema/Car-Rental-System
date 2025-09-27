import java.util.Scanner;
import java.util.ArrayList;

class CarRentalSystem{

   private ArrayList<Customer> customerList;
   private ArrayList<Car> carList;
   private ArrayList<Rental> rentalList;

   static Scanner sc=new Scanner(System.in);

   CarRentalSystem()
   {
     customerList=new ArrayList<>();
     carList=new ArrayList<>();
     rentalList=new ArrayList<>();

   }
   public void addCar(Car car)
   {
     carList.add(car);
   }
   public void addCutomer(Customer customer)
   {
    customerList.add(customer);
   }

   public void rentCar(Customer customer,Car car,int days)
   {
      if(car.isAvailable())
      {
         car.rentCar();
         rentalList.add(new Rental(customer , car, days));
         System.out.println("car rented successfully...");
      }
      else{
        System.out.println("specified car not available...");
      }
   }

   public void releaseCar(Car c)
   {
      Rental rental=null;
      for(Rental r: rentalList)
      {
        if(r.getCar()==c)
        {
            rental=r;
        }
      }
      if(rental!=null)
      {
        rental.getCar().returnCar();
        rentalList.remove(rental);
        System.out.println("car returned successfully...");
      }
      else{
        System.out.println("this car is not rented...");
      }
   }

   public void showRentalInformation()
   {
      for(Rental r:rentalList)
      {
         System.out.println("customer details :");
         System.out.println(r.getCustomer());
         System.out.println("car details :");
         System.out.println(r.getCar());
         System.out.println("number of rental days :");
         System.out.println(" number of days : "+r.getDays());
      }
   }

   public void menu()
   {
      System.out.println("============ WELCOME TO CAR RENTAL SYSTEM ============");

      System.out.println("1.rent car");
      System.out.println("2.return car");
      System.out.println("3. show rental information");
      System.out.println("4.exit");

      String ch="y";

      while(ch.equals("y"))
      {
          int choice=80;

          System.out.println("Enter your choice :");
          choice=sc.nextInt();

          switch(choice)
          {
             case 1:
                System.out.println(" -------rent car now---------");

                System.out.println("\n Enter your details...");
                System.out.println("Enter your id : ");
                String id=sc.next();
                System.out.println("Enter yor name : ");
                String  name=sc.next();



                System.out.println();
                System.out.println();
                

                System.out.println(" ------- showing the available cars -------");

                for(Car c: carList)
                {
                    if(c.isAvailable())
                    {
                        System.out.println(c);
                    }
                }

                System.out.println();
                System.out.println("Enter car id which  you want to rent : ");
                String cId=sc.next();
                System.out.println("Enter number of days you want to rent car :");
                int days=sc.nextInt();
                
                
                for(Car c:carList)
                {
                    if(c.getId().equals(cId))
                    {
                        
                         System.out.println(" your receipt will be ...");
                         System.out.println("name           : "+name);
                         System.out.println("car name       : "+c.getName());
                         System.out.println("car model      : "+c.getModel());
                         System.out.println("number of days : "+days);
                        System.out.println("total price    : "+c.total(days));

                        System.out.println("Enter c if renting this car is confirm : ");
                        String confirm=sc.next();


                        if(confirm.equals("c"))
                        {
                           
                           
                           rentCar(new Customer(id,name),c,days);
                          
                           

                        }
                        else{
                           System.out.println("rent cancelled...");
                        }

                        break;
                    }
                }


                break;
             case 2:
                System.out.println("return car now...");
                System.out.println("enter car id which you want to return : ");
                String ccid=sc.next();
                Car c1=null;
                for(Car c:carList)
                {
                  if(c.getId().equals(ccid))
                  {
                      c1=c;
                      break;

                  }
                }
                if(c1!=null)
                {
                  releaseCar(c1);
                  
                }
                else{
                  System.out.println("car does not exist ");
                }
                break;
             case 3:
                showRentalInformation();
                break;
             case 4:
               System.out.println("thank you for coming to  our car rental system...");

          }

          System.out.println("if you want to continue(y/n) :");
          ch=sc.next();

      }

      System.out.println("========== thank you for coming to  our car rental system ==============");
      

   }



   public static void main(String[] args)
   {
      CarRentalSystem r=new CarRentalSystem();
      Car c1=new Car("C001","BENZO","GEN4",3000);
      Car c2=new Car("C002","ROLL ROYS","GEN5",8000);
      Car c3=new Car("C003","MERCIDIESE","GEN6",9000);
      r.addCar(c1);
      r.addCar(c2);
      r.addCar(c3);

      r.menu();

   }
    
}

