package Y1;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p0.AbstractC0708h;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class I {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2414a = 0;

    /* renamed from: b  reason: collision with root package name */
    public List f2415b;

    /* renamed from: c  reason: collision with root package name */
    public C0197b f2416c;
    public Object[][] d;

    public /* synthetic */ I() {
    }

    public static I d() {
        I i3 = new I();
        i3.f2416c = C0197b.f2441b;
        i3.d = (Object[][]) Array.newInstance(Object.class, 0, 2);
        return i3;
    }

    public void a(M m3) {
        C0204i c0204i = N.f2425c;
        int i3 = 0;
        while (true) {
            Object[][] objArr = this.d;
            if (i3 < objArr.length) {
                if (c0204i.equals(objArr[i3][0])) {
                    break;
                }
                i3++;
            } else {
                i3 = -1;
                break;
            }
        }
        if (i3 == -1) {
            Object[][] objArr2 = (Object[][]) Array.newInstance(Object.class, this.d.length + 1, 2);
            Object[][] objArr3 = this.d;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.d = objArr2;
            i3 = objArr2.length - 1;
        }
        Object[][] objArr4 = this.d;
        Object[] objArr5 = new Object[2];
        objArr5[0] = c0204i;
        objArr5[1] = m3;
        objArr4[i3] = objArr5;
    }

    public I b() {
        return new I(this.f2415b, this.f2416c, this.d);
    }

    public Object c() {
        C0204i c0204i = N.f2425c;
        int i3 = 0;
        while (true) {
            Object[][] objArr = this.d;
            if (i3 < objArr.length) {
                if (c0204i.equals(objArr[i3][0])) {
                    return objArr[i3][1];
                }
                i3++;
            } else {
                return null;
            }
        }
    }

    public void e(List list) {
        AbstractC0832d.d("addrs is empty", !list.isEmpty());
        this.f2415b = Collections.unmodifiableList(new ArrayList(list));
    }

    public String toString() {
        switch (this.f2414a) {
            case 1:
                E0.f X2 = AbstractC0708h.X(this);
                X2.a(this.f2415b, "addrs");
                X2.a(this.f2416c, "attrs");
                X2.a(Arrays.deepToString(this.d), "customOptions");
                return X2.toString();
            default:
                return super.toString();
        }
    }

    public I(List list, C0197b c0197b, Object[][] objArr) {
        AbstractC0832d.h(list, "addresses are not set");
        this.f2415b = list;
        AbstractC0832d.h(c0197b, "attrs");
        this.f2416c = c0197b;
        AbstractC0832d.h(objArr, "customOptions");
        this.d = objArr;
    }
}
