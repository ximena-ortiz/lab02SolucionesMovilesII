package G0;

import f2.C0560a;
import java.io.OutputStream;
import java.util.ArrayDeque;
import java.util.Arrays;
/* loaded from: classes.dex */
public abstract class g {
    static {
        new OutputStream();
    }

    public static byte[] a(ArrayDeque arrayDeque, int i3) {
        if (arrayDeque.isEmpty()) {
            return new byte[0];
        }
        byte[] bArr = (byte[]) arrayDeque.remove();
        if (bArr.length == i3) {
            return bArr;
        }
        int length = i3 - bArr.length;
        byte[] copyOf = Arrays.copyOf(bArr, i3);
        while (length > 0) {
            byte[] bArr2 = (byte[]) arrayDeque.remove();
            int min = Math.min(length, bArr2.length);
            System.arraycopy(bArr2, 0, copyOf, i3 - length, min);
            length -= min;
        }
        return copyOf;
    }

    public static byte[] b(C0560a c0560a) {
        int i3;
        ArrayDeque arrayDeque = new ArrayDeque(20);
        int min = Math.min(8192, Math.max(128, Integer.highestOneBit(0) * 2));
        int i4 = 0;
        while (i4 < 2147483639) {
            int min2 = Math.min(min, 2147483639 - i4);
            byte[] bArr = new byte[min2];
            arrayDeque.add(bArr);
            int i5 = 0;
            while (i5 < min2) {
                int read = c0560a.read(bArr, i5, min2 - i5);
                if (read == -1) {
                    return a(arrayDeque, i4);
                }
                i5 += read;
                i4 += read;
            }
            if (min < 4096) {
                i3 = 4;
            } else {
                i3 = 2;
            }
            long j3 = min * i3;
            if (j3 > 2147483647L) {
                min = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
            } else if (j3 < -2147483648L) {
                min = Integer.MIN_VALUE;
            } else {
                min = (int) j3;
            }
        }
        if (c0560a.read() == -1) {
            return a(arrayDeque, 2147483639);
        }
        throw new OutOfMemoryError("input is too large to fit in a byte array");
    }
}
