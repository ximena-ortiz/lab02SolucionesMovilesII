package M2;

import L2.d;
import kotlin.jvm.internal.i;
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public static final byte[] f1063a;

    static {
        byte[] bytes = "0123456789abcdef".getBytes(A2.a.f47a);
        i.d(bytes, "this as java.lang.String).getBytes(charset)");
        f1063a = bytes;
    }

    public static final String a(d dVar, long j3) {
        if (j3 > 0) {
            long j4 = j3 - 1;
            if (dVar.d(j4) == 13) {
                String i3 = dVar.i(j4, A2.a.f47a);
                dVar.j(2L);
                return i3;
            }
        }
        String i4 = dVar.i(j3, A2.a.f47a);
        dVar.j(1L);
        return i4;
    }
}
