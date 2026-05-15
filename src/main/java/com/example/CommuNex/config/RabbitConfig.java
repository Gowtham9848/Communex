package com.example.CommuNex.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Bean;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;


@Configuration
public class RabbitConfig {
	
	public static final String QUEUE="chat.queue";
	public static final String EXCHANGE="chat.exchange";
	public static final String ROUTING_KEY="chat.key";
	
	 @Bean
	    public Jackson2JsonMessageConverter jackson2JsonMessageConverter() {
	        return new Jackson2JsonMessageConverter();
	    }

	    @Bean
	    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory) {
	        RabbitTemplate template = new RabbitTemplate(connectionFactory);
	        template.setMessageConverter(jackson2JsonMessageConverter());
	        return template;
	    }
	@Bean
	public Queue chat() {
		return new Queue("chat");
	}
	
	@Bean
	public TopicExchange exchange() {
		return new TopicExchange("exchange");
	}
	
	@Bean
	public Binding builder(Queue chat,TopicExchange exchange) {
		return BindingBuilder.bind(chat).to(exchange).with("orange");
	}

}
