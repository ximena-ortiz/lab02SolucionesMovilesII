package W1;

import android.content.Context;
import r1.C0736h;
import y0.C0881n;
import y0.C0882o;
/* renamed from: W1.e  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0151e extends C0736h {

    /* renamed from: t  reason: collision with root package name */
    public final C0153f f2009t;

    public C0151e(Context context, C0173z c0173z, p1.c cVar, C0153f c0153f) {
        super(context, c0173z, cVar);
        this.f2009t = c0153f;
    }

    @Override // r1.C0736h
    public final void d(C0166s c0166s, C0882o c0882o) {
        C0882o c0882o2 = c0166s.f2167a;
        c0882o.f6249o = c0882o2.f6249o;
        float f3 = c0882o2.f6241e;
        float f4 = c0882o2.f6242f;
        c0882o.f6241e = f3;
        c0882o.f6242f = f4;
        c0882o.f6243i = c0882o2.f6243i;
        c0882o.f6245k = c0882o2.f6245k;
        c0882o.d = c0882o2.d;
        float f5 = c0882o2.f6247m;
        float f6 = c0882o2.f6248n;
        c0882o.f6247m = f5;
        c0882o.f6248n = f6;
        c0882o.f6239b = c0882o2.f6239b;
        c0882o.f6240c = c0882o2.f6240c;
        c0882o.h(c0882o2.f6238a);
        c0882o.f6246l = c0882o2.f6246l;
        c0882o.f6244j = c0882o2.f6244j;
        c0882o.f6250p = c0882o2.f6250p;
    }

    @Override // r1.C0736h
    public final void e(C0166s c0166s, C0881n c0881n) {
        C0157i c0157i = this.f2009t.f2018i;
        if (c0157i != null) {
            C0169v c0169v = c0157i.u;
            c0169v.getClass();
            if (c0169v.f2182a.get(c0166s.f2169c) == c0166s) {
                boolean z3 = c0166s.d;
                String str = c0166s.f2169c;
                c0169v.f2183b.put(str, new C0167t(c0881n, z3));
                c0169v.f2184c.put(c0881n.a(), str);
            }
        }
    }
}
