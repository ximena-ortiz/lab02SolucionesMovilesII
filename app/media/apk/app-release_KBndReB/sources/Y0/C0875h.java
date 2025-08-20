package y0;
/* renamed from: y0.h  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0875h extends C0883p {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f6220c;
    public final float d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0875h(float f3, int i3) {
        super(0, Float.valueOf(Math.max(f3, 0.0f)));
        this.f6220c = i3;
        switch (i3) {
            case 1:
                super(2, Float.valueOf(Math.max(f3, 0.0f)));
                this.d = Math.max(f3, 0.0f);
                return;
            default:
                this.d = Math.max(f3, 0.0f);
                return;
        }
    }

    @Override // y0.C0883p
    public final String toString() {
        switch (this.f6220c) {
            case 0:
                return "[Dash: length=" + this.d + "]";
            default:
                return "[Gap: length=" + this.d + "]";
        }
    }
}
