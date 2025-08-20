package com.google.protobuf;
/* renamed from: com.google.protobuf.k  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0478k extends C0480l {

    /* renamed from: e  reason: collision with root package name */
    public final int f4520e;

    /* renamed from: f  reason: collision with root package name */
    public final int f4521f;

    public C0478k(byte[] bArr, int i3, int i4) {
        super(bArr);
        AbstractC0482m.j(i3, i3 + i4, bArr.length);
        this.f4520e = i3;
        this.f4521f = i4;
    }

    @Override // com.google.protobuf.C0480l, com.google.protobuf.AbstractC0482m
    public final byte h(int i3) {
        AbstractC0482m.i(i3, this.f4521f);
        return this.d[this.f4520e + i3];
    }

    @Override // com.google.protobuf.C0480l, com.google.protobuf.AbstractC0482m
    public final void l(int i3, byte[] bArr, int i4, int i5) {
        System.arraycopy(this.d, this.f4520e + i3, bArr, i4, i5);
    }

    @Override // com.google.protobuf.C0480l, com.google.protobuf.AbstractC0482m
    public final byte n(int i3) {
        return this.d[this.f4520e + i3];
    }

    @Override // com.google.protobuf.C0480l, com.google.protobuf.AbstractC0482m
    public final int size() {
        return this.f4521f;
    }

    @Override // com.google.protobuf.C0480l
    public final int y() {
        return this.f4520e;
    }
}
