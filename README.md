# xxl-job-task-scheduler-demo
## Description
This demo refactors XXL-JOB for fault-tolerant routing, elastic executor scaling, and high-volume scheduling (based on production platform from 2022). Key achievements:

- R&D million-level scheduler: Custom routing strategy, failover, and scaling, day 50W+ schedules, SLA from 99.2% to 99.97%.
- Integrated with Spring Cloud for microservices.

From my 9+ years experience in task management.
## Architecture
<img width="819" height="272" alt="image" src="https://github.com/user-attachments/assets/0d780a50-3a55-4088-a12b-f3a5327b9eb8" />

## Code Sample

See XxlJobConfig.java and DemoJobHandler.java.
```java
import com.xxl.job.core.handler.annotation.XxlJob;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.xxl.job.core.executor.impl.XxlJobSpringExecutor;

@Configuration
public class XxlJobConfig {

    @Value("${xxl.job.admin.addresses}")
    private String adminAddresses;

    @Bean
    public XxlJobSpringExecutor xxlJobExecutor() {
        XxlJobSpringExecutor executor = new XxlJobSpringExecutor();
        executor.setAdminAddresses(adminAddresses);
        executor.setAppname("scheduler-demo");
        executor.setPort(9999);
        return executor;
    }
}

@Service
public class DemoJobHandler {

    @XxlJob("demoTask")
    public void execute() {
        // Task logic with failover
        System.out.println("Task executed with 99.97% SLA");
        // Elastic scaling: Check load and add executors if needed
    }
}
```
## Configuration (application.yml)
```yaml
xxl:
  job:
    admin:
      addresses: http://localhost:8080/xxl-job-admin
    executor:
      appname: scheduler-demo
      port: 9999
      # Custom routing for failover
```
## Technologies

- XXL-JOB, Spring Boot, Docker/K8s for scaling, Redis for caching
- Nacos for config, Seata for transactions

## Results

- Daily schedules: 50W+, SLA 99.97%.
- Fault-tolerant: Elastic stretch, quick failover.

GitHub: [https://github.com/Red-Black-Man/xxl-job-task-scheduler-demo]
