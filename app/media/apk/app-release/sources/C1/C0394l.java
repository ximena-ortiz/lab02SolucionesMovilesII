package c1;

import Y1.AbstractC0201f;
import Y1.AbstractC0217w;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
import p0.AbstractC0708h;
/* renamed from: c1.l  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0394l extends AbstractC0217w {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AbstractC0201f[] f3737a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Task f3738b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0396n f3739c;

    public C0394l(C0396n c0396n, AbstractC0201f[] abstractC0201fArr, Task task) {
        this.f3739c = c0396n;
        this.f3737a = abstractC0201fArr;
        this.f3738b = task;
    }

    @Override // Y1.AbstractC0217w, Y1.AbstractC0201f
    public final void b() {
        if (this.f3737a[0] == null) {
            this.f3738b.addOnSuccessListener((Executor) this.f3739c.f3747a.f4647a, (OnSuccessListener) new Object());
            return;
        }
        super.b();
    }

    @Override // Y1.AbstractC0217w
    public final AbstractC0201f f() {
        boolean z3;
        AbstractC0201f[] abstractC0201fArr = this.f3737a;
        if (abstractC0201fArr[0] != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0708h.B("ClientCall used before onOpen() callback", z3, new Object[0]);
        return abstractC0201fArr[0];
    }
}
