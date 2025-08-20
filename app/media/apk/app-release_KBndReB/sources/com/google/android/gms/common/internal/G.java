package com.google.android.gms.common.internal;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.api.internal.InterfaceC0421h;
import com.google.android.gms.internal.common.zzi;
import e0.C0537a;
import y.V;
/* loaded from: classes.dex */
public final class G extends zzi {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AbstractC0444f f4077a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(AbstractC0444f abstractC0444f, Looper looper) {
        super(looper);
        this.f4077a = abstractC0444f;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Boolean bool;
        InterfaceC0440b interfaceC0440b;
        InterfaceC0440b interfaceC0440b2;
        C0537a c0537a;
        C0537a c0537a2;
        C0537a c0537a3;
        C0537a c0537a4;
        boolean z3;
        if (this.f4077a.zzd.get() != message.arg1) {
            int i3 = message.what;
            if (i3 != 2 && i3 != 1 && i3 != 7) {
                return;
            }
            C c3 = (C) message.obj;
            c3.getClass();
            c3.d();
            return;
        }
        int i4 = message.what;
        if ((i4 != 1 && i4 != 7 && ((i4 != 4 || this.f4077a.enableLocalFallback()) && message.what != 5)) || this.f4077a.isConnecting()) {
            int i5 = message.what;
            PendingIntent pendingIntent = null;
            if (i5 == 4) {
                this.f4077a.zzB = new C0537a(message.arg2);
                if (AbstractC0444f.zzo(this.f4077a)) {
                    AbstractC0444f abstractC0444f = this.f4077a;
                    z3 = abstractC0444f.zzC;
                    if (!z3) {
                        abstractC0444f.a(3, null);
                        return;
                    }
                }
                AbstractC0444f abstractC0444f2 = this.f4077a;
                c0537a3 = abstractC0444f2.zzB;
                if (c0537a3 != null) {
                    c0537a4 = abstractC0444f2.zzB;
                } else {
                    c0537a4 = new C0537a(8);
                }
                this.f4077a.zzc.a(c0537a4);
                this.f4077a.onConnectionFailed(c0537a4);
                return;
            } else if (i5 == 5) {
                AbstractC0444f abstractC0444f3 = this.f4077a;
                c0537a = abstractC0444f3.zzB;
                if (c0537a != null) {
                    c0537a2 = abstractC0444f3.zzB;
                } else {
                    c0537a2 = new C0537a(8);
                }
                this.f4077a.zzc.a(c0537a2);
                this.f4077a.onConnectionFailed(c0537a2);
                return;
            } else if (i5 == 3) {
                Object obj = message.obj;
                if (obj instanceof PendingIntent) {
                    pendingIntent = (PendingIntent) obj;
                }
                C0537a c0537a5 = new C0537a(message.arg2, pendingIntent);
                this.f4077a.zzc.a(c0537a5);
                this.f4077a.onConnectionFailed(c0537a5);
                return;
            } else if (i5 == 6) {
                this.f4077a.a(5, null);
                AbstractC0444f abstractC0444f4 = this.f4077a;
                interfaceC0440b = abstractC0444f4.zzw;
                if (interfaceC0440b != null) {
                    interfaceC0440b2 = abstractC0444f4.zzw;
                    ((InterfaceC0421h) ((C0457t) interfaceC0440b2).f4155a).a(message.arg2);
                }
                this.f4077a.onConnectionSuspended(message.arg2);
                AbstractC0444f.zzn(this.f4077a, 5, 1, null);
                return;
            } else if (i5 == 2 && !this.f4077a.isConnected()) {
                C c4 = (C) message.obj;
                c4.getClass();
                c4.d();
                return;
            } else {
                int i6 = message.what;
                if (i6 != 2 && i6 != 1 && i6 != 7) {
                    Log.wtf("GmsClient", V.d(i6, "Don't know how to handle message: "), new Exception());
                    return;
                }
                C c5 = (C) message.obj;
                synchronized (c5) {
                    try {
                        bool = c5.f4068a;
                        if (c5.f4069b) {
                            String obj2 = c5.toString();
                            Log.w("GmsClient", "Callback proxy " + obj2 + " being reused. This is not safe.");
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (bool != null) {
                    AbstractC0444f abstractC0444f5 = c5.f4072f;
                    int i7 = c5.d;
                    if (i7 == 0) {
                        if (!c5.b()) {
                            abstractC0444f5.a(1, null);
                            c5.a(new C0537a(8, null));
                        }
                    } else {
                        abstractC0444f5.a(1, null);
                        Bundle bundle = c5.f4071e;
                        if (bundle != null) {
                            pendingIntent = (PendingIntent) bundle.getParcelable(AbstractC0444f.KEY_PENDING_INTENT);
                        }
                        c5.a(new C0537a(i7, pendingIntent));
                    }
                }
                synchronized (c5) {
                    c5.f4069b = true;
                }
                c5.d();
                return;
            }
        }
        C c6 = (C) message.obj;
        c6.getClass();
        c6.d();
    }
}
