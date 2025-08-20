package e1;

import android.content.Context;
import android.os.Build;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Set;
import java.util.concurrent.Executor;
import q.AbstractC0720i;
/* renamed from: e1.c  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0549c implements InterfaceC0551e, InterfaceC0552f {

    /* renamed from: a  reason: collision with root package name */
    public final J0.d f4777a;

    /* renamed from: b  reason: collision with root package name */
    public final Context f4778b;

    /* renamed from: c  reason: collision with root package name */
    public final f1.b f4779c;
    public final Set d;

    /* renamed from: e  reason: collision with root package name */
    public final Executor f4780e;

    public C0549c(Context context, String str, Set set, f1.b bVar, Executor executor) {
        this.f4777a = new J0.d(context, str);
        this.d = set;
        this.f4780e = executor;
        this.f4779c = bVar;
        this.f4778b = context;
    }

    public final Task a() {
        boolean z3;
        if (Build.VERSION.SDK_INT >= 24) {
            z3 = AbstractC0720i.a(this.f4778b);
        } else {
            z3 = true;
        }
        if (!z3) {
            return Tasks.forResult("");
        }
        return Tasks.call(this.f4780e, new CallableC0548b(this, 0));
    }

    public final void b() {
        boolean z3;
        if (this.d.size() <= 0) {
            Tasks.forResult(null);
            return;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            z3 = AbstractC0720i.a(this.f4778b);
        } else {
            z3 = true;
        }
        if (!z3) {
            Tasks.forResult(null);
            return;
        }
        Tasks.call(this.f4780e, new CallableC0548b(this, 1));
    }
}
