package chapter5_1;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "chapter5_1")	// 실행중에 패키지를 읽어와서 AppCtx에 빈을 생성 해준다 
public class AppCtx {

	
}
