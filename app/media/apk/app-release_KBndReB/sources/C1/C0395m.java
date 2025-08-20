package c1;

import T0.G;
import T0.H;
import W1.C0173z;
import Y1.AbstractC0201f;
import Y1.AbstractC0218x;
import Y1.b0;
import Y1.m0;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.protobuf.AbstractC0458a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLHandshakeException;
import n1.C0661h;
import p0.AbstractC0708h;
import y.V;
/* renamed from: c1.m  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0395m extends AbstractC0218x {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3740a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f3741b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f3742c;

    public C0395m(L1.m mVar, AbstractC0201f abstractC0201f) {
        this.f3741b = mVar;
        this.f3742c = abstractC0201f;
    }

    @Override // Y1.AbstractC0218x
    public final void g(m0 m0Var, b0 b0Var) {
        switch (this.f3740a) {
            case 0:
                L1.m mVar = (L1.m) this.f3741b;
                boolean e3 = m0Var.e();
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) mVar.d;
                if (e3) {
                    taskCompletionSource.trySetResult(Collections.emptyList());
                    return;
                }
                H h3 = d1.r.h(m0Var);
                if (h3.f1600a == G.UNAUTHENTICATED) {
                    C0396n c0396n = ((C0390h) mVar.f883g).f3725c;
                    c0396n.f3748b.R();
                    synchronized (c0396n.f3749c) {
                    }
                }
                taskCompletionSource.trySetException(h3);
                return;
            default:
                boolean e4 = m0Var.e();
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) this.f3741b;
                if (e4) {
                    if (!taskCompletionSource2.getTask().isComplete()) {
                        taskCompletionSource2.setException(new H("Received onClose with status OK, but no message.", G.INTERNAL));
                        return;
                    }
                    return;
                }
                ((C0396n) this.f3742c).getClass();
                HashSet hashSet = C0390h.d;
                Throwable th = m0Var.f2537c;
                if (th instanceof SSLHandshakeException) {
                    th.getMessage().contains("no ciphers available");
                }
                taskCompletionSource2.setException(d1.r.h(m0Var));
                return;
        }
    }

    @Override // Y1.AbstractC0218x
    public final void i(AbstractC0458a abstractC0458a) {
        String str;
        Z0.k h3;
        switch (this.f3740a) {
            case 0:
                L1.m mVar = (L1.m) this.f3741b;
                ArrayList arrayList = (ArrayList) mVar.f881b;
                arrayList.add((C0661h) abstractC0458a);
                int size = arrayList.size();
                List<Z0.h> list = (List) mVar.f882c;
                if (size == list.size()) {
                    HashMap hashMap = new HashMap();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        C0661h c0661h = (C0661h) it.next();
                        C0173z c0173z = ((C0390h) mVar.f883g).f3723a;
                        if (V.c(c0661h.z(), 1)) {
                            AbstractC0708h.B("Tried to deserialize a found document from a missing document.", V.c(c0661h.z(), 1), new Object[0]);
                            Z0.h p3 = c0173z.p(c0661h.w().A());
                            Z0.l e3 = Z0.l.e(c0661h.w().z());
                            Z0.n u = C0173z.u(c0661h.w().B());
                            AbstractC0708h.B("Got a document response with no snapshot version", !u.equals(Z0.n.f2661b), new Object[0]);
                            h3 = new Z0.k(p3);
                            h3.a(u, e3);
                        } else if (V.c(c0661h.z(), 2)) {
                            AbstractC0708h.B("Tried to deserialize a missing document from a found document.", V.c(c0661h.z(), 2), new Object[0]);
                            Z0.h p4 = c0173z.p(c0661h.x());
                            Z0.n u3 = C0173z.u(c0661h.y());
                            AbstractC0708h.B("Got a no document response with no snapshot version", !u3.equals(Z0.n.f2661b), new Object[0]);
                            h3 = Z0.k.h(p4, u3);
                        } else {
                            int z3 = c0661h.z();
                            if (z3 != 1) {
                                if (z3 != 2) {
                                    if (z3 != 3) {
                                        str = "null";
                                    } else {
                                        str = "RESULT_NOT_SET";
                                    }
                                } else {
                                    str = "MISSING";
                                }
                            } else {
                                str = "FOUND";
                            }
                            throw new IllegalArgumentException("Unknown result case: ".concat(str));
                        }
                        hashMap.put(h3.f2653a, h3);
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (Z0.h hVar : list) {
                        arrayList2.add((Z0.k) hashMap.get(hVar));
                    }
                    ((TaskCompletionSource) mVar.d).trySetResult(arrayList2);
                }
                ((AbstractC0201f) this.f3742c).c(1);
                return;
            default:
                ((TaskCompletionSource) this.f3741b).setResult(abstractC0458a);
                return;
        }
    }

    public C0395m(C0396n c0396n, TaskCompletionSource taskCompletionSource) {
        this.f3742c = c0396n;
        this.f3741b = taskCompletionSource;
    }
}
