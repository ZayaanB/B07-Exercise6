public class GroceryStore extends Store {
    public GroceryStore() 
    {
        super("Groceries Express", new Sizing(new double[]{10, 20, 30}, new String[]{"small", "medium", "large", "x-large"}));
    }
}