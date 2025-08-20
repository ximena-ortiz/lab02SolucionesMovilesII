package R1;

import C1.AbstractC0046i;
import J0.l;
import Q1.x;
import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.HashMap;
/* loaded from: classes.dex */
public class e implements I1.a {

    /* renamed from: c  reason: collision with root package name */
    public static final HashMap f1478c = new HashMap();

    /* renamed from: a  reason: collision with root package name */
    public Context f1479a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f1480b = false;

    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, R1.i] */
    public static i a(l lVar) {
        String str = lVar.f772a;
        String str2 = lVar.f775e;
        if (str2 == null) {
            str2 = null;
        }
        String str3 = lVar.f777g;
        if (str3 == null) {
            str3 = null;
        }
        ?? obj = new Object();
        if (str != null) {
            obj.f1485a = str;
            String str4 = lVar.f773b;
            if (str4 != null) {
                obj.f1486b = str4;
                if (str2 != null) {
                    obj.f1487c = str2;
                    if (str3 != null) {
                        obj.d = str3;
                        obj.f1488e = null;
                        obj.f1489f = lVar.f774c;
                        obj.f1490g = lVar.f776f;
                        obj.f1491h = null;
                        obj.f1492i = lVar.d;
                        obj.f1493j = null;
                        obj.f1494k = null;
                        obj.f1495l = null;
                        obj.f1496m = null;
                        obj.f1497n = null;
                        return obj;
                    }
                    throw new IllegalStateException("Nonnull field \"projectId\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"messagingSenderId\" is null.");
            }
            throw new IllegalStateException("Nonnull field \"appId\" is null.");
        }
        throw new IllegalStateException("Nonnull field \"apiKey\" is null.");
    }

    public static void c(TaskCompletionSource taskCompletionSource, x xVar) {
        taskCompletionSource.getTask().addOnCompleteListener(new d(xVar, 0));
    }

    @Override // I1.a
    public final void b(A1.b bVar) {
        this.f1479a = null;
        AbstractC0046i.l((M1.f) bVar.f6b, null);
        AbstractC0046i.k((M1.f) bVar.f6b, null);
    }

    @Override // I1.a
    public final void g(A1.b bVar) {
        AbstractC0046i.l((M1.f) bVar.f6b, this);
        AbstractC0046i.k((M1.f) bVar.f6b, this);
        this.f1479a = (Context) bVar.f5a;
    }
}
