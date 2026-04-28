package desafio.itau.springboot.dto;

import java.util.DoubleSummaryStatistics;

public class StatisticsResponse {

    private long count;
    private double sum;
    private double min;
    private double avg;
    private double max;


    public StatisticsResponse(DoubleSummaryStatistics stats) {
        this.sum = stats.getSum();
        this.count = stats.getCount();
        this.min = stats.getMin();
        this.avg = stats.getAverage();
        this.max = stats.getMax();
    }

    public long getCount() {
        return count;
    }

    public double getSum() {
        return sum;
    }

    public double getMin() {
        return min;
    }

    public double getAvg() {
        return avg;
    }

    public double getMax() {
        return max;
    }
}
