package com.metro.ticketsystem.controller;

import com.google.api.services.gmail.Gmail;
import com.google.api.services.gmail.model.*;
import com.metro.ticketsystem.util.GmailServiceUtil;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/gmail")
@CrossOrigin("*")
public class GmailController {

    @GetMapping("/emails")
    public List<Map<String, String>> getEmails() throws Exception {

        Gmail service = GmailServiceUtil.getService(); // helper class

        ListMessagesResponse response = service.users().messages()
                .list("me")
                .setMaxResults(50L)
                .execute();

        List<Map<String, String>> result = new ArrayList<>();

        for (Message msg : response.getMessages()) {

            Message fullMsg = service.users().messages()
                    .get("me", msg.getId())
                    .execute();

            String from = "", subject = "";

            for (MessagePartHeader header : fullMsg.getPayload().getHeaders()) {
                if (header.getName().equals("From")) from = header.getValue();
                if (header.getName().equals("Subject")) subject = header.getValue();
            }

            Map<String, String> map = new HashMap<>();
            map.put("from", from);
            map.put("subject", subject);

            result.add(map);
        }

        return result;
    }
}