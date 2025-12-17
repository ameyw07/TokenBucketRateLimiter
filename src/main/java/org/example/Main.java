package org.example;


import org.example.app.Request;
import org.example.app.TokenBucket;
import org.example.app.UserAPIGroup;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Main {
    static Map<UserAPIGroup, TokenBucket> user_bucket_map = new ConcurrentHashMap<>();


    private static Request[] initRandomRequests(long size){
        return new Request[10000];
    }


    public static void main(String[] args) {

        UserAPIGroup[] userAPIGroups = {
                new UserAPIGroup("*/locations/*", "abc"),
                new UserAPIGroup("*/v1/users/*", "admin"),
                new UserAPIGroup("*/sites/*", "xyz")
        };

        user_bucket_map = Arrays.stream(userAPIGroups).collect(Collectors.toConcurrentMap(
                userAPIGroup -> userAPIGroup,
                userAPIGroup -> new TokenBucket()
        ));

        initRandomRequests(10000);

    }
}