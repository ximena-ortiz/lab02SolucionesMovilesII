package t;

import W1.C0157i;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.internal.maps.zzc;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import w0.BinderC0824i;
import w0.C0821f;
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final Object f5663a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f5664b;

    /* renamed from: c  reason: collision with root package name */
    public Object f5665c;

    public c(C0821f c0821f, x0.g gVar) {
        this.f5664b = gVar;
        F.h(c0821f);
        this.f5663a = c0821f;
    }

    public void a(C0157i c0157i) {
        try {
            x0.g gVar = (x0.g) this.f5664b;
            BinderC0824i binderC0824i = new BinderC0824i(c0157i, 1);
            Parcel zza = gVar.zza();
            zzc.zze(zza, binderC0824i);
            gVar.zzc(9, zza);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    public c(G1.b bVar) {
        this.f5664b = new CopyOnWriteArrayList();
        this.f5665c = new HashMap();
        this.f5663a = bVar;
    }
}
