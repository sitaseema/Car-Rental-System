class Customer{
    private String customerId;
    private String custumerName;

    Customer(String id,String name)
    {
        customerId=id;
        custumerName=name;
    }
    public String getId()
    {
        return customerId;
    }
    public String getName()
    {
        return custumerName;
    }
     public String toString()
    {
        return "\n id : "+getId()+"\n name : "+getName();
    }
}