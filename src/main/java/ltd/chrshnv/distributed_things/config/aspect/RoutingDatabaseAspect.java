package ltd.chrshnv.distributed_things.config.aspect;

import ltd.chrshnv.distributed_things.config.DatabaseLookupKey;
import ltd.chrshnv.distributed_things.config.context.DatabaseContext;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class RoutingDatabaseAspect {
	private static final Logger log = LoggerFactory.getLogger(RoutingDatabaseAspect.class);

	@Pointcut("execution(* org.springframework.data.repository.Repository+.find*(..))")
	public void repositoryFindPointcut() {}

	@Pointcut("execution(* org.springframework.data.repository.Repository+.save*(..))")
	public void repositorySavePointcut() {}

	@Before("repositoryFindPointcut()")
	public void setRead(JoinPoint jp) {
		log.debug("using read key on - {}", jp.getTarget());

		DatabaseContext.set(DatabaseLookupKey.READ);
	}

	@Before("repositorySavePointcut()")
	public void setWrite(JoinPoint jp) {
		log.debug("using write key on - {}", jp.getTarget());

		DatabaseContext.set(DatabaseLookupKey.WRITE);
	}
}
