package com.google.accompanist.insets;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
/* compiled from: Insets.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0007\u001a\u0014\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¨\u0006\b"}, d2 = {"coerceEachDimensionAtLeast", "Lcom/google/accompanist/insets/Insets;", "minimumValue", "updateFrom", "", "Lcom/google/accompanist/insets/MutableInsets;", "insets", "Landroidx/core/graphics/Insets;", "insets_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class InsetsKt {
    public static final void updateFrom(MutableInsets mutableInsets, androidx.core.graphics.Insets insets) {
        Intrinsics.checkNotNullParameter(mutableInsets, "<this>");
        Intrinsics.checkNotNullParameter(insets, "insets");
        mutableInsets.setLeft(insets.left);
        mutableInsets.setTop(insets.top);
        mutableInsets.setRight(insets.right);
        mutableInsets.setBottom(insets.bottom);
    }

    @Deprecated(message = "\naccompanist/insets is deprecated.\nThe androidx.compose equivalent is WindowInsets.copy.\nFor more migration information, please visit https://google.github.io/accompanist/insets/#migration\n")
    public static final Insets coerceEachDimensionAtLeast(Insets insets, Insets minimumValue) {
        Intrinsics.checkNotNullParameter(insets, "<this>");
        Intrinsics.checkNotNullParameter(minimumValue, "minimumValue");
        Insets insets2 = insets.getLeft() >= minimumValue.getLeft() && insets.getTop() >= minimumValue.getTop() && insets.getRight() >= minimumValue.getRight() && insets.getBottom() >= minimumValue.getBottom() ? insets : null;
        return insets2 == null ? new MutableInsets(RangesKt.coerceAtLeast(insets.getLeft(), minimumValue.getLeft()), RangesKt.coerceAtLeast(insets.getTop(), minimumValue.getTop()), RangesKt.coerceAtLeast(insets.getRight(), minimumValue.getRight()), RangesKt.coerceAtLeast(insets.getBottom(), minimumValue.getBottom())) : insets2;
    }
}
