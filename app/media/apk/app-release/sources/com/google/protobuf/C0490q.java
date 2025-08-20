package com.google.protobuf;

import java.io.IOException;
import java.util.List;
/* renamed from: com.google.protobuf.q  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0490q {

    /* renamed from: a  reason: collision with root package name */
    public final F2.a f4555a;

    /* renamed from: b  reason: collision with root package name */
    public int f4556b;

    /* renamed from: c  reason: collision with root package name */
    public int f4557c;
    public int d = 0;

    public C0490q(F2.a aVar) {
        O.a(aVar, "input");
        this.f4555a = aVar;
        aVar.f598c = this;
    }

    public static void y(int i3) {
        if ((i3 & 3) == 0) {
            return;
        }
        throw Q.g();
    }

    public static void z(int i3) {
        if ((i3 & 7) == 0) {
            return;
        }
        throw Q.g();
    }

    public final int a() {
        int i3 = this.d;
        if (i3 != 0) {
            this.f4556b = i3;
            this.d = 0;
        } else {
            this.f4556b = this.f4555a.A();
        }
        int i4 = this.f4556b;
        if (i4 != 0 && i4 != this.f4557c) {
            return i4 >>> 3;
        }
        return com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
    }

    public final void b(Object obj, InterfaceC0500v0 interfaceC0500v0, C0503x c0503x) {
        int i3 = this.f4557c;
        this.f4557c = ((this.f4556b >>> 3) << 3) | 4;
        try {
            interfaceC0500v0.g(obj, this, c0503x);
            if (this.f4556b == this.f4557c) {
                return;
            }
            throw Q.g();
        } finally {
            this.f4557c = i3;
        }
    }

    public final void c(Object obj, InterfaceC0500v0 interfaceC0500v0, C0503x c0503x) {
        F2.a aVar = this.f4555a;
        int B3 = aVar.B();
        if (aVar.f596a < aVar.f597b) {
            int k3 = aVar.k(B3);
            aVar.f596a++;
            interfaceC0500v0.g(obj, this, c0503x);
            aVar.b(0);
            aVar.f596a--;
            aVar.i(k3);
            return;
        }
        throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public final void d(List list) {
        int A3;
        int A4;
        boolean z3 = list instanceof AbstractC0470g;
        F2.a aVar = this.f4555a;
        if (z3) {
            AbstractC0470g abstractC0470g = (AbstractC0470g) list;
            int i3 = this.f4556b & 7;
            if (i3 != 0) {
                if (i3 == 2) {
                    int f3 = aVar.f() + aVar.B();
                    do {
                        abstractC0470g.h(aVar.l());
                    } while (aVar.f() < f3);
                    v(f3);
                    return;
                }
                throw Q.d();
            }
            do {
                abstractC0470g.h(aVar.l());
                if (aVar.g()) {
                    return;
                }
                A4 = aVar.A();
            } while (A4 == this.f4556b);
            this.d = A4;
            return;
        }
        int i4 = this.f4556b & 7;
        if (i4 != 0) {
            if (i4 == 2) {
                int f4 = aVar.f() + aVar.B();
                do {
                    list.add(Boolean.valueOf(aVar.l()));
                } while (aVar.f() < f4);
                v(f4);
                return;
            }
            throw Q.d();
        }
        do {
            list.add(Boolean.valueOf(aVar.l()));
            if (aVar.g()) {
                return;
            }
            A3 = aVar.A();
        } while (A3 == this.f4556b);
        this.d = A3;
    }

    public final AbstractC0482m e() {
        w(2);
        return this.f4555a.m();
    }

    public final void f(List list) {
        int A3;
        if ((this.f4556b & 7) == 2) {
            do {
                list.add(e());
                F2.a aVar = this.f4555a;
                if (aVar.g()) {
                    return;
                }
                A3 = aVar.A();
            } while (A3 == this.f4556b);
            this.d = A3;
            return;
        }
        throw Q.d();
    }

    public final void g(List list) {
        int A3;
        int A4;
        boolean z3 = list instanceof AbstractC0499v;
        F2.a aVar = this.f4555a;
        if (z3) {
            AbstractC0499v abstractC0499v = (AbstractC0499v) list;
            int i3 = this.f4556b & 7;
            if (i3 != 1) {
                if (i3 == 2) {
                    int B3 = aVar.B();
                    z(B3);
                    int f3 = aVar.f() + B3;
                    do {
                        abstractC0499v.h(aVar.n());
                    } while (aVar.f() < f3);
                    return;
                }
                throw Q.d();
            }
            do {
                abstractC0499v.h(aVar.n());
                if (aVar.g()) {
                    return;
                }
                A4 = aVar.A();
            } while (A4 == this.f4556b);
            this.d = A4;
            return;
        }
        int i4 = this.f4556b & 7;
        if (i4 != 1) {
            if (i4 == 2) {
                int B4 = aVar.B();
                z(B4);
                int f4 = aVar.f() + B4;
                do {
                    list.add(Double.valueOf(aVar.n()));
                } while (aVar.f() < f4);
                return;
            }
            throw Q.d();
        }
        do {
            list.add(Double.valueOf(aVar.n()));
            if (aVar.g()) {
                return;
            }
            A3 = aVar.A();
        } while (A3 == this.f4556b);
        this.d = A3;
    }

    public final void h(List list) {
        int A3;
        int A4;
        boolean z3 = list instanceof K;
        F2.a aVar = this.f4555a;
        if (z3) {
            K k3 = (K) list;
            int i3 = this.f4556b & 7;
            if (i3 != 0) {
                if (i3 == 2) {
                    int f3 = aVar.f() + aVar.B();
                    do {
                        k3.h(aVar.o());
                    } while (aVar.f() < f3);
                    v(f3);
                    return;
                }
                throw Q.d();
            }
            do {
                k3.h(aVar.o());
                if (aVar.g()) {
                    return;
                }
                A4 = aVar.A();
            } while (A4 == this.f4556b);
            this.d = A4;
            return;
        }
        int i4 = this.f4556b & 7;
        if (i4 != 0) {
            if (i4 == 2) {
                int f4 = aVar.f() + aVar.B();
                do {
                    list.add(Integer.valueOf(aVar.o()));
                } while (aVar.f() < f4);
                v(f4);
                return;
            }
            throw Q.d();
        }
        do {
            list.add(Integer.valueOf(aVar.o()));
            if (aVar.g()) {
                return;
            }
            A3 = aVar.A();
        } while (A3 == this.f4556b);
        this.d = A3;
    }

    public final Object i(Y0 y02, Class cls, C0503x c0503x) {
        int ordinal = y02.ordinal();
        F2.a aVar = this.f4555a;
        switch (ordinal) {
            case 0:
                w(1);
                return Double.valueOf(aVar.n());
            case 1:
                w(5);
                return Float.valueOf(aVar.r());
            case 2:
                w(0);
                return Long.valueOf(aVar.t());
            case 3:
                w(0);
                return Long.valueOf(aVar.C());
            case 4:
                w(0);
                return Integer.valueOf(aVar.s());
            case 5:
                w(1);
                return Long.valueOf(aVar.q());
            case 6:
                w(5);
                return Integer.valueOf(aVar.p());
            case 7:
                w(0);
                return Boolean.valueOf(aVar.l());
            case 8:
                w(2);
                return aVar.z();
            case n1.H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
            default:
                throw new IllegalArgumentException("unsupported field type.");
            case n1.H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                w(2);
                InterfaceC0500v0 a3 = C0491q0.f4558c.a(cls);
                G h3 = a3.h();
                c(h3, a3, c0503x);
                a3.j(h3);
                return h3;
            case 11:
                return e();
            case n1.A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                w(0);
                return Integer.valueOf(aVar.B());
            case 13:
                w(0);
                return Integer.valueOf(aVar.o());
            case 14:
                w(5);
                return Integer.valueOf(aVar.u());
            case 15:
                w(1);
                return Long.valueOf(aVar.v());
            case 16:
                w(0);
                return Integer.valueOf(aVar.w());
            case n1.H0.STRING_VALUE_FIELD_NUMBER /* 17 */:
                w(0);
                return Long.valueOf(aVar.x());
        }
    }

    public final void j(List list) {
        int A3;
        int A4;
        boolean z3 = list instanceof K;
        F2.a aVar = this.f4555a;
        if (z3) {
            K k3 = (K) list;
            int i3 = this.f4556b & 7;
            if (i3 != 2) {
                if (i3 == 5) {
                    do {
                        k3.h(aVar.p());
                        if (aVar.g()) {
                            return;
                        }
                        A4 = aVar.A();
                    } while (A4 == this.f4556b);
                    this.d = A4;
                    return;
                }
                throw Q.d();
            }
            int B3 = aVar.B();
            y(B3);
            int f3 = aVar.f() + B3;
            do {
                k3.h(aVar.p());
            } while (aVar.f() < f3);
            return;
        }
        int i4 = this.f4556b & 7;
        if (i4 != 2) {
            if (i4 == 5) {
                do {
                    list.add(Integer.valueOf(aVar.p()));
                    if (aVar.g()) {
                        return;
                    }
                    A3 = aVar.A();
                } while (A3 == this.f4556b);
                this.d = A3;
                return;
            }
            throw Q.d();
        }
        int B4 = aVar.B();
        y(B4);
        int f4 = aVar.f() + B4;
        do {
            list.add(Integer.valueOf(aVar.p()));
        } while (aVar.f() < f4);
    }

    public final void k(List list) {
        int A3;
        int A4;
        boolean z3 = list instanceof Z;
        F2.a aVar = this.f4555a;
        if (z3) {
            Z z4 = (Z) list;
            int i3 = this.f4556b & 7;
            if (i3 != 1) {
                if (i3 == 2) {
                    int B3 = aVar.B();
                    z(B3);
                    int f3 = aVar.f() + B3;
                    do {
                        z4.h(aVar.q());
                    } while (aVar.f() < f3);
                    return;
                }
                throw Q.d();
            }
            do {
                z4.h(aVar.q());
                if (aVar.g()) {
                    return;
                }
                A4 = aVar.A();
            } while (A4 == this.f4556b);
            this.d = A4;
            return;
        }
        int i4 = this.f4556b & 7;
        if (i4 != 1) {
            if (i4 == 2) {
                int B4 = aVar.B();
                z(B4);
                int f4 = aVar.f() + B4;
                do {
                    list.add(Long.valueOf(aVar.q()));
                } while (aVar.f() < f4);
                return;
            }
            throw Q.d();
        }
        do {
            list.add(Long.valueOf(aVar.q()));
            if (aVar.g()) {
                return;
            }
            A3 = aVar.A();
        } while (A3 == this.f4556b);
        this.d = A3;
    }

    public final void l(List list) {
        int A3;
        int A4;
        boolean z3 = list instanceof C;
        F2.a aVar = this.f4555a;
        if (z3) {
            C c3 = (C) list;
            int i3 = this.f4556b & 7;
            if (i3 != 2) {
                if (i3 == 5) {
                    do {
                        c3.h(aVar.r());
                        if (aVar.g()) {
                            return;
                        }
                        A4 = aVar.A();
                    } while (A4 == this.f4556b);
                    this.d = A4;
                    return;
                }
                throw Q.d();
            }
            int B3 = aVar.B();
            y(B3);
            int f3 = aVar.f() + B3;
            do {
                c3.h(aVar.r());
            } while (aVar.f() < f3);
            return;
        }
        int i4 = this.f4556b & 7;
        if (i4 != 2) {
            if (i4 == 5) {
                do {
                    list.add(Float.valueOf(aVar.r()));
                    if (aVar.g()) {
                        return;
                    }
                    A3 = aVar.A();
                } while (A3 == this.f4556b);
                this.d = A3;
                return;
            }
            throw Q.d();
        }
        int B4 = aVar.B();
        y(B4);
        int f4 = aVar.f() + B4;
        do {
            list.add(Float.valueOf(aVar.r()));
        } while (aVar.f() < f4);
    }

    public final void m(List list) {
        int A3;
        int A4;
        boolean z3 = list instanceof K;
        F2.a aVar = this.f4555a;
        if (z3) {
            K k3 = (K) list;
            int i3 = this.f4556b & 7;
            if (i3 != 0) {
                if (i3 == 2) {
                    int f3 = aVar.f() + aVar.B();
                    do {
                        k3.h(aVar.s());
                    } while (aVar.f() < f3);
                    v(f3);
                    return;
                }
                throw Q.d();
            }
            do {
                k3.h(aVar.s());
                if (aVar.g()) {
                    return;
                }
                A4 = aVar.A();
            } while (A4 == this.f4556b);
            this.d = A4;
            return;
        }
        int i4 = this.f4556b & 7;
        if (i4 != 0) {
            if (i4 == 2) {
                int f4 = aVar.f() + aVar.B();
                do {
                    list.add(Integer.valueOf(aVar.s()));
                } while (aVar.f() < f4);
                v(f4);
                return;
            }
            throw Q.d();
        }
        do {
            list.add(Integer.valueOf(aVar.s()));
            if (aVar.g()) {
                return;
            }
            A3 = aVar.A();
        } while (A3 == this.f4556b);
        this.d = A3;
    }

    public final void n(List list) {
        int A3;
        int A4;
        boolean z3 = list instanceof Z;
        F2.a aVar = this.f4555a;
        if (z3) {
            Z z4 = (Z) list;
            int i3 = this.f4556b & 7;
            if (i3 != 0) {
                if (i3 == 2) {
                    int f3 = aVar.f() + aVar.B();
                    do {
                        z4.h(aVar.t());
                    } while (aVar.f() < f3);
                    v(f3);
                    return;
                }
                throw Q.d();
            }
            do {
                z4.h(aVar.t());
                if (aVar.g()) {
                    return;
                }
                A4 = aVar.A();
            } while (A4 == this.f4556b);
            this.d = A4;
            return;
        }
        int i4 = this.f4556b & 7;
        if (i4 != 0) {
            if (i4 == 2) {
                int f4 = aVar.f() + aVar.B();
                do {
                    list.add(Long.valueOf(aVar.t()));
                } while (aVar.f() < f4);
                v(f4);
                return;
            }
            throw Q.d();
        }
        do {
            list.add(Long.valueOf(aVar.t()));
            if (aVar.g()) {
                return;
            }
            A3 = aVar.A();
        } while (A3 == this.f4556b);
        this.d = A3;
    }

    public final void o(List list) {
        int A3;
        int A4;
        boolean z3 = list instanceof K;
        F2.a aVar = this.f4555a;
        if (z3) {
            K k3 = (K) list;
            int i3 = this.f4556b & 7;
            if (i3 != 2) {
                if (i3 == 5) {
                    do {
                        k3.h(aVar.u());
                        if (aVar.g()) {
                            return;
                        }
                        A4 = aVar.A();
                    } while (A4 == this.f4556b);
                    this.d = A4;
                    return;
                }
                throw Q.d();
            }
            int B3 = aVar.B();
            y(B3);
            int f3 = aVar.f() + B3;
            do {
                k3.h(aVar.u());
            } while (aVar.f() < f3);
            return;
        }
        int i4 = this.f4556b & 7;
        if (i4 != 2) {
            if (i4 == 5) {
                do {
                    list.add(Integer.valueOf(aVar.u()));
                    if (aVar.g()) {
                        return;
                    }
                    A3 = aVar.A();
                } while (A3 == this.f4556b);
                this.d = A3;
                return;
            }
            throw Q.d();
        }
        int B4 = aVar.B();
        y(B4);
        int f4 = aVar.f() + B4;
        do {
            list.add(Integer.valueOf(aVar.u()));
        } while (aVar.f() < f4);
    }

    public final void p(List list) {
        int A3;
        int A4;
        boolean z3 = list instanceof Z;
        F2.a aVar = this.f4555a;
        if (z3) {
            Z z4 = (Z) list;
            int i3 = this.f4556b & 7;
            if (i3 != 1) {
                if (i3 == 2) {
                    int B3 = aVar.B();
                    z(B3);
                    int f3 = aVar.f() + B3;
                    do {
                        z4.h(aVar.v());
                    } while (aVar.f() < f3);
                    return;
                }
                throw Q.d();
            }
            do {
                z4.h(aVar.v());
                if (aVar.g()) {
                    return;
                }
                A4 = aVar.A();
            } while (A4 == this.f4556b);
            this.d = A4;
            return;
        }
        int i4 = this.f4556b & 7;
        if (i4 != 1) {
            if (i4 == 2) {
                int B4 = aVar.B();
                z(B4);
                int f4 = aVar.f() + B4;
                do {
                    list.add(Long.valueOf(aVar.v()));
                } while (aVar.f() < f4);
                return;
            }
            throw Q.d();
        }
        do {
            list.add(Long.valueOf(aVar.v()));
            if (aVar.g()) {
                return;
            }
            A3 = aVar.A();
        } while (A3 == this.f4556b);
        this.d = A3;
    }

    public final void q(List list) {
        int A3;
        int A4;
        boolean z3 = list instanceof K;
        F2.a aVar = this.f4555a;
        if (z3) {
            K k3 = (K) list;
            int i3 = this.f4556b & 7;
            if (i3 != 0) {
                if (i3 == 2) {
                    int f3 = aVar.f() + aVar.B();
                    do {
                        k3.h(aVar.w());
                    } while (aVar.f() < f3);
                    v(f3);
                    return;
                }
                throw Q.d();
            }
            do {
                k3.h(aVar.w());
                if (aVar.g()) {
                    return;
                }
                A4 = aVar.A();
            } while (A4 == this.f4556b);
            this.d = A4;
            return;
        }
        int i4 = this.f4556b & 7;
        if (i4 != 0) {
            if (i4 == 2) {
                int f4 = aVar.f() + aVar.B();
                do {
                    list.add(Integer.valueOf(aVar.w()));
                } while (aVar.f() < f4);
                v(f4);
                return;
            }
            throw Q.d();
        }
        do {
            list.add(Integer.valueOf(aVar.w()));
            if (aVar.g()) {
                return;
            }
            A3 = aVar.A();
        } while (A3 == this.f4556b);
        this.d = A3;
    }

    public final void r(List list) {
        int A3;
        int A4;
        boolean z3 = list instanceof Z;
        F2.a aVar = this.f4555a;
        if (z3) {
            Z z4 = (Z) list;
            int i3 = this.f4556b & 7;
            if (i3 != 0) {
                if (i3 == 2) {
                    int f3 = aVar.f() + aVar.B();
                    do {
                        z4.h(aVar.x());
                    } while (aVar.f() < f3);
                    v(f3);
                    return;
                }
                throw Q.d();
            }
            do {
                z4.h(aVar.x());
                if (aVar.g()) {
                    return;
                }
                A4 = aVar.A();
            } while (A4 == this.f4556b);
            this.d = A4;
            return;
        }
        int i4 = this.f4556b & 7;
        if (i4 != 0) {
            if (i4 == 2) {
                int f4 = aVar.f() + aVar.B();
                do {
                    list.add(Long.valueOf(aVar.x()));
                } while (aVar.f() < f4);
                v(f4);
                return;
            }
            throw Q.d();
        }
        do {
            list.add(Long.valueOf(aVar.x()));
            if (aVar.g()) {
                return;
            }
            A3 = aVar.A();
        } while (A3 == this.f4556b);
        this.d = A3;
    }

    public final void s(List list, boolean z3) {
        String y3;
        int A3;
        int A4;
        if ((this.f4556b & 7) == 2) {
            boolean z4 = list instanceof V;
            F2.a aVar = this.f4555a;
            if (z4 && !z3) {
                V v3 = (V) list;
                do {
                    v3.d(e());
                    if (aVar.g()) {
                        return;
                    }
                    A4 = aVar.A();
                } while (A4 == this.f4556b);
                this.d = A4;
                return;
            }
            do {
                if (z3) {
                    w(2);
                    y3 = aVar.z();
                } else {
                    w(2);
                    y3 = aVar.y();
                }
                list.add(y3);
                if (aVar.g()) {
                    return;
                }
                A3 = aVar.A();
            } while (A3 == this.f4556b);
            this.d = A3;
            return;
        }
        throw Q.d();
    }

    public final void t(List list) {
        int A3;
        int A4;
        boolean z3 = list instanceof K;
        F2.a aVar = this.f4555a;
        if (z3) {
            K k3 = (K) list;
            int i3 = this.f4556b & 7;
            if (i3 != 0) {
                if (i3 == 2) {
                    int f3 = aVar.f() + aVar.B();
                    do {
                        k3.h(aVar.B());
                    } while (aVar.f() < f3);
                    v(f3);
                    return;
                }
                throw Q.d();
            }
            do {
                k3.h(aVar.B());
                if (aVar.g()) {
                    return;
                }
                A4 = aVar.A();
            } while (A4 == this.f4556b);
            this.d = A4;
            return;
        }
        int i4 = this.f4556b & 7;
        if (i4 != 0) {
            if (i4 == 2) {
                int f4 = aVar.f() + aVar.B();
                do {
                    list.add(Integer.valueOf(aVar.B()));
                } while (aVar.f() < f4);
                v(f4);
                return;
            }
            throw Q.d();
        }
        do {
            list.add(Integer.valueOf(aVar.B()));
            if (aVar.g()) {
                return;
            }
            A3 = aVar.A();
        } while (A3 == this.f4556b);
        this.d = A3;
    }

    public final void u(List list) {
        int A3;
        int A4;
        boolean z3 = list instanceof Z;
        F2.a aVar = this.f4555a;
        if (z3) {
            Z z4 = (Z) list;
            int i3 = this.f4556b & 7;
            if (i3 != 0) {
                if (i3 == 2) {
                    int f3 = aVar.f() + aVar.B();
                    do {
                        z4.h(aVar.C());
                    } while (aVar.f() < f3);
                    v(f3);
                    return;
                }
                throw Q.d();
            }
            do {
                z4.h(aVar.C());
                if (aVar.g()) {
                    return;
                }
                A4 = aVar.A();
            } while (A4 == this.f4556b);
            this.d = A4;
            return;
        }
        int i4 = this.f4556b & 7;
        if (i4 != 0) {
            if (i4 == 2) {
                int f4 = aVar.f() + aVar.B();
                do {
                    list.add(Long.valueOf(aVar.C()));
                } while (aVar.f() < f4);
                v(f4);
                return;
            }
            throw Q.d();
        }
        do {
            list.add(Long.valueOf(aVar.C()));
            if (aVar.g()) {
                return;
            }
            A3 = aVar.A();
        } while (A3 == this.f4556b);
        this.d = A3;
    }

    public final void v(int i3) {
        if (this.f4555a.f() == i3) {
            return;
        }
        throw Q.h();
    }

    public final void w(int i3) {
        if ((this.f4556b & 7) == i3) {
            return;
        }
        throw Q.d();
    }

    public final boolean x() {
        int i3;
        F2.a aVar = this.f4555a;
        if (!aVar.g() && (i3 = this.f4556b) != this.f4557c) {
            return aVar.D(i3);
        }
        return false;
    }
}
