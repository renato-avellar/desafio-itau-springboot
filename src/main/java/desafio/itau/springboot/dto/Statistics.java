package desafio.itau.springboot.dto;

import java.util.DoubleSummaryStatistics;

public record Statistics(
        long count,
        double sum,
        double avg,
        double max,
        double min

){

    public Statistics(DoubleSummaryStatistics stats) {

        this(stats.getCount(), stats.getSum(), stats.getAverage(), stats.getMax(), stats.getMin());
    }
}
