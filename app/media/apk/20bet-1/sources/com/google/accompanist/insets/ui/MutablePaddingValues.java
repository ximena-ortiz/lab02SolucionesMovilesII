package com.google.accompanist.insets.ui;

import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: Scaffold.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0018\u001a\u00020\u0004H\u0016ø\u0001\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u0007J \u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001cH\u0016ø\u0001\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ \u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001cH\u0016ø\u0001\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b \u0010\u001eJ\u0018\u0010!\u001a\u00020\u0004H\u0016ø\u0001\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\"\u0010\u0007R4\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00048F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR4\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00048F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\r\u0010\u0007\"\u0004\b\u000e\u0010\tR4\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00048F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u000b\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR4\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00048F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u000b\u001a\u0004\b\u0015\u0010\u0007\"\u0004\b\u0016\u0010\t\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006#"}, d2 = {"Lcom/google/accompanist/insets/ui/MutablePaddingValues;", "Landroidx/compose/foundation/layout/PaddingValues;", "()V", "<set-?>", "Landroidx/compose/ui/unit/Dp;", "bottom", "getBottom-D9Ej5fM", "()F", "setBottom-0680j_4", "(F)V", "bottom$delegate", "Landroidx/compose/runtime/MutableState;", TtmlNode.END, "getEnd-D9Ej5fM", "setEnd-0680j_4", "end$delegate", TtmlNode.START, "getStart-D9Ej5fM", "setStart-0680j_4", "start$delegate", "top", "getTop-D9Ej5fM", "setTop-0680j_4", "top$delegate", "calculateBottomPadding", "calculateBottomPadding-D9Ej5fM", "calculateLeftPadding", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "calculateLeftPadding-u2uoSUM", "(Landroidx/compose/ui/unit/LayoutDirection;)F", "calculateRightPadding", "calculateRightPadding-u2uoSUM", "calculateTopPadding", "calculateTopPadding-D9Ej5fM", "insets-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class MutablePaddingValues implements PaddingValues {
    private final MutableState bottom$delegate;
    private final MutableState end$delegate;
    private final MutableState start$delegate;
    private final MutableState top$delegate;

    /* compiled from: Scaffold.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LayoutDirection.values().length];
            try {
                iArr[LayoutDirection.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LayoutDirection.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public MutablePaddingValues() {
        MutableState mutableStateOf$default;
        MutableState mutableStateOf$default2;
        MutableState mutableStateOf$default3;
        MutableState mutableStateOf$default4;
        float f = 0;
        mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Dp.m5361boximpl(Dp.m5363constructorimpl(f)), null, 2, null);
        this.start$delegate = mutableStateOf$default;
        mutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Dp.m5361boximpl(Dp.m5363constructorimpl(f)), null, 2, null);
        this.top$delegate = mutableStateOf$default2;
        mutableStateOf$default3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Dp.m5361boximpl(Dp.m5363constructorimpl(f)), null, 2, null);
        this.end$delegate = mutableStateOf$default3;
        mutableStateOf$default4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Dp.m5361boximpl(Dp.m5363constructorimpl(f)), null, 2, null);
        this.bottom$delegate = mutableStateOf$default4;
    }

    /* renamed from: getStart-D9Ej5fM  reason: not valid java name */
    public final float m6177getStartD9Ej5fM() {
        return ((Dp) this.start$delegate.getValue()).m5377unboximpl();
    }

    /* renamed from: setStart-0680j_4  reason: not valid java name */
    public final void m6181setStart0680j_4(float f) {
        this.start$delegate.setValue(Dp.m5361boximpl(f));
    }

    /* renamed from: getTop-D9Ej5fM  reason: not valid java name */
    public final float m6178getTopD9Ej5fM() {
        return ((Dp) this.top$delegate.getValue()).m5377unboximpl();
    }

    /* renamed from: setTop-0680j_4  reason: not valid java name */
    public final void m6182setTop0680j_4(float f) {
        this.top$delegate.setValue(Dp.m5361boximpl(f));
    }

    /* renamed from: getEnd-D9Ej5fM  reason: not valid java name */
    public final float m6176getEndD9Ej5fM() {
        return ((Dp) this.end$delegate.getValue()).m5377unboximpl();
    }

    /* renamed from: setEnd-0680j_4  reason: not valid java name */
    public final void m6180setEnd0680j_4(float f) {
        this.end$delegate.setValue(Dp.m5361boximpl(f));
    }

    /* renamed from: getBottom-D9Ej5fM  reason: not valid java name */
    public final float m6175getBottomD9Ej5fM() {
        return ((Dp) this.bottom$delegate.getValue()).m5377unboximpl();
    }

    /* renamed from: setBottom-0680j_4  reason: not valid java name */
    public final void m6179setBottom0680j_4(float f) {
        this.bottom$delegate.setValue(Dp.m5361boximpl(f));
    }

    @Override // androidx.compose.foundation.layout.PaddingValues
    /* renamed from: calculateLeftPadding-u2uoSUM */
    public float mo498calculateLeftPaddingu2uoSUM(LayoutDirection layoutDirection) {
        Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
        int i = WhenMappings.$EnumSwitchMapping$0[layoutDirection.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return m6176getEndD9Ej5fM();
            }
            throw new NoWhenBranchMatchedException();
        }
        return m6177getStartD9Ej5fM();
    }

    @Override // androidx.compose.foundation.layout.PaddingValues
    /* renamed from: calculateTopPadding-D9Ej5fM */
    public float mo500calculateTopPaddingD9Ej5fM() {
        return m6178getTopD9Ej5fM();
    }

    @Override // androidx.compose.foundation.layout.PaddingValues
    /* renamed from: calculateRightPadding-u2uoSUM */
    public float mo499calculateRightPaddingu2uoSUM(LayoutDirection layoutDirection) {
        Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
        int i = WhenMappings.$EnumSwitchMapping$0[layoutDirection.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return m6177getStartD9Ej5fM();
            }
            throw new NoWhenBranchMatchedException();
        }
        return m6176getEndD9Ej5fM();
    }

    @Override // androidx.compose.foundation.layout.PaddingValues
    /* renamed from: calculateBottomPadding-D9Ej5fM */
    public float mo497calculateBottomPaddingD9Ej5fM() {
        return m6175getBottomD9Ej5fM();
    }
}
