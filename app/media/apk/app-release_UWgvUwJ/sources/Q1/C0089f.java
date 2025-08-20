package Q1;

import M0.AbstractC0065o;
import a.AbstractC0221a;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import w0.AbstractC0822g;
/* renamed from: Q1.f  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0089f implements OnCompleteListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1420a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0098o f1421b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ AbstractC0065o f1422c;

    public /* synthetic */ C0089f(AbstractC0065o abstractC0065o, C0098o c0098o) {
        this.f1422c = abstractC0065o;
        this.f1421b = c0098o;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        switch (this.f1420a) {
            case 0:
                boolean isSuccessful = task.isSuccessful();
                C0098o c0098o = this.f1421b;
                if (isSuccessful) {
                    AbstractC0065o abstractC0065o = this.f1422c;
                    abstractC0065o.j().addOnCompleteListener(new C0089f(c0098o, abstractC0065o));
                    return;
                }
                c0098o.a(AbstractC0822g.q(task.getException()));
                return;
            default:
                boolean isSuccessful2 = task.isSuccessful();
                C0098o c0098o2 = this.f1421b;
                if (isSuccessful2) {
                    c0098o2.c(AbstractC0221a.w(this.f1422c));
                    return;
                } else {
                    c0098o2.a(AbstractC0822g.q(task.getException()));
                    return;
                }
        }
    }

    public /* synthetic */ C0089f(C0098o c0098o, AbstractC0065o abstractC0065o) {
        this.f1421b = c0098o;
        this.f1422c = abstractC0065o;
    }
}
