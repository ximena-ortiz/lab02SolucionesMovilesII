package com.softlabs.secure.utils;

import android.os.Build;
import java.util.Base64;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: Base64Utils.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004¨\u0006\t"}, d2 = {"Lcom/softlabs/secure/utils/Base64Utils;", "", "()V", "decodeFromString", "", "base64String", "", "encodeToString", "data", "secure-user_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class Base64Utils {
    public static final Base64Utils INSTANCE = new Base64Utils();

    private Base64Utils() {
    }

    public final String encodeToString(byte[] data) {
        Base64.Encoder encoder;
        String encodeToString;
        Intrinsics.checkNotNullParameter(data, "data");
        if (Build.VERSION.SDK_INT >= 26) {
            encoder = Base64.getEncoder();
            encodeToString = encoder.encodeToString(data);
            Intrinsics.checkNotNull(encodeToString);
            return encodeToString;
        }
        char[] encode = com.lambdaworks.codec.Base64.encode(data);
        Intrinsics.checkNotNullExpressionValue(encode, "encode(...)");
        return new String(encode);
    }

    public final byte[] decodeFromString(String base64String) {
        Base64.Decoder decoder;
        byte[] decode;
        Intrinsics.checkNotNullParameter(base64String, "base64String");
        if (Build.VERSION.SDK_INT >= 26) {
            decoder = Base64.getDecoder();
            decode = decoder.decode(base64String);
            Intrinsics.checkNotNull(decode);
            return decode;
        }
        char[] charArray = base64String.toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "this as java.lang.String).toCharArray()");
        byte[] decode2 = com.lambdaworks.codec.Base64.decode(charArray);
        Intrinsics.checkNotNull(decode2);
        return decode2;
    }
}
