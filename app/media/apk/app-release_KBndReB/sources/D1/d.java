package D1;

import C1.AbstractActivityC0042e;
import W1.C0157i;
import Y1.EnumC0207l;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.lifecycle.t;
import c1.C0392j;
import c1.CallableC0397o;
import c1.RunnableC0398p;
import com.google.android.gms.internal.maps.zzc;
import com.google.android.gms.tasks.Tasks;
import d1.C0514f;
import d1.EnumC0513e;
import d1.m;
import io.flutter.embedding.engine.plugins.lifecycle.HiddenLifecycleReference;
import java.util.HashSet;
import java.util.Iterator;
import w0.C0825j;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public Object f371a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f372b;

    /* renamed from: c  reason: collision with root package name */
    public Object f373c;
    public Object d;

    /* renamed from: e  reason: collision with root package name */
    public final Object f374e;

    /* renamed from: f  reason: collision with root package name */
    public final Object f375f;

    /* renamed from: g  reason: collision with root package name */
    public final Object f376g;

    public d(C0514f c0514f, Context context, E0.f fVar, C0392j c0392j) {
        this.f372b = c0514f;
        this.f374e = context;
        this.f375f = fVar;
        this.f376g = c0392j;
        this.f371a = Tasks.call(m.f4667c, new CallableC0397o(this, 0));
    }

    public void a(Z1.c cVar) {
        EnumC0207l u = cVar.d.u();
        AbstractC0832d.s(1, "GrpcCallProvider", "Current gRPC connectivity state: " + u, new Object[0]);
        if (((A1.b) this.d) != null) {
            AbstractC0832d.s(1, "GrpcCallProvider", "Clearing the connectivityAttemptTimer", new Object[0]);
            ((A1.b) this.d).G();
            this.d = null;
        }
        if (u == EnumC0207l.f2498a) {
            AbstractC0832d.s(1, "GrpcCallProvider", "Setting the connectivityAttemptTimer", new Object[0]);
            this.d = ((C0514f) this.f372b).b(EnumC0513e.f4644k, 15000L, new RunnableC0398p(this, cVar, 1));
        }
        cVar.v(u, new RunnableC0398p(this, cVar, 2));
    }

    public void b(Bundle bundle) {
        Iterator it = ((HashSet) this.f376g).iterator();
        while (it.hasNext()) {
            C0157i c0157i = (C0157i) it.next();
            if (!c0157i.f2069p) {
                C0825j c0825j = c0157i.f2060g.f5915a;
                t.c cVar = c0825j.f5928a;
                if (cVar != null) {
                    try {
                        Bundle bundle2 = new Bundle();
                        AbstractC0832d.H(bundle, bundle2);
                        x0.g gVar = (x0.g) cVar.f5664b;
                        Parcel zza = gVar.zza();
                        zzc.zzd(zza, bundle2);
                        Parcel zzJ = gVar.zzJ(7, zza);
                        if (zzJ.readInt() != 0) {
                            bundle2.readFromParcel(zzJ);
                        }
                        zzJ.recycle();
                        AbstractC0832d.H(bundle2, bundle);
                    } catch (RemoteException e3) {
                        throw new RuntimeException(e3);
                    }
                } else {
                    Bundle bundle3 = c0825j.f5929b;
                    if (bundle3 != null) {
                        bundle.putAll(bundle3);
                    }
                }
            }
        }
    }

    public d(AbstractActivityC0042e abstractActivityC0042e, t tVar) {
        this.f373c = new HashSet();
        this.d = new HashSet();
        this.f374e = new HashSet();
        this.f375f = new HashSet();
        new HashSet();
        this.f376g = new HashSet();
        this.f371a = abstractActivityC0042e;
        this.f372b = new HiddenLifecycleReference(tVar);
    }
}
