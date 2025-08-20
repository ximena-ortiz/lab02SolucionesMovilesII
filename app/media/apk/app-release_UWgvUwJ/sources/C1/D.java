package C1;

import android.content.Context;
import android.view.KeyCharacterMap;
import p0.AbstractC0708h;
import p0.InterfaceC0703c;
/* loaded from: classes.dex */
public final class D implements InterfaceC0703c {

    /* renamed from: a  reason: collision with root package name */
    public int f244a;

    @Override // p0.InterfaceC0703c
    public int a(Context context, String str) {
        return this.f244a;
    }

    @Override // p0.InterfaceC0703c
    public int b(Context context, String str, boolean z3) {
        return 0;
    }

    public Character c(int i3) {
        char c3 = (char) i3;
        if ((Integer.MIN_VALUE & i3) != 0) {
            int i4 = i3 & com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
            int i5 = this.f244a;
            if (i5 != 0) {
                this.f244a = KeyCharacterMap.getDeadChar(i5, i4);
            } else {
                this.f244a = i4;
            }
        } else {
            int i6 = this.f244a;
            if (i6 != 0) {
                int deadChar = KeyCharacterMap.getDeadChar(i6, i3);
                if (deadChar > 0) {
                    c3 = (char) deadChar;
                }
                this.f244a = 0;
            }
        }
        return Character.valueOf(c3);
    }

    public D() {
        this.f244a = 0;
    }

    public D(int i3, int i4) {
        AbstractC0708h.B("Generator ID %d contains more than %d reserved bits", (i3 & 1) == i3, Integer.valueOf(i3), 1);
        AbstractC0708h.B("Cannot supply target ID from different generator ID", (i4 & 1) == i3, new Object[0]);
        this.f244a = i4;
    }
}
