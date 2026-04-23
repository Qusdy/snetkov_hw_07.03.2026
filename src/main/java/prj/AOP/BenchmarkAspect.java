package prj.AOP;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.Instant;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicReference;

@Component
@Aspect
public class BenchmarkAspect {
    Map<String, List<BenchmarkInfo>> benchmarkMap = new ConcurrentHashMap<>();

    @Before("@annotation(prj.AOP.Benchmark)")
    public void startCounting(JoinPoint joinPoint) {
        String method = joinPoint.getSignature().toString();
        if (!benchmarkMap.containsKey(method))
            benchmarkMap.put(method, new CopyOnWriteArrayList<>());
        benchmarkMap.get(method).add(new BenchmarkInfo(Instant.now()));
    }

    @AfterReturning("@annotation(prj.AOP.Benchmark)")
    public void stopCountingSuccess(JoinPoint joinPoint) {
        String method = joinPoint.getSignature().toString();
        Instant now = Instant.now(), start = benchmarkMap.get(method).getLast().start;
        benchmarkMap.get(method).getLast().end = now;
        benchmarkMap.get(method).getLast().time = Duration.between(start, now).toNanos();
    }

    @AfterThrowing("@annotation(prj.AOP.Benchmark)")
    public void stopCountingFailure(JoinPoint joinPoint) {
        String method = joinPoint.getSignature().toString();
        benchmarkMap.get(method).removeLast();
    }

    public String getMethod(String methodName) {
        AtomicReference<String> method = new AtomicReference<>();
        benchmarkMap.forEach((a, b) -> {if (a.contains(methodName)) method.set(a);});
        return method.get();
    }

    public List<Long> getTimeForMethod(String methodName) {
        if (benchmarkMap.containsKey(methodName))return benchmarkMap.get(methodName).stream().filter(a -> a != null && a.time != null).map(a -> a.time).toList();
        List<Long> methodMeasurements = benchmarkMap.get(getMethod(methodName)).stream().filter(a -> a != null && a.time != null).map(a -> a.time).toList();
        if (methodMeasurements.isEmpty()) {
            return null;
        }
        return methodMeasurements;
    }

    public Map<String, List<Long>> getTimeForEachMethod() {
        Map<String, List<Long>> result = new HashMap<>();
        for (Map.Entry<String, List<BenchmarkInfo>> entry : benchmarkMap.entrySet()) {
            result.put(entry.getKey(), getTimeForMethod(entry.getKey()));
        }
        return result;
    }

    public Long getPercentile(String methodName, int percentile) {
        List<Long> methodMeasurements = getTimeForMethod(methodName);

        List<Long> sorted = new ArrayList<>(methodMeasurements);
        Collections.sort(sorted);

        int index = (int) Math.ceil(percentile / 100.0 * sorted.size()) - 1;
        index = Math.max(0, Math.min(index, sorted.size() - 1));

        return sorted.get(index);
    }

    private class BenchmarkInfo {
        private Instant start, end;
        private Long time;

        public BenchmarkInfo(Instant start) {
            this.start = start;
        }

        public void setStart(Instant start) {
            this.start = start;
        }

        public void setEnd(Instant end) {
            this.end = end;
        }

        public Instant getStart() {
            return start;
        }

        public Instant getEnd() {
            return end;
        }
    }
}
