package W1;

import android.content.res.AssetManager;
import android.os.RemoteException;
import i2.C0583c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import n0.AbstractC0644a;
import q1.C0726d;
import s1.C0739a;
import y0.C0881n;
/* renamed from: W1.v  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0169v {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f2182a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f2183b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    public final HashMap f2184c = new HashMap();
    public final C0173z d;

    /* renamed from: e  reason: collision with root package name */
    public C0739a f2185e;

    /* renamed from: f  reason: collision with root package name */
    public final C0153f f2186f;

    /* renamed from: g  reason: collision with root package name */
    public final AssetManager f2187g;

    /* renamed from: h  reason: collision with root package name */
    public final float f2188h;

    /* renamed from: i  reason: collision with root package name */
    public final C0583c f2189i;

    public C0169v(C0173z c0173z, C0153f c0153f, AssetManager assetManager, float f3, C0583c c0583c) {
        this.d = c0173z;
        this.f2186f = c0153f;
        this.f2187g = assetManager;
        this.f2188h = f3;
        this.f2189i = c0583c;
    }

    public final void a(m0 m0Var) {
        String str = m0Var.f2129l;
        String str2 = m0Var.f2130m;
        C0166s c0166s = new C0166s(str, str2);
        AbstractC0644a.w(m0Var, c0166s, this.f2187g, this.f2188h, this.f2189i);
        this.f2182a.put(str, c0166s);
        if (str2 == null) {
            C0881n a3 = this.f2185e.a(c0166s.f2167a);
            this.f2183b.put(str, new C0167t(a3, c0166s.d));
            this.f2184c.put(a3.a(), str);
            return;
        }
        p1.c cVar = (p1.c) this.f2186f.f2014b.get(str2);
        if (cVar != null) {
            C0726d c0726d = cVar.d;
            ((ReentrantReadWriteLock) c0726d.f1a).writeLock().lock();
            try {
                c0726d.f5602b.e(c0166s);
                c0726d.c();
                cVar.a();
            } catch (Throwable th) {
                c0726d.c();
                throw th;
            }
        }
    }

    public final boolean b(String str) {
        T0.U u = new T0.U(7);
        StringBuilder sb = new StringBuilder("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onMarkerTap");
        C0173z c0173z = this.d;
        sb.append((String) c0173z.f2208c);
        String sb2 = sb.toString();
        new A1.b((Object) ((M1.f) c0173z.f2207b), (Object) sb2, (Object) B.d).h0(new ArrayList(Collections.singletonList(str)), new C0172y(u, sb2, 12));
        C0167t c0167t = (C0167t) this.f2183b.get(str);
        if (c0167t != null) {
            return c0167t.f2175c;
        }
        return false;
    }

    public final void c(String str) {
        C0739a c0739a;
        C0881n c0881n;
        C0166s c0166s = (C0166s) this.f2182a.remove(str);
        if (c0166s == null) {
            return;
        }
        C0167t c0167t = (C0167t) this.f2183b.remove(str);
        String str2 = c0166s.f2168b;
        if (str2 != null) {
            p1.c cVar = (p1.c) this.f2186f.f2014b.get(str2);
            if (cVar != null) {
                C0726d c0726d = cVar.d;
                ((ReentrantReadWriteLock) c0726d.f1a).writeLock().lock();
                try {
                    c0726d.f5602b.h(c0166s);
                    c0726d.c();
                    cVar.a();
                } catch (Throwable th) {
                    c0726d.c();
                    throw th;
                }
            }
        } else if (c0167t != null && (c0739a = this.f2185e) != null && (c0881n = (C0881n) c0167t.f2173a.get()) != null && c0739a.f5656a.remove(c0881n)) {
            c0739a.f5657b.f2155b.remove(c0881n);
            try {
                c0881n.f6237a.zzo();
            } catch (RemoteException e3) {
                throw new RuntimeException(e3);
            }
        }
        if (c0167t != null) {
            this.f2184c.remove(c0167t.f2174b);
        }
    }
}
