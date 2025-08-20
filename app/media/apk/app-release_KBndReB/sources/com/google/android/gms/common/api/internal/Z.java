package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import e0.C0539c;
/* loaded from: classes.dex */
public final class Z extends K {

    /* renamed from: b  reason: collision with root package name */
    public final TaskCompletionSource f3996b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f3997c;
    public final Object d;

    public Z(int i3, TaskCompletionSource taskCompletionSource) {
        super(i3);
        this.f3996b = taskCompletionSource;
    }

    @Override // com.google.android.gms.common.api.internal.b0
    public final void a(Status status) {
        this.f3996b.trySetException(new com.google.android.gms.common.api.j(status));
    }

    @Override // com.google.android.gms.common.api.internal.b0
    public final void b(RuntimeException runtimeException) {
        this.f3996b.trySetException(runtimeException);
    }

    @Override // com.google.android.gms.common.api.internal.b0
    public final void c(G g3) {
        try {
            h(g3);
        } catch (DeadObjectException e3) {
            a(b0.e(e3));
            throw e3;
        } catch (RemoteException e4) {
            a(b0.e(e4));
        } catch (RuntimeException e5) {
            this.f3996b.trySetException(e5);
        }
    }

    @Override // com.google.android.gms.common.api.internal.b0
    public final /* bridge */ /* synthetic */ void d(B b3, boolean z3) {
        int i3 = this.f3997c;
    }

    @Override // com.google.android.gms.common.api.internal.K
    public final boolean f(G g3) {
        switch (this.f3997c) {
            case 0:
                ((O) this.d).f3978a.getClass();
                return true;
            default:
                O o3 = (O) g3.f3957f.get((C0427n) this.d);
                if (o3 != null) {
                    o3.f3978a.getClass();
                    return true;
                }
                return false;
        }
    }

    @Override // com.google.android.gms.common.api.internal.K
    public final C0539c[] g(G g3) {
        switch (this.f3997c) {
            case 0:
                ((O) this.d).f3978a.getClass();
                return null;
            default:
                O o3 = (O) g3.f3957f.get((C0427n) this.d);
                if (o3 != null) {
                    o3.f3978a.getClass();
                }
                return null;
        }
    }

    public final void h(G g3) {
        switch (this.f3997c) {
            case 0:
                AbstractC0431s abstractC0431s = ((O) this.d).f3978a;
                ((InterfaceC0433u) ((Q) abstractC0431s).f3982c.f1859b).accept(g3.f3954b, this.f3996b);
                C0427n c0427n = ((O) this.d).f3978a.f4044a.f4043c;
                if (c0427n != null) {
                    g3.f3957f.put(c0427n, (O) this.d);
                    return;
                }
                return;
            default:
                O o3 = (O) g3.f3957f.remove((C0427n) this.d);
                TaskCompletionSource taskCompletionSource = this.f3996b;
                if (o3 != null) {
                    ((InterfaceC0433u) ((S) o3.f3979b).f3983b.f1860c).accept(g3.f3954b, taskCompletionSource);
                    o3.f3978a.f4044a.a();
                    return;
                }
                taskCompletionSource.trySetResult(Boolean.FALSE);
                return;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Z(C0427n c0427n, TaskCompletionSource taskCompletionSource) {
        this(4, taskCompletionSource);
        this.f3997c = 1;
        this.d = c0427n;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Z(O o3, TaskCompletionSource taskCompletionSource) {
        this(3, taskCompletionSource);
        this.f3997c = 0;
        this.d = o3;
    }

    private final /* bridge */ /* synthetic */ void i(B b3, boolean z3) {
    }

    private final /* bridge */ /* synthetic */ void j(B b3, boolean z3) {
    }
}
