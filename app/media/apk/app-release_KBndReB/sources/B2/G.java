package B2;
/* loaded from: classes.dex */
public abstract class G {

    /* renamed from: a  reason: collision with root package name */
    public static final J f94a;

    static {
        String str;
        boolean z3;
        J j3;
        int i3 = G2.w.f674a;
        try {
            str = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null) {
            z3 = Boolean.parseBoolean(str);
        } else {
            z3 = false;
        }
        if (!z3) {
            j3 = F.f91k;
        } else {
            I2.d dVar = M.f98a;
            s0 s0Var = G2.o.f667a;
            C2.d dVar2 = ((C2.d) s0Var).f340f;
            if (!(s0Var instanceof J)) {
                j3 = F.f91k;
            } else {
                j3 = (J) s0Var;
            }
        }
        f94a = j3;
    }
}
