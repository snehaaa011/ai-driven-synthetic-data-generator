package aidatasynthesizer.com.rujula;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class AIDataSynthesizerApplication {

private static ConfigurableApplicationContext context;

public static void main(String[] args) {
context = SpringApplication.run(AIDataSynthesizerApplication.class,args);
}

public static ConfigurableApplicationContext getContext(){
return context;
}

}