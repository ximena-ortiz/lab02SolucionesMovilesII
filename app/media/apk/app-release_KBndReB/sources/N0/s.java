package N0;

import M0.C0066p;
import com.google.android.gms.internal.p002firebaseauthapi.zzzp;
import h0.C0573a;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public abstract class s {

    /* renamed from: a  reason: collision with root package name */
    public static final C0573a f1185a = new C0573a("GetTokenResultFactory", new String[0]);

    /* JADX WARN: Type inference failed for: r1v2, types: [M0.p, java.lang.Object] */
    public static C0066p a(String str) {
        Map hashMap;
        try {
            hashMap = r.c(str);
        } catch (zzzp e3) {
            f1185a.b("Error parsing token claims", e3, new Object[0]);
            hashMap = new HashMap();
        }
        ?? obj = new Object();
        obj.f1021a = str;
        obj.f1022b = hashMap;
        return obj;
    }
}
