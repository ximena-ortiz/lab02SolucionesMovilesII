package P;

import androidx.window.extensions.layout.WindowLayoutInfo;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.i;
import u2.l;
/* loaded from: classes.dex */
public final /* synthetic */ class b extends h implements l {
    public b(f fVar) {
        super(1, fVar, f.class, "accept", "accept(Landroidx/window/extensions/layout/WindowLayoutInfo;)V", 0);
    }

    @Override // u2.l
    public final Object invoke(Object obj) {
        WindowLayoutInfo p02 = (WindowLayoutInfo) obj;
        i.e(p02, "p0");
        ((f) this.receiver).accept(p02);
        return j2.i.f5311a;
    }
}
