package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import e0.C0539c;
import java.util.Map;
/* loaded from: classes.dex */
public final class a0 extends K {

    /* renamed from: b  reason: collision with root package name */
    public final AbstractC0437y f3998b;

    /* renamed from: c  reason: collision with root package name */
    public final TaskCompletionSource f3999c;
    public final InterfaceC0435w d;

    public a0(int i3, AbstractC0437y abstractC0437y, TaskCompletionSource taskCompletionSource, InterfaceC0435w interfaceC0435w) {
        super(i3);
        this.f3999c = taskCompletionSource;
        this.f3998b = abstractC0437y;
        this.d = interfaceC0435w;
        if (i3 == 2 && abstractC0437y.f4050b) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // com.google.android.gms.common.api.internal.b0
    public final void a(Status status) {
        ((C0414a) this.d).getClass();
        this.f3999c.trySetException(com.google.android.gms.common.internal.F.l(status));
    }

    @Override // com.google.android.gms.common.api.internal.b0
    public final void b(RuntimeException runtimeException) {
        this.f3999c.trySetException(runtimeException);
    }

    @Override // com.google.android.gms.common.api.internal.b0
    public final void c(G g3) {
        TaskCompletionSource taskCompletionSource = this.f3999c;
        try {
            AbstractC0437y abstractC0437y = this.f3998b;
            ((InterfaceC0433u) ((U) abstractC0437y).d.f247c).accept(g3.f3954b, taskCompletionSource);
        } catch (DeadObjectException e3) {
            throw e3;
        } catch (RemoteException e4) {
            a(b0.e(e4));
        } catch (RuntimeException e5) {
            taskCompletionSource.trySetException(e5);
        }
    }

    @Override // com.google.android.gms.common.api.internal.b0
    public final void d(B b3, boolean z3) {
        Boolean valueOf = Boolean.valueOf(z3);
        TaskCompletionSource taskCompletionSource = this.f3999c;
        ((Map) b3.f3942b).put(taskCompletionSource, valueOf);
        taskCompletionSource.getTask().addOnCompleteListener(new B(b3, taskCompletionSource));
    }

    @Override // com.google.android.gms.common.api.internal.K
    public final boolean f(G g3) {
        return this.f3998b.f4050b;
    }

    @Override // com.google.android.gms.common.api.internal.K
    public final C0539c[] g(G g3) {
        return this.f3998b.f4049a;
    }
}
