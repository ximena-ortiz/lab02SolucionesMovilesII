package M1;

import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a  reason: collision with root package name */
    public final AtomicBoolean f1047a = new AtomicBoolean(false);

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ A1.b f1048b;

    public g(A1.b bVar) {
        this.f1048b = bVar;
    }

    public final void a() {
        if (!this.f1047a.getAndSet(true)) {
            A1.b bVar = this.f1048b;
            if (((AtomicReference) bVar.f6b).get() == this) {
                i iVar = (i) bVar.f7c;
                iVar.f1049a.e(iVar.f1050b, null);
            }
        }
    }

    public final void b(String str, String str2, HashMap hashMap) {
        if (!this.f1047a.get()) {
            A1.b bVar = this.f1048b;
            if (((AtomicReference) bVar.f6b).get() == this) {
                i iVar = (i) bVar.f7c;
                iVar.f1049a.e(iVar.f1050b, iVar.f1051c.h(hashMap, str, str2));
            }
        }
    }

    public final void c(Object obj) {
        if (!this.f1047a.get()) {
            A1.b bVar = this.f1048b;
            if (((AtomicReference) bVar.f6b).get() == this) {
                i iVar = (i) bVar.f7c;
                iVar.f1049a.e(iVar.f1050b, iVar.f1051c.d(obj));
            }
        }
    }
}
