package com.google.protobuf;
/* renamed from: com.google.protobuf.n0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0485n0 implements L {
    NULL_VALUE(0),
    UNRECOGNIZED(-1);
    

    /* renamed from: a  reason: collision with root package name */
    public final int f4538a;

    EnumC0485n0(int i3) {
        this.f4538a = i3;
    }

    @Override // com.google.protobuf.L
    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.f4538a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
