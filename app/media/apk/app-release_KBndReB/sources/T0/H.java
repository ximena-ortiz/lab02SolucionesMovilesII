package T0;

import n0.AbstractC0644a;
import p0.AbstractC0708h;
/* loaded from: classes.dex */
public final class H extends J0.j {

    /* renamed from: a  reason: collision with root package name */
    public final G f1600a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(String str, G g3, Exception exc) {
        super(str, exc);
        com.google.android.gms.common.internal.F.f(str, "Detail message must not be empty");
        AbstractC0644a.j(str, "Provided message must not be null.");
        AbstractC0708h.B("A FirebaseFirestoreException should never be thrown for OK", g3 != G.OK, new Object[0]);
        AbstractC0644a.j(g3, "Provided code must not be null.");
        this.f1600a = g3;
    }

    public H(String str, G g3) {
        super(str);
        AbstractC0644a.j(str, "Provided message must not be null.");
        AbstractC0708h.B("A FirebaseFirestoreException should never be thrown for OK", g3 != G.OK, new Object[0]);
        this.f1600a = g3;
    }
}
