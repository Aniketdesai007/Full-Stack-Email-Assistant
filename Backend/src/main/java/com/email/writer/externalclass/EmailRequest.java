package com.email.writer.externalclass;

import com.fasterxml.jackson.annotation.JsonProperty;

public class EmailRequest {

    @JsonProperty("emailcontent")
    private String emailcontent;

    @JsonProperty("tone")
    private String tone;

    public String getEmailcontent() {
        return emailcontent;
    }

    public void setEmailcontent(String emailcontent) {
        this.emailcontent = emailcontent;
    }

    public String getTone() {
        return tone;
    }

    public void setTone(String tone) {
        this.tone = tone;
    }
}
