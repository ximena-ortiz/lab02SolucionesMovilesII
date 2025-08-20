package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* loaded from: classes.dex */
public final class W extends Y {

    /* renamed from: c  reason: collision with root package name */
    public static final Class f4466c = Collections.unmodifiableList(Collections.emptyList()).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    public static List d(Object obj, long j3, int i3) {
        U u;
        List arrayList;
        List list = (List) Q0.f4440c.k(obj, j3);
        if (list.isEmpty()) {
            if (list instanceof V) {
                arrayList = new U(i3);
            } else if ((list instanceof InterfaceC0489p0) && (list instanceof N)) {
                arrayList = ((N) list).c(i3);
            } else {
                arrayList = new ArrayList(i3);
            }
            Q0.s(obj, j3, arrayList);
            return arrayList;
        }
        if (f4466c.isAssignableFrom(list.getClass())) {
            ArrayList arrayList2 = new ArrayList(list.size() + i3);
            arrayList2.addAll(list);
            Q0.s(obj, j3, arrayList2);
            u = arrayList2;
        } else if (list instanceof L0) {
            U u3 = new U(list.size() + i3);
            u3.addAll((L0) list);
            Q0.s(obj, j3, u3);
            u = u3;
        } else if ((list instanceof InterfaceC0489p0) && (list instanceof N)) {
            N n3 = (N) list;
            if (!((AbstractC0460b) n3).f4484a) {
                N c3 = n3.c(list.size() + i3);
                Q0.s(obj, j3, c3);
                return c3;
            }
            return list;
        } else {
            return list;
        }
        return u;
    }

    @Override // com.google.protobuf.Y
    public final void a(Object obj, long j3) {
        Object unmodifiableList;
        List list = (List) Q0.f4440c.k(obj, j3);
        if (list instanceof V) {
            unmodifiableList = ((V) list).a();
        } else {
            if (f4466c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof InterfaceC0489p0) && (list instanceof N)) {
                AbstractC0460b abstractC0460b = (AbstractC0460b) ((N) list);
                boolean z3 = abstractC0460b.f4484a;
                if (z3 && z3) {
                    abstractC0460b.f4484a = false;
                    return;
                }
                return;
            }
            unmodifiableList = Collections.unmodifiableList(list);
        }
        Q0.s(obj, j3, unmodifiableList);
    }

    @Override // com.google.protobuf.Y
    public final void b(Object obj, long j3, Object obj2) {
        List list = (List) Q0.f4440c.k(obj2, j3);
        List d = d(obj, j3, list.size());
        int size = d.size();
        int size2 = list.size();
        if (size > 0 && size2 > 0) {
            d.addAll(list);
        }
        if (size > 0) {
            list = d;
        }
        Q0.s(obj, j3, list);
    }

    @Override // com.google.protobuf.Y
    public final List c(Object obj, long j3) {
        return d(obj, j3, 10);
    }
}
