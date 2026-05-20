package graph2.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@Configuration
@ComponentScan("graph2")
@EnableAspectJAutoProxy(proxyTargetClass = true)
public class AppConfig {
}