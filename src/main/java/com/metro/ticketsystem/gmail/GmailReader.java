package com.metro.ticketsystem.gmail;

import com.google.api.client.auth.oauth2.Credential;
import com.google.api.client.extensions.java6.auth.oauth2.AuthorizationCodeInstalledApp;
import com.google.api.client.extensions.jetty.auth.oauth2.LocalServerReceiver;
import com.google.api.client.googleapis.auth.oauth2.*;
import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.jackson2.JacksonFactory;
import com.google.api.client.util.store.FileDataStoreFactory;
import com.google.api.services.gmail.Gmail;
import com.google.api.services.gmail.model.*;

import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.Collections;

public class GmailReader {

    private static final String APPLICATION_NAME = "Gmail API Reader";

    public static void main(String[] args) throws Exception {

        NetHttpTransport HTTP_TRANSPORT = GoogleNetHttpTransport.newTrustedTransport();

        GoogleClientSecrets clientSecrets = GoogleClientSecrets.load(
                JacksonFactory.getDefaultInstance(),
                new InputStreamReader(
                        new FileInputStream("src/main/java/com/metro/ticketsystem/gmail/credentials.json")
                )
        );

        GoogleAuthorizationCodeFlow flow = new GoogleAuthorizationCodeFlow.Builder(
                HTTP_TRANSPORT,
                JacksonFactory.getDefaultInstance(),
                clientSecrets,
                Collections.singleton("https://www.googleapis.com/auth/gmail.readonly")
        )
                .setDataStoreFactory(new FileDataStoreFactory(new java.io.File("tokens")))
                .setAccessType("offline")
                .build();

        Credential credential = new AuthorizationCodeInstalledApp(
                flow,
                new LocalServerReceiver()
        ).authorize("user");

        Gmail service = new Gmail.Builder(
                HTTP_TRANSPORT,
                JacksonFactory.getDefaultInstance(),
                credential
        )
                .setApplicationName(APPLICATION_NAME)
                .build();

        ListMessagesResponse response = service.users().messages()
                .list("me")
                .setMaxResults(200L)
                .execute();

        for (Message msg : response.getMessages()) {

            Message fullMsg = service.users().messages()
                    .get("me", msg.getId())
                    .execute();

            String from = "", subject = "";

            for (MessagePartHeader header : fullMsg.getPayload().getHeaders()) {
                if (header.getName().equals("From")) {
                    from = header.getValue();
                }
                if (header.getName().equals("Subject")) {
                    subject = header.getValue();
                }
            }

            System.out.println("From: " + from);
            System.out.println("Subject: " + subject);
            System.out.println("----------------------");
        }
    }
}