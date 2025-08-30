package com.chat.app.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.stereotype.Controller;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker//enable messaging real time configuration
//message broking is like a middle man which direct the messages to the right place
//where do the message goes
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {
    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        //defing a end point for communication
      registry.addEndpoint("/chat")
              .setAllowedOriginPatterns("*")//entretin requestes fron this url only
              .withSockJS();//add compatiblity to the client which do not use sock js ->faalack


      }

    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry) {
        registry.enableSimpleBroker("/topic");//sets up a message broker that hanle messages for topics

        registry.setApplicationDestinationPrefixes("/app");
    }
}
