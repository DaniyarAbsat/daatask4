package util;
import java.util.concurrent.ConcurrentHashMap;
public class SimpleMetrics implements Metrics {
    private long start;
    private ConcurrentHashMap<String, Long> counts = new ConcurrentHashMap<>();
    public void startTimer(){ start = System.nanoTime(); }
    public long stopTimerNs(){ return System.nanoTime() - start; }
    public void inc(String c){ counts.merge(c, 1L, Long::sum); }
    public long getCount(String c){ return counts.getOrDefault(c, 0L); }
}
