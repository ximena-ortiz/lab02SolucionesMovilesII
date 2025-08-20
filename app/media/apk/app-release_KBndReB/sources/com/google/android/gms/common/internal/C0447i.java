package com.google.android.gms.common.internal;

import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
/* renamed from: com.google.android.gms.common.internal.i  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0447i {

    /* renamed from: a  reason: collision with root package name */
    public final Set f4112a;

    /* renamed from: b  reason: collision with root package name */
    public final Set f4113b;

    /* renamed from: c  reason: collision with root package name */
    public final Map f4114c;
    public final String d;

    /* renamed from: e  reason: collision with root package name */
    public final String f4115e;

    /* renamed from: f  reason: collision with root package name */
    public final A0.a f4116f;

    /* renamed from: g  reason: collision with root package name */
    public Integer f4117g;

    public C0447i(Set set, String str, String str2) {
        Set unmodifiableSet;
        A0.a aVar = A0.a.f2a;
        if (set == null) {
            unmodifiableSet = Collections.emptySet();
        } else {
            unmodifiableSet = Collections.unmodifiableSet(set);
        }
        this.f4112a = unmodifiableSet;
        Map emptyMap = Collections.emptyMap();
        this.f4114c = emptyMap;
        this.d = str;
        this.f4115e = str2;
        this.f4116f = aVar;
        HashSet hashSet = new HashSet(unmodifiableSet);
        Iterator it = emptyMap.values().iterator();
        if (!it.hasNext()) {
            this.f4113b = Collections.unmodifiableSet(hashSet);
        } else {
            it.next().getClass();
            throw new ClassCastException();
        }
    }
}
