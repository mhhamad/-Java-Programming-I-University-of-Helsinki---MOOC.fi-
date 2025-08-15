
public class Statistics {

    private int count;
    private int sum;

    public void addNumber(int num) {
        count++;
        sum += num;
    }

    public int getCount() {
        return count;
    }

    public int sum() {
        return sum;
    }

    public double average() {
        if (count == 0) {
            return 0;
        }
        return 1.0 * sum / count;
    }

}
