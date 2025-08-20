package a2;

import b2.C0350f;
import java.io.Closeable;
/* renamed from: a2.m  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0284m implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    public final C0350f f3216a;

    /* renamed from: b  reason: collision with root package name */
    public final L0 f3217b;

    public C0284m(C0350f c0350f, L0 l02) {
        this.f3216a = c0350f;
        this.f3217b = l02;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f3216a.close();
    }
}
