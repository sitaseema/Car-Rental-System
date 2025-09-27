class Car{
    private String carId;
    private String carName;
    private String model;
    private double basePrice;
    private boolean isAvailable;

    Car(String id,String name,String m,double p)
    {
        carId=id;
        carName=name;
        model=m;
        
        basePrice=p;
        isAvailable=true;
       
    }

    public String getId()
    {
        return carId;
    }
    public String getName()
    {
        return carName;
    }
    public String getModel()
    {
        return model;
    }
    public double getBasePrice()
    {
        return basePrice;
    }
    public boolean isAvailable()
    {
      
        
        return isAvailable;
    }

    public void rentCar()
    {
        isAvailable=false;
    }
    public void  returnCar()
    {
        isAvailable=true;
    }
    public double total(int days)
    {
        return (basePrice*days);
    }

    public String toString()
    {
        return "\n id : "+getId()+"\n name : "+getName()+"\n model : "+model+"\n basePrice : "+basePrice+"\n isAvailable : "+isAvailable();
    }
   
}