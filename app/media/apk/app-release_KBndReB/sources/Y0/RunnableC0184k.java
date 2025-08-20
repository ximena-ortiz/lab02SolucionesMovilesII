package Y0;

import android.util.SparseArray;
import java.util.Arrays;
import java.util.Iterator;
import p0.AbstractC0708h;
/* renamed from: Y0.k  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0184k implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2346a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f2347b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f2348c;

    public /* synthetic */ RunnableC0184k(Object obj, int i3, int i4) {
        this.f2346a = i4;
        this.f2348c = obj;
        this.f2347b = i3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z3;
        Object obj = this.f2348c;
        int i3 = this.f2347b;
        switch (this.f2346a) {
            case 0:
                C0186m c0186m = (C0186m) obj;
                SparseArray sparseArray = c0186m.f2362k;
                W w3 = (W) sparseArray.get(i3);
                if (w3 != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                AbstractC0708h.B("Tried to release nonexistent target: %s", z3, Integer.valueOf(i3));
                Iterator it = c0186m.f2359h.g0(i3).iterator();
                while (true) {
                    Q0.d dVar = (Q0.d) it;
                    boolean hasNext = ((Iterator) dVar.f1312b).hasNext();
                    AbstractC0708h abstractC0708h = c0186m.f2353a;
                    if (hasNext) {
                        abstractC0708h.y().A((Z0.h) dVar.next());
                    } else {
                        abstractC0708h.y().d(w3);
                        sparseArray.remove(i3);
                        c0186m.f2363l.remove(w3.f2319a);
                        return;
                    }
                }
            default:
                int i4 = i3 & 4;
                io.flutter.plugin.platform.f fVar = ((io.flutter.plugin.platform.e) obj).f5063b;
                if (i4 == 0) {
                    B.d dVar2 = fVar.f5065b;
                    dVar2.getClass();
                    ((A1.b) dVar2.f59b).W("SystemChrome.systemUIChange", Arrays.asList(Boolean.TRUE), null);
                    return;
                }
                B.d dVar3 = fVar.f5065b;
                dVar3.getClass();
                ((A1.b) dVar3.f59b).W("SystemChrome.systemUIChange", Arrays.asList(Boolean.FALSE), null);
                return;
        }
    }
}
