package com.google.android.gms.common.api.internal;

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.AbstractC0444f;
import com.google.android.gms.common.internal.C0448j;
import com.google.android.gms.common.internal.C0456s;
import com.google.android.gms.common.internal.C0457t;
import com.google.android.gms.internal.base.zau;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import e0.C0537a;
/* loaded from: classes.dex */
public final class L implements OnCompleteListener {

    /* renamed from: a  reason: collision with root package name */
    public final C0422i f3968a;

    /* renamed from: b  reason: collision with root package name */
    public final int f3969b;

    /* renamed from: c  reason: collision with root package name */
    public final C0415b f3970c;
    public final long d;

    /* renamed from: g  reason: collision with root package name */
    public final long f3971g;

    public L(C0422i c0422i, int i3, C0415b c0415b, long j3, long j4) {
        this.f3968a = c0422i;
        this.f3969b = i3;
        this.f3970c = c0415b;
        this.d = j3;
        this.f3971g = j4;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x002d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x002e A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.android.gms.common.internal.C0448j a(com.google.android.gms.common.api.internal.G r4, com.google.android.gms.common.internal.AbstractC0444f r5, int r6) {
        /*
            com.google.android.gms.common.internal.j r5 = r5.getTelemetryConfiguration()
            r0 = 0
            if (r5 == 0) goto L32
            boolean r1 = r5.f4119b
            if (r1 == 0) goto L32
            r1 = 0
            int[] r2 = r5.d
            if (r2 != 0) goto L20
            int[] r2 = r5.f4122f
            if (r2 != 0) goto L15
            goto L27
        L15:
            int r3 = r2.length
            if (r1 >= r3) goto L27
            r3 = r2[r1]
            if (r3 != r6) goto L1d
            goto L32
        L1d:
            int r1 = r1 + 1
            goto L15
        L20:
            int r3 = r2.length
            if (r1 >= r3) goto L32
            r3 = r2[r1]
            if (r3 != r6) goto L2f
        L27:
            int r4 = r4.f3963m
            int r6 = r5.f4121e
            if (r4 >= r6) goto L2e
            return r5
        L2e:
            return r0
        L2f:
            int r1 = r1 + 1
            goto L20
        L32:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.L.a(com.google.android.gms.common.api.internal.G, com.google.android.gms.common.internal.f, int):com.google.android.gms.common.internal.j");
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        G g3;
        boolean z3;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        long j3;
        long j4;
        C0422i c0422i = this.f3968a;
        if (!c0422i.c()) {
            return;
        }
        com.google.android.gms.common.internal.u uVar = (com.google.android.gms.common.internal.u) C0457t.b().f4155a;
        if ((uVar == null || uVar.f4157b) && (g3 = (G) c0422i.f4032j.get(this.f3970c)) != null) {
            com.google.android.gms.common.api.g gVar = g3.f3954b;
            if (gVar instanceof AbstractC0444f) {
                AbstractC0444f abstractC0444f = (AbstractC0444f) gVar;
                long j5 = this.d;
                int i10 = (j5 > 0L ? 1 : (j5 == 0L ? 0 : -1));
                boolean z4 = true;
                if (i10 > 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                int gCoreServiceId = abstractC0444f.getGCoreServiceId();
                if (uVar != null) {
                    z3 &= uVar.f4158c;
                    boolean hasConnectionInfo = abstractC0444f.hasConnectionInfo();
                    i3 = uVar.d;
                    int i11 = uVar.f4156a;
                    if (hasConnectionInfo && !abstractC0444f.isConnecting()) {
                        C0448j a3 = a(g3, abstractC0444f, this.f3969b);
                        if (a3 == null) {
                            return;
                        }
                        if (!a3.f4120c || i10 <= 0) {
                            z4 = false;
                        }
                        i5 = a3.f4121e;
                        i4 = i11;
                        z3 = z4;
                    } else {
                        i5 = uVar.f4159e;
                        i4 = i11;
                    }
                } else {
                    i3 = 5000;
                    i4 = 0;
                    i5 = 100;
                }
                int i12 = i3;
                if (task.isSuccessful()) {
                    i7 = 0;
                    i8 = 0;
                } else if (task.isCanceled()) {
                    i7 = -1;
                    i8 = 100;
                } else {
                    Exception exception = task.getException();
                    if (exception instanceof com.google.android.gms.common.api.j) {
                        Status status = ((com.google.android.gms.common.api.j) exception).getStatus();
                        i6 = status.f3932a;
                        C0537a c0537a = status.d;
                        if (c0537a != null) {
                            i7 = c0537a.f4741b;
                            i8 = i6;
                        }
                    } else {
                        i6 = 101;
                    }
                    i7 = -1;
                    i8 = i6;
                }
                if (z3) {
                    long currentTimeMillis = System.currentTimeMillis();
                    i9 = (int) (SystemClock.elapsedRealtime() - this.f3971g);
                    j3 = j5;
                    j4 = currentTimeMillis;
                } else {
                    i9 = -1;
                    j3 = 0;
                    j4 = 0;
                }
                zau zauVar = c0422i.f4036n;
                zauVar.sendMessage(zauVar.obtainMessage(18, new M(new C0456s(this.f3969b, i8, i7, j3, j4, null, null, gCoreServiceId, i9), i4, i12, i5)));
            }
        }
    }
}
