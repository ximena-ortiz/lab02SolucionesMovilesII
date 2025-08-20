package o0;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.internal.maps.zzc;
import w0.C0821f;
import w0.C0825j;
import x0.AbstractC0832d;
/* renamed from: o0.c  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0691c implements InterfaceC0694f {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Bundle f5533a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0825j f5534b;

    public C0691c(C0825j c0825j, Bundle bundle) {
        this.f5534b = c0825j;
        this.f5533a = bundle;
    }

    @Override // o0.InterfaceC0694f
    public final int a() {
        return 1;
    }

    @Override // o0.InterfaceC0694f
    public final void b() {
        t.c cVar = this.f5534b.f5928a;
        Bundle bundle = this.f5533a;
        C0821f c0821f = (C0821f) cVar.f5663a;
        x0.g gVar = (x0.g) cVar.f5664b;
        try {
            Bundle bundle2 = new Bundle();
            AbstractC0832d.H(bundle, bundle2);
            Parcel zza = gVar.zza();
            zzc.zzd(zza, bundle2);
            gVar.zzc(2, zza);
            AbstractC0832d.H(bundle2, bundle);
            Parcel zzJ = gVar.zzJ(8, gVar.zza());
            InterfaceC0689a a3 = BinderC0690b.a(zzJ.readStrongBinder());
            zzJ.recycle();
            cVar.f5665c = (View) BinderC0690b.b(a3);
            c0821f.removeAllViews();
            c0821f.addView((View) cVar.f5665c);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }
}
