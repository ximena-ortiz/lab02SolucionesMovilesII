package C0;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.Iterator;
/* renamed from: C0.b  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0036b extends z {

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ IBinder f206i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ A1.m f207j;

    public C0036b(A1.m mVar, IBinder iBinder) {
        this.f207j = mVar;
        this.f206i = iBinder;
    }

    @Override // C0.z
    public final void b() {
        A1.m mVar = this.f207j;
        d dVar = (d) mVar.f33b;
        dVar.f223n = (IInterface) ((d) mVar.f33b).f218i.a(this.f206i);
        y yVar = dVar.f212b;
        yVar.b("linkToDeath", new Object[0]);
        try {
            dVar.f223n.asBinder().linkToDeath(dVar.f220k, 0);
        } catch (RemoteException e3) {
            yVar.a(e3, "linkToDeath failed", new Object[0]);
        }
        dVar.f216g = false;
        Iterator it = dVar.d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        dVar.d.clear();
    }
}
