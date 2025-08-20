package t1;
/* renamed from: t1.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0795a {

    /* renamed from: a  reason: collision with root package name */
    public final double f5805a;

    /* renamed from: b  reason: collision with root package name */
    public final double f5806b;

    /* renamed from: c  reason: collision with root package name */
    public final double f5807c;
    public final double d;

    /* renamed from: e  reason: collision with root package name */
    public final double f5808e;

    /* renamed from: f  reason: collision with root package name */
    public final double f5809f;

    public C0795a(double d, double d3, double d4, double d5) {
        this.f5805a = d;
        this.f5806b = d4;
        this.f5807c = d3;
        this.d = d5;
        this.f5808e = (d + d3) / 2.0d;
        this.f5809f = (d4 + d5) / 2.0d;
    }

    public final boolean a(double d, double d3) {
        if (this.f5805a <= d && d <= this.f5807c && this.f5806b <= d3 && d3 <= this.d) {
            return true;
        }
        return false;
    }
}
