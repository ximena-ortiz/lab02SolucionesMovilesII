package E2;

import B2.C0021l;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
/* loaded from: classes.dex */
public final class g extends F2.a implements c, d {

    /* renamed from: g  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f546g = AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "_state");
    private volatile Object _state;
    public int d;

    public g(Object obj) {
        this._state = obj;
    }

    public final void F(Object obj) {
        int i3;
        F2.b[] bVarArr;
        E0.d dVar;
        if (obj == null) {
            obj = F2.e.f605a;
        }
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f546g;
            if (!kotlin.jvm.internal.i.a(atomicReferenceFieldUpdater.get(this), obj)) {
                atomicReferenceFieldUpdater.set(this, obj);
                int i4 = this.d;
                if ((i4 & 1) == 0) {
                    int i5 = i4 + 1;
                    this.d = i5;
                    F2.b[] bVarArr2 = (F2.b[]) this.f598c;
                    while (true) {
                        i[] iVarArr = (i[]) bVarArr2;
                        if (iVarArr != null) {
                            for (i iVar : iVarArr) {
                                if (iVar != null) {
                                    while (true) {
                                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = i.f549a;
                                        Object obj2 = atomicReferenceFieldUpdater2.get(iVar);
                                        if (obj2 != null && obj2 != (dVar = h.f548b)) {
                                            E0.d dVar2 = h.f547a;
                                            if (obj2 == dVar2) {
                                                while (!atomicReferenceFieldUpdater2.compareAndSet(iVar, obj2, dVar)) {
                                                    if (atomicReferenceFieldUpdater2.get(iVar) != obj2) {
                                                        break;
                                                    }
                                                }
                                            } else {
                                                while (!atomicReferenceFieldUpdater2.compareAndSet(iVar, obj2, dVar2)) {
                                                    if (atomicReferenceFieldUpdater2.get(iVar) != obj2) {
                                                        break;
                                                    }
                                                }
                                                ((C0021l) obj2).resumeWith(j2.i.f5311a);
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        synchronized (this) {
                            i3 = this.d;
                            if (i3 == i5) {
                                this.d = i5 + 1;
                                return;
                            }
                            bVarArr = (F2.b[]) this.f598c;
                        }
                        bVarArr2 = bVarArr;
                        i5 = i3;
                    }
                } else {
                    this.d = i4 + 2;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x00e8, code lost:
        if (r0.equals(r4) != false) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d6 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:14:0x003a, B:50:0x00ce, B:52:0x00d6, B:55:0x00dd, B:56:0x00e1, B:58:0x00e4, B:68:0x0105, B:71:0x0118, B:72:0x0130, B:78:0x0144, B:75:0x013b, B:77:0x0141, B:60:0x00ea, B:64:0x00f1, B:21:0x0055, B:24:0x0060, B:49:0x00bf), top: B:89:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0103 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0118 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:14:0x003a, B:50:0x00ce, B:52:0x00d6, B:55:0x00dd, B:56:0x00e1, B:58:0x00e4, B:68:0x0105, B:71:0x0118, B:72:0x0130, B:78:0x0144, B:75:0x013b, B:77:0x0141, B:60:0x00ea, B:64:0x00f1, B:21:0x0055, B:24:0x0060, B:49:0x00bf), top: B:89:0x0028 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x0117 -> B:50:0x00ce). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:81:0x014d -> B:83:0x0150). Please submit an issue!!! */
    @Override // E2.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(E2.d r17, l2.InterfaceC0625d r18) {
        /*
            Method dump skipped, instructions count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: E2.g.a(E2.d, l2.d):java.lang.Object");
    }

    @Override // E2.d
    public final Object j(Object obj, n2.c cVar) {
        F(obj);
        return j2.i.f5311a;
    }
}
