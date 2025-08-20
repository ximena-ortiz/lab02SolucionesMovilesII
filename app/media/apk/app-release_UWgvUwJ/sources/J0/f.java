package J0;

import com.google.android.gms.common.api.internal.InterfaceC0416c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
/* loaded from: classes.dex */
public final class f implements InterfaceC0416c {

    /* renamed from: a  reason: collision with root package name */
    public static final AtomicReference f757a = new AtomicReference();

    @Override // com.google.android.gms.common.api.internal.InterfaceC0416c
    public final void a(boolean z3) {
        synchronized (h.f760k) {
            try {
                Iterator it = new ArrayList(h.f761l.values()).iterator();
                while (it.hasNext()) {
                    h hVar = (h) it.next();
                    if (hVar.f765e.get()) {
                        hVar.j(z3);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
