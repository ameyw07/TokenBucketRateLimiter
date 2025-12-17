package org.example.app;

import java.time.Instant;
import java.util.concurrent.atomic.AtomicLong;

public class UserAPIGroup {
    private String api;
    private String user;

    public UserAPIGroup(String api, String user){
        this.user = user;
        this.api = api;
    }

    public String getApi(){
        return api;
    }

    public String getUser(){
        return user;
    }
}
