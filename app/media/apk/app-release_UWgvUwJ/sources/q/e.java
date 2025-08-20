package Q;

import androidx.window.sidecar.SidecarDisplayFeature;
/* loaded from: classes.dex */
public final class e extends kotlin.jvm.internal.j implements u2.l {

    /* renamed from: a  reason: collision with root package name */
    public static final e f1288a = new kotlin.jvm.internal.j(1);

    @Override // u2.l
    /* renamed from: a */
    public final Boolean invoke(SidecarDisplayFeature require) {
        boolean z3;
        kotlin.jvm.internal.i.e(require, "$this$require");
        if (require.getRect().left != 0 && require.getRect().top != 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        return Boolean.valueOf(z3);
    }
}
