package c1;

import android.util.Base64;
import com.google.protobuf.AbstractC0482m;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import y.V;
/* renamed from: c1.f  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0388f {

    /* renamed from: a  reason: collision with root package name */
    public final int f3717a;

    /* renamed from: b  reason: collision with root package name */
    public final AbstractC0482m f3718b;

    /* renamed from: c  reason: collision with root package name */
    public final int f3719c;
    public final MessageDigest d;

    public C0388f(AbstractC0482m abstractC0482m, int i3, int i4) {
        if (i3 >= 0 && i3 < 8) {
            if (i4 >= 0) {
                if (abstractC0482m.size() > 0 && i4 == 0) {
                    throw new IllegalArgumentException(V.d(i4, "Invalid hash count: "));
                }
                if (abstractC0482m.size() == 0 && i3 != 0) {
                    throw new IllegalArgumentException(V.d(i3, "Expected padding of 0 when bitmap length is 0, but got "));
                }
                this.f3718b = abstractC0482m;
                this.f3719c = i4;
                this.f3717a = (abstractC0482m.size() * 8) - i3;
                try {
                    this.d = MessageDigest.getInstance("MD5");
                    return;
                } catch (NoSuchAlgorithmException e3) {
                    throw new RuntimeException("Missing MD5 MessageDigest provider: ", e3);
                }
            }
            throw new IllegalArgumentException(V.d(i4, "Invalid hash count: "));
        }
        throw new IllegalArgumentException(V.d(i3, "Invalid padding: "));
    }

    public static C0388f a(AbstractC0482m abstractC0482m, int i3, int i4) {
        if (i3 >= 0 && i3 < 8) {
            if (i4 >= 0) {
                if (abstractC0482m.size() > 0 && i4 == 0) {
                    throw new Exception(V.d(i4, "Invalid hash count: "));
                }
                if (abstractC0482m.size() == 0 && i3 != 0) {
                    throw new Exception(V.d(i3, "Expected padding of 0 when bitmap length is 0, but got "));
                }
                return new C0388f(abstractC0482m, i3, i4);
            }
            throw new Exception(V.d(i4, "Invalid hash count: "));
        }
        throw new Exception(V.d(i3, "Invalid padding: "));
    }

    public static long b(byte[] bArr, int i3) {
        long j3 = 0;
        for (int i4 = 0; i4 < 8; i4++) {
            j3 |= (bArr[i3 + i4] & 255) << (i4 * 8);
        }
        return j3;
    }

    public final String toString() {
        return "BloomFilter{hashCount=" + this.f3719c + ", size=" + this.f3717a + ", bitmap=\"" + Base64.encodeToString(this.f3718b.u(), 2) + "\"}";
    }
}
