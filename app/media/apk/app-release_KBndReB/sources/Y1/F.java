package Y1;

import a2.h2;
import java.nio.charset.Charset;
import java.util.BitSet;
/* loaded from: classes.dex */
public abstract class F {

    /* renamed from: a  reason: collision with root package name */
    public static final Charset f2410a = Charset.forName("US-ASCII");

    /* renamed from: b  reason: collision with root package name */
    public static final G0.c f2411b = b0.f2444e;

    public static Z a(String str, h2 h2Var) {
        boolean z3 = false;
        if (!str.isEmpty() && str.charAt(0) == ':') {
            z3 = true;
        }
        BitSet bitSet = Y.d;
        return new Z(str, z3, h2Var);
    }
}
