package com.google.protobuf;

import java.io.IOException;
/* renamed from: com.google.protobuf.s  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0493s extends IOException {
    public C0493s(IndexOutOfBoundsException indexOutOfBoundsException) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", indexOutOfBoundsException);
    }

    public C0493s(String str, IndexOutOfBoundsException indexOutOfBoundsException) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(str), indexOutOfBoundsException);
    }
}
