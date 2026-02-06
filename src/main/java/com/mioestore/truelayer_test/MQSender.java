package com.mioestore.truelayer_test;

import com.azure.messaging.servicebus.*;
import com.azure.identity.ClientSecretCredential;
import com.azure.identity.ClientSecretCredentialBuilder;

public class MQSender {

    private final ServiceBusSenderClient senderClient;

    public  MQSender(String fullyQualifiedNamespace, String queueName,
                                         String tenantId, String clientId, String clientSecret) {
        // Authenticate using Azure AD
        ClientSecretCredential credential = new ClientSecretCredentialBuilder()
                .tenantId(tenantId)
                .clientId(clientId)
                .clientSecret(clientSecret)
                .build();

        ServiceBusClientBuilder builder = new ServiceBusClientBuilder()
                .credential(fullyQualifiedNamespace, credential);

        this.senderClient = builder.sender()
                .queueName(queueName)
                .buildClient();
    }

    public void sendXml(String xmlPayload) {
        ServiceBusMessage message = new ServiceBusMessage(xmlPayload);
        senderClient.sendMessage(message);
        System.out.println("Sent XML payload to Service Bus");
    }

    public void close() {
        senderClient.close();
    }
    
    
}
