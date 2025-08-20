package b2;

import W0.C0136i;
import W0.z;
import Y1.F;
import Y1.G;
import Y1.W;
import Y1.Z;
import Y1.b0;
import Y1.m0;
import a2.AbstractC0254c;
import a2.AbstractC0270h0;
import a2.AbstractC0279k0;
import a2.AbstractC0324z1;
import a2.C0;
import a2.C0262e1;
import a2.C0321y1;
import a2.EnumC0313w;
import a2.RunnableC0248a;
import a2.f2;
import a2.i2;
import d2.C0522b;
import d2.EnumC0521a;
import i2.AbstractC0582b;
import i2.C0581a;
import i2.C0583c;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.logging.Level;
import java.util.logging.Logger;
import x0.AbstractC0832d;
/* renamed from: b2.i  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0353i extends AbstractC0279k0 implements InterfaceC0365u {

    /* renamed from: A  reason: collision with root package name */
    public boolean f3503A;

    /* renamed from: B  reason: collision with root package name */
    public boolean f3504B;

    /* renamed from: C  reason: collision with root package name */
    public int f3505C;

    /* renamed from: D  reason: collision with root package name */
    public int f3506D;

    /* renamed from: E  reason: collision with root package name */
    public final C0348d f3507E;

    /* renamed from: F  reason: collision with root package name */
    public final C0136i f3508F;

    /* renamed from: G  reason: collision with root package name */
    public final C0357m f3509G;

    /* renamed from: H  reason: collision with root package name */
    public boolean f3510H;

    /* renamed from: I  reason: collision with root package name */
    public final C0583c f3511I;

    /* renamed from: J  reason: collision with root package name */
    public C0366v f3512J;

    /* renamed from: K  reason: collision with root package name */
    public int f3513K;

    /* renamed from: L  reason: collision with root package name */
    public final /* synthetic */ C0354j f3514L;

    /* renamed from: v  reason: collision with root package name */
    public final int f3515v;

    /* renamed from: w  reason: collision with root package name */
    public final Object f3516w;

    /* renamed from: x  reason: collision with root package name */
    public ArrayList f3517x;

    /* renamed from: y  reason: collision with root package name */
    public final L2.d f3518y;

    /* renamed from: z  reason: collision with root package name */
    public boolean f3519z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, L2.d] */
    public C0353i(C0354j c0354j, int i3, f2 f2Var, Object obj, C0348d c0348d, C0136i c0136i, C0357m c0357m, int i4) {
        super(i3, f2Var, c0354j.f3092c);
        this.f3514L = c0354j;
        this.f3201s = E0.c.f487b;
        this.f3518y = new Object();
        this.f3519z = false;
        this.f3503A = false;
        this.f3504B = false;
        this.f3510H = true;
        this.f3513K = -1;
        AbstractC0832d.h(obj, "lock");
        this.f3516w = obj;
        this.f3507E = c0348d;
        this.f3508F = c0136i;
        this.f3509G = c0357m;
        this.f3505C = i4;
        this.f3506D = i4;
        this.f3515v = i4;
        AbstractC0582b.f4952a.getClass();
        this.f3511I = C0581a.f4950a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v9, types: [Y1.b0, java.lang.Object] */
    public static void k(C0353i c0353i, b0 b0Var, String str) {
        boolean z3;
        C0354j c0354j = c0353i.f3514L;
        String str2 = c0354j.f3524m;
        boolean z4 = c0354j.f3528q;
        C0357m c0357m = c0353i.f3509G;
        if (c0357m.f3535B == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        C0522b c0522b = AbstractC0349e.f3471a;
        AbstractC0832d.h(b0Var, "headers");
        AbstractC0832d.h(str, "defaultPath");
        AbstractC0832d.h(str2, "authority");
        b0Var.a(AbstractC0270h0.f3150i);
        b0Var.a(AbstractC0270h0.f3151j);
        W w3 = AbstractC0270h0.f3152k;
        b0Var.a(w3);
        ArrayList arrayList = new ArrayList(b0Var.f2446b + 7);
        if (z3) {
            arrayList.add(AbstractC0349e.f3472b);
        } else {
            arrayList.add(AbstractC0349e.f3471a);
        }
        if (z4) {
            arrayList.add(AbstractC0349e.d);
        } else {
            arrayList.add(AbstractC0349e.f3473c);
        }
        arrayList.add(new C0522b(C0522b.f4694h, str2));
        arrayList.add(new C0522b(C0522b.f4692f, str));
        arrayList.add(new C0522b(w3.f2436a, c0354j.f3522k));
        arrayList.add(AbstractC0349e.f3474e);
        arrayList.add(AbstractC0349e.f3475f);
        Logger logger = i2.f3186a;
        Charset charset = F.f2410a;
        int i3 = b0Var.f2446b * 2;
        byte[][] bArr = new byte[i3];
        Object[] objArr = b0Var.f2445a;
        if (objArr instanceof byte[][]) {
            System.arraycopy(objArr, 0, bArr, 0, i3);
        } else {
            for (int i4 = 0; i4 < b0Var.f2446b; i4++) {
                int i5 = i4 * 2;
                bArr[i5] = b0Var.e(i4);
                int i6 = i5 + 1;
                Object obj = b0Var.f2445a[i6];
                if (obj instanceof byte[]) {
                    bArr[i6] = (byte[]) obj;
                } else {
                    z.k(obj);
                    throw null;
                }
            }
        }
        int i7 = 0;
        for (int i8 = 0; i8 < i3; i8 += 2) {
            byte[] bArr2 = bArr[i8];
            byte[] bArr3 = bArr[i8 + 1];
            if (i2.a(bArr2, i2.f3187b)) {
                bArr[i7] = bArr2;
                bArr[i7 + 1] = F.f2411b.c(bArr3).getBytes(E0.c.f486a);
            } else {
                for (byte b3 : bArr3) {
                    if (b3 < 32 || b3 > 126) {
                        i2.f3186a.warning("Metadata key=" + new String(bArr2, E0.c.f486a) + ", value=" + Arrays.toString(bArr3) + " contains invalid ASCII characters");
                        break;
                    }
                }
                bArr[i7] = bArr2;
                bArr[i7 + 1] = bArr3;
            }
            i7 += 2;
        }
        if (i7 != i3) {
            bArr = (byte[][]) Arrays.copyOfRange(bArr, 0, i7);
        }
        for (int i9 = 0; i9 < bArr.length; i9 += 2) {
            L2.f f3 = L2.f.f(bArr[i9]);
            byte[] bArr4 = f3.f911a;
            if (bArr4.length != 0 && bArr4[0] != 58) {
                arrayList.add(new C0522b(f3, L2.f.f(bArr[i9 + 1])));
            }
        }
        c0353i.f3517x = arrayList;
        m0 m0Var = c0357m.f3567v;
        if (m0Var != null) {
            c0354j.f3525n.g(m0Var, EnumC0313w.d, true, new Object());
        } else if (c0357m.f3560n.size() >= c0357m.f3536C) {
            c0357m.f3537D.add(c0354j);
            if (!c0357m.f3571z) {
                c0357m.f3571z = true;
                C0 c02 = c0357m.f3539F;
                if (c02 != null) {
                    c02.b();
                }
            }
            if (c0354j.f3093e) {
                c0357m.M.d(c0354j, true);
            }
        } else {
            c0357m.w(c0354j);
        }
    }

    public static void l(C0353i c0353i, L2.d dVar, boolean z3, boolean z4) {
        boolean z5;
        if (!c0353i.f3504B) {
            if (c0353i.f3510H) {
                c0353i.f3518y.c(dVar, (int) dVar.f910b);
                c0353i.f3519z |= z3;
                c0353i.f3503A |= z4;
                return;
            }
            if (c0353i.f3513K != -1) {
                z5 = true;
            } else {
                z5 = false;
            }
            AbstractC0832d.l("streamId should be set", z5);
            c0353i.f3508F.b(z3, c0353i.f3512J, dVar, z4);
        }
    }

    @Override // a2.AbstractC0251b
    public final void a(int i3) {
        int i4 = this.f3506D - i3;
        this.f3506D = i4;
        int i5 = this.f3515v;
        if (i4 <= i5 * 0.5f) {
            int i6 = i5 - i4;
            this.f3505C += i6;
            this.f3506D = i4 + i6;
            this.f3507E.h(this.f3513K, i6);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [Y1.b0, java.lang.Object] */
    @Override // a2.AbstractC0251b
    public final void c(boolean z3) {
        boolean z4 = this.f3083n;
        EnumC0313w enumC0313w = EnumC0313w.f3302a;
        if (!z4) {
            this.f3509G.j(this.f3513K, null, enumC0313w, false, EnumC0521a.CANCEL, null);
        } else {
            this.f3509G.j(this.f3513K, null, enumC0313w, false, null, null);
        }
        AbstractC0832d.l("status should have been reported on deframer closed", this.f3084o);
        this.f3081l = true;
        if (this.f3085p && z3) {
            h(m0.f2531m.g("Encountered end-of-stream mid-frame"), true, new Object());
        }
        RunnableC0248a runnableC0248a = this.f3082m;
        if (runnableC0248a != null) {
            runnableC0248a.run();
            this.f3082m = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m(m0 m0Var, boolean z3, b0 b0Var) {
        if (this.f3504B) {
            return;
        }
        this.f3504B = true;
        if (this.f3510H) {
            C0357m c0357m = this.f3509G;
            LinkedList linkedList = c0357m.f3537D;
            C0354j c0354j = this.f3514L;
            linkedList.remove(c0354j);
            c0357m.p(c0354j);
            this.f3517x = null;
            L2.d dVar = this.f3518y;
            dVar.j(dVar.f910b);
            this.f3510H = false;
            b0 b0Var2 = b0Var;
            if (b0Var == null) {
                b0Var2 = new Object();
            }
            h(m0Var, true, b0Var2);
            return;
        }
        this.f3509G.j(this.f3513K, m0Var, EnumC0313w.f3302a, z3, EnumC0521a.CANCEL, b0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [Y1.b0, java.lang.Object] */
    public final void n(Throwable th) {
        m(m0.d(th), true, new Object());
    }

    public final C0366v o() {
        C0366v c0366v;
        synchronized (this.f3516w) {
            c0366v = this.f3512J;
        }
        return c0366v;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10, types: [Y1.b0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v4, types: [Y1.b0, java.lang.Object] */
    public final void p(int i3, L2.d dVar, boolean z3) {
        boolean z4;
        Throwable th;
        boolean z5 = true;
        long j3 = dVar.f910b;
        int i4 = this.f3505C - (((int) j3) + i3);
        this.f3505C = i4;
        this.f3506D -= i3;
        if (i4 < 0) {
            this.f3507E.f(this.f3513K, EnumC0521a.FLOW_CONTROL_ERROR);
            this.f3509G.j(this.f3513K, m0.f2531m.g("Received data size exceeded our receiving window size"), EnumC0313w.f3302a, false, null, null);
            return;
        }
        C0361q c0361q = new C0361q(dVar);
        m0 m0Var = this.f3199q;
        if (m0Var != null) {
            Charset charset = this.f3201s;
            C0321y1 c0321y1 = AbstractC0324z1.f3342a;
            AbstractC0832d.h(charset, "charset");
            int i5 = (int) dVar.f910b;
            byte[] bArr = new byte[i5];
            c0361q.i(bArr, 0, i5);
            this.f3199q = m0Var.a("DATA-----------------------------\n".concat(new String(bArr, charset)));
            c0361q.close();
            if (this.f3199q.f2536b.length() > 1000 || z3) {
                m(this.f3199q, false, this.f3200r);
            }
        } else if (!this.f3202t) {
            m(m0.f2531m.g("headers not received before payload"), false, new Object());
        } else {
            int i6 = (int) j3;
            try {
                if (this.f3084o) {
                    AbstractC0254c.f3091i.log(Level.INFO, "Received data on closed stream");
                    c0361q.close();
                } else {
                    try {
                        C0262e1 c0262e1 = this.f3071a;
                        c0262e1.getClass();
                        try {
                            if (!c0262e1.d() && !c0262e1.f3122s) {
                                c0262e1.f3117n.n(c0361q);
                                try {
                                    c0262e1.a();
                                } catch (Throwable th2) {
                                    th = th2;
                                    z4 = false;
                                    if (z4) {
                                        c0361q.close();
                                    }
                                    throw th;
                                }
                            }
                            c0361q.close();
                        } catch (Throwable th3) {
                            z4 = true;
                            th = th3;
                        }
                    } catch (Throwable th4) {
                        try {
                            n(th4);
                        } catch (Throwable th5) {
                            th = th5;
                            z5 = false;
                            if (z5) {
                                c0361q.close();
                            }
                            throw th;
                        }
                    }
                }
                if (z3) {
                    if (i6 > 0) {
                        this.f3199q = m0.f2531m.g("Received unexpected EOS on non-empty DATA frame from server");
                    } else {
                        this.f3199q = m0.f2531m.g("Received unexpected EOS on empty DATA frame from server");
                    }
                    ?? obj = new Object();
                    this.f3200r = obj;
                    h(this.f3199q, false, obj);
                }
            } catch (Throwable th6) {
                th = th6;
            }
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1, types: [Y1.b0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v4, types: [Y1.b0, java.lang.Object] */
    public final void q(ArrayList arrayList, boolean z3) {
        m0 j3;
        StringBuilder sb;
        m0 g3;
        m0 a3;
        Z z4 = AbstractC0279k0.u;
        if (z3) {
            byte[][] a4 = AbstractC0367w.a(arrayList);
            ?? obj = new Object();
            obj.f2446b = a4.length / 2;
            obj.f2445a = a4;
            if (this.f3199q == null && !this.f3202t) {
                m0 j4 = AbstractC0279k0.j(obj);
                this.f3199q = j4;
                if (j4 != null) {
                    this.f3200r = obj;
                }
            }
            m0 m0Var = this.f3199q;
            if (m0Var != null) {
                m0 a5 = m0Var.a("trailers: " + ((Object) obj));
                this.f3199q = a5;
                m(a5, false, this.f3200r);
                return;
            }
            Z z5 = G.f2413b;
            m0 m0Var2 = (m0) obj.c(z5);
            if (m0Var2 != null) {
                a3 = m0Var2.g((String) obj.c(G.f2412a));
            } else if (this.f3202t) {
                a3 = m0.f2525g.g("missing GRPC status in response");
            } else {
                Integer num = (Integer) obj.c(z4);
                if (num != null) {
                    g3 = AbstractC0270h0.g(num.intValue());
                } else {
                    g3 = m0.f2531m.g("missing HTTP status code");
                }
                a3 = g3.a("missing GRPC status, inferred error from HTTP status code");
            }
            obj.a(z4);
            obj.a(z5);
            obj.a(G.f2412a);
            if (this.f3084o) {
                AbstractC0254c.f3091i.log(Level.INFO, "Received trailers on closed stream:\n {1}\n {2}", new Object[]{a3, obj});
                return;
            }
            for (h2.q qVar : this.f3077h.f3132a) {
                qVar.e(obj);
            }
            h(a3, false, obj);
            return;
        }
        byte[][] a6 = AbstractC0367w.a(arrayList);
        ?? obj2 = new Object();
        obj2.f2446b = a6.length / 2;
        obj2.f2445a = a6;
        m0 m0Var3 = this.f3199q;
        if (m0Var3 != null) {
            this.f3199q = m0Var3.a("headers: " + ((Object) obj2));
            return;
        }
        try {
            if (this.f3202t) {
                j3 = m0.f2531m.g("Received headers twice");
                this.f3199q = j3;
                sb = new StringBuilder("headers: ");
            } else {
                Integer num2 = (Integer) obj2.c(z4);
                if (num2 != null && num2.intValue() >= 100 && num2.intValue() < 200) {
                    j3 = this.f3199q;
                    if (j3 != null) {
                        sb = new StringBuilder("headers: ");
                    } else {
                        return;
                    }
                } else {
                    this.f3202t = true;
                    j3 = AbstractC0279k0.j(obj2);
                    this.f3199q = j3;
                    if (j3 != null) {
                        sb = new StringBuilder("headers: ");
                    } else {
                        obj2.a(z4);
                        obj2.a(G.f2413b);
                        obj2.a(G.f2412a);
                        d(obj2);
                        j3 = this.f3199q;
                        if (j3 != null) {
                            sb = new StringBuilder("headers: ");
                        } else {
                            return;
                        }
                    }
                }
            }
            sb.append((Object) obj2);
            this.f3199q = j3.a(sb.toString());
            this.f3200r = obj2;
            this.f3201s = AbstractC0279k0.i(obj2);
        } catch (Throwable th) {
            m0 m0Var4 = this.f3199q;
            if (m0Var4 != null) {
                this.f3199q = m0Var4.a("headers: " + ((Object) obj2));
                this.f3200r = obj2;
                this.f3201s = AbstractC0279k0.i(obj2);
            }
            throw th;
        }
    }
}
