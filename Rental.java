class Rental
{
   private  Customer customer;
   private Car car;
   private int rentDays;

   Rental(Customer cu,Car cr,int d)
   {
    customer=cu;
    car=cr;
    rentDays=d;
   }
   public Customer getCustomer()
   {
    return customer;
   }
   public Car getCar()
   {
    return car;
   }
   public int getDays()
   {
      return rentDays;
   }
   public int getRentDays()
   {
    return rentDays;
   }
 
}