package com.google.protobuf;

import sun.misc.Unsafe;
/* loaded from: classes.dex */
public final class N0 extends P0 {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f4432b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ N0(Unsafe unsafe, int i3) {
        super(unsafe);
        this.f4432b = i3;
    }

    @Override // com.google.protobuf.P0
    public final void c(long j3, byte[] bArr, long j4, long j5) {
        switch (this.f4432b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // com.google.protobuf.P0
    public final boolean d(Object obj, long j3) {
        switch (this.f4432b) {
            case 0:
                if (Q0.f4444h) {
                    if (Q0.h(obj, j3) == 0) {
                        return false;
                    }
                } else if (Q0.i(obj, j3) == 0) {
                    return false;
                }
                return true;
            default:
                if (Q0.f4444h) {
                    if (Q0.h(obj, j3) == 0) {
                        return false;
                    }
                } else if (Q0.i(obj, j3) == 0) {
                    return false;
                }
                return true;
        }
    }

    @Override // com.google.protobuf.P0
    public final byte e(long j3) {
        switch (this.f4432b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // com.google.protobuf.P0
    public final byte f(Object obj, long j3) {
        switch (this.f4432b) {
            case 0:
                if (Q0.f4444h) {
                    return Q0.h(obj, j3);
                }
                return Q0.i(obj, j3);
            default:
                if (Q0.f4444h) {
                    return Q0.h(obj, j3);
                }
                return Q0.i(obj, j3);
        }
    }

    @Override // com.google.protobuf.P0
    public final double g(Object obj, long j3) {
        switch (this.f4432b) {
            case 0:
                return Double.longBitsToDouble(j(obj, j3));
            default:
                return Double.longBitsToDouble(j(obj, j3));
        }
    }

    @Override // com.google.protobuf.P0
    public final float h(Object obj, long j3) {
        switch (this.f4432b) {
            case 0:
                return Float.intBitsToFloat(i(obj, j3));
            default:
                return Float.intBitsToFloat(i(obj, j3));
        }
    }

    @Override // com.google.protobuf.P0
    public final void m(Object obj, long j3, boolean z3) {
        switch (this.f4432b) {
            case 0:
                if (Q0.f4444h) {
                    Q0.m(obj, j3, z3 ? (byte) 1 : (byte) 0);
                    return;
                } else {
                    Q0.n(obj, j3, z3 ? (byte) 1 : (byte) 0);
                    return;
                }
            default:
                if (Q0.f4444h) {
                    Q0.m(obj, j3, z3 ? (byte) 1 : (byte) 0);
                    return;
                } else {
                    Q0.n(obj, j3, z3 ? (byte) 1 : (byte) 0);
                    return;
                }
        }
    }

    @Override // com.google.protobuf.P0
    public final void n(Object obj, long j3, byte b3) {
        switch (this.f4432b) {
            case 0:
                if (Q0.f4444h) {
                    Q0.m(obj, j3, b3);
                    return;
                } else {
                    Q0.n(obj, j3, b3);
                    return;
                }
            default:
                if (Q0.f4444h) {
                    Q0.m(obj, j3, b3);
                    return;
                } else {
                    Q0.n(obj, j3, b3);
                    return;
                }
        }
    }

    @Override // com.google.protobuf.P0
    public final void o(Object obj, long j3, double d) {
        switch (this.f4432b) {
            case 0:
                r(obj, j3, Double.doubleToLongBits(d));
                return;
            default:
                r(obj, j3, Double.doubleToLongBits(d));
                return;
        }
    }

    @Override // com.google.protobuf.P0
    public final void p(Object obj, long j3, float f3) {
        switch (this.f4432b) {
            case 0:
                q(obj, j3, Float.floatToIntBits(f3));
                return;
            default:
                q(obj, j3, Float.floatToIntBits(f3));
                return;
        }
    }

    @Override // com.google.protobuf.P0
    public final boolean u() {
        switch (this.f4432b) {
            case 0:
                return false;
            default:
                return false;
        }
    }
}
