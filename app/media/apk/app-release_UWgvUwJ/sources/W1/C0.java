package W1;

import android.content.res.AssetManager;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.maps.zzai;
import com.google.android.gms.internal.maps.zzaj;
import com.google.android.gms.internal.maps.zzc;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import n0.AbstractC0644a;
import y0.C0888u;
import y0.C0889v;
/* loaded from: classes.dex */
public final class C0 {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f1921a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f1922b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    public final C0173z f1923c;
    public C0173z d;

    /* renamed from: e  reason: collision with root package name */
    public final float f1924e;

    /* renamed from: f  reason: collision with root package name */
    public final AssetManager f1925f;

    public C0(C0173z c0173z, AssetManager assetManager, float f3) {
        this.f1925f = assetManager;
        this.f1923c = c0173z;
        this.f1924e = f3;
    }

    public final void a(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            float f3 = this.f1924e;
            C0143a c0143a = new C0143a(f3, 2);
            String y3 = AbstractC0644a.y((r0) it.next(), c0143a, this.f1925f, f3);
            C0889v c0889v = (C0889v) c0143a.d;
            boolean z3 = c0143a.f1984c;
            C0173z c0173z = this.d;
            c0173z.getClass();
            try {
                com.google.android.gms.common.internal.F.i(c0889v, "PolylineOptions must not be null");
                x0.f fVar = (x0.f) c0173z.f2207b;
                Parcel zza = fVar.zza();
                zzc.zzd(zza, c0889v);
                Parcel zzJ = fVar.zzJ(9, zza);
                zzaj zzb = zzai.zzb(zzJ.readStrongBinder());
                zzJ.recycle();
                C0888u c0888u = new C0888u(zzb);
                this.f1921a.put(y3, new A0(c0888u, z3, f3));
                try {
                    this.f1922b.put(c0888u.f6274a.zzl(), y3);
                } catch (RemoteException e3) {
                    throw new RuntimeException(e3);
                }
            } catch (RemoteException e4) {
                throw new RuntimeException(e4);
            }
        }
    }
}
