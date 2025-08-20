package com.softlabs.secure.utils;

import java.security.SecureRandom;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: SecretGenerator.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/softlabs/secure/utils/SecretGenerator;", "", "()V", "generateRandomSeed", "", "secure-user_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SecretGenerator {
    public static final SecretGenerator INSTANCE = new SecretGenerator();

    private SecretGenerator() {
    }

    public final byte[] generateRandomSeed() {
        byte[] generateSeed = new SecureRandom().generateSeed(16);
        Intrinsics.checkNotNullExpressionValue(generateSeed, "generateSeed(...)");
        return generateSeed;
    }
}
