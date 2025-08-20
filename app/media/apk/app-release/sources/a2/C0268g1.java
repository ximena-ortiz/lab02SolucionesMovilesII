package a2;

import java.io.OutputStream;
/* renamed from: a2.g1  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0268g1 extends OutputStream {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0271h1 f3141a;

    public C0268g1(C0271h1 c0271h1) {
        this.f3141a = c0271h1;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i3, int i4) {
        this.f3141a.h(bArr, i3, i4);
    }

    @Override // java.io.OutputStream
    public final void write(int i3) {
        write(new byte[]{(byte) i3}, 0, 1);
    }
}
