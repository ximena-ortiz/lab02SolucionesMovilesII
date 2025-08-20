package D2;

import B2.C0021l;
import k2.AbstractC0600c;
/* loaded from: classes.dex */
public final class o extends kotlin.jvm.internal.j implements u2.l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f438a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f439b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(Object obj, int i3) {
        super(1);
        this.f438a = i3;
        this.f439b = obj;
    }

    @Override // u2.l
    public final Object invoke(Object obj) {
        switch (this.f438a) {
            case 0:
                Throwable th = (Throwable) obj;
                j2.i iVar = j2.i.f5311a;
                ((C0021l) this.f439b).resumeWith(iVar);
                return iVar;
            case 1:
                Throwable th2 = (Throwable) obj;
                ((K2.h) this.f439b).b();
                return j2.i.f5311a;
            default:
                if (obj == ((AbstractC0600c) this.f439b)) {
                    return "(this Collection)";
                }
                return String.valueOf(obj);
        }
    }
}
