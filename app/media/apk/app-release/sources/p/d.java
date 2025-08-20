package P;

import C1.r;
import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutComponent;
import j2.i;
import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantLock;
/* loaded from: classes.dex */
public final class d implements O.a {

    /* renamed from: a  reason: collision with root package name */
    public final WindowLayoutComponent f1248a;

    /* renamed from: b  reason: collision with root package name */
    public final ReentrantLock f1249b = new ReentrantLock();

    /* renamed from: c  reason: collision with root package name */
    public final LinkedHashMap f1250c = new LinkedHashMap();
    public final LinkedHashMap d = new LinkedHashMap();

    public d(WindowLayoutComponent windowLayoutComponent) {
        this.f1248a = windowLayoutComponent;
    }

    @Override // O.a
    public final void a(Context context, E.d dVar, r rVar) {
        i iVar;
        ReentrantLock reentrantLock = this.f1249b;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = this.f1250c;
        try {
            f fVar = (f) linkedHashMap.get(context);
            LinkedHashMap linkedHashMap2 = this.d;
            if (fVar != null) {
                fVar.b(rVar);
                linkedHashMap2.put(rVar, context);
                iVar = i.f5311a;
            } else {
                iVar = null;
            }
            if (iVar == null) {
                f fVar2 = new f(context);
                linkedHashMap.put(context, fVar2);
                linkedHashMap2.put(rVar, context);
                fVar2.b(rVar);
                this.f1248a.addWindowLayoutInfoListener(context, fVar2);
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // O.a
    public final void b(r rVar) {
        ReentrantLock reentrantLock = this.f1249b;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = this.d;
        try {
            Context context = (Context) linkedHashMap.get(rVar);
            if (context == null) {
                return;
            }
            LinkedHashMap linkedHashMap2 = this.f1250c;
            f fVar = (f) linkedHashMap2.get(context);
            if (fVar == null) {
                return;
            }
            fVar.d(rVar);
            linkedHashMap.remove(rVar);
            if (fVar.c()) {
                linkedHashMap2.remove(context);
                this.f1248a.removeWindowLayoutInfoListener(fVar);
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
