package androidx.lifecycle;

import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
/* loaded from: classes.dex */
public final class M {

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashMap f3385a = new LinkedHashMap();

    public final void a() {
        for (K k3 : this.f3385a.values()) {
            HashMap hashMap = k3.f3381a;
            if (hashMap != null) {
                synchronized (hashMap) {
                    try {
                        for (Object obj : k3.f3381a.values()) {
                            if (obj instanceof Closeable) {
                                try {
                                    ((Closeable) obj).close();
                                } catch (IOException e3) {
                                    throw new RuntimeException(e3);
                                }
                            }
                        }
                    } finally {
                    }
                }
            }
            LinkedHashSet linkedHashSet = k3.f3382b;
            if (linkedHashSet != null) {
                synchronized (linkedHashSet) {
                    try {
                        for (Closeable closeable : k3.f3382b) {
                            if (closeable instanceof Closeable) {
                                try {
                                    closeable.close();
                                } catch (IOException e4) {
                                    throw new RuntimeException(e4);
                                }
                            }
                        }
                    } finally {
                    }
                }
                k3.f3382b.clear();
            }
            k3.a();
        }
        this.f3385a.clear();
    }
}
