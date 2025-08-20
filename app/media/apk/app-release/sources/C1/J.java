package C1;

import n1.C0665j;
/* loaded from: classes.dex */
public final class J {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f250a;

    /* renamed from: b  reason: collision with root package name */
    public int f251b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f252c;

    public /* synthetic */ J(Object obj, int i3, int i4) {
        this.f250a = i4;
        this.f251b = i3;
        this.f252c = obj;
    }

    public boolean a(int i3) {
        if (((1 << i3) & this.f251b) != 0) {
            return true;
        }
        return false;
    }

    public void b(int i3, int i4) {
        int[] iArr = (int[]) this.f252c;
        if (i3 >= iArr.length) {
            return;
        }
        this.f251b = (1 << i3) | this.f251b;
        iArr[i3] = i4;
    }

    public String toString() {
        switch (this.f250a) {
            case 1:
                return "ExistenceFilter{count=" + this.f251b + ", unchangedNames=" + ((C0665j) this.f252c) + '}';
            default:
                return super.toString();
        }
    }

    public J() {
        this.f250a = 2;
        this.f252c = new int[10];
    }
}
