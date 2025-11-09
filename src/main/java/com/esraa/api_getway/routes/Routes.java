package com.esraa.api_getway.routes;

import org.springframework.cloud.gateway.server.mvc.handler.GatewayRouterFunctions;
import org.springframework.cloud.gateway.server.mvc.handler.HandlerFunctions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.function.HandlerFunction;
import org.springframework.web.servlet.function.RequestPredicate;
import org.springframework.web.servlet.function.RequestPredicates;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.ServerResponse;



@Configuration
public class Routes {
	
	@Bean
	public RouterFunction<ServerResponse>  demoServiceRoute()
	{
		
		return GatewayRouterFunctions.route("demo_service") // route id
				.route(RequestPredicates.path("/api/demo/hello") , HandlerFunctions.http("http://localhost:8082")) 
				.build();
		
	}
	
	
	
	@Bean
	public RouterFunction<ServerResponse>  demoServiceRoute1()
	{
		
		return GatewayRouterFunctions.route("demo_service") // route id
				.route(RequestPredicates.path("/api/demo/hello2") , HandlerFunctions.http("http://localhost:8082")) 
				.build();
		
	}
	
	
	
	

}
