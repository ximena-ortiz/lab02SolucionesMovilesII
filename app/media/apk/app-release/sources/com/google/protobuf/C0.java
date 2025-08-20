package com.google.protobuf;

import java.util.Iterator;
import java.util.Map;
/* loaded from: classes.dex */
public final class C0 implements Iterator {

    /* renamed from: a  reason: collision with root package name */
    public int f4413a = -1;

    /* renamed from: b  reason: collision with root package name */
    public boolean f4414b;

    /* renamed from: c  reason: collision with root package name */
    public Iterator f4415c;
    public final /* synthetic */ C0504x0 d;

    public C0(C0504x0 c0504x0) {
        this.d = c0504x0;
    }

    public final Iterator a() {
        if (this.f4415c == null) {
            this.f4415c = this.d.f4591c.entrySet().iterator();
        }
        return this.f4415c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i3 = this.f4413a + 1;
        C0504x0 c0504x0 = this.d;
        if (i3 < c0504x0.f4590b.size()) {
            return true;
        }
        if (!c0504x0.f4591c.isEmpty() && a().hasNext()) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        this.f4414b = true;
        int i3 = this.f4413a + 1;
        this.f4413a = i3;
        C0504x0 c0504x0 = this.d;
        if (i3 < c0504x0.f4590b.size()) {
            return (Map.Entry) c0504x0.f4590b.get(this.f4413a);
        }
        return (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (this.f4414b) {
            this.f4414b = false;
            int i3 = C0504x0.f4588i;
            C0504x0 c0504x0 = this.d;
            c0504x0.b();
            if (this.f4413a < c0504x0.f4590b.size()) {
                int i4 = this.f4413a;
                this.f4413a = i4 - 1;
                c0504x0.g(i4);
                return;
            }
            a().remove();
            return;
        }
        throw new IllegalStateException("remove() was called before next()");
    }
}
