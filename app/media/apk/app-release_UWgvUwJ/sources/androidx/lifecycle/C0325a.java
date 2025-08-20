package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* renamed from: androidx.lifecycle.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0325a {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f3386a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f3387b;

    public C0325a(HashMap hashMap) {
        this.f3387b = hashMap;
        for (Map.Entry entry : hashMap.entrySet()) {
            EnumC0335k enumC0335k = (EnumC0335k) entry.getValue();
            List list = (List) this.f3386a.get(enumC0335k);
            if (list == null) {
                list = new ArrayList();
                this.f3386a.put(enumC0335k, list);
            }
            list.add((C0326b) entry.getKey());
        }
    }

    public static void a(List list, r rVar, EnumC0335k enumC0335k, q qVar) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                C0326b c0326b = (C0326b) list.get(size);
                c0326b.getClass();
                try {
                    int i3 = c0326b.f3388a;
                    Method method = c0326b.f3389b;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            if (i3 == 2) {
                                method.invoke(qVar, rVar, enumC0335k);
                            }
                        } else {
                            method.invoke(qVar, rVar);
                        }
                    } else {
                        method.invoke(qVar, null);
                    }
                } catch (IllegalAccessException e3) {
                    throw new RuntimeException(e3);
                } catch (InvocationTargetException e4) {
                    throw new RuntimeException("Failed to call observer method", e4.getCause());
                }
            }
        }
    }
}
