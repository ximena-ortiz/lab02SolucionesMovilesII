package com.google.protobuf;

import java.lang.reflect.Field;
import sun.misc.Unsafe;
/* loaded from: classes.dex */
public final class O0 extends P0 {
    @Override // com.google.protobuf.P0
    public final void c(long j3, byte[] bArr, long j4, long j5) {
        this.f4436a.copyMemory((Object) null, j3, bArr, Q0.f4442f + j4, j5);
    }

    @Override // com.google.protobuf.P0
    public final boolean d(Object obj, long j3) {
        return this.f4436a.getBoolean(obj, j3);
    }

    @Override // com.google.protobuf.P0
    public final byte e(long j3) {
        return this.f4436a.getByte(j3);
    }

    @Override // com.google.protobuf.P0
    public final byte f(Object obj, long j3) {
        return this.f4436a.getByte(obj, j3);
    }

    @Override // com.google.protobuf.P0
    public final double g(Object obj, long j3) {
        return this.f4436a.getDouble(obj, j3);
    }

    @Override // com.google.protobuf.P0
    public final float h(Object obj, long j3) {
        return this.f4436a.getFloat(obj, j3);
    }

    @Override // com.google.protobuf.P0
    public final void m(Object obj, long j3, boolean z3) {
        this.f4436a.putBoolean(obj, j3, z3);
    }

    @Override // com.google.protobuf.P0
    public final void n(Object obj, long j3, byte b3) {
        this.f4436a.putByte(obj, j3, b3);
    }

    @Override // com.google.protobuf.P0
    public final void o(Object obj, long j3, double d) {
        this.f4436a.putDouble(obj, j3, d);
    }

    @Override // com.google.protobuf.P0
    public final void p(Object obj, long j3, float f3) {
        this.f4436a.putFloat(obj, j3, f3);
    }

    @Override // com.google.protobuf.P0
    public final boolean t() {
        if (!super.t()) {
            return false;
        }
        try {
            Class<?> cls = this.f4436a.getClass();
            Class<?> cls2 = Long.TYPE;
            cls.getMethod("getByte", Object.class, cls2);
            cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
            cls.getMethod("getBoolean", Object.class, cls2);
            cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
            cls.getMethod("getFloat", Object.class, cls2);
            cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
            cls.getMethod("getDouble", Object.class, cls2);
            cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
            return true;
        } catch (Throwable th) {
            Q0.a(th);
            return false;
        }
    }

    @Override // com.google.protobuf.P0
    public final boolean u() {
        Unsafe unsafe = this.f4436a;
        if (unsafe != null) {
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                Class<?> cls2 = Long.TYPE;
                cls.getMethod("getLong", Object.class, cls2);
                if (Q0.e() != null) {
                    try {
                        Class<?> cls3 = this.f4436a.getClass();
                        cls3.getMethod("getByte", cls2);
                        cls3.getMethod("putByte", cls2, Byte.TYPE);
                        cls3.getMethod("getInt", cls2);
                        cls3.getMethod("putInt", cls2, Integer.TYPE);
                        cls3.getMethod("getLong", cls2);
                        cls3.getMethod("putLong", cls2, cls2);
                        cls3.getMethod("copyMemory", cls2, cls2, cls2);
                        cls3.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
                        return true;
                    } catch (Throwable th) {
                        Q0.a(th);
                        return false;
                    }
                }
            } catch (Throwable th2) {
                Q0.a(th2);
            }
        }
        return false;
    }
}
