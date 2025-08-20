package W1;

import android.content.res.AssetManager;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.maps.zzc;
import com.google.android.gms.internal.maps.zzq;
import com.google.android.gms.internal.maps.zzr;
import i2.C0583c;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import n0.AbstractC0644a;
import y0.C0877j;
import y0.C0878k;
/* renamed from: W1.o  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0163o {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f2133a;

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f2134b;

    /* renamed from: c  reason: collision with root package name */
    public final C0173z f2135c;
    public C0173z d;

    /* renamed from: e  reason: collision with root package name */
    public final AssetManager f2136e;

    /* renamed from: f  reason: collision with root package name */
    public final float f2137f;

    /* renamed from: g  reason: collision with root package name */
    public final C0583c f2138g;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, i2.c] */
    public C0163o(C0173z c0173z, AssetManager assetManager, float f3) {
        ?? obj = new Object();
        this.f2133a = new HashMap();
        this.f2134b = new HashMap();
        this.f2135c = c0173z;
        this.f2136e = assetManager;
        this.f2137f = f3;
        this.f2138g = obj;
    }

    public final void a(List list) {
        C0877j c0877j;
        boolean z3;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C0148c0 c0148c0 = (C0148c0) it.next();
            d0.j jVar = new d0.j(10);
            String t2 = AbstractC0644a.t(c0148c0, jVar, this.f2136e, this.f2137f, this.f2138g);
            C0878k c0878k = (C0878k) jVar.f4627b;
            C0173z c0173z = this.d;
            c0173z.getClass();
            try {
                x0.f fVar = (x0.f) c0173z.f2207b;
                Parcel zza = fVar.zza();
                zzc.zzd(zza, c0878k);
                Parcel zzJ = fVar.zzJ(12, zza);
                zzr zzb = zzq.zzb(zzJ.readStrongBinder());
                zzJ.recycle();
                if (zzb != null) {
                    c0877j = new C0877j(zzb);
                } else {
                    c0877j = null;
                }
                if (c0877j != null) {
                    if (c0148c0.d != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    this.f2133a.put(t2, new C0161m(c0877j, z3));
                    try {
                        this.f2134b.put(c0877j.f6221a.zzm(), t2);
                    } catch (RemoteException e3) {
                        throw new RuntimeException(e3);
                    }
                }
            } catch (RemoteException e4) {
                throw new RuntimeException(e4);
            }
        }
    }
}
