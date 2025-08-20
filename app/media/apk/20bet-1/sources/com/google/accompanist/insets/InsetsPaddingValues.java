package com.google.accompanist.insets;

import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: Padding.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010/\u001a\u00020\bH\u0016ø\u0001\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b0\u0010\u000bJ \u00101\u001a\u00020\b2\u0006\u00102\u001a\u000203H\u0016ø\u0001\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b4\u00105J \u00106\u001a\u00020\b2\u0006\u00102\u001a\u000203H\u0016ø\u0001\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b7\u00105J\u0018\u00108\u001a\u00020\bH\u0016ø\u0001\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b9\u0010\u000bR4\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR4\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0011\u0010\u000b\"\u0004\b\u0012\u0010\rR4\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u000f\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\rR4\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\u000f\u001a\u0004\b\u0019\u0010\u000b\"\u0004\b\u001a\u0010\rR+\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0007\u001a\u00020\u001c8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010\u000f\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R+\u0010#\u001a\u00020\u001c2\u0006\u0010\u0007\u001a\u00020\u001c8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010\u000f\u001a\u0004\b$\u0010\u001f\"\u0004\b%\u0010!R+\u0010'\u001a\u00020\u001c2\u0006\u0010\u0007\u001a\u00020\u001c8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b*\u0010\u000f\u001a\u0004\b(\u0010\u001f\"\u0004\b)\u0010!R+\u0010+\u001a\u00020\u001c2\u0006\u0010\u0007\u001a\u00020\u001c8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b.\u0010\u000f\u001a\u0004\b,\u0010\u001f\"\u0004\b-\u0010!R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006:"}, d2 = {"Lcom/google/accompanist/insets/InsetsPaddingValues;", "Landroidx/compose/foundation/layout/PaddingValues;", "insets", "Lcom/google/accompanist/insets/Insets;", "density", "Landroidx/compose/ui/unit/Density;", "(Lcom/google/accompanist/insets/Insets;Landroidx/compose/ui/unit/Density;)V", "<set-?>", "Landroidx/compose/ui/unit/Dp;", "additionalBottom", "getAdditionalBottom-D9Ej5fM", "()F", "setAdditionalBottom-0680j_4", "(F)V", "additionalBottom$delegate", "Landroidx/compose/runtime/MutableState;", "additionalEnd", "getAdditionalEnd-D9Ej5fM", "setAdditionalEnd-0680j_4", "additionalEnd$delegate", "additionalStart", "getAdditionalStart-D9Ej5fM", "setAdditionalStart-0680j_4", "additionalStart$delegate", "additionalTop", "getAdditionalTop-D9Ej5fM", "setAdditionalTop-0680j_4", "additionalTop$delegate", "", "applyBottom", "getApplyBottom", "()Z", "setApplyBottom", "(Z)V", "applyBottom$delegate", "applyEnd", "getApplyEnd", "setApplyEnd", "applyEnd$delegate", "applyStart", "getApplyStart", "setApplyStart", "applyStart$delegate", "applyTop", "getApplyTop", "setApplyTop", "applyTop$delegate", "calculateBottomPadding", "calculateBottomPadding-D9Ej5fM", "calculateLeftPadding", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "calculateLeftPadding-u2uoSUM", "(Landroidx/compose/ui/unit/LayoutDirection;)F", "calculateRightPadding", "calculateRightPadding-u2uoSUM", "calculateTopPadding", "calculateTopPadding-D9Ej5fM", "insets_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class InsetsPaddingValues implements PaddingValues {
    private final MutableState additionalBottom$delegate;
    private final MutableState additionalEnd$delegate;
    private final MutableState additionalStart$delegate;
    private final MutableState additionalTop$delegate;
    private final MutableState applyBottom$delegate;
    private final MutableState applyEnd$delegate;
    private final MutableState applyStart$delegate;
    private final MutableState applyTop$delegate;
    private final Density density;
    private final Insets insets;

    /* compiled from: Padding.kt */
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

    public InsetsPaddingValues(Insets insets, Density density) {
        MutableState mutableStateOf$default;
        MutableState mutableStateOf$default2;
        MutableState mutableStateOf$default3;
        MutableState mutableStateOf$default4;
        MutableState mutableStateOf$default5;
        MutableState mutableStateOf$default6;
        MutableState mutableStateOf$default7;
        MutableState mutableStateOf$default8;
        Intrinsics.checkNotNullParameter(insets, "insets");
        Intrinsics.checkNotNullParameter(density, "density");
        this.insets = insets;
        this.density = density;
        mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.applyStart$delegate = mutableStateOf$default;
        mutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.applyTop$delegate = mutableStateOf$default2;
        mutableStateOf$default3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.applyEnd$delegate = mutableStateOf$default3;
        mutableStateOf$default4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.applyBottom$delegate = mutableStateOf$default4;
        float f = 0;
        mutableStateOf$default5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Dp.m5361boximpl(Dp.m5363constructorimpl(f)), null, 2, null);
        this.additionalStart$delegate = mutableStateOf$default5;
        mutableStateOf$default6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Dp.m5361boximpl(Dp.m5363constructorimpl(f)), null, 2, null);
        this.additionalTop$delegate = mutableStateOf$default6;
        mutableStateOf$default7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Dp.m5361boximpl(Dp.m5363constructorimpl(f)), null, 2, null);
        this.additionalEnd$delegate = mutableStateOf$default7;
        mutableStateOf$default8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Dp.m5361boximpl(Dp.m5363constructorimpl(f)), null, 2, null);
        this.additionalBottom$delegate = mutableStateOf$default8;
    }

    public final boolean getApplyStart() {
        return ((Boolean) this.applyStart$delegate.getValue()).booleanValue();
    }

    public final void setApplyStart(boolean z) {
        this.applyStart$delegate.setValue(Boolean.valueOf(z));
    }

    public final boolean getApplyTop() {
        return ((Boolean) this.applyTop$delegate.getValue()).booleanValue();
    }

    public final void setApplyTop(boolean z) {
        this.applyTop$delegate.setValue(Boolean.valueOf(z));
    }

    public final boolean getApplyEnd() {
        return ((Boolean) this.applyEnd$delegate.getValue()).booleanValue();
    }

    public final void setApplyEnd(boolean z) {
        this.applyEnd$delegate.setValue(Boolean.valueOf(z));
    }

    public final boolean getApplyBottom() {
        return ((Boolean) this.applyBottom$delegate.getValue()).booleanValue();
    }

    public final void setApplyBottom(boolean z) {
        this.applyBottom$delegate.setValue(Boolean.valueOf(z));
    }

    /* renamed from: getAdditionalStart-D9Ej5fM  reason: not valid java name */
    public final float m6146getAdditionalStartD9Ej5fM() {
        return ((Dp) this.additionalStart$delegate.getValue()).m5377unboximpl();
    }

    /* renamed from: setAdditionalStart-0680j_4  reason: not valid java name */
    public final void m6150setAdditionalStart0680j_4(float f) {
        this.additionalStart$delegate.setValue(Dp.m5361boximpl(f));
    }

    /* renamed from: getAdditionalTop-D9Ej5fM  reason: not valid java name */
    public final float m6147getAdditionalTopD9Ej5fM() {
        return ((Dp) this.additionalTop$delegate.getValue()).m5377unboximpl();
    }

    /* renamed from: setAdditionalTop-0680j_4  reason: not valid java name */
    public final void m6151setAdditionalTop0680j_4(float f) {
        this.additionalTop$delegate.setValue(Dp.m5361boximpl(f));
    }

    /* renamed from: getAdditionalEnd-D9Ej5fM  reason: not valid java name */
    public final float m6145getAdditionalEndD9Ej5fM() {
        return ((Dp) this.additionalEnd$delegate.getValue()).m5377unboximpl();
    }

    /* renamed from: setAdditionalEnd-0680j_4  reason: not valid java name */
    public final void m6149setAdditionalEnd0680j_4(float f) {
        this.additionalEnd$delegate.setValue(Dp.m5361boximpl(f));
    }

    /* renamed from: getAdditionalBottom-D9Ej5fM  reason: not valid java name */
    public final float m6144getAdditionalBottomD9Ej5fM() {
        return ((Dp) this.additionalBottom$delegate.getValue()).m5377unboximpl();
    }

    /* renamed from: setAdditionalBottom-0680j_4  reason: not valid java name */
    public final void m6148setAdditionalBottom0680j_4(float f) {
        this.additionalBottom$delegate.setValue(Dp.m5361boximpl(f));
    }

    @Override // androidx.compose.foundation.layout.PaddingValues
    /* renamed from: calculateLeftPadding-u2uoSUM */
    public float mo498calculateLeftPaddingu2uoSUM(LayoutDirection layoutDirection) {
        Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
        int i = WhenMappings.$EnumSwitchMapping$0[layoutDirection.ordinal()];
        if (i == 1) {
            return Dp.m5363constructorimpl(m6146getAdditionalStartD9Ej5fM() + (getApplyStart() ? this.density.mo385toDpu2uoSUM(this.insets.getLeft()) : Dp.m5363constructorimpl(0)));
        } else if (i == 2) {
            return Dp.m5363constructorimpl(m6145getAdditionalEndD9Ej5fM() + (getApplyEnd() ? this.density.mo385toDpu2uoSUM(this.insets.getLeft()) : Dp.m5363constructorimpl(0)));
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }

    @Override // androidx.compose.foundation.layout.PaddingValues
    /* renamed from: calculateTopPadding-D9Ej5fM */
    public float mo500calculateTopPaddingD9Ej5fM() {
        return Dp.m5363constructorimpl(m6147getAdditionalTopD9Ej5fM() + (getApplyTop() ? this.density.mo385toDpu2uoSUM(this.insets.getTop()) : Dp.m5363constructorimpl(0)));
    }

    @Override // androidx.compose.foundation.layout.PaddingValues
    /* renamed from: calculateRightPadding-u2uoSUM */
    public float mo499calculateRightPaddingu2uoSUM(LayoutDirection layoutDirection) {
        Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
        int i = WhenMappings.$EnumSwitchMapping$0[layoutDirection.ordinal()];
        if (i == 1) {
            return Dp.m5363constructorimpl(m6145getAdditionalEndD9Ej5fM() + (getApplyEnd() ? this.density.mo385toDpu2uoSUM(this.insets.getRight()) : Dp.m5363constructorimpl(0)));
        } else if (i == 2) {
            return Dp.m5363constructorimpl(m6146getAdditionalStartD9Ej5fM() + (getApplyStart() ? this.density.mo385toDpu2uoSUM(this.insets.getRight()) : Dp.m5363constructorimpl(0)));
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }

    @Override // androidx.compose.foundation.layout.PaddingValues
    /* renamed from: calculateBottomPadding-D9Ej5fM */
    public float mo497calculateBottomPaddingD9Ej5fM() {
        return Dp.m5363constructorimpl(m6144getAdditionalBottomD9Ej5fM() + (getApplyBottom() ? this.density.mo385toDpu2uoSUM(this.insets.getBottom()) : Dp.m5363constructorimpl(0)));
    }
}
