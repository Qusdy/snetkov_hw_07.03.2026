package prj.AOP;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.data.util.Pair;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Aspect
@Component
public class MetricAspect {
    private Map<String, StatInfo> methodsStatistics = new ConcurrentHashMap<>();

    @AfterReturning("@annotation(prj.AOP.Metrics)")
    public void afterSuccess(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().toString();
        if (methodsStatistics.containsKey(methodName)) {
            methodsStatistics.get(methodName).success++;
        } else {
            methodsStatistics.put(methodName, new StatInfo(1, 0));
        }
    }

    @AfterThrowing("@annotation(prj.AOP.Metrics)")
    public void afterFailure(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().toString();
        if (methodsStatistics.containsKey(methodName)) {
            methodsStatistics.get(methodName).failure++;
        } else {
            methodsStatistics.put(methodName, new StatInfo(0, 1));
        }
    }

    public Map<String, StatInfo> getMethodsStatistics() {
        return methodsStatistics;
    }

    public class StatInfo {
        public int success, failure;
        public StatInfo(int success, int failure) {
            this.success=success;
            this.failure=failure;
        }
    }
}
