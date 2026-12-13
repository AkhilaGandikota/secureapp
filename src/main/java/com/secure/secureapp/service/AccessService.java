package com.secure.secureapp.service;

import org.springframework.stereotype.Service;
import com.secure.secureapp.model.Message;

@Service
public class AccessService {

    public boolean verifyAccess(String loggedUser, Message msg) {

        if (msg == null) {
            return false;
        }

        return msg.getReceiver().equals(loggedUser);
    }
}