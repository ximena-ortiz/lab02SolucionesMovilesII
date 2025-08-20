package t;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;
/* loaded from: classes.dex */
public class o extends n {
    public o(s sVar, WindowInsets windowInsets) {
        super(sVar, windowInsets);
    }

    @Override // t.r
    public s a() {
        WindowInsets consumeDisplayCutout;
        consumeDisplayCutout = this.f5683c.consumeDisplayCutout();
        return s.a(null, consumeDisplayCutout);
    }

    @Override // t.r
    public C0740a e() {
        DisplayCutout displayCutout;
        displayCutout = this.f5683c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new C0740a(displayCutout);
    }

    @Override // t.m, t.r
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        if (Objects.equals(this.f5683c, oVar.f5683c) && Objects.equals(this.f5684e, oVar.f5684e)) {
            return true;
        }
        return false;
    }

    @Override // t.r
    public int hashCode() {
        return this.f5683c.hashCode();
    }
}
