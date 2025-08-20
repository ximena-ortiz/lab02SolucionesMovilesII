package S1;

import T0.C0116n;
import T0.EnumC0117o;
import T0.g0;
import W0.y;
import a.AbstractC0221a;
import android.content.Context;
import c1.C0391i;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.util.HashMap;
import java.util.concurrent.ExecutionException;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1506a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f1507b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f1508c;
    public final /* synthetic */ Object d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f1509e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Object f1510f;

    public /* synthetic */ d(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i3) {
        this.f1506a = i3;
        this.f1507b = obj;
        this.f1508c = obj2;
        this.d = obj3;
        this.f1509e = obj4;
        this.f1510f = obj5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f1507b;
        Object obj2 = this.f1510f;
        Object obj3 = this.f1509e;
        Object obj4 = this.d;
        Object obj5 = this.f1508c;
        switch (this.f1506a) {
            case 0:
                n nVar = (n) obj5;
                String str = (String) obj4;
                String str2 = (String) obj3;
                Q1.x xVar = (Q1.x) obj2;
                HashMap hashMap = g.f1520h;
                g gVar = (g) obj;
                try {
                    C0116n d = g.i(nVar).d(str);
                    g0 g0Var = (g0) gVar.d.get(str2);
                    if (g0Var == null) {
                        xVar.c(new Exception("Transaction.getDocument(): No transaction handler exists for ID: " + str2));
                    } else {
                        xVar.a(AbstractC0221a.H(g0Var.a(d), EnumC0117o.f1672a));
                    }
                    return;
                } catch (Exception e3) {
                    AbstractC0832d.y(xVar, e3);
                    return;
                }
            default:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj5;
                Context context = (Context) obj4;
                y yVar = (y) obj3;
                C0391i c0391i = (C0391i) obj2;
                W0.s sVar = (W0.s) obj;
                sVar.getClass();
                try {
                    sVar.a(context, (U0.e) Tasks.await(taskCompletionSource.getTask()), yVar, c0391i);
                    return;
                } catch (InterruptedException | ExecutionException e4) {
                    throw new RuntimeException(e4);
                }
        }
    }
}
