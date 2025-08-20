package E;

import Q1.x;
import T0.J;
import T0.S;
import T0.V;
import W0.K;
import W0.RunnableC0140m;
import W0.s;
import android.util.Log;
import c1.AbstractC0384b;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.protobuf.AbstractC0458a;
import java.io.Serializable;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f441a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f442b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f443c;
    public final /* synthetic */ Object d;

    public /* synthetic */ a(Object obj, int i3, int i4, Object obj2) {
        this.f441a = i4;
        this.f443c = obj;
        this.f442b = i3;
        this.d = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z3;
        switch (this.f441a) {
            case 0:
                ((e) ((b) this.f443c).d).c(this.f442b, (Serializable) this.d);
                return;
            case 1:
                int i3 = this.f442b;
                x xVar = (x) this.d;
                FirebaseFirestore i4 = S1.g.i((S1.n) this.f443c);
                A1.b bVar = i4.f4395k;
                bVar.M();
                if (i4.f4397m == null) {
                    J j3 = i4.f4394j;
                    S s2 = j3.f1608e;
                    if (s2 != null) {
                        z3 = s2 instanceof V;
                    } else {
                        z3 = j3.f1607c;
                    }
                    if (z3 || (s2 instanceof V)) {
                        D1.i iVar = new D1.i(11);
                        iVar.f393b = bVar;
                        i4.f4397m = iVar;
                    }
                }
                D1.i iVar2 = i4.f4397m;
                if (iVar2 != null) {
                    int g3 = y.V.g(i3);
                    if (g3 != 0) {
                        if (g3 != 1) {
                            if (g3 == 2) {
                                A1.b bVar2 = (A1.b) iVar2.f393b;
                                synchronized (bVar2) {
                                    bVar2.M();
                                    s sVar = (s) bVar2.f6b;
                                    sVar.e();
                                    sVar.d.a(new RunnableC0140m(sVar, 3));
                                }
                            }
                        } else {
                            iVar2.m();
                        }
                    } else {
                        iVar2.n();
                    }
                } else {
                    Log.d("FlutterFirestorePlugin", "`PersistentCacheIndexManager` is not available.");
                }
                xVar.a(null);
                return;
            default:
                boolean u = AbstractC0832d.u();
                int i5 = this.f442b;
                AbstractC0458a abstractC0458a = (AbstractC0458a) this.d;
                AbstractC0384b abstractC0384b = (AbstractC0384b) ((K) this.f443c).d;
                if (u) {
                    AbstractC0832d.s(1, abstractC0384b.getClass().getSimpleName(), "(%x) Stream received (%s): %s", Integer.valueOf(System.identityHashCode(abstractC0384b)), Integer.valueOf(i5), abstractC0458a);
                }
                if (i5 == 1) {
                    abstractC0384b.e(abstractC0458a);
                    return;
                } else {
                    abstractC0384b.f(abstractC0458a);
                    return;
                }
        }
    }
}
