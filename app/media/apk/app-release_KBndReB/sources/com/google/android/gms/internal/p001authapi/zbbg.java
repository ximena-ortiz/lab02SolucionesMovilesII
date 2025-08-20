package com.google.android.gms.internal.p001authapi;

import C1.E;
import Z.b;
import Z.c;
import Z.d;
import Z.e;
import Z.f;
import Z.g;
import Z.n;
import Z.o;
import Z.s;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.h;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.internal.AbstractC0437y;
import com.google.android.gms.common.api.internal.C0422i;
import com.google.android.gms.common.api.internal.InterfaceC0433u;
import com.google.android.gms.common.api.j;
import com.google.android.gms.common.api.k;
import com.google.android.gms.common.api.l;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import e0.C0539c;
import f0.InterfaceC0558b;
import java.util.Iterator;
import java.util.Set;
import x0.AbstractC0832d;
/* renamed from: com.google.android.gms.internal.auth-api.zbbg  reason: invalid package */
/* loaded from: classes.dex */
public final class zbbg extends l implements n {
    private static final h zba;
    private static final a zbb;
    private static final i zbc;
    private final String zbd;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.common.api.h, java.lang.Object] */
    static {
        ?? obj = new Object();
        zba = obj;
        zbbb zbbbVar = new zbbb();
        zbb = zbbbVar;
        zbc = new i("Auth.Api.Identity.SignIn.API", zbbbVar, obj);
    }

    public zbbg(Activity activity, s sVar) {
        super(activity, activity, zbc, sVar, k.f4053c);
        this.zbd = zbbj.zba();
    }

    @Override // Z.n
    public final Task<g> beginSignIn(f fVar) {
        F.h(fVar);
        b bVar = fVar.f2601b;
        F.h(bVar);
        e eVar = fVar.f2600a;
        F.h(eVar);
        d dVar = fVar.f2604f;
        F.h(dVar);
        c cVar = fVar.f2605i;
        F.h(cVar);
        final f fVar2 = new f(eVar, bVar, this.zbd, fVar.d, fVar.f2603e, dVar, cVar);
        E a3 = AbstractC0437y.a();
        a3.d = new C0539c[]{zbbi.zba};
        a3.f247c = new InterfaceC0433u() { // from class: com.google.android.gms.internal.auth-api.zbax
            @Override // com.google.android.gms.common.api.internal.InterfaceC0433u
            public final void accept(Object obj, Object obj2) {
                zbbg zbbgVar = zbbg.this;
                f fVar3 = fVar2;
                zbbc zbbcVar = new zbbc(zbbgVar, (TaskCompletionSource) obj2);
                F.h(fVar3);
                ((zbam) ((zbbh) obj).getService()).zbc(zbbcVar, fVar3);
            }
        };
        a3.f245a = false;
        a3.f246b = 1553;
        return doRead(a3.a());
    }

    public final String getPhoneNumberFromIntent(Intent intent) {
        InterfaceC0558b o3;
        Status status = Status.f3929i;
        if (intent != null) {
            Parcelable.Creator<Status> creator = Status.CREATOR;
            byte[] byteArrayExtra = intent.getByteArrayExtra("status");
            if (byteArrayExtra == null) {
                o3 = null;
            } else {
                o3 = AbstractC0832d.o(byteArrayExtra, creator);
            }
            Status status2 = (Status) o3;
            if (status2 != null) {
                if (status2.h()) {
                    String stringExtra = intent.getStringExtra("phone_number_hint_result");
                    if (stringExtra != null) {
                        return stringExtra;
                    }
                    throw new j(status);
                }
                throw new j(status2);
            }
            throw new j(Status.f3931k);
        }
        throw new j(status);
    }

    public final Task<PendingIntent> getPhoneNumberHintIntent(final Z.i iVar) {
        F.h(iVar);
        E a3 = AbstractC0437y.a();
        a3.d = new C0539c[]{zbbi.zbh};
        a3.f247c = new InterfaceC0433u() { // from class: com.google.android.gms.internal.auth-api.zbba
            @Override // com.google.android.gms.common.api.internal.InterfaceC0433u
            public final void accept(Object obj, Object obj2) {
                zbbg.this.zba(iVar, (zbbh) obj, (TaskCompletionSource) obj2);
            }
        };
        a3.f246b = 1653;
        return doRead(a3.a());
    }

    public final o getSignInCredentialFromIntent(Intent intent) {
        InterfaceC0558b o3;
        Status status = Status.f3929i;
        if (intent != null) {
            Parcelable.Creator<Status> creator = Status.CREATOR;
            byte[] byteArrayExtra = intent.getByteArrayExtra("status");
            InterfaceC0558b interfaceC0558b = null;
            if (byteArrayExtra == null) {
                o3 = null;
            } else {
                o3 = AbstractC0832d.o(byteArrayExtra, creator);
            }
            Status status2 = (Status) o3;
            if (status2 != null) {
                if (status2.h()) {
                    Parcelable.Creator<o> creator2 = o.CREATOR;
                    byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
                    if (byteArrayExtra2 != null) {
                        interfaceC0558b = AbstractC0832d.o(byteArrayExtra2, creator2);
                    }
                    o oVar = (o) interfaceC0558b;
                    if (oVar != null) {
                        return oVar;
                    }
                    throw new j(status);
                }
                throw new j(status2);
            }
            throw new j(Status.f3931k);
        }
        throw new j(status);
    }

    @Override // Z.n
    public final Task<PendingIntent> getSignInIntent(Z.j jVar) {
        F.h(jVar);
        String str = jVar.f2608a;
        F.h(str);
        final Z.j jVar2 = new Z.j(str, jVar.f2609b, this.zbd, jVar.d, jVar.f2611e, jVar.f2612f);
        E a3 = AbstractC0437y.a();
        a3.d = new C0539c[]{zbbi.zbf};
        a3.f247c = new InterfaceC0433u() { // from class: com.google.android.gms.internal.auth-api.zbay
            @Override // com.google.android.gms.common.api.internal.InterfaceC0433u
            public final void accept(Object obj, Object obj2) {
                zbbg zbbgVar = zbbg.this;
                Z.j jVar3 = jVar2;
                zbbe zbbeVar = new zbbe(zbbgVar, (TaskCompletionSource) obj2);
                F.h(jVar3);
                ((zbam) ((zbbh) obj).getService()).zbe(zbbeVar, jVar3);
            }
        };
        a3.f246b = 1555;
        return doRead(a3.a());
    }

    public final Task<Void> signOut() {
        getApplicationContext().getSharedPreferences("com.google.android.gms.signin", 0).edit().clear().apply();
        Set set = com.google.android.gms.common.api.o.f4056a;
        synchronized (set) {
        }
        Iterator it = set.iterator();
        if (!it.hasNext()) {
            C0422i.a();
            E a3 = AbstractC0437y.a();
            a3.d = new C0539c[]{zbbi.zbb};
            a3.f247c = new InterfaceC0433u() { // from class: com.google.android.gms.internal.auth-api.zbaz
                @Override // com.google.android.gms.common.api.internal.InterfaceC0433u
                public final void accept(Object obj, Object obj2) {
                    zbbg.this.zbb((zbbh) obj, (TaskCompletionSource) obj2);
                }
            };
            a3.f245a = false;
            a3.f246b = 1554;
            return doWrite(a3.a());
        }
        ((com.google.android.gms.common.api.o) it.next()).getClass();
        throw new UnsupportedOperationException();
    }

    public final /* synthetic */ void zba(Z.i iVar, zbbh zbbhVar, TaskCompletionSource taskCompletionSource) {
        ((zbam) zbbhVar.getService()).zbd(new zbbf(this, taskCompletionSource), iVar, this.zbd);
    }

    public final /* synthetic */ void zbb(zbbh zbbhVar, TaskCompletionSource taskCompletionSource) {
        ((zbam) zbbhVar.getService()).zbf(new zbbd(this, taskCompletionSource), this.zbd);
    }

    public zbbg(Context context, s sVar) {
        super(context, null, zbc, sVar, k.f4053c);
        this.zbd = zbbj.zba();
    }
}
