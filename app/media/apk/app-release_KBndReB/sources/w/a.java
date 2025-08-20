package W;

import com.google.android.gms.common.api.e;
import com.google.android.gms.common.internal.F;
import java.util.Arrays;
/* loaded from: classes.dex */
public final class a implements e {

    /* renamed from: c  reason: collision with root package name */
    public static final a f1758c;

    /* renamed from: a  reason: collision with root package name */
    public final boolean f1759a;

    /* renamed from: b  reason: collision with root package name */
    public final String f1760b;

    static {
        B.d dVar = new B.d(28, false);
        dVar.f59b = Boolean.FALSE;
        f1758c = new a(dVar);
    }

    public a(B.d dVar) {
        this.f1759a = ((Boolean) dVar.f59b).booleanValue();
        this.f1760b = (String) dVar.f60c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        aVar.getClass();
        if (F.k(null, null) && this.f1759a == aVar.f1759a && F.k(this.f1760b, aVar.f1760b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.f1759a), this.f1760b});
    }
}
