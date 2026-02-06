package com.mioestore.truelayer_test;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.Map;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

@RestController
@RequestMapping("/api/messages")
public class MessageController {

    @Autowired
    JwtUtil jwtUtil;
    
    @Autowired
    MSALJwtUtil MSALjwtUtil;

    @PostMapping(consumes = MediaType.APPLICATION_XML_VALUE)
    public ResponseEntity<Void> receive(
            @RequestHeader Map<String, String> headers,
            @RequestBody String xml) {
    	
//    	could also et just autoisation header if you want
//    	@PostMapping(consumes = "application/xml")
//    	public ResponseEntity<Void> receive(@RequestHeader("Authorization") String auth,
//    	                                    @RequestBody String xml)

    	String auth = headers.get("authorization");
        if (auth == null || !auth.startsWith("Bearer ")) {
            return ResponseEntity.status(401).build(); // missing or invalid header
        }

        String token = auth.substring(7); // remove "Bearer " prefix

        try {
            jwtUtil.validate(token);   // your manual validation
            //use below for AZURE MSAL service
            //MSALjwtUtil.validate(token);
            System.out.println("Token is valid!");
        } catch (Exception e) {
            System.err.println("JWT validation failed: " + e.getMessage());
            return ResponseEntity.status(403).build(); // invalid token
        }


        System.out.println("RECEIVED HEADER:\n" + headers);
        System.out.println("RECEIVED XML:\n" + xml);
        
        //when sending over to ASHDISP
     // 1️⃣ Parse ReceiverId from XML 
        String receiverId = null;
        try {
            DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
            Document doc = builder.parse(new ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8)));

            Element header = (Element) doc.getElementsByTagName("Header").item(0);
            receiverId = header.getElementsByTagName("ReceiverId").item(0).getTextContent();
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).build(); // parsing failed
        }
        
        
        //if using MQs t forward
     // 2️⃣ Lookup MQ configuration for this receiver
     // Replace with your actual mapping logic
    // Map<String, MQConfig> receiverConfigMap = Map.of(
    //     "ReceiverId", new MQConfig(
    //         "your-namespace.servicebus.windows.net",
    //         "your-queue-name",
    //         "your-tenant-id",
    //         "your-client-id",
    //         "your-client-secret"
    //     )
   //  );
     
   //  MQConfig config = receiverConfigMap.get(receiverId);
  //   if (config == null) {
  //       System.err.println("No MQ configuration for ReceiverId: " + receiverId);
  //       return ResponseEntity.status(404).build();
   //  }

     // 3️⃣ Assign values
  //   String namespace = config.fullyQualifiedNamespace;
  //   String queuename = config.queueName;
  //   String tenantId = config.tenantId;
  //   String clientId = config.clientId;
 //    String secret = config.clientSecret;

     // 4️⃣ Send the XML
  //   MQSender sender = new MQSender(
  //           namespace,
  //           queuename,
  //           tenantId,
  //           clientId,
  //           secret
  //   );
        

    //    sender.sendXml(xml);
   //     sender.close();

        return ResponseEntity.noContent().build(); // 204
        
        
        
    }
}
