package e0;

import java.util.Arrays;
/* loaded from: classes.dex */
public final class n extends m {

    /* renamed from: b  reason: collision with root package name */
    public final byte[] f4768b;

    public n(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.f4768b = bArr;
    }

    @Override // e0.m
    public final byte[] b() {
        return this.f4768b;
    }
}
