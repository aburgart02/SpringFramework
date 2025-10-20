package com.lab.framework;

import com.lab.framework.task1.HelloService;
import com.lab.framework.task11.MonitoredService;
import com.lab.framework.task14.ConfigValueService;
import com.lab.framework.task15.MethodInjectionService;
import com.lab.framework.task16.Tool;
import com.lab.framework.task17.ProfileManager;
import com.lab.framework.task18.XmlReportGenerator;
import com.lab.framework.task19.CollectionInjectorService;
import com.lab.framework.task2.GreetingService;
import com.lab.framework.task21.MessageProducer;
import com.lab.framework.task22.JavaConfigService;
import com.lab.framework.task23.RiskyService;
import com.lab.framework.task24.ServiceA;
import com.lab.framework.task24.ServiceB;
import com.lab.framework.task26.CacheableService;
import com.lab.framework.task27.AsyncService;
import com.lab.framework.task28.XmlBeanWithPayload;
import com.lab.framework.task29.XmlConstructorConsumer;
import com.lab.framework.task3.UserService;
import com.lab.framework.task4.ProductService;
import com.lab.framework.task5.OrderService;
import com.lab.framework.task6.DatabaseService;
import com.lab.framework.task7.NotificationManager;
import com.lab.framework.task8.XmlConfiguredUserService;
import com.lab.framework.task9.PrototypeBean;
import com.lab.framework.task9.SingletonBean;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ImportResource;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@ImportResource("classpath:beans.xml")
@EnableCaching
@EnableAsync
public class FrameworkApplication {

	public static void main(String[] args) {
		SpringApplication.run(FrameworkApplication.class, args);
	}

	@Bean
	public CommandLineRunner commandLineRunner(ApplicationContext ctx) {
		return args -> {
			System.out.println("\n--- Задание 1: Простой бин ---");
			System.out.println(ctx.getBean(HelloService.class).sayHello());

			System.out.println("\n--- Задание 2: Внедрение через конструктор ---");
			ctx.getBean(GreetingService.class).greet();

			System.out.println("\n--- Задание 3: Внедрение через сеттер ---");
			ctx.getBean(UserService.class).printUserDetails(123L);

			System.out.println("\n--- Задание 4: Внедрение через поле ---");
			ctx.getBean(ProductService.class).printProduct();

			System.out.println("\n--- Задание 5: Использование @Autowired ---");
			ctx.getBean(OrderService.class).createOrder("iPhone 15 Pro");

			System.out.println("\n--- Задание 6: Конфигурация через @Bean ---");
			DatabaseService dbService = ctx.getBean(DatabaseService.class);
			System.out.println(dbService.getConnectionInfo());

			System.out.println("\n--- Задание 7: Использование @Qualifier ---");
			NotificationManager notificationManager = ctx.getBean(NotificationManager.class);
			notificationManager.notifyUser("Your order has been shipped!");

			System.out.println("\n--- Задание 8: XML-конфигурация ---");
			XmlConfiguredUserService xmlUserService = ctx.getBean("xmlUserService", XmlConfiguredUserService.class);
			xmlUserService.showUser();

			System.out.println("\n--- Задание 9: Использование @Scope ---");
			SingletonBean s1 = ctx.getBean(SingletonBean.class);
			Thread.sleep(10);
			SingletonBean s2 = ctx.getBean(SingletonBean.class);
			System.out.println("Singleton Bean 1 time: " + s1.getCreationTime());
			System.out.println("Singleton Bean 2 time: " + s2.getCreationTime());
			System.out.println("Singleton Beans are the same instance: " + (s1 == s2));

			System.out.println();

			PrototypeBean p1 = ctx.getBean(PrototypeBean.class);
			Thread.sleep(10);
			PrototypeBean p2 = ctx.getBean(PrototypeBean.class);
			System.out.println("Prototype Bean 1 time: " + p1.getCreationTime());
			System.out.println("Prototype Bean 2 time: " + p2.getCreationTime());
			System.out.println("Prototype Beans are the same instance: " + (p1 == p2));

			System.out.println("\n--- Задание 10: @PostConstruct и @PreDestroy ---");
			System.out.println("Сообщения от LifecycleBean выводятся при запуске и остановке приложения.");

			System.out.println("\n--- Задание 11: AOP ---");
			ctx.getBean(MonitoredService.class).doWork();

			System.out.println("\n--- Задание 12: Внедрение через интерфейс ---");
			ctx.getBean(OrderService.class).placeOrderAndPay("MacBook Pro", 2499.99);

			System.out.println("\n--- Задание 13: Жизненный цикл бина (интерфейсы) ---");
			System.out.println("Сообщения от LifecycleDemoBean выводятся при запуске и остановке приложения.");

			System.out.println("\n--- Задание 14: Использование @Value ---");
			ctx.getBean(ConfigValueService.class).printConfigValues();

			System.out.println("\n--- Задание 15: Внедрение в метод ---");
			ctx.getBean(MethodInjectionService.class).useInjectedDependency();

			System.out.println("\n--- Задание 16: FactoryBean ---");
			ctx.getBean(Tool.class).use();

			System.out.println("\n--- Задание 17: Spring Profiles ---");
			ctx.getBean(ProfileManager.class).printActiveProfile();

			System.out.println("\n--- Задание 18: XML-конфигурация зависимостей ---");
			ctx.getBean("xmlReportGenerator", XmlReportGenerator.class).generate();

			System.out.println("\n--- Задание 19: Внедрение List и Map ---");
			ctx.getBean(CollectionInjectorService.class).demonstrateCollections();

			System.out.println("\n--- Задание 20: @ComponentScan ---");
			ctx.getBean(com.lab.framework.task20.ScannedComponent.class).check();

			System.out.println("\n--- Задание 21: @Primary ---");
			ctx.getBean(MessageProducer.class).produce("hello world");

			System.out.println("\n--- Задание 22: @Bean зависимости в JavaConfig ---");
			ctx.getBean(JavaConfigService.class).doWork();

			System.out.println("\n--- Задание 23: AOP для исключений ---");
			try {
				ctx.getBean(RiskyService.class).doRiskyOperation();
			} catch (Exception e) {
				System.out.println("Приложение поймало исключение: " + e.getMessage());
			}

			System.out.println("\n--- Задание 24: Циклические зависимости ---");
			ServiceA serviceA = ctx.getBean(ServiceA.class);
			ServiceB serviceB = ctx.getBean(ServiceB.class);
			serviceA.callB();
			serviceB.callA();

			System.out.println("\n--- Задание 25: Отдельный @ComponentScan ---");
			ctx.getBean(com.lab.framework.task25.ComponentForScan.class).execute();

			System.out.println("\n--- Задание 26: Кэширование ---");
			CacheableService cacheableService = ctx.getBean(CacheableService.class);
			System.out.println(cacheableService.longCalculation("A"));
			System.out.println(cacheableService.longCalculation("B"));
			System.out.println("Второй вызов для 'A' (результат из кэша):");
			System.out.println(cacheableService.longCalculation("A"));

			System.out.println("\n--- Задание 27: @Async ---");
			ctx.getBean(AsyncService.class).runAsyncTask();
			System.out.println("Основной поток продолжает работу, не дожидаясь асинхронной задачи.");

			System.out.println("\n--- Задание 28: XML с пейлоадами ---");
			ctx.getBean("beanWithPayload", XmlBeanWithPayload.class).display();

			System.out.println("\n--- Задание 29: XML с зависимостями в конструкторе ---");
			ctx.getBean("xmlConstructorConsumer", XmlConstructorConsumer.class).useDependency();

			Thread.sleep(4000);
		};
	}
}