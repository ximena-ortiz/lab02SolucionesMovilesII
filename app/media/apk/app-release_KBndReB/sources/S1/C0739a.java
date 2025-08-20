package s1;

import W1.C0157i;
import W1.C0173z;
import W1.r;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.maps.zzac;
import com.google.android.gms.internal.maps.zzad;
import com.google.android.gms.internal.maps.zzc;
import java.util.LinkedHashSet;
import w0.InterfaceC0817b;
import w0.InterfaceC0818c;
import w0.InterfaceC0819d;
import x0.f;
import y0.C0881n;
import y0.C0882o;
/* renamed from: s1.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0739a {

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashSet f5656a = new LinkedHashSet();

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ r f5657b;

    /* renamed from: c  reason: collision with root package name */
    public InterfaceC0817b f5658c;
    public InterfaceC0818c d;

    /* renamed from: e  reason: collision with root package name */
    public InterfaceC0819d f5659e;

    /* renamed from: f  reason: collision with root package name */
    public C0157i f5660f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ r f5661g;

    public C0739a(r rVar) {
        this.f5661g = rVar;
        this.f5657b = rVar;
    }

    public final C0881n a(C0882o c0882o) {
        C0881n c0881n;
        C0173z c0173z = this.f5661g.f2154a;
        c0173z.getClass();
        try {
            f fVar = (f) c0173z.f2207b;
            Parcel zza = fVar.zza();
            zzc.zzd(zza, c0882o);
            Parcel zzJ = fVar.zzJ(11, zza);
            zzad zzb = zzac.zzb(zzJ.readStrongBinder());
            zzJ.recycle();
            if (zzb != null) {
                if (c0882o.f6253s == 1) {
                    c0881n = new C0881n(zzb);
                } else {
                    c0881n = new C0881n(zzb);
                }
            } else {
                c0881n = null;
            }
            this.f5656a.add(c0881n);
            this.f5657b.f2155b.put(c0881n, this);
            return c0881n;
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    public final void b() {
        LinkedHashSet linkedHashSet = this.f5656a;
        for (Object obj : linkedHashSet) {
            r rVar = this.f5657b;
            rVar.getClass();
            C0881n c0881n = (C0881n) obj;
            c0881n.getClass();
            try {
                c0881n.f6237a.zzo();
                rVar.f2155b.remove(obj);
            } catch (RemoteException e3) {
                throw new RuntimeException(e3);
            }
        }
        linkedHashSet.clear();
    }
}
