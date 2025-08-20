package com.google.protobuf;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.logging.Logger;
/* renamed from: com.google.protobuf.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0458a {
    protected int memoizedHashCode;

    public static void b(List list, List list2) {
        Charset charset = O.f4433a;
        list.getClass();
        if (list instanceof V) {
            List e3 = ((V) list).e();
            V v3 = (V) list2;
            int size = list2.size();
            for (Object obj : e3) {
                if (obj == null) {
                    String str = "Element at index " + (v3.size() - size) + " is null.";
                    for (int size2 = v3.size() - 1; size2 >= size; size2--) {
                        v3.remove(size2);
                    }
                    throw new NullPointerException(str);
                } else if (obj instanceof AbstractC0482m) {
                    v3.d((AbstractC0482m) obj);
                } else {
                    v3.add((String) obj);
                }
            }
        } else if (list instanceof InterfaceC0489p0) {
            list2.addAll(list);
        } else {
            if ((list2 instanceof ArrayList) && (list instanceof Collection)) {
                ((ArrayList) list2).ensureCapacity(list.size() + list2.size());
            }
            int size3 = list2.size();
            for (Object obj2 : list) {
                if (obj2 == null) {
                    String str2 = "Element at index " + (list2.size() - size3) + " is null.";
                    for (int size4 = list2.size() - 1; size4 >= size3; size4--) {
                        list2.remove(size4);
                    }
                    throw new NullPointerException(str2);
                }
                list2.add(obj2);
            }
        }
    }

    public abstract int c(InterfaceC0500v0 interfaceC0500v0);

    public final byte[] d() {
        try {
            int c3 = ((G) this).c(null);
            byte[] bArr = new byte[c3];
            Logger logger = AbstractC0497u.d;
            r rVar = new r(bArr, 0, c3);
            e(rVar);
            if (rVar.P0() == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e3) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a byte array threw an IOException (should never happen).", e3);
        }
    }

    public abstract void e(AbstractC0497u abstractC0497u);
}
