public class FrogSimulation
{
    private final int goalDistance;

    private final int maxHops;

    public FrogSimulation(int dist, int numHops)
    {
        goalDistance = dist;
        maxHops = numHops;
    }

    private int hopDistance()
    {
        return (int) (Math.random() * 40 - 8);
    }

    public boolean simulate()
    {
        int totalDist = 0;
        for (int i = 0; i < maxHops; i++)
        {
            totalDist += hopDistance();
            if (totalDist < 0) return false;
            if (totalDist >= goalDistance) return true;
        }
        return false;
    }

    public double runSimulations(int num)
    {
        double increment = 0;
        for (int i = 0; i < num; i++)
        {
            if (simulate())
            {
                increment++;
            }

        }
        System.out.println(increment);
        System.out.println(num);
        System.out.println(increment / num);
        return increment / num;
    }
}
