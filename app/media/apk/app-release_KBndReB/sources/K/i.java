package K;

import androidx.lifecycle.InterfaceC0332h;
import androidx.lifecycle.J;
import androidx.lifecycle.K;
import androidx.lifecycle.L;
import androidx.lifecycle.M;
import androidx.lifecycle.N;
import java.math.BigInteger;
import java.util.LinkedHashMap;
/* loaded from: classes.dex */
public final class i extends kotlin.jvm.internal.j implements u2.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f797a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f798b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(Object obj, int i3) {
        super(0);
        this.f797a = i3;
        this.f798b = obj;
    }

    @Override // u2.a
    public final Object invoke() {
        A.b defaultCreationExtras;
        switch (this.f797a) {
            case 0:
                j jVar = (j) this.f798b;
                return BigInteger.valueOf(jVar.f800a).shiftLeft(32).or(BigInteger.valueOf(jVar.f801b)).shiftLeft(32).or(BigInteger.valueOf(jVar.f802c));
            default:
                N n3 = (N) this.f798b;
                M store = n3.g();
                if (n3 instanceof InterfaceC0332h) {
                    defaultCreationExtras = ((InterfaceC0332h) n3).a();
                } else {
                    defaultCreationExtras = A.a.f0b;
                }
                kotlin.jvm.internal.i.e(store, "store");
                kotlin.jvm.internal.i.e(defaultCreationExtras, "defaultCreationExtras");
                LinkedHashMap linkedHashMap = store.f3385a;
                Object obj = (K) linkedHashMap.get("androidx.lifecycle.internal.SavedStateHandlesVM");
                if (J.class.isInstance(obj)) {
                    kotlin.jvm.internal.i.c(obj, "null cannot be cast to non-null type T of androidx.lifecycle.ViewModelProvider.get");
                } else {
                    A.c cVar = new A.c(defaultCreationExtras);
                    ((LinkedHashMap) cVar.f1a).put(L.f3384b, "androidx.lifecycle.internal.SavedStateHandlesVM");
                    try {
                        obj = new J();
                        K k3 = (K) linkedHashMap.put("androidx.lifecycle.internal.SavedStateHandlesVM", obj);
                        if (k3 != null) {
                            k3.a();
                        }
                    } catch (AbstractMethodError unused) {
                        throw new UnsupportedOperationException("Factory.create(String) is unsupported.  This Factory requires `CreationExtras` to be passed into `create` method.");
                    }
                }
                return (J) obj;
        }
    }
}
