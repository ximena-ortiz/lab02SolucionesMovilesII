package j1;

import C1.AbstractActivityC0042e;
import E1.g;
import J0.h;
import M0.AbstractC0065o;
import M1.d;
import M1.e;
import M1.f;
import M1.k;
import M1.m;
import M1.s;
import Q1.C0096m;
import T0.U;
import W0.C;
import W0.E;
import W0.G;
import W0.H;
import W1.C0157i;
import W1.C0166s;
import W1.E0;
import Y0.O;
import Y0.y;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.window.BackEvent;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.common.internal.InterfaceC0443e;
import com.google.android.gms.internal.maps.zzc;
import com.google.firebase.auth.FirebaseAuth;
import e.InterfaceC0533b;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import n1.A0;
import n1.H0;
import r1.C0736h;
import w0.InterfaceC0819d;
import x0.C0830b;
import y.J;
import y0.C0862B;
import y0.C0864D;
import y0.C0881n;
/* loaded from: classes.dex */
public final class c implements f, J2.b, m, E0, y, InterfaceC0443e, InterfaceC0819d, InterfaceC0533b {

    /* renamed from: c  reason: collision with root package name */
    public static volatile c f5298c;
    public static c d;

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5299a;

    /* renamed from: b  reason: collision with root package name */
    public Object f5300b;

    public /* synthetic */ c(Object obj, int i3) {
        this.f5299a = i3;
        this.f5300b = obj;
    }

    public static HashMap k(BackEvent backEvent) {
        float touchX;
        float touchY;
        List list;
        float progress;
        int swipeEdge;
        HashMap hashMap = new HashMap(3);
        touchX = backEvent.getTouchX();
        touchY = backEvent.getTouchY();
        if (!Float.isNaN(touchX) && !Float.isNaN(touchY)) {
            list = Arrays.asList(Float.valueOf(touchX), Float.valueOf(touchY));
        } else {
            list = null;
        }
        hashMap.put("touchOffset", list);
        progress = backEvent.getProgress();
        hashMap.put("progress", Float.valueOf(progress));
        swipeEdge = backEvent.getSwipeEdge();
        hashMap.put("swipeEdge", Integer.valueOf(swipeEdge));
        return hashMap;
    }

    public static AbstractC0065o l(C0096m c0096m) {
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(h.e(c0096m.f1437a));
        String str = c0096m.f1438b;
        if (str != null) {
            firebaseAuth.f(str);
        }
        return firebaseAuth.f4357f;
    }

    public static boolean q(int i3) {
        if ((48 > i3 || i3 > 57) && i3 != 35 && i3 != 42) {
            return false;
        }
        return true;
    }

    @Override // w0.InterfaceC0819d
    public boolean B(C0881n c0881n) {
        C0736h c0736h = (C0736h) this.f5300b;
        C0157i c0157i = c0736h.f5652q;
        if (c0157i != null) {
            if (c0157i.u.b(((C0166s) c0736h.f5645j.f2377b.get(c0881n)).f2169c)) {
                return true;
            }
        }
        return false;
    }

    @Override // W1.E0
    public void a(float f3) {
        ((C0862B) this.f5300b).f6196c = f3;
    }

    @Override // W1.E0
    public void b(boolean z3) {
        ((C0862B) this.f5300b).f6195b = z3;
    }

    @Override // W1.E0
    public void c(float f3) {
        C0862B c0862b = (C0862B) this.f5300b;
        boolean z3 = false;
        if (f3 >= 0.0f && f3 <= 1.0f) {
            z3 = true;
        }
        F.a("Transparency must be in the range [0..1]", z3);
        c0862b.f6197e = f3;
    }

    @Override // W1.E0
    public void d(boolean z3) {
        ((C0862B) this.f5300b).d = z3;
    }

    @Override // M1.f
    public void e(String str, ByteBuffer byteBuffer) {
        ((g) this.f5300b).h(str, byteBuffer, null);
    }

    @Override // M1.f
    public void f(String str, d dVar) {
        ((g) this.f5300b).b(str, dVar);
    }

