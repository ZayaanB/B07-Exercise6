public class Sizing 
{
    double[] limits;
    String[] sizes;

    public Sizing(double[] limits, String[] sizes) 
    {
        this.limits = limits;
        this.sizes = sizes;
    }

    public String determineBoxSize(Boxed item) 
    {
        double max = Math.max(item.getLength(), Math.max(item.getWidth(), item.getHeight()));
        for (int i = 0; i < limits.length; i++) 
        {
            if (max < limits[i])
            {
                return sizes[i];
            }
        }
        return sizes[limits.length];
    }
}