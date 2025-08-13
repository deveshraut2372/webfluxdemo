package com.devesh.springboor_webflux_demo;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.log;

@Slf4j
@SpringBootTest
class SpringboorWebfluxDemoApplicationTests {

	@Test
	void contextLoads() {
	}

	@Test
	void monoTest()
	{
		Mono<String> stringMono= Mono.just("i am devesh")
				.log();
//				.then(Mono.error( throw new RuntimeException("abcd")));

			stringMono.subscribe((element)-> {
				System.out.println(element);
			});

	}


	@Test
	 void fluxtest()
	{
		Flux<String> stringflux=Flux.just("abcd","efgh","hijk","lmno")
				.log();

		stringflux.subscribe((ele) ->{
			System.out.println(ele);
		});

	}
}
