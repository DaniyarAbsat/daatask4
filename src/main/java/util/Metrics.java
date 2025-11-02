package util;
public interface Metrics {
    void startTimer();
    long stopTimerNs();
    void inc(String counterName);
    long getCount(String counterName);
}
