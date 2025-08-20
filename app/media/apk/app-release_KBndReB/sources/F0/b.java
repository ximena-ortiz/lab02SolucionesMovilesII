package F0;

import Y1.C0199d;
import java.util.Arrays;
import p0.AbstractC0708h;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f560a = 0;

    /* renamed from: b  reason: collision with root package name */
    public int f561b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f562c;
    public Object d;

    public /* synthetic */ b() {
    }

    public static int b(int i3, int i4) {
        if (i4 >= 0) {
            int i5 = i3 + (i3 >> 1) + 1;
            if (i5 < i4) {
                i5 = Integer.highestOneBit(i4 - 1) << 1;
            }
            if (i5 < 0) {
                return com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
            }
            return i5;
        }
        throw new AssertionError("cannot store more than MAX_VALUE elements");
    }

    public void a(Object obj) {
        obj.getClass();
        c(this.f561b + 1);
        int i3 = this.f561b;
        this.f561b = i3 + 1;
        ((Object[]) this.d)[i3] = obj;
    }

    public void c(int i3) {
        Object[] objArr = (Object[]) this.d;
        if (objArr.length < i3) {
            this.d = Arrays.copyOf(objArr, b(objArr.length, i3));
            this.f562c = false;
        } else if (this.f562c) {
            this.d = (Object[]) objArr.clone();
            this.f562c = false;
        }
    }

    public String toString() {
        switch (this.f560a) {
            case 1:
                E0.f X2 = AbstractC0708h.X(this);
                X2.a((C0199d) this.d, "callOptions");
                X2.d("previousAttempts", String.valueOf(this.f561b));
                X2.c("isTransparentRetry", this.f562c);
                return X2.toString();
            default:
                return super.toString();
        }
    }

    public b(C0199d c0199d, int i3, boolean z3) {
        AbstractC0832d.h(c0199d, "callOptions");
        this.d = c0199d;
        this.f561b = i3;
        this.f562c = z3;
    }
}
