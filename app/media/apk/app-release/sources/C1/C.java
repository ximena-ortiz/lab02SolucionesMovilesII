package C1;

import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
/* loaded from: classes.dex */
public final class C implements F {

    /* renamed from: a  reason: collision with root package name */
    public final M1.f f241a;

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f242b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    public final HashMap f243c;
    public final D d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [C1.K, java.lang.Object] */
    public C(M1.f fVar) {
        HashMap hashMap = new HashMap();
        this.f243c = hashMap;
        this.d = new D();
        this.f241a = fVar;
        H h3 = L.f254a;
        ?? obj = new Object();
        obj.f253a = false;
        Object[] objArr = new K[]{obj}[0];
        objArr.getClass();
        hashMap.put(4294967556L, objArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02c4  */
    /* JADX WARN: Type inference failed for: r0v27, types: [C1.y, java.lang.Object] */
    @Override // C1.F
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(final android.view.KeyEvent r28, B.b r29) {
        /*
            Method dump skipped, instructions count: 859
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: C1.C.a(android.view.KeyEvent, B.b):void");
    }

    public final void b(y yVar, final B.b bVar) {
        M1.e eVar;
        int length;
        long j3;
        long j4;
        long j5;
        byte[] bArr = null;
        if (bVar == null) {
            eVar = null;
        } else {
            eVar = new M1.e() { // from class: C1.z
                @Override // M1.e
                public final void a(ByteBuffer byteBuffer) {
                    boolean z3;
                    Boolean bool = Boolean.FALSE;
                    if (byteBuffer != null) {
                        byteBuffer.rewind();
                        if (byteBuffer.capacity() != 0) {
                            if (byteBuffer.get() != 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            bool = Boolean.valueOf(z3);
                        }
                    } else {
                        Log.w("KeyEmbedderResponder", "A null reply was received when sending a key event to the framework.");
                    }
                    B.b.this.a(bool.booleanValue());
                }
            };
        }
        try {
            String str = yVar.f334g;
            if (str != null) {
                bArr = str.getBytes("UTF-8");
            }
            if (bArr == null) {
                length = 0;
            } else {
                length = bArr.length;
            }
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(length + 56);
            allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
            allocateDirect.putLong(length);
            allocateDirect.putLong(yVar.f329a);
            int i3 = yVar.f330b;
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 == 3) {
                        j3 = 2;
                    } else {
                        throw null;
                    }
                } else {
                    j3 = 1;
                }
            } else {
                j3 = 0;
            }
            allocateDirect.putLong(j3);
            allocateDirect.putLong(yVar.f331c);
            allocateDirect.putLong(yVar.d);
            if (yVar.f332e) {
                j4 = 1;
            } else {
                j4 = 0;
            }
            allocateDirect.putLong(j4);
            int i4 = yVar.f333f;
            if (i4 != 1) {
                if (i4 != 2) {
                    if (i4 != 3) {
                        if (i4 != 4) {
                            if (i4 == 5) {
                                j5 = 4;
                            } else {
                                throw null;
                            }
                        } else {
                            j5 = 3;
                        }
                    } else {
                        j5 = 2;
                    }
                } else {
                    j5 = 1;
                }
            } else {
                j5 = 0;
            }
            allocateDirect.putLong(j5);
            if (bArr != null) {
                allocateDirect.put(bArr);
            }
            this.f241a.h("flutter/keydata", allocateDirect, eVar);
        } catch (UnsupportedEncodingException unused) {
            throw new AssertionError("UTF-8 not supported");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [C1.y, java.lang.Object] */
    public final void c(boolean z3, Long l3, Long l4, long j3) {
        int i3;
        ?? obj = new Object();
        obj.f329a = j3;
        if (z3) {
            i3 = 1;
        } else {
            i3 = 2;
        }
        obj.f330b = i3;
        obj.d = l3.longValue();
        obj.f331c = l4.longValue();
        obj.f334g = null;
        obj.f332e = true;
        obj.f333f = 1;
        if (l4.longValue() != 0 && l3.longValue() != 0) {
            if (!z3) {
                l3 = null;
            }
            d(l4, l3);
        }
        b(obj, null);
    }

    public final void d(Long l3, Long l4) {
        HashMap hashMap = this.f242b;
        if (l4 != null) {
            if (((Long) hashMap.put(l3, l4)) != null) {
                throw new AssertionError("The key was not empty");
            }
        } else if (((Long) hashMap.remove(l3)) != null) {
        } else {
            throw new AssertionError("The key was empty");
        }
    }
}
