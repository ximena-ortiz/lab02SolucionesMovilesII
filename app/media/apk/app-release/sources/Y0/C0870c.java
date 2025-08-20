package y0;
/* renamed from: y0.c  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0870c extends C0871d {
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0870c(int i3) {
        super(0, null, null);
        this.d = i3;
        switch (i3) {
            case 1:
                super(2, null, null);
                return;
            case 2:
                super(1, null, null);
                return;
            default:
                return;
        }
    }

    @Override // y0.C0871d
    public final String toString() {
        switch (this.d) {
            case 0:
                return "[ButtCap]";
            case 1:
                return "[RoundCap]";
            default:
                return "[SquareCap]";
        }
    }
}
