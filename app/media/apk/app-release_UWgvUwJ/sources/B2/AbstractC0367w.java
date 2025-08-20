package b2;

import a2.i2;
import d2.C0522b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.logging.Logger;
/* renamed from: b2.w  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0367w {
    static {
        Logger.getLogger(AbstractC0367w.class.getName());
    }

    public static byte[][] a(ArrayList arrayList) {
        int size = arrayList.size() * 2;
        byte[][] bArr = new byte[size];
        Iterator it = arrayList.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            C0522b c0522b = (C0522b) it.next();
            int i4 = i3 + 1;
            bArr[i3] = c0522b.f4695a.j();
            i3 += 2;
            bArr[i4] = c0522b.f4696b.j();
        }
        Logger logger = i2.f3186a;
        int i5 = 0;
        while (i5 < size) {
            byte[] bArr2 = bArr[i5];
            int i6 = i5 + 1;
            byte[] bArr3 = bArr[i6];
            byte[] bArr4 = i2.f3187b;
            if (i2.a(bArr2, bArr4)) {
                for (byte b3 : bArr3) {
                    if (b3 == 44) {
                        ArrayList arrayList2 = new ArrayList(size + 10);
                        for (int i7 = 0; i7 < i5; i7++) {
                            arrayList2.add(bArr[i7]);
                        }
                        while (i5 < size) {
                            byte[] bArr5 = bArr[i5];
                            byte[] bArr6 = bArr[i5 + 1];
                            if (!i2.a(bArr5, bArr4)) {
                                arrayList2.add(bArr5);
                                arrayList2.add(bArr6);
                            } else {
                                int i8 = 0;
                                for (int i9 = 0; i9 <= bArr6.length; i9++) {
                                    if (i9 == bArr6.length || bArr6[i9] == 44) {
                                        byte[] a3 = G0.e.f617c.a(new String(bArr6, i8, i9 - i8, E0.c.f486a));
                                        arrayList2.add(bArr5);
                                        arrayList2.add(a3);
                                        i8 = i9 + 1;
                                    }
                                }
                            }
                            i5 += 2;
                        }
                        return (byte[][]) arrayList2.toArray(new byte[0]);
                    }
                }
                bArr[i6] = G0.e.f617c.a(new String(bArr3, E0.c.f486a));
            }
            i5 += 2;
        }
        return bArr;
    }
}
