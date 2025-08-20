package Q;

import androidx.window.sidecar.SidecarDisplayFeature;
/* loaded from: classes.dex */
public final class d extends kotlin.jvm.internal.j implements u2.l {

    /* renamed from: a  reason: collision with root package name */
    public static final d f1287a = new kotlin.jvm.internal.j(1);

    @Override // u2.l
    /* renamed from: a */
    public final Boolean invoke(SidecarDisplayFeature require) {
        kotlin.jvm.internal.i.e(require, "$this$require");
        boolean z3 = true;
        if (require.getType() == 1 && require.getRect().width() != 0 && require.getRect().height() != 0) {
            z3 = false;
        }
        return Boolean.valueOf(z3);
    }
}
