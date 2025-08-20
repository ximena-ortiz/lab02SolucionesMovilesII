package com.google.protobuf;

import java.util.NoSuchElementException;
/* renamed from: com.google.protobuf.t0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0496t0 extends AbstractC0474i {

    /* renamed from: a  reason: collision with root package name */
    public final T0.a0 f4573a;

    /* renamed from: b  reason: collision with root package name */
    public AbstractC0474i f4574b = b();

    public C0496t0(C0498u0 c0498u0) {
        this.f4573a = new T0.a0(c0498u0);
    }

    @Override // com.google.protobuf.AbstractC0474i
    public final byte a() {
        AbstractC0474i abstractC0474i = this.f4574b;
        if (abstractC0474i != null) {
            byte a3 = abstractC0474i.a();
            if (!this.f4574b.hasNext()) {
                this.f4574b = b();
            }
            return a3;
        }
        throw new NoSuchElementException();
    }

    public final C0472h b() {
        T0.a0 a0Var = this.f4573a;
        if (a0Var.hasNext()) {
            return new C0472h(a0Var.a());
        }
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f4574b != null) {
            return true;
        }
        return false;
    }
}
