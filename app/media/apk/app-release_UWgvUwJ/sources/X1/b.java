package X1;

import N0.w;
import O0.e;
import T0.G;
import T0.H;
import Y1.AbstractC0201f;
import Y1.n0;
import Y1.o0;
import android.view.View;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import d1.r;
import j1.C0593a;
import java.util.Set;
/* loaded from: classes.dex */
public final /* synthetic */ class b implements c, OnSuccessListener, Continuation, e {
    @Override // X1.c
    public boolean b(View view) {
        return view.hasFocus();
    }

    @Override // O0.e
    public Object c(w wVar) {
        Set m3 = wVar.m(C0593a.class);
        j1.c cVar = j1.c.f5298c;
        if (cVar == null) {
            synchronized (j1.c.class) {
                try {
                    cVar = j1.c.f5298c;
                    if (cVar == null) {
                        cVar = new j1.c(0);
                        j1.c.f5298c = cVar;
                    }
                } finally {
                }
            }
        }
        return new j1.b(m3, cVar);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        ((AbstractC0201f) obj).b();
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        if (task.isSuccessful()) {
            return (Void) task.getResult();
        }
        Exception exception = task.getException();
        if (exception instanceof n0) {
            exception = r.h(((n0) exception).f2539a);
        } else if (exception instanceof o0) {
            exception = r.h(((o0) exception).f2541a);
        }
        if (exception instanceof H) {
            throw exception;
        }
        throw new H(exception.getMessage(), G.UNKNOWN, exception);
    }
}
