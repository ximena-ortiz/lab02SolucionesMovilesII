package Q1;

import M0.AbstractC0065o;
import a.AbstractC0221a;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import w0.AbstractC0822g;
/* renamed from: Q1.e  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0088e implements OnCompleteListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1417a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0098o f1418b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ AbstractC0065o f1419c;

    public /* synthetic */ C0088e(AbstractC0065o abstractC0065o, C0098o c0098o) {
        this.f1419c = abstractC0065o;
        this.f1418b = c0098o;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        switch (this.f1417a) {
            case 0:
                boolean isSuccessful = task.isSuccessful();
                C0098o c0098o = this.f1418b;
                if (isSuccessful) {
                    AbstractC0065o abstractC0065o = this.f1419c;
                    abstractC0065o.j().addOnCompleteListener(new C0088e(c0098o, abstractC0065o));
                    return;
                }
                c0098o.a(AbstractC0822g.q(task.getException()));
                return;
            default:
                boolean isSuccessful2 = task.isSuccessful();
                C0098o c0098o2 = this.f1418b;
                if (isSuccessful2) {
                    c0098o2.c(AbstractC0221a.w(this.f1419c));
                    return;
                } else {
                    c0098o2.a(AbstractC0822g.q(task.getException()));
                    return;
                }
        }
    }

    public /* synthetic */ C0088e(C0098o c0098o, AbstractC0065o abstractC0065o) {
        this.f1418b = c0098o;
        this.f1419c = abstractC0065o;
    }
}
