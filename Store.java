import java.util.HashSet;

public class Store {
    HashSet<Boxed> items = new HashSet<Boxed>();
    String deliveryService;
    Sizing sizingPolicy;

    public Store(String deliveryService, Sizing sizingPolicy) 
    {
        this.deliveryService = deliveryService;
        this.sizingPolicy = sizingPolicy;
    }

    public void addItem(Boxed item) 
    { 
        items.add(item); 
    }

    public void removeItem(Boxed item) 
    { 
        items.remove(item); 
    }

    public boolean itemExists(Boxed item)
    { 
        return items.contains(item); 
    }

    public void deliver(Boxed item, Customer customer) 
    {
        if (itemExists(item)) 
        {
            System.out.println("Delivering " + item);
            System.out.println("Delivery service: " + deliveryService);
            System.out.println("Box size: " + sizingPolicy.determineBoxSize(item));
            System.out.println("Address: " + customer.getPostalCode());
            removeItem(item);
        }
    }
}