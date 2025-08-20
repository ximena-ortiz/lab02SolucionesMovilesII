package o0;

import android.os.RemoteException;
import w0.C0825j;
/* renamed from: o0.e  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0693e implements InterfaceC0694f {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5537a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0825j f5538b;

    public /* synthetic */ C0693e(C0825j c0825j, int i3) {
        this.f5537a = i3;
        this.f5538b = c0825j;
    }

    @Override // o0.InterfaceC0694f
    public final int a() {
        switch (this.f5537a) {
            case 0:
                return 4;
            default:
                return 5;
        }
    }

    @Override // o0.InterfaceC0694f
    public final void b() {
        switch (this.f5537a) {
            case 0:
                t.c cVar = this.f5538b.f5928a;
                cVar.getClass();
                try {
                    x0.g gVar = (x0.g) cVar.f5664b;
                    gVar.zzc(12, gVar.zza());
                    return;
                } catch (RemoteException e3) {
                    throw new RuntimeException(e3);
                }
            default:
                t.c cVar2 = this.f5538b.f5928a;
                cVar2.getClass();
                try {
                    x0.g gVar2 = (x0.g) cVar2.f5664b;
                    gVar2.zzc(3, gVar2.zza());
                    return;
                } catch (RemoteException e4) {
                    throw new RuntimeException(e4);
                }
        }
    }
}
