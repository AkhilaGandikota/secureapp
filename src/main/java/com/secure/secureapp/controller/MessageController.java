package com.secure.secureapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.secure.secureapp.model.Message;
import com.secure.secureapp.repository.MessageRepository;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/message")
public class MessageController {

    @Autowired
    private MessageRepository messageRepository;

    // ✅ SEND MESSAGE
    @PostMapping("/send")
    public Message sendMessage(@RequestBody Message message) {
        System.out.println("📩 Sending Message: " + message.getContent()); // DEBUG

        message.setViewed(false);
        return messageRepository.save(message);
    }

    // ✅ GET ALL MESSAGES FOR A USER
    @GetMapping("/all/{user}")
    public List<Message> getMessages(@PathVariable String user) {

        List<Message> all = messageRepository.findAll();
        System.out.println("ALL MESSAGES: " + all.size());

        List<Message> filtered = all.stream()
                .filter(m -> m.getReceiver() != null && m.getReceiver().equalsIgnoreCase(user))
                .toList();

        System.out.println("FILTERED MESSAGES: " + filtered.size());

        return filtered;
    }

    // ✅ READ MESSAGE (DELETE AFTER READ)
    @GetMapping("/read/{id}/{user}")

    public String readMessage(@PathVariable Long id, @PathVariable String user) {

        Message msg = messageRepository.findById(id).orElse(null);

        // ❌ Message not found
        if (msg == null) {
            return "No message found";
        }

        // ❌ Wrong user
        if (!msg.getReceiver().equalsIgnoreCase(user)) {
            return "Not authorized";
        }

        // 🔍 DEBUG
        System.out.println("Message ID: " + id);
        System.out.println("Viewed status: " + msg.isViewed());

        // ✅ FIRST READ → SHOW MESSAGE
        if (!msg.isViewed()) {
            msg.setViewed(true);

            // 🔥 IMPORTANT (save change)
            messageRepository.saveAndFlush(msg);

            return "FIRST:" + msg.getContent();
        }

        // ✅ SECOND READ → DELETE MESSAGE
        messageRepository.delete(msg);

        return "DELETED";
    }
    // ✅ GET LATEST MESSAGE ID
    @GetMapping("/latest")
    public String getLatestId() {
        Message msg = messageRepository.findTopByOrderByIdDesc();
        if (msg == null) return "0";
        return String.valueOf(msg.getId());
    }
}