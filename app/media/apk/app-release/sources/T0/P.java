package T0;

import android.app.Activity;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCanceledListener;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.TaskExecutors;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.Executor;
import p0.AbstractC0708h;
/* loaded from: classes.dex */
public final class P extends Task {

    /* renamed from: a  reason: collision with root package name */
    public final Object f1618a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public Q f1619b = Q.f1622g;

    /* renamed from: c  reason: collision with root package name */
    public final TaskCompletionSource f1620c;
    public final Task d;

    /* renamed from: e  reason: collision with root package name */
    public final ArrayDeque f1621e;

    public P() {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f1620c = taskCompletionSource;
        this.d = taskCompletionSource.getTask();
        this.f1621e = new ArrayDeque();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, T0.O] */
    public final void a(R1.d dVar) {
        ?? obj = new Object();
        obj.f1616a = TaskExecutors.MAIN_THREAD;
        obj.f1617b = dVar;
        synchronized (this.f1618a) {
            this.f1621e.add(obj);
        }
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task addOnCanceledListener(OnCanceledListener onCanceledListener) {
        return this.d.addOnCanceledListener(onCanceledListener);
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task addOnCompleteListener(OnCompleteListener onCompleteListener) {
        return this.d.addOnCompleteListener(onCompleteListener);
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task addOnFailureListener(OnFailureListener onFailureListener) {
        return this.d.addOnFailureListener(onFailureListener);
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task addOnSuccessListener(OnSuccessListener onSuccessListener) {
        return this.d.addOnSuccessListener(onSuccessListener);
    }

    public final void b(H h3) {
        synchronized (this.f1618a) {
            try {
                Q q3 = this.f1619b;
                Q q4 = new Q(q3.f1623a, q3.f1624b, q3.f1625c, q3.d, h3, 1);
                this.f1619b = q4;
                Iterator it = this.f1621e.iterator();
                while (it.hasNext()) {
                    O o3 = (O) it.next();
                    o3.getClass();
                    o3.f1616a.execute(new E.g(15, o3, q4));
                }
                this.f1621e.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f1620c.setException(h3);
    }

    public final void c(Q q3) {
        String str;
        boolean c3 = y.V.c(q3.f1626e, 3);
        int i3 = q3.f1626e;
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    str = "null";
                } else {
                    str = "SUCCESS";
                }
            } else {
                str = "RUNNING";
            }
        } else {
            str = "ERROR";
        }
        AbstractC0708h.B("Expected success, but was ".concat(str), c3, new Object[0]);
        synchronized (this.f1618a) {
            try {
                this.f1619b = q3;
                Iterator it = this.f1621e.iterator();
                while (it.hasNext()) {
                    O o3 = (O) it.next();
                    Q q4 = this.f1619b;
                    o3.getClass();
                    o3.f1616a.execute(new E.g(15, o3, q4));
                }
                this.f1621e.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f1620c.setResult(q3);
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task continueWith(Continuation continuation) {
        return this.d.continueWith(continuation);
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task continueWithTask(Continuation continuation) {
        return this.d.continueWithTask(continuation);
    }

    public final void d(Q q3) {
        synchronized (this.f1618a) {
            try {
                this.f1619b = q3;
                Iterator it = this.f1621e.iterator();
                while (it.hasNext()) {
                    O o3 = (O) it.next();
                    o3.getClass();
                    o3.f1616a.execute(new E.g(15, o3, q3));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.tasks.Task
    public final Exception getException() {
        return this.d.getException();
    }

    @Override // com.google.android.gms.tasks.Task
    public final Object getResult() {
        return (Q) this.d.getResult();
    }

    @Override // com.google.android.gms.tasks.Task
    public final boolean isCanceled() {
        return this.d.isCanceled();
    }

    @Override // com.google.android.gms.tasks.Task
    public final boolean isComplete() {
        return this.d.isComplete();
    }

    @Override // com.google.android.gms.tasks.Task
    public final boolean isSuccessful() {
        return this.d.isSuccessful();
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task onSuccessTask(SuccessContinuation successContinuation) {
        return this.d.onSuccessTask(successContinuation);
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task addOnCanceledListener(Executor executor, OnCanceledListener onCanceledListener) {
        return this.d.addOnCanceledListener(executor, onCanceledListener);
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task addOnCompleteListener(Executor executor, OnCompleteListener onCompleteListener) {
        return this.d.addOnCompleteListener(executor, onCompleteListener);
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task addOnFailureListener(Executor executor, OnFailureListener onFailureListener) {
        return this.d.addOnFailureListener(executor, onFailureListener);
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task addOnSuccessListener(Executor executor, OnSuccessListener onSuccessListener) {
        return this.d.addOnSuccessListener(executor, onSuccessListener);
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task continueWith(Executor executor, Continuation continuation) {
        return this.d.continueWith(executor, continuation);
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task continueWithTask(Executor executor, Continuation continuation) {
        return this.d.continueWithTask(executor, continuation);
    }

    @Override // com.google.android.gms.tasks.Task
    public final Object getResult(Class cls) {
        return (Q) this.d.getResult(cls);
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task onSuccessTask(Executor executor, SuccessContinuation successContinuation) {
        return this.d.onSuccessTask(executor, successContinuation);
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task addOnCanceledListener(Activity activity, OnCanceledListener onCanceledListener) {
        return this.d.addOnCanceledListener(activity, onCanceledListener);
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task addOnCompleteListener(Activity activity, OnCompleteListener onCompleteListener) {
        return this.d.addOnCompleteListener(activity, onCompleteListener);
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task addOnFailureListener(Activity activity, OnFailureListener onFailureListener) {
        return this.d.addOnFailureListener(activity, onFailureListener);
    }

    @Override // com.google.android.gms.tasks.Task
    public final Task addOnSuccessListener(Activity activity, OnSuccessListener onSuccessListener) {
        return this.d.addOnSuccessListener(activity, onSuccessListener);
    }
}
