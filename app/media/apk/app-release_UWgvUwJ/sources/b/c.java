package B;

import androidx.lifecycle.K;
import d0.e;
import i.l;
/* loaded from: classes.dex */
public class c extends K {

    /* renamed from: c  reason: collision with root package name */
    public final l f56c;
    public boolean d;

    /* JADX WARN: Type inference failed for: r0v0, types: [i.l, java.lang.Object] */
    public c() {
        int i3;
        ?? obj = new Object();
        int i4 = 4;
        while (true) {
            i3 = 40;
            if (i4 >= 32) {
                break;
            }
            int i5 = (1 << i4) - 12;
            if (40 <= i5) {
                i3 = i5;
                break;
            }
            i4++;
        }
        int i6 = i3 / 4;
        obj.f4935a = new int[i6];
        obj.f4936b = new Object[i6];
        this.f56c = obj;
        this.d = false;
    }

    @Override // androidx.lifecycle.K
    public final void a() {
        l lVar = this.f56c;
        int i3 = lVar.f4937c;
        for (int i4 = 0; i4 < i3; i4++) {
            a aVar = (a) lVar.f4936b[i4];
            e eVar = aVar.f49l;
            eVar.a();
            eVar.f4613c = true;
            b bVar = aVar.f51n;
            if (bVar != null) {
                aVar.g(bVar);
            }
            a aVar2 = eVar.f4611a;
            if (aVar2 != null) {
                if (aVar2 == aVar) {
                    eVar.f4611a = null;
                    if (bVar != null) {
                        boolean z3 = bVar.f54b;
                    }
                    eVar.d = true;
                    eVar.f4612b = false;
                    eVar.f4613c = false;
                    eVar.f4614e = false;
                } else {
                    throw new IllegalArgumentException("Attempting to unregister the wrong listener");
                }
            } else {
                throw new IllegalStateException("No listener register");
            }
        }
        int i5 = lVar.f4937c;
        Object[] objArr = lVar.f4936b;
        for (int i6 = 0; i6 < i5; i6++) {
            objArr[i6] = null;
        }
        lVar.f4937c = 0;
    }

    public final void b(a aVar) {
        l lVar = this.f56c;
        int a3 = i.d.a(lVar.f4935a, lVar.f4937c, 0);
        if (a3 >= 0) {
            lVar.f4936b[a3] = aVar;
            return;
        }
        int i3 = ~a3;
        int i4 = lVar.f4937c;
        if (i3 < i4) {
            Object[] objArr = lVar.f4936b;
            if (objArr[i3] == l.d) {
                lVar.f4935a[i3] = 0;
                objArr[i3] = aVar;
                return;
            }
        }
        if (i4 >= lVar.f4935a.length) {
            int i5 = (i4 + 1) * 4;
            int i6 = 4;
            while (true) {
                if (i6 >= 32) {
                    break;
                }
                int i7 = (1 << i6) - 12;
                if (i5 <= i7) {
                    i5 = i7;
                    break;
                }
                i6++;
            }
            int i8 = i5 / 4;
            int[] iArr = new int[i8];
            Object[] objArr2 = new Object[i8];
            int[] iArr2 = lVar.f4935a;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = lVar.f4936b;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            lVar.f4935a = iArr;
            lVar.f4936b = objArr2;
        }
        int i9 = lVar.f4937c - i3;
        if (i9 != 0) {
            int[] iArr3 = lVar.f4935a;
            int i10 = i3 + 1;
            System.arraycopy(iArr3, i3, iArr3, i10, i9);
            Object[] objArr4 = lVar.f4936b;
            System.arraycopy(objArr4, i3, objArr4, i10, lVar.f4937c - i3);
        }
        lVar.f4935a[i3] = 0;
        lVar.f4936b[i3] = aVar;
        lVar.f4937c++;
    }
}
