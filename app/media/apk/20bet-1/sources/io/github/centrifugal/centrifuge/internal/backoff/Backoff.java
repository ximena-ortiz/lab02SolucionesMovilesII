package io.github.centrifugal.centrifuge.internal.backoff;

import com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.math.BigDecimal;
import java.math.BigInteger;
/* loaded from: classes6.dex */
public class Backoff {
    private int attempts;
    private double jitter;
    private long ms = 100;
    private long max = SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US;
    private int factor = 4;

    public long duration() {
        BigInteger valueOf = BigInteger.valueOf(this.ms);
        BigInteger valueOf2 = BigInteger.valueOf(this.factor);
        int i = this.attempts;
        this.attempts = i + 1;
        BigInteger multiply = valueOf.multiply(valueOf2.pow(i));
        if (this.jitter != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            double random = Math.random();
            BigInteger bigInteger = BigDecimal.valueOf(random).multiply(BigDecimal.valueOf(this.jitter)).multiply(new BigDecimal(multiply)).toBigInteger();
            multiply = (((int) Math.floor(random * 10.0d)) & 1) == 0 ? multiply.subtract(bigInteger) : multiply.add(bigInteger);
        }
        return multiply.min(BigInteger.valueOf(this.max)).longValue();
    }

    public void reset() {
        this.attempts = 0;
    }

    public Backoff setMin(long j) {
        this.ms = j;
        return this;
    }

    public Backoff setMax(long j) {
        this.max = j;
        return this;
    }

    public Backoff setFactor(int i) {
        this.factor = i;
        return this;
    }

    public Backoff setJitter(double d) {
        this.jitter = d;
        return this;
    }

    public int getAttempts() {
        return this.attempts;
    }
}
