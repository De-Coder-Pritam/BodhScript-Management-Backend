package com.pritam.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AdminBootstrapConfig {

    @Value("${admin.bootstrap.secret.question}")
    private String secretQuestion;

    @Value("${admin.bootstrap.secret.answer.hash}")
    private String secretAnswerHash;

    public String getSecretQuestion() {
        return secretQuestion;
    }

    public String getSecretAnswerHash() {
        return secretAnswerHash;
    }
}
