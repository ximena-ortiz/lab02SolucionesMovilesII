package com.google.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;
/* loaded from: classes.dex */
public abstract class Q0 {

    /* renamed from: a  reason: collision with root package name */
    public static final Unsafe f4438a;

    /* renamed from: b  reason: collision with root package name */
    public static final Class f4439b;

    /* renamed from: c  reason: collision with root package name */
    public static final P0 f4440c;
    public static final boolean d;

    /* renamed from: e  reason: collision with root package name */
    public static final boolean f4441e;

    /* renamed from: f  reason: collision with root package name */
    public static final long f4442f;

    /* renamed from: g  reason: collision with root package name */
    public static final long f4443g;

    /* renamed from: h  reason: collision with root package name */
    public static final boolean f4444h;

    static {
        boolean u;
        boolean t2;
        long j3;
        Unsafe j4 = j();
        f4438a = j4;
        f4439b = AbstractC0462c.f4487a;
        boolean f3 = f(Long.TYPE);
        boolean f4 = f(Integer.TYPE);
        P0 p02 = null;
        if (j4 != null) {
            if (AbstractC0462c.a()) {
                if (f3) {
                    p02 = new N0(j4, 1);
                } else if (f4) {
                    p02 = new N0(j4, 0);
                }
            } else {
                p02 = new P0(j4);
            }
        }
        f4440c = p02;
        boolean z3 = false;
        if (p02 == null) {
            u = false;
        } else {
            u = p02.u();
        }
        d = u;
        if (p02 == null) {
            t2 = false;
        } else {
            t2 = p02.t();
        }
        f4441e = t2;
        f4442f = c(byte[].class);
        c(boolean[].class);
        d(boolean[].class);
        c(int[].class);
        d(int[].class);
        c(long[].class);
        d(long[].class);
        c(float[].class);
        d(float[].class);
        c(double[].class);
        d(double[].class);
        c(Object[].class);
        d(Object[].class);
        Field e3 = e();
        if (e3 != null && p02 != null) {
            j3 = p02.l(e3);
        } else {
            j3 = -1;
        }
        f4443g = j3;
        if (ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN) {
            z3 = true;
        }
        f4444h = z3;
    }

    public static void a(Throwable th) {
        Logger logger = Logger.getLogger(Q0.class.getName());
        Level level = Level.WARNING;
        logger.log(level, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    public static Object b(Class cls) {
        try {
            return f4438a.allocateInstance(cls);
        } catch (InstantiationException e3) {
            throw new IllegalStateException(e3);
        }
    }

    public static int c(Class cls) {
        if (f4441e) {
            return f4440c.a(cls);
        }
        return -1;
    }

    public static void d(Class cls) {
        if (f4441e) {
            f4440c.b(cls);
        }
    }

    public static Field e() {
        Field field;
        Field field2;
        if (AbstractC0462c.a()) {
            try {
                field2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
            } catch (Throwable unused) {
                field2 = null;
            }
            if (field2 != null) {
                return field2;
            }
        }
        try {
            field = Buffer.class.getDeclaredField("address");
        } catch (Throwable unused2) {
            field = null;
        }
        if (field == null || field.getType() != Long.TYPE) {
            return null;
        }
        return field;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean f(Class cls) {
        if (!AbstractC0462c.a()) {
            return false;
        }
        try {
            Class cls2 = f4439b;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static byte g(byte[] bArr, long j3) {
        return f4440c.f(bArr, f4442f + j3);
    }

    public static byte h(Object obj, long j3) {
        return (byte) ((f4440c.i(obj, (-4) & j3) >>> ((int) (((~j3) & 3) << 3))) & 255);
    }

    public static byte i(Object obj, long j3) {
        return (byte) ((f4440c.i(obj, (-4) & j3) >>> ((int) ((j3 & 3) << 3))) & 255);
    }

    public static Unsafe j() {
        try {
            return (Unsafe) AccessController.doPrivileged(new M0());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void k(Object obj, long j3, boolean z3) {
        f4440c.m(obj, j3, z3);
    }

    public static void l(byte[] bArr, long j3, byte b3) {
        f4440c.n(bArr, f4442f + j3, b3);
    }

    public static void m(Object obj, long j3, byte b3) {
        long j4 = (-4) & j3;
        int i3 = f4440c.i(obj, j4);
        int i4 = ((~((int) j3)) & 3) << 3;
        q(obj, j4, ((255 & b3) << i4) | (i3 & (~(255 << i4))));
    }

    public static void n(Object obj, long j3, byte b3) {
        long j4 = (-4) & j3;
        int i3 = (((int) j3) & 3) << 3;
        q(obj, j4, ((255 & b3) << i3) | (f4440c.i(obj, j4) & (~(255 << i3))));
    }

    public static void o(Object obj, long j3, double d3) {
        f4440c.o(obj, j3, d3);
    }

    public static void p(Object obj, long j3, float f3) {
        f4440c.p(obj, j3, f3);
    }

    public static void q(Object obj, long j3, int i3) {
        f4440c.q(obj, j3, i3);
    }

    public static void r(Object obj, long j3, long j4) {
        f4440c.r(obj, j3, j4);
    }

    public static void s(Object obj, long j3, Object obj2) {
        f4440c.s(obj, j3, obj2);
    }
}
