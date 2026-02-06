package com.mioestore.truelayer_test;

public class MQConfig {
	

	    String fullyQualifiedNamespace;
	    String queueName;
	    String tenantId;
	    String clientId;
	    String clientSecret;

	    MQConfig(String ns, String queue, String tenant, String clientId, String secret) {
	        this.fullyQualifiedNamespace = ns;
	        this.queueName = queue;
	        this.tenantId = tenant;
	        this.clientId = clientId;
	        this.clientSecret = secret;
	    }
	}


