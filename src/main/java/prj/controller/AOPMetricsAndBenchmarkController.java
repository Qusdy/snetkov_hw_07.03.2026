package prj.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import prj.AOP.BenchmarkAspect;
import prj.AOP.MetricAspect;
import prj.dto.BenchmarkAnswer;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class AOPMetricsAndBenchmarkController {
    private MetricAspect metricAspect;
    private BenchmarkAspect benchmarkAspect;

    public AOPMetricsAndBenchmarkController(MetricAspect metricAspect, BenchmarkAspect benchmarkAspect) {
        this.metricAspect = metricAspect;
        this.benchmarkAspect = benchmarkAspect;
    }

    @GetMapping("/metric")
    public Map<String, Map<String, Integer>> getMetric() {
        Map<String, MetricAspect.StatInfo> stats = metricAspect.getMethodsStatistics();
        Map<String, Map<String, Integer>> result = new HashMap<>();

        for (Map.Entry<String, MetricAspect.StatInfo> entry : stats.entrySet()) {
            Map<String, Integer> methodStats = new HashMap<>();
            methodStats.put("success", entry.getValue().success);
            methodStats.put("failure", entry.getValue().failure);
            result.put(entry.getKey(), methodStats);
        }

        return result;
    }

    @GetMapping("/percentile")
    public Long getPercentile(
            @RequestParam(name="method") String methodName,
            @RequestParam(name="percentile") int percentile) {

        if (percentile < 0 || percentile > 100) {
            throw new IllegalArgumentException("Percentile must be between 0 and 100");
        }

        return benchmarkAspect.getPercentile(methodName, percentile);

    }

    @GetMapping("/stats")
    public List<Long> getMethodStats(@RequestParam(name="method") String methodName) {
        return benchmarkAspect.getTimeForMethod(methodName);
    }

    @GetMapping("/benchmark")
    public Map<String, List<Long>> getBenchmark() {
        return benchmarkAspect.getTimeForEachMethod();
    }
}
