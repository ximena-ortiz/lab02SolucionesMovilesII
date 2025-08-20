package com.google.protobuf;

import java.lang.reflect.Field;
import sun.misc.Unsafe;
/* loaded from: classes.dex */
public abstract class P0 {

    /* renamed from: a  reason: collision with root package name */
    public final Unsafe f4436a;

    public P0(Unsafe unsafe) {
        this.f4436a = unsafe;
    }

    public final int a(Class cls) {
        return this.f4436a.arrayBaseOffset(cls);
    }

    public final int b(Class cls) {
        return this.f4436a.arrayIndexScale(cls);
    }

    public abstract void c(long j3, byte[] bArr, long j4, long j5);

    public abstract boolean d(Object obj, long j3);

    public abstract byte e(long j3);

    public abstract byte f(Object obj, long j3);

    public abstract double g(Object obj, long j3);

    public abstract float h(Object obj, long j3);

    public final int i(Object obj, long j3) {
        return this.f4436a.getInt(obj, j3);
    }

    public final long j(Object obj, long j3) {
        return this.f4436a.getLong(obj, j3);
    }

    public final Object k(Object obj, long j3) {
        return this.f4436a.getObject(obj, j3);
    }

    public final long l(Field field) {
        return this.f4436a.objectFieldOffset(field);
    }

    public abstract void m(Object obj, long j3, boolean z3);

    public abstract void n(Object obj, long j3, byte b3);

    public abstract void o(Object obj, long j3, double d);

    public abstract void p(Object obj, long j3, float f3);

    public final void q(Object obj, long j3, int i3) {
        this.f4436a.putInt(obj, j3, i3);
    }

    public final void r(Object obj, long j3, long j4) {
        this.f4436a.putLong(obj, j3, j4);
    }

    public final void s(Object obj, long j3, Object obj2) {
        this.f4436a.putObject(obj, j3, obj2);
    }

    public boolean t() {
        Unsafe unsafe = this.f4436a;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            cls.getMethod("arrayBaseOffset", Class.class);
            cls.getMethod("arrayIndexScale", Class.class);
            Class<?> cls2 = Long.TYPE;
            cls.getMethod("getInt", Object.class, cls2);
            cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
            cls.getMethod("getLong", Object.class, cls2);
            cls.getMethod("putLong", Object.class, cls2, cls2);
            cls.getMethod("getObject", Object.class, cls2);
            cls.getMethod("putObject", Object.class, cls2, Object.class);
            return true;
        } catch (Throwable th) {
            Q0.a(th);
            return false;
        }
    }

    public abstract boolean u();
}
