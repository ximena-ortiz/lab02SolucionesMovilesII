package P;

import C1.r;
import N.k;
import android.content.Context;
import androidx.window.extensions.core.util.function.Consumer;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.i;
/* loaded from: classes.dex */
public final class f implements s.a, Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final Context f1251a;

    /* renamed from: c  reason: collision with root package name */
    public k f1253c;

    /* renamed from: b  reason: collision with root package name */
    public final ReentrantLock f1252b = new ReentrantLock();
    public final LinkedHashSet d = new LinkedHashSet();

    public f(Context context) {
        this.f1251a = context;
    }

    @Override // s.a
    /* renamed from: a */
    public final void accept(WindowLayoutInfo value) {
        i.e(value, "value");
        ReentrantLock reentrantLock = this.f1252b;
        reentrantLock.lock();
        try {
            this.f1253c = e.c(this.f1251a, value);
            for (s.a aVar : this.d) {
                aVar.accept(this.f1253c);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void b(r rVar) {
        ReentrantLock reentrantLock = this.f1252b;
        reentrantLock.lock();
        try {
            k kVar = this.f1253c;
            if (kVar != null) {
                rVar.accept(kVar);
            }
            this.d.add(rVar);
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final boolean c() {
        return this.d.isEmpty();
    }

    public final void d(r rVar) {
        ReentrantLock reentrantLock = this.f1252b;
        reentrantLock.lock();
        try {
            this.d.remove(rVar);
        } finally {
            reentrantLock.unlock();
        }
    }
}
