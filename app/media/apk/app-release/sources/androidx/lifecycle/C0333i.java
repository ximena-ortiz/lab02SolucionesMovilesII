package androidx.lifecycle;
/* renamed from: androidx.lifecycle.i  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0333i {
    public static EnumC0335k a(EnumC0336l state) {
        kotlin.jvm.internal.i.e(state, "state");
        int ordinal = state.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    return null;
                }
                return EnumC0335k.ON_RESUME;
            }
            return EnumC0335k.ON_START;
        }
        return EnumC0335k.ON_CREATE;
    }
}
