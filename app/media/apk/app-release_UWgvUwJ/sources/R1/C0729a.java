package r1;

import T0.U;
import W1.B;
import W1.C0153f;
import W1.C0166s;
import W1.C0172y;
import W1.C0173z;
import W1.Y;
import java.util.ArrayList;
import java.util.Collections;
import n0.AbstractC0644a;
import p1.InterfaceC0711a;
import w0.InterfaceC0817b;
import w0.InterfaceC0818c;
import w0.InterfaceC0819d;
import y0.C0881n;
/* renamed from: r1.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0729a implements InterfaceC0818c, InterfaceC0819d, InterfaceC0817b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0736h f5607a;

    public /* synthetic */ C0729a(C0736h c0736h) {
        this.f5607a = c0736h;
    }

    @Override // w0.InterfaceC0819d
    public boolean B(C0881n c0881n) {
        C0736h c0736h = this.f5607a;
        C0153f c0153f = c0736h.f5651p;
        if (c0153f != null) {
            InterfaceC0711a interfaceC0711a = (InterfaceC0711a) c0736h.f5648m.f2377b.get(c0881n);
            if (interfaceC0711a.c() > 0) {
                Y k3 = AbstractC0644a.k(((C0166s[]) interfaceC0711a.b().toArray(new C0166s[0]))[0].f2168b, interfaceC0711a);
                U u = new U(7);
                StringBuilder sb = new StringBuilder("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onClusterTap");
                C0173z c0173z = c0153f.f2015c;
                sb.append((String) c0173z.f2208c);
                String sb2 = sb.toString();
                new A1.b((Object) ((M1.f) c0173z.f2207b), (Object) sb2, (Object) B.d).h0(new ArrayList(Collections.singletonList(k3)), new C0172y(u, sb2, 5));
            }
        }
        return false;
    }

    @Override // w0.InterfaceC0818c
    public void a(C0881n c0881n) {
        this.f5607a.getClass();
    }

    @Override // w0.InterfaceC0817b
    public void b(C0881n c0881n) {
        this.f5607a.getClass();
    }
}
