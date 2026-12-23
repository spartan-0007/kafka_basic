package spartan.in.kafka_project.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import spartan.in.kafka_project.kafka.KafkaProducer;

@RestController
@RequestMapping("/api/v1/kafka")
public class MessageController {


    public MessageController(KafkaProducer kafkaProducer) {
        this.kafkaProducer = kafkaProducer;
    }

    private KafkaProducer kafkaProducer;

  @PostMapping("/publish")
    public ResponseEntity<String> sendMessage(@RequestParam("message") String message){

        kafkaProducer.sendMessage(message);
        return ResponseEntity.ok("messae have been sent");



    }






}
