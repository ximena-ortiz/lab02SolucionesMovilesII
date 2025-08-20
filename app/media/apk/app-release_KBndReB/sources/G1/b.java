package G1;

import L1.m;
import M1.g;
import T0.E;
import W0.J;
import W1.C0173z;
import Y0.C0178e;
import Y0.C0186m;
import Y0.C0189p;
import Y0.F;
import Y0.InterfaceC0175b;
import Y0.InterfaceC0179f;
import Y0.O;
import Y0.r;
import Y0.x;
import Y1.r0;
import a1.C0231i;
import a2.C0278k;
import a2.C0295p1;
import a2.K;
import a2.T1;
import a2.U1;
import android.database.Cursor;
import androidx.lifecycle.D;
import androidx.lifecycle.EnumC0335k;
import androidx.lifecycle.t;
import c.o;
import c1.AbstractC0384b;
import c1.C0399q;
import c1.C0402t;
import c1.EnumC0403u;
import c1.RunnableC0383a;
import com.google.android.gms.tasks.Task;
import d1.C0514f;
import d1.EnumC0513e;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.plugin.platform.n;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import kotlin.jvm.internal.i;
import n1.A0;
import n1.H0;
import p0.AbstractC0708h;
import r1.HandlerC0735g;
import x0.AbstractC0832d;
import y.AbstractActivityC0859w;
import y.C0849l;
/* loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f623a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f624b;

    public /* synthetic */ b(int i3, Object obj, Object obj2) {
        this.f623a = i3;
        this.f624b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z3 = true;
        Object obj = this.f624b;
        switch (this.f623a) {
            case 0:
                ((FlutterJNI) ((c) obj).f626b.f632e).prefetchDefaultFontManager();
                return;
            case 1:
                ((Map.Entry) obj).getKey().getClass();
                throw new ClassCastException();
            case 2:
                ((g) obj).c(null);
                return;
            case 3:
                O0.a aVar = (O0.a) obj;
                C0402t c0402t = (C0402t) aVar.f1204c;
                c0402t.getClass();
                J j3 = new J(c0402t.d);
                ((Task) ((E) aVar.d).apply(j3)).addOnCompleteListener(((C0514f) aVar.f1203b).f4647a, new A1.g(7, aVar, j3));
                return;
            case 4:
                A1.b bVar = (A1.b) obj;
                C0178e c0178e = (C0178e) bVar.f7c;
                c0178e.getClass();
                Integer num = (Integer) c0178e.f2333b.R("Backfill Indexes", new R1.d(c0178e, 12));
                num.getClass();
                AbstractC0832d.s(1, "IndexBackfiller", "Documents written: %s", num);
                bVar.f5a = ((C0514f) bVar.f6b).b(EnumC0513e.f4645l, C0178e.f2331g, new b(bVar, 4));
                return;
            case 5:
                E1.b bVar2 = (E1.b) obj;
                C0186m c0186m = (C0186m) bVar2.f505c;
                C0189p c0189p = (C0189p) c0186m.f2353a.R("Collect garbage", new A1.g(11, c0186m, (r) bVar2.f506g));
                bVar2.f503a = true;
                bVar2.d = ((C0514f) bVar2.f504b).b(EnumC0513e.f4642i, r.d, new b(bVar2, 5));
                return;
            case 6:
                Boolean[] boolArr = {Boolean.FALSE};
                O o3 = (O) ((j1.c) obj).f5300b;
                o3.p0("SELECT migration_name FROM data_migrations").O(new F(boolArr, 1));
                if (boolArr[0].booleanValue()) {
                    HashSet hashSet = new HashSet();
                    Cursor k02 = o3.p0("SELECT DISTINCT uid FROM mutation_queues").k0();
                    while (k02.moveToNext()) {
                        try {
                            hashSet.add(k02.getString(0));
                        } catch (Throwable th) {
                            if (k02 != null) {
                                try {
                                    k02.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                            }
                            throw th;
                        }
                    }
                    k02.close();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        U0.e eVar = new U0.e((String) it.next());
                        x w3 = o3.w(eVar, o3.v(eVar));
                        HashSet hashSet2 = new HashSet();
                        Iterator it2 = ((ArrayList) ((O0.a) w3).h()).iterator();
                        while (it2.hasNext()) {
                            hashSet2.addAll(((C0231i) it2.next()).b());
                        }
                        InterfaceC0175b u = o3.u(eVar);
                        InterfaceC0179f v3 = o3.v(eVar);
                        A1.b bVar3 = o3.f2300h;
                        new m(bVar3, w3, u, v3, 5).v(bVar3.D(hashSet2));
                    }
                    o3.o0("DELETE FROM data_migrations WHERE migration_name = ?", "BUILD_OVERLAYS");
                    return;
                }
                return;
            case 7:
                C0278k c0278k = (C0278k) obj;
                C0173z c0173z = c0278k.d;
                if (c0173z != null) {
                    r0 r0Var = (r0) c0173z.f2207b;
                    if (!r0Var.f2561c && !r0Var.f2560b) {
                        c0173z.k();
                    }
                }
                c0278k.f3198c = null;
                return;
            case 8:
                ((C0295p1) obj).e();
                return;
            case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                U1 u12 = ((T1) obj).f2908e;
                u12.f2970b.a(new K(u12, 10));
                return;
            case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                D this$0 = (D) obj;
                i.e(this$0, "this$0");
                int i3 = this$0.f3366b;
                t tVar = this$0.f3369f;
                if (i3 == 0) {
                    this$0.f3367c = true;
                    tVar.e(EnumC0335k.ON_PAUSE);
                }
                if (this$0.f3365a == 0 && this$0.f3367c) {
                    tVar.e(EnumC0335k.ON_STOP);
                    this$0.d = true;
                    return;
                }
                return;
            case 11:
                ((AbstractActivityC0859w) obj).invalidateOptionsMenu();
                return;
            case A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                c.m mVar = (c.m) obj;
                Runnable runnable = mVar.f3628b;
                if (runnable != null) {
                    runnable.run();
                    mVar.f3628b = null;
                    return;
                }
                return;
            case 13:
                o.a((o) obj);
                return;
            case 14:
                AbstractC0384b abstractC0384b = (AbstractC0384b) ((W0.K) obj).d;
                AbstractC0832d.s(1, abstractC0384b.getClass().getSimpleName(), "(%x) Stream is open", Integer.valueOf(System.identityHashCode(abstractC0384b)));
                abstractC0384b.f3709h = EnumC0403u.f3777c;
                abstractC0384b.f3713l.a();
                if (abstractC0384b.f3703a == null) {
                    abstractC0384b.f3703a = abstractC0384b.f3707f.b(EnumC0513e.f4640e, AbstractC0384b.f3701p, new RunnableC0383a(abstractC0384b, 1));
                    return;
                }
                return;
            case 15:
                C0399q c0399q = (C0399q) obj;
                c0399q.d = null;
                if (c0399q.f3757a != 1) {
                    z3 = false;
                }
                AbstractC0708h.B("Timer should be canceled if we transitioned to a different state.", z3, new Object[0]);
                Locale locale = Locale.ENGLISH;
                c0399q.c("Backend didn't respond within 10 seconds\n");
                c0399q.d(3);
                return;
            case 16:
                Throwable th3 = (Throwable) obj;
                if (th3 instanceof OutOfMemoryError) {
                    OutOfMemoryError outOfMemoryError = new OutOfMemoryError("Firestore (25.1.3) ran out of memory. Check your queries to make sure they are not loading an excessive amount of data.");
                    outOfMemoryError.initCause(th3);
                    throw outOfMemoryError;
                }
                throw new RuntimeException("Internal error in Cloud Firestore (25.1.3).", th3);
            case H0.STRING_VALUE_FIELD_NUMBER /* 17 */:
                A1.b bVar4 = (A1.b) obj;
                ((C0514f) bVar4.f7c).d();
                if (((ScheduledFuture) bVar4.f6b) != null) {
                    bVar4.b0();
                    ((Runnable) bVar4.f5a).run();
                    return;
                }
                return;
            case H0.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                ((n) obj).e(false);
                return;
            case 19:
                ((HandlerC0735g) obj).sendEmptyMessage(1);
                return;
            default:
                C0849l this$02 = (C0849l) obj;
                i.e(this$02, "this$0");
                i.e(null, "$operation");
                this$02.a(null);
                return;
        }
    }

    public /* synthetic */ b(Object obj, int i3) {
        this.f623a = i3;
        this.f624b = obj;
    }
}
