package Q;

import androidx.window.sidecar.SidecarDisplayFeature;
/* loaded from: classes.dex */
public final class b extends kotlin.jvm.internal.j implements u2.l {

    /* renamed from: a  reason: collision with root package name */
    public static final b f1285a = new kotlin.jvm.internal.j(1);

    @Override // u2.l
    /* renamed from: a */
    public final Boolean invoke(SidecarDisplayFeature require) {
        kotlin.jvm.internal.i.e(require, "$this$require");
        boolean z3 = true;
        if (require.getType() != 1 && require.getType() != 2) {
            z3 = false;
        }
        return Boolean.valueOf(z3);
    }
}
