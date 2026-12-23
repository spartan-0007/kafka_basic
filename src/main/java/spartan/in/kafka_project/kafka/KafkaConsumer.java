package spartan.in.kafka_project.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;


@Service
public class KafkaConsumer {


     @KafkaListener(topics="firsttopic",groupId = "firstGroup")

    public void consume( String message){

         System.out.print("message recived" + message);



     }


}
