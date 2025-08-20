package a2;

import java.util.logging.Logger;
/* loaded from: classes.dex */
public abstract class i2 {

    /* renamed from: a  reason: collision with root package name */
    public static final Logger f3186a = Logger.getLogger(i2.class.getName());

    /* renamed from: b  reason: collision with root package name */
    public static final byte[] f3187b = "-bin".getBytes(E0.c.f486a);

    public static boolean a(byte[] bArr, byte[] bArr2) {
        int length = bArr.length - bArr2.length;
        if (length < 0) {
            return false;
        }
        for (int i3 = length; i3 < bArr.length; i3++) {
            if (bArr[i3] != bArr2[i3 - length]) {
                return false;
            }
        }
        return true;
    }
}
