package Corejava;

public class Counter {
    private int count;

    public void increment()
    {
        synchronized (this)
        {
            count++;
        }

    }

    public int getCount() {
        return count;
    }
}