    @Override // e.InterfaceC0533b
    public void g(Object obj) {
        int i3;
        Map map = (Map) obj;
        String[] strArr = (String[]) map.keySet().toArray(new String[0]);
        ArrayList arrayList = new ArrayList(map.values());
        int[] iArr = new int[arrayList.size()];
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            if (((Boolean) arrayList.get(i4)).booleanValue()) {
                i3 = 0;
            } else {
                i3 = -1;
            }
            iArr[i4] = i3;
        }
        J j3 = (J) this.f5300b;
        y.F f3 = (y.F) j3.f5979E.pollFirst();
        if (f3 == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
            return;
        }
        L1.m mVar = j3.f5991c;
        String str = f3.f5970a;
        if (mVar.g(str) == null) {
            Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
        }
    }

    @Override // M1.f
    public void h(String str, ByteBuffer byteBuffer, e eVar) {
        ((g) this.f5300b).h(str, byteBuffer, eVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0030, code lost:
        if (r13.equals("Scribe.isStylusHandwritingAvailable") == false) goto L7;
     */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0238 A[Catch: JSONException -> 0x00f0, TryCatch #16 {JSONException -> 0x00f0, blocks: (B:53:0x00da, B:54:0x00e0, B:105:0x0192, B:106:0x0197, B:107:0x01c6, B:114:0x01ea, B:110:0x01dd, B:113:0x01e4, B:115:0x01f9, B:116:0x021d, B:118:0x0221, B:122:0x022e, B:124:0x0238, B:125:0x0245, B:120:0x0226, B:126:0x024a, B:128:0x025a, B:130:0x0267, B:129:0x0264, B:131:0x026c, B:133:0x027e, B:134:0x0281, B:142:0x02a8, B:143:0x02b8, B:190:0x039b, B:195:0x03b5, B:197:0x03c5, B:199:0x03d6, B:198:0x03d3, B:141:0x029f, B:162:0x030e, B:169:0x032c, B:181:0x0370, B:188:0x0393, B:193:0x03ad, B:202:0x03db, B:56:0x00e5, B:61:0x00f3, B:64:0x00fe, B:67:0x010a, B:70:0x0116, B:73:0x0121, B:76:0x012c, B:79:0x0136, B:82:0x0140, B:85:0x014a, B:88:0x0154, B:91:0x015e, B:94:0x0169, B:97:0x0174, B:100:0x017f, B:171:0x0335, B:173:0x033f, B:174:0x0342, B:176:0x0358, B:178:0x036a, B:177:0x0361), top: B:239:0x00da, inners: #2, #5, #7, #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0245 A[Catch: JSONException -> 0x00f0, TryCatch #16 {JSONException -> 0x00f0, blocks: (B:53:0x00da, B:54:0x00e0, B:105:0x0192, B:106:0x0197, B:107:0x01c6, B:114:0x01ea, B:110:0x01dd, B:113:0x01e4, B:115:0x01f9, B:116:0x021d, B:118:0x0221, B:122:0x022e, B:124:0x0238, B:125:0x0245, B:120:0x0226, B:126:0x024a, B:128:0x025a, B:130:0x0267, B:129:0x0264, B:131:0x026c, B:133:0x027e, B:134:0x0281, B:142:0x02a8, B:143:0x02b8, B:190:0x039b, B:195:0x03b5, B:197:0x03c5, B:199:0x03d6, B:198:0x03d3, B:141:0x029f, B:162:0x030e, B:169:0x032c, B:181:0x0370, B:188:0x0393, B:193:0x03ad, B:202:0x03db, B:56:0x00e5, B:61:0x00f3, B:64:0x00fe, B:67:0x010a, B:70:0x0116, B:73:0x0121, B:76:0x012c, B:79:0x0136, B:82:0x0140, B:85:0x014a, B:88:0x0154, B:91:0x015e, B:94:0x0169, B:97:0x0174, B:100:0x017f, B:171:0x0335, B:173:0x033f, B:174:0x0342, B:176:0x0358, B:178:0x036a, B:177:0x0361), top: B:239:0x00da, inners: #2, #5, #7, #15 }] */
    @Override // M1.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void i(B.d r13, L1.i r14) {
        /*
            Method dump skipped, instructions count: 1222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j1.c.i(B.d, L1.i):void");
    }

    public void j(Object obj, String str) {
        ((ArrayList) this.f5300b).add(str + "=" + obj);
    }

    public Set m() {
        Set unmodifiableSet;
        synchronized (((HashSet) this.f5300b)) {
            unmodifiableSet = Collections.unmodifiableSet((HashSet) this.f5300b);
        }
        return unmodifiableSet;
    }

    public Q0.e n(int i3) {
        H e3 = ((W0.y) this.f5300b).e();
        G g3 = (G) e3.f1797g.get(Integer.valueOf(i3));
        if (g3 != null && g3.f1791b) {
            return Z0.h.f2647c.f(g3.f1790a);
        }
        Q0.e eVar = Z0.h.f2647c;
        HashMap hashMap = e3.d;
        if (hashMap.containsKey(Integer.valueOf(i3))) {
            for (C c3 : (List) hashMap.get(Integer.valueOf(i3))) {
                HashMap hashMap2 = e3.f1794c;
                if (hashMap2.containsKey(c3)) {
                    Q0.e eVar2 = ((E) hashMap2.get(c3)).f1789c.f1828e;
                    if (eVar.f1313a.size() >= eVar2.f1313a.size()) {
                        eVar2 = eVar;
                        eVar = eVar2;
                    }
                    Iterator it = eVar.iterator();
                    while (true) {
                        Q0.d dVar = (Q0.d) it;
                        if (!((Iterator) dVar.f1312b).hasNext()) {
                            break;
                        }
                        eVar2 = eVar2.f(dVar.next());
                    }
                    eVar = eVar2;
                }
            }
        }
        return eVar;
    }

    public String o(String str, String str2) {
        N1.a aVar = (N1.a) this.f5300b;
        Context context = aVar.f1201b;
        AbstractActivityC0042e abstractActivityC0042e = aVar.f1201b;
        if (str2 != null) {
            Locale a3 = N1.a.a(str2);
            Configuration configuration = new Configuration(abstractActivityC0042e.getResources().getConfiguration());
            configuration.setLocale(a3);
            context = abstractActivityC0042e.createConfigurationContext(configuration);
        }
        int identifier = context.getResources().getIdentifier(str, "string", abstractActivityC0042e.getPackageName());
        if (identifier != 0) {
            return context.getResources().getString(identifier);
        }
        return null;
    }

    public C0864D p() {
        try {
            C0830b c0830b = (C0830b) this.f5300b;
            Parcel zzJ = c0830b.zzJ(3, c0830b.zza());
            C0864D c0864d = (C0864D) zzc.zza(zzJ, C0864D.CREATOR);
            zzJ.recycle();
            return c0864d;
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // Y0.y
    public void run() {
        ((O) this.f5300b).S("build overlays", new G1.b(this, 6));
    }

    public String toString() {
        switch (this.f5299a) {
            case 14:
                return ((ArrayList) this.f5300b).toString();
            default:
                return super.toString();
        }
    }

    public c(int i3) {
        this.f5299a = i3;
        switch (i3) {
            case 1:
                this.f5300b = new HashMap();
                return;
            case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                return;
            case A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                this.f5300b = new C0862B();
                return;
            case 14:
                this.f5300b = new ArrayList();
                return;
            case 15:
                this.f5300b = new AtomicLong();
                return;
            default:
                this.f5300b = new HashSet();
                return;
        }
    }

    public c(E1.b bVar, int i3) {
        this.f5299a = i3;
        switch (i3) {
            case 8:
                this.f5300b = new A1.b((Object) bVar, (Object) "flutter/system", (Object) k.f1054a);
                return;
            default:
                U u = new U(4);
                A1.b bVar2 = new A1.b((Object) bVar, (Object) "flutter/backgesture", (Object) s.f1059b);
                this.f5300b = bVar2;
                bVar2.j0(u);
                return;
        }
    }
}
