package com.secure.secureapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.secure.secureapp.model.Message;
import com.secure.secureapp.repository.MessageRepository;

@Service
public class MessageService {

    @Autowired
    private MessageRepository repo;

    public Message send(Message msg) {
        msg.setViewed(false);
        return repo.save(msg);
    }

    @Autowired
    private AccessService accessService;

    public Message read(Long id, String user) {

        Message msg = repo.findById(id).orElse(null);

        if (msg != null && !msg.isViewed()) {

            if (accessService.verifyAccess(user, msg)) {
                msg.setViewed(true);
                return repo.save(msg);
            }
        }
        return null;
    }
}