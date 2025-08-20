package W1;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.maps.zzaf;
import com.google.android.gms.internal.maps.zzag;
import com.google.android.gms.internal.maps.zzc;
import com.google.android.gms.internal.maps.zzk;
import com.google.android.gms.internal.maps.zzl;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import n0.AbstractC0644a;
import y0.C0872e;
import y0.C0873f;
import y0.C0886s;
import y0.C0887t;
/* renamed from: W1.d  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0149d {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f2004a;

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f2005b;

    /* renamed from: c  reason: collision with root package name */
    public final C0173z f2006c;
    public final float d;

    /* renamed from: e  reason: collision with root package name */
    public C0173z f2007e;

    public C0149d(C0173z c0173z, float f3, int i3) {
        switch (i3) {
            case 1:
                this.f2004a = new HashMap();
                this.f2005b = new HashMap();
                this.f2006c = c0173z;
                this.d = f3;
                return;
            default:
                this.f2004a = new HashMap();
                this.f2005b = new HashMap();
                this.f2006c = c0173z;
                this.d = f3;
                return;
        }
    }

    public void a(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            float f3 = this.d;
            C0143a c0143a = new C0143a(f3, 0);
            String s2 = AbstractC0644a.s((X) it.next(), c0143a);
            C0873f c0873f = (C0873f) c0143a.d;
            boolean z3 = c0143a.f1984c;
            C0173z c0173z = this.f2007e;
            c0173z.getClass();
            try {
                x0.f fVar = (x0.f) c0173z.f2207b;
                Parcel zza = fVar.zza();
                zzc.zzd(zza, c0873f);
                Parcel zzJ = fVar.zzJ(35, zza);
                zzl zzb = zzk.zzb(zzJ.readStrongBinder());
                zzJ.recycle();
                C0872e c0872e = new C0872e(zzb);
                this.f2004a.put(s2, new C0145b(c0872e, z3, f3));
                try {
                    this.f2005b.put(c0872e.f6210a.zzl(), s2);
                } catch (RemoteException e3) {
                    throw new RuntimeException(e3);
                }
            } catch (RemoteException e4) {
                throw new RuntimeException(e4);
            }
        }
    }

    public void b(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            float f3 = this.d;
            C0143a c0143a = new C0143a(f3, 1);
            String x3 = AbstractC0644a.x((q0) it.next(), c0143a);
            C0887t c0887t = (C0887t) c0143a.d;
            boolean z3 = c0143a.f1984c;
            C0173z c0173z = this.f2007e;
            c0173z.getClass();
            try {
                com.google.android.gms.common.internal.F.i(c0887t, "PolygonOptions must not be null");
                x0.f fVar = (x0.f) c0173z.f2207b;
                Parcel zza = fVar.zza();
                zzc.zzd(zza, c0887t);
                Parcel zzJ = fVar.zzJ(10, zza);
                zzag zzb = zzaf.zzb(zzJ.readStrongBinder());
                zzJ.recycle();
                C0886s c0886s = new C0886s(zzb);
                this.f2004a.put(x3, new y0(c0886s, z3, f3));
                try {
                    this.f2005b.put(c0886s.f6263a.zzk(), x3);
                } catch (RemoteException e3) {
                    throw new RuntimeException(e3);
                }
            } catch (RemoteException e4) {
                throw new RuntimeException(e4);
            }
        }
    }
}
