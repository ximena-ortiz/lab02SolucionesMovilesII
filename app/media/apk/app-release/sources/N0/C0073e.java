package N0;

import M0.AbstractC0065o;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.p002firebaseauthapi.zzagw;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import w0.AbstractC0822g;
/* renamed from: N0.e  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0073e extends AbstractC0065o {
    public static final Parcelable.Creator<C0073e> CREATOR = new C0070b(1);

    /* renamed from: a  reason: collision with root package name */
    public zzagw f1142a;

    /* renamed from: b  reason: collision with root package name */
    public C0071c f1143b;

    /* renamed from: c  reason: collision with root package name */
    public String f1144c;
    public String d;

    /* renamed from: e  reason: collision with root package name */
    public ArrayList f1145e;

    /* renamed from: f  reason: collision with root package name */
    public ArrayList f1146f;

    /* renamed from: i  reason: collision with root package name */
    public String f1147i;

    /* renamed from: j  reason: collision with root package name */
    public Boolean f1148j;

    /* renamed from: k  reason: collision with root package name */
    public C0074f f1149k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f1150l;

    /* renamed from: m  reason: collision with root package name */
    public M0.K f1151m;

    /* renamed from: n  reason: collision with root package name */
    public t f1152n;

    /* renamed from: o  reason: collision with root package name */
    public List f1153o;

    public C0073e(J0.h hVar, ArrayList arrayList) {
        com.google.android.gms.common.internal.F.h(hVar);
        hVar.a();
        this.f1144c = hVar.f763b;
        this.d = "com.google.firebase.auth.internal.DefaultFirebaseUser";
        this.f1147i = "2";
        k(arrayList);
    }

    @Override // M0.E
    public final Uri a() {
        return this.f1143b.a();
    }

    @Override // M0.E
    public final String b() {
        return this.f1143b.f1138f;
    }

    @Override // M0.E
    public final String c() {
        return this.f1143b.f1134a;
    }

    @Override // M0.E
    public final boolean d() {
        return this.f1143b.f1140j;
    }

    @Override // M0.E
    public final String e() {
        return this.f1143b.f1136c;
    }

    @Override // M0.E
    public final String f() {
        return this.f1143b.f1139i;
    }

    @Override // M0.E
    public final String g() {
        return this.f1143b.f1135b;
    }

    @Override // M0.AbstractC0065o
    public final String h() {
        Map map;
        zzagw zzagwVar = this.f1142a;
        if (zzagwVar == null || zzagwVar.zzc() == null || (map = (Map) s.a(this.f1142a.zzc()).f1022b.get("firebase")) == null) {
            return null;
        }
        return (String) map.get("tenant");
    }

    @Override // M0.AbstractC0065o
    public final boolean i() {
        String str;
        Boolean bool = this.f1148j;
        if (bool == null || bool.booleanValue()) {
            zzagw zzagwVar = this.f1142a;
            if (zzagwVar != null) {
                Map map = (Map) s.a(zzagwVar.zzc()).f1022b.get("firebase");
                if (map != null) {
                    str = (String) map.get("sign_in_provider");
                } else {
                    str = null;
                }
            } else {
                str = "";
            }
            boolean z3 = true;
            if (this.f1145e.size() > 1 || (str != null && str.equals("custom"))) {
                z3 = false;
            }
            this.f1148j = Boolean.valueOf(z3);
        }
        return this.f1148j.booleanValue();
    }

    @Override // M0.AbstractC0065o
    public final synchronized C0073e k(ArrayList arrayList) {
        try {
            com.google.android.gms.common.internal.F.h(arrayList);
            this.f1145e = new ArrayList(arrayList.size());
            this.f1146f = new ArrayList(arrayList.size());
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                M0.E e3 = (M0.E) arrayList.get(i3);
                if (e3.g().equals("firebase")) {
                    this.f1143b = (C0071c) e3;
                } else {
                    this.f1146f.add(e3.g());
                }
                this.f1145e.add((C0071c) e3);
            }
            if (this.f1143b == null) {
                this.f1143b = (C0071c) this.f1145e.get(0);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    @Override // M0.AbstractC0065o
    public final void l(ArrayList arrayList) {
        t tVar;
        if (arrayList.isEmpty()) {
            tVar = null;
        } else {
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                M0.t tVar2 = (M0.t) it.next();
                if (tVar2 instanceof M0.z) {
                    arrayList2.add((M0.z) tVar2);
                } else if (tVar2 instanceof M0.C) {
                    arrayList3.add((M0.C) tVar2);
                }
            }
            tVar = new t(arrayList2, arrayList3);
        }
        this.f1152n = tVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.B(parcel, 1, this.f1142a, i3, false);
        AbstractC0822g.B(parcel, 2, this.f1143b, i3, false);
        AbstractC0822g.C(parcel, 3, this.f1144c, false);
        AbstractC0822g.C(parcel, 4, this.d, false);
        AbstractC0822g.G(parcel, 5, this.f1145e, false);
        AbstractC0822g.E(parcel, 6, this.f1146f);
        AbstractC0822g.C(parcel, 7, this.f1147i, false);
        boolean i4 = i();
        AbstractC0822g.N(parcel, 8, 4);
        parcel.writeInt(i4 ? 1 : 0);
        AbstractC0822g.B(parcel, 9, this.f1149k, i3, false);
        boolean z3 = this.f1150l;
        AbstractC0822g.N(parcel, 10, 4);
        parcel.writeInt(z3 ? 1 : 0);
        AbstractC0822g.B(parcel, 11, this.f1151m, i3, false);
        AbstractC0822g.B(parcel, 12, this.f1152n, i3, false);
        AbstractC0822g.G(parcel, 13, this.f1153o, false);
        AbstractC0822g.L(H2, parcel);
    }
}
