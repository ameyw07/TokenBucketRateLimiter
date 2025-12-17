package org.example.app;

import java.time.Instant;
import java.util.concurrent.atomic.AtomicLong;

public class TokenBucket {
    private final long refillRate = 2;

    private final long totalTokensLimit = 10;

    // powers of two for fast mod division
    private final int numShards = 4;

    private class Bucket {
        AtomicLong tokens  = new AtomicLong(totalTokensLimit / numShards);
        long lastTime = Instant.now().getEpochSecond();

    }
    final Bucket[] buckets = new Bucket[numShards];

    public void handle_requests(Request request){

        while(true){

            long currTime = Instant.now().getEpochSecond();
            // fast modulo
            int bucketIdx = request.hashCode() & (this.numShards - 1);

            Bucket bucket = this.buckets[bucketIdx];
            long oldTokens = bucket.tokens.get();
            long timeElapsed = currTime - this.buckets[bucketIdx].lastTime;
            long newTokens = Long.max(oldTokens + refillRate * timeElapsed,
                    totalTokensLimit
            );


            if (bucket.tokens.compareAndSet(oldTokens, newTokens))
                return;
        }

    }
}
