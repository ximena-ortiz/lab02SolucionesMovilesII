package T0;

import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.ExecutionException;
/* renamed from: T0.l  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0114l implements InterfaceC0119q {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1664a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f1665b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f1666c;
    public final /* synthetic */ int d;

    public /* synthetic */ C0114l(TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, int i3, int i4) {
        this.f1664a = i4;
        this.f1665b = taskCompletionSource;
        this.f1666c = taskCompletionSource2;
        this.d = i3;
    }

    @Override // T0.InterfaceC0119q
    public final void a(Object obj, H h3) {
        boolean z3;
        switch (this.f1664a) {
            case 0:
                TaskCompletionSource taskCompletionSource = this.f1666c;
                C0118p c0118p = (C0118p) obj;
                TaskCompletionSource taskCompletionSource2 = this.f1665b;
                if (h3 != null) {
                    taskCompletionSource2.setException(h3);
                    return;
                }
                try {
                    ((N) Tasks.await(taskCompletionSource.getTask())).remove();
                    Z0.k kVar = c0118p.f1678c;
                    boolean z4 = false;
                    if (kVar != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolean z5 = c0118p.d.f1650b;
                    if (!z3 && z5) {
                        taskCompletionSource2.setException(new H("Failed to get document because the client is offline.", G.UNAVAILABLE));
                    } else {
                        if (kVar != null) {
                            z4 = true;
                        }
                        if (z4 && z5 && this.d == 2) {
                            taskCompletionSource2.setException(new H("Failed to get document from server. (However, this document does exist in the local cache. Run again without setting source to SERVER to retrieve the cached document.)", G.UNAVAILABLE));
                        } else {
                            taskCompletionSource2.setResult(c0118p);
                        }
                    }
                    return;
                } catch (InterruptedException e3) {
                    Thread.currentThread().interrupt();
                    AssertionError assertionError = new AssertionError("INTERNAL ASSERTION FAILED: ".concat("Failed to register a listener for a single document"));
                    assertionError.initCause(e3);
                    throw assertionError;
                } catch (ExecutionException e4) {
                    AssertionError assertionError2 = new AssertionError("INTERNAL ASSERTION FAILED: ".concat("Failed to register a listener for a single document"));
                    assertionError2.initCause(e4);
                    throw assertionError2;
                }
            default:
                TaskCompletionSource taskCompletionSource3 = this.f1666c;
                b0 b0Var = (b0) obj;
                TaskCompletionSource taskCompletionSource4 = this.f1665b;
                if (h3 != null) {
                    taskCompletionSource4.setException(h3);
                    return;
                }
                try {
                    ((N) Tasks.await(taskCompletionSource3.getTask())).remove();
                    if (b0Var.f1640f.f1650b && this.d == 2) {
                        taskCompletionSource4.setException(new H("Failed to get documents from server. (However, these documents may exist in the local cache. Run again without setting source to SERVER to retrieve the cached documents.)", G.UNAVAILABLE));
                    } else {
                        taskCompletionSource4.setResult(b0Var);
                    }
                    return;
                } catch (InterruptedException e5) {
                    Thread.currentThread().interrupt();
                    AssertionError assertionError3 = new AssertionError("INTERNAL ASSERTION FAILED: ".concat("Failed to register a listener for a query result"));
                    assertionError3.initCause(e5);
                    throw assertionError3;
                } catch (ExecutionException e6) {
                    AssertionError assertionError4 = new AssertionError("INTERNAL ASSERTION FAILED: ".concat("Failed to register a listener for a query result"));
                    assertionError4.initCause(e6);
                    throw assertionError4;
                }
        }
    }
}
