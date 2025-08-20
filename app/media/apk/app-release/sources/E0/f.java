package E0;

import W0.z;
import e0.C0545i;
import java.util.Arrays;
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f490a = 1;

    /* renamed from: b  reason: collision with root package name */
    public final Object f491b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f492c;
    public final Object d;

    /* renamed from: e  reason: collision with root package name */
    public Object f493e;

    public f(Z0.f fVar, String str, String str2, boolean z3) {
        this.d = fVar;
        this.f491b = str;
        this.f493e = str2;
        this.f492c = z3;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, A1.b] */
    public void a(Object obj, String str) {
        ?? obj2 = new Object();
        ((A1.b) this.f493e).f7c = obj2;
        this.f493e = obj2;
        obj2.f6b = obj;
        obj2.f5a = str;
    }

    public void b(String str, long j3) {
        d(str, String.valueOf(j3));
    }

    public void c(String str, boolean z3) {
        d(str, String.valueOf(z3));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, A1.b] */
    public void d(String str, String str2) {
        ?? obj = new Object();
        ((A1.b) this.f493e).f7c = obj;
        this.f493e = obj;
        obj.f6b = str2;
        obj.f5a = str;
    }

    public String toString() {
        Object obj = this.d;
        switch (this.f490a) {
            case 0:
                boolean z3 = this.f492c;
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.f491b);
                sb.append('{');
                String str = "";
                for (A1.b bVar = (A1.b) ((A1.b) obj).f7c; bVar != null; bVar = (A1.b) bVar.f7c) {
                    Object obj2 = bVar.f6b;
                    if ((bVar instanceof e) || obj2 != null || !z3) {
                        sb.append(str);
                        String str2 = (String) bVar.f5a;
                        if (str2 != null) {
                            sb.append(str2);
                            sb.append('=');
                        }
                        if (obj2 != null && obj2.getClass().isArray()) {
                            String deepToString = Arrays.deepToString(new Object[]{obj2});
                            sb.append((CharSequence) deepToString, 1, deepToString.length() - 1);
                        } else {
                            sb.append(obj2);
                        }
                        str = ", ";
                    }
                }
                sb.append('}');
                return sb.toString();
            case 1:
                StringBuilder sb2 = new StringBuilder("DatabaseInfo(databaseId:");
                sb2.append((Z0.f) obj);
                sb2.append(" host:");
                return z.h(sb2, (String) this.f493e, ")");
            default:
                return super.toString();
        }
    }

    public f(Z0.i iVar, C0545i c0545i, Q0.e eVar, boolean z3) {
        this.f491b = iVar;
        this.d = c0545i;
        this.f493e = eVar;
        this.f492c = z3;
    }

    public f(String str) {
        Object obj = new Object();
        this.d = obj;
        this.f493e = obj;
        this.f492c = false;
        this.f491b = str;
    }
}
