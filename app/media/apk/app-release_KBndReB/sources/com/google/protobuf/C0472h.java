package com.google.protobuf;

import java.util.NoSuchElementException;
/* renamed from: com.google.protobuf.h  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0472h extends AbstractC0474i {

    /* renamed from: a  reason: collision with root package name */
    public int f4501a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final int f4502b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ AbstractC0482m f4503c;

    public C0472h(AbstractC0482m abstractC0482m) {
        this.f4503c = abstractC0482m;
        this.f4502b = abstractC0482m.size();
    }

    @Override // com.google.protobuf.AbstractC0474i
    public final byte a() {
        int i3 = this.f4501a;
        if (i3 < this.f4502b) {
            this.f4501a = i3 + 1;
            return this.f4503c.n(i3);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f4501a < this.f4502b) {
            return true;
        }
        return false;
    }
}
