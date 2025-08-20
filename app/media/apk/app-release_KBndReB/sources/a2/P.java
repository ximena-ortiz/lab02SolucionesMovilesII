package a2;
/* loaded from: classes.dex */
public final class P implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2851a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f2852b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ T f2853c;

    public /* synthetic */ P(T t2, int i3, int i4) {
        this.f2851a = i4;
        this.f2853c = t2;
        this.f2852b = i3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2851a) {
            case 0:
                this.f2853c.f2893c.f(this.f2852b);
                return;
            case 1:
                this.f2853c.f2893c.h(this.f2852b);
                return;
            default:
                this.f2853c.f2893c.a(this.f2852b);
                return;
        }
    }
}
