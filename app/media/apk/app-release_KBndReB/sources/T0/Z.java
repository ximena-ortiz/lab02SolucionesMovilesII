package T0;

import java.util.HashMap;
import java.util.Map;
import n0.AbstractC0644a;
import p0.AbstractC0708h;
/* loaded from: classes.dex */
public final class Z extends C0118p {
    @Override // T0.C0118p
    public final HashMap a(EnumC0117o enumC0117o) {
        boolean z3;
        AbstractC0644a.j(enumC0117o, "Provided serverTimestampBehavior value must not be null.");
        HashMap a3 = super.a(enumC0117o);
        if (a3 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0708h.B("Data in a QueryDocumentSnapshot should be non-null", z3, new Object[0]);
        return a3;
    }

    @Override // T0.C0118p
    public final Map b() {
        boolean z3;
        HashMap a3 = a(EnumC0117o.d);
        if (a3 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0708h.B("Data in a QueryDocumentSnapshot should be non-null", z3, new Object[0]);
        return a3;
    }
}
