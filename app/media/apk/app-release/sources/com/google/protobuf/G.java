package com.google.protobuf;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes.dex */
public abstract class G extends AbstractC0458a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, G> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected H0 unknownFields;

    public G() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = H0.f4422f;
    }

    public static void f(G g3) {
        if (m(g3, true)) {
            return;
        }
        throw new IOException(new G0().getMessage());
    }

    public static G k(Class cls) {
        G g3 = defaultInstanceMap.get(cls);
        if (g3 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                g3 = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e3) {
                throw new IllegalStateException("Class initialization cannot fail.", e3);
            }
        }
        if (g3 == null) {
            g3 = (G) ((G) Q0.b(cls)).j(6);
            if (g3 != null) {
                defaultInstanceMap.put(cls, g3);
            } else {
                throw new IllegalStateException();
            }
        }
        return g3;
    }

    public static Object l(Method method, AbstractC0458a abstractC0458a, Object... objArr) {
        try {
            return method.invoke(abstractC0458a, objArr);
        } catch (IllegalAccessException e3) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e3);
        } catch (InvocationTargetException e4) {
            Throwable cause = e4.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (cause instanceof Error) {
                    throw ((Error) cause);
                }
                throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static final boolean m(G g3, boolean z3) {
        byte byteValue = ((Byte) g3.j(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        C0491q0 c0491q0 = C0491q0.f4558c;
        c0491q0.getClass();
        boolean b3 = c0491q0.a(g3.getClass()).b(g3);
        if (z3) {
            g3.j(2);
        }
        return b3;
    }

    public static N p(N n3) {
        int i3;
        int size = n3.size();
        if (size == 0) {
            i3 = 10;
        } else {
            i3 = size * 2;
        }
        return n3.c(i3);
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, com.google.protobuf.f] */
    public static G r(G g3, byte[] bArr) {
        int length = bArr.length;
        C0503x a3 = C0503x.a();
        G q3 = g3.q();
        try {
            C0491q0 c0491q0 = C0491q0.f4558c;
            c0491q0.getClass();
            InterfaceC0500v0 a4 = c0491q0.a(q3.getClass());
            ?? obj = new Object();
            a3.getClass();
            a4.f(q3, bArr, 0, length, obj);
            a4.j(q3);
            f(q3);
            return q3;
        } catch (G0 e3) {
            throw new IOException(e3.getMessage());
        } catch (Q e4) {
            if (e4.f4437a) {
                throw new IOException(e4.getMessage(), e4);
            }
            throw e4;
        } catch (IOException e5) {
            if (e5.getCause() instanceof Q) {
                throw ((Q) e5.getCause());
            }
            throw new IOException(e5.getMessage(), e5);
        } catch (IndexOutOfBoundsException unused) {
            throw Q.h();
        }
    }

    public static G s(G g3, F2.a aVar, C0503x c0503x) {
        G q3 = g3.q();
        try {
            C0491q0 c0491q0 = C0491q0.f4558c;
            c0491q0.getClass();
            InterfaceC0500v0 a3 = c0491q0.a(q3.getClass());
            C0490q c0490q = (C0490q) aVar.f598c;
            if (c0490q == null) {
                c0490q = new C0490q(aVar);
            }
            a3.g(q3, c0490q, c0503x);
            a3.j(q3);
            return q3;
        } catch (G0 e3) {
            throw new IOException(e3.getMessage());
        } catch (Q e4) {
            if (e4.f4437a) {
                throw new IOException(e4.getMessage(), e4);
            }
            throw e4;
        } catch (IOException e5) {
            if (e5.getCause() instanceof Q) {
                throw ((Q) e5.getCause());
            }
            throw new IOException(e5.getMessage(), e5);
        } catch (RuntimeException e6) {
            if (e6.getCause() instanceof Q) {
                throw ((Q) e6.getCause());
            }
            throw e6;
        }
    }

    public static void t(Class cls, G g3) {
        g3.o();
        defaultInstanceMap.put(cls, g3);
    }

    @Override // com.google.protobuf.AbstractC0458a
    public final int c(InterfaceC0500v0 interfaceC0500v0) {
        int a3;
        int a4;
        if (n()) {
            if (interfaceC0500v0 == null) {
                C0491q0 c0491q0 = C0491q0.f4558c;
                c0491q0.getClass();
                a4 = c0491q0.a(getClass()).a(this);
            } else {
                a4 = interfaceC0500v0.a(this);
            }
            if (a4 >= 0) {
                return a4;
            }
            throw new IllegalStateException(y.V.d(a4, "serialized size must be non-negative, was "));
        }
        int i3 = this.memoizedSerializedSize;
        if ((i3 & com.google.android.gms.common.api.f.API_PRIORITY_OTHER) != Integer.MAX_VALUE) {
            return i3 & com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        }
        if (interfaceC0500v0 == null) {
            C0491q0 c0491q02 = C0491q0.f4558c;
            c0491q02.getClass();
            a3 = c0491q02.a(getClass()).a(this);
        } else {
            a3 = interfaceC0500v0.a(this);
        }
        u(a3);
        return a3;
    }

    @Override // com.google.protobuf.AbstractC0458a
    public final void e(AbstractC0497u abstractC0497u) {
        C0491q0 c0491q0 = C0491q0.f4558c;
        c0491q0.getClass();
        InterfaceC0500v0 a3 = c0491q0.a(getClass());
        C0461b0 c0461b0 = abstractC0497u.f4576c;
        if (c0461b0 == null) {
            c0461b0 = new C0461b0(abstractC0497u);
        }
        a3.d(this, c0461b0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C0491q0 c0491q0 = C0491q0.f4558c;
        c0491q0.getClass();
        return c0491q0.a(getClass()).c(this, (G) obj);
    }

    public final void g() {
        this.memoizedHashCode = 0;
    }

    public final void h() {
        u(com.google.android.gms.common.api.f.API_PRIORITY_OTHER);
    }

    public final int hashCode() {
        if (n()) {
            C0491q0 c0491q0 = C0491q0.f4558c;
            c0491q0.getClass();
            return c0491q0.a(getClass()).i(this);
        }
        if (this.memoizedHashCode == 0) {
            C0491q0 c0491q02 = C0491q0.f4558c;
            c0491q02.getClass();
            this.memoizedHashCode = c0491q02.a(getClass()).i(this);
        }
        return this.memoizedHashCode;
    }

    public final E i() {
        return (E) j(5);
    }

    public abstract Object j(int i3);

    public final boolean n() {
        if ((this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0) {
            return true;
        }
        return false;
    }

    public final void o() {
        this.memoizedSerializedSize &= com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
    }

    public final G q() {
        return (G) j(4);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = AbstractC0475i0.f4504a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        AbstractC0475i0.c(this, sb, 0);
        return sb.toString();
    }

    public final void u(int i3) {
        if (i3 >= 0) {
            this.memoizedSerializedSize = (i3 & com.google.android.gms.common.api.f.API_PRIORITY_OTHER) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
            return;
        }
        throw new IllegalStateException(y.V.d(i3, "serialized size must be non-negative, was "));
    }
}
