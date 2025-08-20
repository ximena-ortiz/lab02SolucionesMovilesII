package Q1;

import M0.AbstractC0065o;
import a.AbstractC0221a;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import w0.AbstractC0822g;
/* renamed from: Q1.g  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0090g implements OnCompleteListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1423a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0098o f1424b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ AbstractC0065o f1425c;

    public /* synthetic */ C0090g(AbstractC0065o abstractC0065o, C0098o c0098o) {
        this.f1425c = abstractC0065o;
        this.f1424b = c0098o;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        switch (this.f1423a) {
            case 0:
                boolean isSuccessful = task.isSuccessful();
                C0098o c0098o = this.f1424b;
                if (isSuccessful) {
                    AbstractC0065o abstractC0065o = this.f1425c;
                    abstractC0065o.j().addOnCompleteListener(new C0090g(c0098o, abstractC0065o));
                    return;
                }
                c0098o.a(AbstractC0822g.q(task.getException()));
                return;
            default:
                boolean isSuccessful2 = task.isSuccessful();
                C0098o c0098o2 = this.f1424b;
                if (isSuccessful2) {
                    c0098o2.c(AbstractC0221a.w(this.f1425c));
                    return;
                } else {
                    c0098o2.a(AbstractC0822g.q(task.getException()));
                    return;
                }
        }
    }

    public /* synthetic */ C0090g(C0098o c0098o, AbstractC0065o abstractC0065o) {
        this.f1424b = c0098o;
        this.f1425c = abstractC0065o;
    }
}
