package a2;

import Y1.AbstractC0203h;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public final class f2 {

    /* renamed from: a  reason: collision with root package name */
    public final AbstractC0203h[] f3132a;

    /* renamed from: b  reason: collision with root package name */
    public final AtomicBoolean f3133b = new AtomicBoolean(false);

    static {
        new f2(new AbstractC0203h[0]);
    }

    public f2(AbstractC0203h[] abstractC0203hArr) {
        this.f3132a = abstractC0203hArr;
    }

    public final void a(long j3) {
        for (AbstractC0203h abstractC0203h : this.f3132a) {
            abstractC0203h.g(j3);
        }
    }
}
