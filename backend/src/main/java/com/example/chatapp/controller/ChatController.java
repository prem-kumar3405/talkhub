// package com.example.chatapp.controller;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.RequestBody;

// import com.example.chatapp.model.Contact;
// import com.example.chatapp.model.Message;
// import com.example.chatapp.repository.MessageRepository;
// import java.util.List;
// import org.springframework.web.bind.annotation.RestController;
// import org.springframework.web.bind.annotation.RequestParam;
// import com.example.chatapp.repository.UserRepository;
// import com.example.chatapp.repository.ContactRepository;
// import com.example.chatapp.model.User;

// @RestController
// public class ChatController {

//     @Autowired
//     private MessageRepository messageRepository;

//     @Autowired
//     private UserRepository userRepository;

//     @Autowired
//     private ContactRepository contactRepository;

//     // send message
//     @PostMapping("/sendMessage")
//     public Message sendMessage(@RequestBody Message message){

//         messageRepository.save(message);

//         User sender = userRepository.findByUsername(message.getSender());
//         User receiver = userRepository.findByUsername(message.getReceiver());

//         if(!contactRepository.existsByUserAndContact(sender, receiver)){
//             Contact contact = new Contact();
//             contact.setUser(sender);
//             contact.setContact(receiver);
//             contactRepository.save(contact);
//         }

        
//         return message;
//     }

//     // real time message retrieval
    

//     // load chat history
//     @GetMapping("/messages")
//     public List<Message> getMessages(@RequestParam String sender,
//                                      @RequestParam String receiver){

//         return messageRepository.findMessages(sender, receiver);
//     }

//     // load contacts
//     @GetMapping("/contacts")
//     public List<User> getContacts(@RequestParam String username){

//         User user = userRepository.findByUsername(username);

//         List<Contact> contacts = contactRepository.findByUser(user);

//         return contacts.stream()
//                 .map(Contact::getContact)
//                 .toList();
//     }
// }

package com.example.chatapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.*;

import com.example.chatapp.model.Contact;
import com.example.chatapp.model.Message;
import com.example.chatapp.model.User;
import com.example.chatapp.repository.ContactRepository;
import com.example.chatapp.repository.MessageRepository;
import com.example.chatapp.repository.UserRepository;

import java.util.List;

@RestController
public class ChatController {

    @Autowired
    private MessageRepository messageRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ContactRepository contactRepository;

    @Autowired
    private SimpMessagingTemplate messagingTemplate;


    // REALTIME MESSAGE
    @MessageMapping("/send")
    public void sendRealtimeMessage(Message message){

        messageRepository.save(message);

        User sender = userRepository.findByUsername(message.getSender());
        User receiver = userRepository.findByUsername(message.getReceiver());

        if(!contactRepository.existsByUserAndContact(sender, receiver)){
            Contact contact = new Contact();
            contact.setUser(sender);
            contact.setContact(receiver);
            contactRepository.save(contact);
        }

        messagingTemplate.convertAndSend(
                "/topic/messages/" + message.getReceiver(),
                message
        );
    }


    // CHAT HISTORY
    @GetMapping("/messages")
    public List<Message> getMessages(@RequestParam String sender,
                                     @RequestParam String receiver){

        return messageRepository.findMessages(sender, receiver);
    }


    // CONTACT LIST
    @GetMapping("/contacts")
    public List<User> getContacts(@RequestParam String username){

        User user = userRepository.findByUsername(username);

        List<Contact> contacts = contactRepository.findByUser(user);

        return contacts.stream()
                .map(Contact::getContact)
                .toList();
    }
}