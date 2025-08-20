package com.airbnb.epoxy;
/* loaded from: classes4.dex */
public final class IdUtils {
    public static long hashLong64Bit(long j) {
        long j2 = j ^ (j << 21);
        long j3 = j2 ^ (j2 >>> 35);
        return j3 ^ (j3 << 4);
    }

    private IdUtils() {
    }

    public static long hashString64Bit(CharSequence charSequence) {
        if (charSequence == null) {
            return 0L;
        }
        int length = charSequence.length();
        long j = -3750763034362895579L;
        for (int i = 0; i < length; i++) {
            j = (j ^ charSequence.charAt(i)) * 1099511628211L;
        }
        return j;
    }
}
