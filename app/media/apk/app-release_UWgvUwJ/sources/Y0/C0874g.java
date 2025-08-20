package y0;
/* renamed from: y0.g  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0874g extends C0871d {
    public final C0869b d;

    /* renamed from: e  reason: collision with root package name */
    public final float f6219e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0874g(C0869b c0869b, float f3) {
        super(3, c0869b, Float.valueOf(f3));
        com.google.android.gms.common.internal.F.i(c0869b, "bitmapDescriptor must not be null");
        if (f3 > 0.0f) {
            this.d = c0869b;
            this.f6219e = f3;
            return;
        }
        throw new IllegalArgumentException("refWidth must be positive");
    }

    @Override // y0.C0871d
    public final String toString() {
        String valueOf = String.valueOf(this.d);
        return "[CustomCap: bitmapDescriptor=" + valueOf + " refWidth=" + this.f6219e + "]";
    }
}
