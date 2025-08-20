package com.skydoves.balloon.internals;

import kotlin.Metadata;
/* compiled from: Definition.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\u001a\u0013\u0010\b\u001a\u0004\u0018\u00010\u0001*\u00020\u0001H\u0000¢\u0006\u0002\u0010\t\u001a\u0014\u0010\n\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u000b\u001a\u00020\fH\u0000\"\u0010\u0010\u0000\u001a\u00020\u00018@X\u0080T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0002\u001a\u00020\u00038@X\u0080T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0004\u001a\u00020\u00018@X\u0080T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0005\u001a\u00020\u00068@X\u0080T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0007\u001a\u00020\u00018@X\u0080T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"LTR", "", "NO_Float_VALUE", "", "NO_INT_VALUE", "NO_LONG_VALUE", "", "SIZE_ARROW_BOUNDARY", "takeIfNotNoIntValue", "(I)Ljava/lang/Integer;", "unaryMinus", "predicate", "", "balloon_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class DefinitionKt {
    public static final int LTR = 1;
    public static final float NO_Float_VALUE = 0.0f;
    public static final int NO_INT_VALUE = Integer.MIN_VALUE;
    public static final long NO_LONG_VALUE = -1;
    public static final int SIZE_ARROW_BOUNDARY = 1;

    public static final /* synthetic */ int unaryMinus(int i, boolean z) {
        return z ? -i : i;
    }

    public static final /* synthetic */ Integer takeIfNotNoIntValue(int i) {
        Integer valueOf = Integer.valueOf(i);
        valueOf.intValue();
        if (i != Integer.MIN_VALUE) {
            return valueOf;
        }
        return null;
    }
}
