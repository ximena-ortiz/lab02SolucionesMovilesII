package b2;

import Y1.S;
import Y1.T;
/* renamed from: b2.h  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0352h extends T {
    @Override // Y1.T
    public S a(String str) {
        return new C0351g(str);
    }

    @Override // Y1.T
    public boolean b() {
        return true;
    }

    @Override // Y1.T
    public int c() {
        try {
            Class.forName("android.app.Application", false, C0352h.class.getClassLoader());
            return 8;
        } catch (Exception unused) {
            return 3;
        }
    }
}
