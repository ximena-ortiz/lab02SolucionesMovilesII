package com.google.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
/* loaded from: classes.dex */
public abstract class O {

    /* renamed from: a  reason: collision with root package name */
    public static final Charset f4433a;

    /* renamed from: b  reason: collision with root package name */
    public static final byte[] f4434b;

    /* renamed from: c  reason: collision with root package name */
    public static final ByteBuffer f4435c;

    static {
        Charset.forName("US-ASCII");
        f4433a = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f4434b = bArr;
        f4435c = ByteBuffer.wrap(bArr);
        F2.a.h(bArr, 0, 0, false);
    }

    public static void a(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw new NullPointerException(str);
    }

    public static int b(long j3) {
        return (int) (j3 ^ (j3 >>> 32));
    }
}
