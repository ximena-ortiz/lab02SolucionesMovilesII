package S1;

import T0.AbstractC0106d;
import T0.C0107e;
import T0.C0108f;
import T0.C0120s;
import a1.C0226d;
import com.google.android.gms.tasks.Tasks;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import x0.AbstractC0832d;
import y.V;
/* loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1516a = 1;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f1517b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f1518c;
    public final /* synthetic */ Object d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f1519e;

    public /* synthetic */ f(A1.b bVar, byte[] bArr, int i3, Map map) {
        this.f1518c = bVar;
        this.d = bArr;
        this.f1517b = i3;
        this.f1519e = map;
    }

    /* JADX WARN: Type inference failed for: r6v16, types: [java.lang.Object, S1.j] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.lang.Object, S1.j] */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Object, S1.j] */
    @Override // java.lang.Runnable
    public final void run() {
        String str;
        switch (this.f1516a) {
            case 0:
                C0107e c0107e = (C0107e) this.f1518c;
                int i3 = this.f1517b;
                List<i> list = (List) this.d;
                Q1.x xVar = (Q1.x) this.f1519e;
                HashMap hashMap = g.f1520h;
                try {
                    if (V.g(i3) == 0) {
                        C0108f c0108f = (C0108f) Tasks.await(c0107e.a());
                        ArrayList arrayList = new ArrayList();
                        for (i iVar : list) {
                            int g3 = V.g(iVar.f1529a);
                            Double d = null;
                            if (g3 != 0) {
                                if (g3 != 1) {
                                    if (g3 == 2) {
                                        Number number = (Number) c0108f.c(new AbstractC0106d(C0120s.a(iVar.f1530b), "average"));
                                        if (number != null) {
                                            d = Double.valueOf(number.doubleValue());
                                        }
                                        String str2 = iVar.f1530b;
                                        ?? obj = new Object();
                                        obj.a(3);
                                        obj.f1532b = str2;
                                        obj.f1533c = d;
                                        arrayList.add(obj);
                                    }
                                } else {
                                    Object b3 = c0108f.b(new AbstractC0106d(C0120s.a(iVar.f1530b), "sum"));
                                    Objects.requireNonNull(b3);
                                    Double valueOf = Double.valueOf(((Number) b3).doubleValue());
                                    String str3 = iVar.f1530b;
                                    ?? obj2 = new Object();
                                    obj2.a(2);
                                    obj2.f1532b = str3;
                                    obj2.f1533c = valueOf;
                                    arrayList.add(obj2);
                                }
                            } else {
                                Double valueOf2 = Double.valueOf(c0108f.a());
                                ?? obj3 = new Object();
                                obj3.a(1);
                                obj3.f1532b = null;
                                obj3.f1533c = valueOf2;
                                arrayList.add(obj3);
                            }
                        }
                        xVar.a(arrayList);
                        return;
                    }
                    if (i3 != 1) {
                        str = "null";
                    } else {
                        str = "SERVER";
                    }
                    throw new IllegalArgumentException("Unknown AggregateSource value: ".concat(str));
                } catch (Exception e3) {
                    AbstractC0832d.y(xVar, e3);
                    return;
                }
            default:
                int i4 = this.f1517b;
                Map map = (Map) this.f1519e;
                C0226d J3 = ((A1.b) this.f1518c).J((byte[]) this.d, i4);
                synchronized (map) {
                    map.put(J3.f2691b.f2696a, J3);
                }
                return;
        }
    }

    public /* synthetic */ f(C0107e c0107e, int i3, List list, Q1.x xVar) {
        this.f1518c = c0107e;
        this.f1517b = i3;
        this.d = list;
        this.f1519e = xVar;
    }
}
