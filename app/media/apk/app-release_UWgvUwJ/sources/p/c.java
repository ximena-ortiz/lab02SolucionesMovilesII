package P;

import C1.r;
import D1.i;
import android.app.Activity;
import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutComponent;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.o;
/* loaded from: classes.dex */
public final class c implements O.a {

    /* renamed from: a  reason: collision with root package name */
    public final WindowLayoutComponent f1243a;

    /* renamed from: b  reason: collision with root package name */
    public final i f1244b;

    /* renamed from: c  reason: collision with root package name */
    public final ReentrantLock f1245c = new ReentrantLock();
    public final LinkedHashMap d = new LinkedHashMap();

    /* renamed from: e  reason: collision with root package name */
    public final LinkedHashMap f1246e = new LinkedHashMap();

    /* renamed from: f  reason: collision with root package name */
    public final LinkedHashMap f1247f = new LinkedHashMap();

    public c(WindowLayoutComponent windowLayoutComponent, i iVar) {
        this.f1243a = windowLayoutComponent;
        this.f1244b = iVar;
    }

    @Override // O.a
    public final void a(Context context, E.d dVar, r rVar) {
        j2.i iVar;
        ReentrantLock reentrantLock = this.f1245c;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = this.d;
        try {
            f fVar = (f) linkedHashMap.get(context);
            LinkedHashMap linkedHashMap2 = this.f1246e;
            if (fVar != null) {
                fVar.b(rVar);
                linkedHashMap2.put(rVar, context);
                iVar = j2.i.f5311a;
            } else {
                iVar = null;
            }
            if (iVar == null) {
                f fVar2 = new f(context);
                linkedHashMap.put(context, fVar2);
                linkedHashMap2.put(rVar, context);
                fVar2.b(rVar);
                if (context instanceof Activity) {
                    this.f1247f.put(fVar2, this.f1244b.f(this.f1243a, o.a(WindowLayoutInfo.class), (Activity) context, new b(fVar2)));
                } else {
                    fVar2.accept(new WindowLayoutInfo(k2.o.f5324a));
                    reentrantLock.unlock();
                    return;
                }
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // O.a
    public final void b(r rVar) {
        ReentrantLock reentrantLock = this.f1245c;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = this.f1246e;
        try {
            Context context = (Context) linkedHashMap.get(rVar);
            if (context == null) {
                return;
            }
            LinkedHashMap linkedHashMap2 = this.d;
            f fVar = (f) linkedHashMap2.get(context);
            if (fVar == null) {
                return;
            }
            fVar.d(rVar);
            linkedHashMap.remove(rVar);
            if (fVar.d.isEmpty()) {
                linkedHashMap2.remove(context);
                K.d dVar = (K.d) this.f1247f.remove(fVar);
                if (dVar != null) {
                    dVar.f788a.invoke(dVar.f789b, dVar.f790c);
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
