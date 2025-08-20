package Y1;

import c1.C0392j;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import p0.AbstractC0708h;
import x0.AbstractC0832d;
/* renamed from: Y1.d  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0199d {

    /* renamed from: i  reason: collision with root package name */
    public static final C0199d f2457i;

    /* renamed from: a  reason: collision with root package name */
    public final C0212q f2458a;

    /* renamed from: b  reason: collision with root package name */
    public final Executor f2459b;

    /* renamed from: c  reason: collision with root package name */
    public final C0392j f2460c;
    public final Object[][] d;

    /* renamed from: e  reason: collision with root package name */
    public final List f2461e;

    /* renamed from: f  reason: collision with root package name */
    public final Boolean f2462f;

    /* renamed from: g  reason: collision with root package name */
    public final Integer f2463g;

    /* renamed from: h  reason: collision with root package name */
    public final Integer f2464h;

    /* JADX WARN: Type inference failed for: r0v0, types: [Y1.c, java.lang.Object] */
    static {
        ?? obj = new Object();
        obj.d = (Object[][]) Array.newInstance(Object.class, 0, 2);
        obj.f2450e = Collections.emptyList();
        f2457i = new C0199d(obj);
    }

    public C0199d(C0198c c0198c) {
        this.f2458a = c0198c.f2447a;
        this.f2459b = c0198c.f2448b;
        this.f2460c = c0198c.f2449c;
        this.d = c0198c.d;
        this.f2461e = c0198c.f2450e;
        this.f2462f = c0198c.f2451f;
        this.f2463g = c0198c.f2452g;
        this.f2464h = c0198c.f2453h;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Y1.c, java.lang.Object] */
    public static C0198c b(C0199d c0199d) {
        ?? obj = new Object();
        obj.f2447a = c0199d.f2458a;
        obj.f2448b = c0199d.f2459b;
        obj.f2449c = c0199d.f2460c;
        obj.d = c0199d.d;
        obj.f2450e = c0199d.f2461e;
        obj.f2451f = c0199d.f2462f;
        obj.f2452g = c0199d.f2463g;
        obj.f2453h = c0199d.f2464h;
        return obj;
    }

    public final Object a(D1.i iVar) {
        AbstractC0832d.h(iVar, "key");
        int i3 = 0;
        while (true) {
            Object[][] objArr = this.d;
            if (i3 < objArr.length) {
                if (iVar.equals(objArr[i3][0])) {
                    return objArr[i3][1];
                }
                i3++;
            } else {
                return null;
            }
        }
    }

    public final C0199d c(D1.i iVar, Object obj) {
        Object[][] objArr;
        int i3;
        AbstractC0832d.h(iVar, "key");
        C0198c b3 = b(this);
        int i4 = 0;
        while (true) {
            objArr = this.d;
            if (i4 < objArr.length) {
                if (iVar.equals(objArr[i4][0])) {
                    break;
                }
                i4++;
            } else {
                i4 = -1;
                break;
            }
        }
        int length = objArr.length;
        if (i4 == -1) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        Object[][] objArr2 = (Object[][]) Array.newInstance(Object.class, length + i3, 2);
        b3.d = objArr2;
        System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
        if (i4 == -1) {
            Object[][] objArr3 = b3.d;
            int length2 = objArr.length;
            Object[] objArr4 = new Object[2];
            objArr4[0] = iVar;
            objArr4[1] = obj;
            objArr3[length2] = objArr4;
        } else {
            Object[][] objArr5 = b3.d;
            Object[] objArr6 = new Object[2];
            objArr6[0] = iVar;
            objArr6[1] = obj;
            objArr5[i4] = objArr6;
        }
        return new C0199d(b3);
    }

    public final String toString() {
        Class<?> cls;
        E0.f X2 = AbstractC0708h.X(this);
        X2.a(this.f2458a, "deadline");
        X2.a(null, "authority");
        X2.a(this.f2460c, "callCredentials");
        Executor executor = this.f2459b;
        if (executor != null) {
            cls = executor.getClass();
        } else {
            cls = null;
        }
        X2.a(cls, "executor");
        X2.a(null, "compressorName");
        X2.a(Arrays.deepToString(this.d), "customOptions");
        X2.c("waitForReady", Boolean.TRUE.equals(this.f2462f));
        X2.a(this.f2463g, "maxInboundMessageSize");
        X2.a(this.f2464h, "maxOutboundMessageSize");
        X2.a(this.f2461e, "streamTracerFactories");
        return X2.toString();
    }
}
