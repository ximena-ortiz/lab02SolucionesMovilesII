package com.google.accompanist.insets;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutModifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import com.google.accompanist.insets.WindowInsets;
import io.sentry.protocol.ViewHierarchyNode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Size.kt */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\b\u0018\u00002\u00020\u0001B<\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÂ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÂ\u0003J\u0019\u0010\u0014\u001a\u00020\u0007HÂ\u0003ø\u0001\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÂ\u0003J\u0019\u0010\u0018\u001a\u00020\u0007HÂ\u0003ø\u0001\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u0016JL\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u0007HÆ\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001J\u001c\u0010%\u001a\u00020\"*\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\"H\u0016J\u001c\u0010*\u001a\u00020\"*\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010+\u001a\u00020\"H\u0016J)\u0010,\u001a\u00020-*\u00020.2\u0006\u0010'\u001a\u00020/2\u0006\u00100\u001a\u00020\u000eH\u0016ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b1\u00102J\u001c\u00103\u001a\u00020\"*\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\"H\u0016J\u001c\u00104\u001a\u00020\"*\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010+\u001a\u00020\"H\u0016R\u0019\u0010\n\u001a\u00020\u0007X\u0082\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\n\u0002\u0010\fR\u0019\u0010\u0006\u001a\u00020\u0007X\u0082\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\n\u0002\u0010\fR\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\r\u001a\u00020\u000e*\u00020\u000f8BX\u0082\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00065"}, d2 = {"Lcom/google/accompanist/insets/InsetsSizeModifier;", "Landroidx/compose/ui/layout/LayoutModifier;", "insetsType", "Lcom/google/accompanist/insets/WindowInsets$Type;", "widthSide", "Lcom/google/accompanist/insets/HorizontalSide;", "additionalWidth", "Landroidx/compose/ui/unit/Dp;", "heightSide", "Lcom/google/accompanist/insets/VerticalSide;", "additionalHeight", "(Lcom/google/accompanist/insets/WindowInsets$Type;Lcom/google/accompanist/insets/HorizontalSide;FLcom/google/accompanist/insets/VerticalSide;FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "F", "targetConstraints", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/unit/Density;", "getTargetConstraints-OenEA2s", "(Landroidx/compose/ui/unit/Density;)J", "component1", "component2", "component3", "component3-D9Ej5fM", "()F", "component4", "component5", "component5-D9Ej5fM", "copy", "copy---FCswI", "(Lcom/google/accompanist/insets/WindowInsets$Type;Lcom/google/accompanist/insets/HorizontalSide;FLcom/google/accompanist/insets/VerticalSide;F)Lcom/google/accompanist/insets/InsetsSizeModifier;", "equals", "", "other", "", "hashCode", "", "toString", "", "maxIntrinsicHeight", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "measurable", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", ViewHierarchyNode.JsonKeys.WIDTH, "maxIntrinsicWidth", ViewHierarchyNode.JsonKeys.HEIGHT, "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "constraints", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "minIntrinsicHeight", "minIntrinsicWidth", "insets_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class InsetsSizeModifier implements LayoutModifier {
    private final float additionalHeight;
    private final float additionalWidth;
    private final VerticalSide heightSide;
    private final WindowInsets.Type insetsType;
    private final HorizontalSide widthSide;

    /* compiled from: Size.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[HorizontalSide.values().length];
            try {
                iArr[HorizontalSide.Left.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HorizontalSide.Right.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[VerticalSide.values().length];
            try {
                iArr2[VerticalSide.Top.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[VerticalSide.Bottom.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public /* synthetic */ InsetsSizeModifier(WindowInsets.Type type, HorizontalSide horizontalSide, float f, VerticalSide verticalSide, float f2, DefaultConstructorMarker defaultConstructorMarker) {
        this(type, horizontalSide, f, verticalSide, f2);
    }

    private final WindowInsets.Type component1() {
        return this.insetsType;
    }

    private final HorizontalSide component2() {
        return this.widthSide;
    }

    /* renamed from: component3-D9Ej5fM  reason: not valid java name */
    private final float m6152component3D9Ej5fM() {
        return this.additionalWidth;
    }

    private final VerticalSide component4() {
        return this.heightSide;
    }

    /* renamed from: component5-D9Ej5fM  reason: not valid java name */
    private final float m6153component5D9Ej5fM() {
        return this.additionalHeight;
    }

    /* renamed from: copy---FCswI$default  reason: not valid java name */
    public static /* synthetic */ InsetsSizeModifier m6154copyFCswI$default(InsetsSizeModifier insetsSizeModifier, WindowInsets.Type type, HorizontalSide horizontalSide, float f, VerticalSide verticalSide, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            type = insetsSizeModifier.insetsType;
        }
        if ((i & 2) != 0) {
            horizontalSide = insetsSizeModifier.widthSide;
        }
        HorizontalSide horizontalSide2 = horizontalSide;
        if ((i & 4) != 0) {
            f = insetsSizeModifier.additionalWidth;
        }
        float f3 = f;
        if ((i & 8) != 0) {
            verticalSide = insetsSizeModifier.heightSide;
        }
        VerticalSide verticalSide2 = verticalSide;
        if ((i & 16) != 0) {
            f2 = insetsSizeModifier.additionalHeight;
        }
        return insetsSizeModifier.m6156copyFCswI(type, horizontalSide2, f3, verticalSide2, f2);
    }

    @Override // androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* synthetic */ boolean all(Function1 function1) {
        return Modifier.Element.CC.$default$all(this, function1);
    }

    @Override // androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* synthetic */ boolean any(Function1 function1) {
        return Modifier.Element.CC.$default$any(this, function1);
    }

    /* renamed from: copy---FCswI  reason: not valid java name */
    public final InsetsSizeModifier m6156copyFCswI(WindowInsets.Type insetsType, HorizontalSide horizontalSide, float f, VerticalSide verticalSide, float f2) {
        Intrinsics.checkNotNullParameter(insetsType, "insetsType");
        return new InsetsSizeModifier(insetsType, horizontalSide, f, verticalSide, f2, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof InsetsSizeModifier) {
            InsetsSizeModifier insetsSizeModifier = (InsetsSizeModifier) obj;
            return Intrinsics.areEqual(this.insetsType, insetsSizeModifier.insetsType) && this.widthSide == insetsSizeModifier.widthSide && Dp.m5368equalsimpl0(this.additionalWidth, insetsSizeModifier.additionalWidth) && this.heightSide == insetsSizeModifier.heightSide && Dp.m5368equalsimpl0(this.additionalHeight, insetsSizeModifier.additionalHeight);
        }
        return false;
    }

    @Override // androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* synthetic */ Object foldIn(Object obj, Function2 function2) {
        return Modifier.Element.CC.$default$foldIn(this, obj, function2);
    }

    @Override // androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* synthetic */ Object foldOut(Object obj, Function2 function2) {
        return Modifier.Element.CC.$default$foldOut(this, obj, function2);
    }

    public int hashCode() {
        int hashCode = this.insetsType.hashCode() * 31;
        HorizontalSide horizontalSide = this.widthSide;
        int hashCode2 = (((hashCode + (horizontalSide == null ? 0 : horizontalSide.hashCode())) * 31) + Dp.m5369hashCodeimpl(this.additionalWidth)) * 31;
        VerticalSide verticalSide = this.heightSide;
        return ((hashCode2 + (verticalSide != null ? verticalSide.hashCode() : 0)) * 31) + Dp.m5369hashCodeimpl(this.additionalHeight);
    }

    @Override // androidx.compose.ui.Modifier
    public /* synthetic */ Modifier then(Modifier modifier) {
        return Modifier.CC.$default$then(this, modifier);
    }

    public String toString() {
        return "InsetsSizeModifier(insetsType=" + this.insetsType + ", widthSide=" + this.widthSide + ", additionalWidth=" + ((Object) Dp.m5374toStringimpl(this.additionalWidth)) + ", heightSide=" + this.heightSide + ", additionalHeight=" + ((Object) Dp.m5374toStringimpl(this.additionalHeight)) + ')';
    }

    private InsetsSizeModifier(WindowInsets.Type insetsType, HorizontalSide horizontalSide, float f, VerticalSide verticalSide, float f2) {
        Intrinsics.checkNotNullParameter(insetsType, "insetsType");
        this.insetsType = insetsType;
        this.widthSide = horizontalSide;
        this.additionalWidth = f;
        this.heightSide = verticalSide;
        this.additionalHeight = f2;
    }

    /* renamed from: getTargetConstraints-OenEA2s  reason: not valid java name */
    private final long m6155getTargetConstraintsOenEA2s(Density density) {
        int i;
        int i2;
        int top;
        int left;
        int mo382roundToPx0680j_4 = density.mo382roundToPx0680j_4(this.additionalWidth);
        int mo382roundToPx0680j_42 = density.mo382roundToPx0680j_4(this.additionalHeight);
        HorizontalSide horizontalSide = this.widthSide;
        int i3 = horizontalSide == null ? -1 : WhenMappings.$EnumSwitchMapping$0[horizontalSide.ordinal()];
        int i4 = 0;
        if (i3 == -1) {
            i = 0;
        } else if (i3 == 1) {
            i = this.insetsType.getLeft();
        } else if (i3 == 2) {
            i = this.insetsType.getRight();
        } else {
            throw new NoWhenBranchMatchedException();
        }
        int i5 = i + mo382roundToPx0680j_4;
        VerticalSide verticalSide = this.heightSide;
        int i6 = verticalSide == null ? -1 : WhenMappings.$EnumSwitchMapping$1[verticalSide.ordinal()];
        if (i6 != -1) {
            if (i6 == 1) {
                i4 = this.insetsType.getTop();
            } else if (i6 == 2) {
                i4 = this.insetsType.getBottom();
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        int i7 = i4 + mo382roundToPx0680j_42;
        HorizontalSide horizontalSide2 = this.widthSide;
        int i8 = horizontalSide2 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[horizontalSide2.ordinal()];
        int i9 = Integer.MAX_VALUE;
        if (i8 != -1) {
            if (i8 == 1) {
                left = this.insetsType.getLeft();
            } else if (i8 == 2) {
                left = this.insetsType.getRight();
            } else {
                throw new NoWhenBranchMatchedException();
            }
            i2 = left + mo382roundToPx0680j_4;
        } else {
            i2 = Integer.MAX_VALUE;
        }
        VerticalSide verticalSide2 = this.heightSide;
        int i10 = verticalSide2 == null ? -1 : WhenMappings.$EnumSwitchMapping$1[verticalSide2.ordinal()];
        if (i10 != -1) {
            if (i10 == 1) {
                top = this.insetsType.getTop();
            } else if (i10 == 2) {
                top = this.insetsType.getBottom();
            } else {
                throw new NoWhenBranchMatchedException();
            }
            i9 = top + mo382roundToPx0680j_42;
        }
        return ConstraintsKt.Constraints(i5, i2, i7, i9);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    /* renamed from: measure-3p2s80s */
    public MeasureResult mo77measure3p2s80s(MeasureScope measure, Measurable measurable, long j) {
        int coerceAtMost;
        int coerceAtLeast;
        int coerceAtMost2;
        int coerceAtLeast2;
        Intrinsics.checkNotNullParameter(measure, "$this$measure");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        long m6155getTargetConstraintsOenEA2s = m6155getTargetConstraintsOenEA2s(measure);
        if (this.widthSide != null) {
            coerceAtMost = Constraints.m5309getMinWidthimpl(m6155getTargetConstraintsOenEA2s);
        } else {
            coerceAtMost = RangesKt.coerceAtMost(Constraints.m5309getMinWidthimpl(j), Constraints.m5307getMaxWidthimpl(m6155getTargetConstraintsOenEA2s));
        }
        if (this.widthSide != null) {
            coerceAtLeast = Constraints.m5307getMaxWidthimpl(m6155getTargetConstraintsOenEA2s);
        } else {
            coerceAtLeast = RangesKt.coerceAtLeast(Constraints.m5307getMaxWidthimpl(j), Constraints.m5309getMinWidthimpl(m6155getTargetConstraintsOenEA2s));
        }
        if (this.heightSide != null) {
            coerceAtMost2 = Constraints.m5308getMinHeightimpl(m6155getTargetConstraintsOenEA2s);
        } else {
            coerceAtMost2 = RangesKt.coerceAtMost(Constraints.m5308getMinHeightimpl(j), Constraints.m5306getMaxHeightimpl(m6155getTargetConstraintsOenEA2s));
        }
        if (this.heightSide != null) {
            coerceAtLeast2 = Constraints.m5306getMaxHeightimpl(m6155getTargetConstraintsOenEA2s);
        } else {
            coerceAtLeast2 = RangesKt.coerceAtLeast(Constraints.m5306getMaxHeightimpl(j), Constraints.m5308getMinHeightimpl(m6155getTargetConstraintsOenEA2s));
        }
        final Placeable mo4320measureBRTryo0 = measurable.mo4320measureBRTryo0(ConstraintsKt.Constraints(coerceAtMost, coerceAtLeast, coerceAtMost2, coerceAtLeast2));
        return MeasureScope.CC.layout$default(measure, mo4320measureBRTryo0.getWidth(), mo4320measureBRTryo0.getHeight(), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.google.accompanist.insets.InsetsSizeModifier$measure$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                invoke2(placementScope);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(Placeable.PlacementScope layout) {
                Intrinsics.checkNotNullParameter(layout, "$this$layout");
                Placeable.PlacementScope.place$default(layout, Placeable.this, 0, 0, 0.0f, 4, null);
            }
        }, 4, null);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable measurable, int i) {
        Intrinsics.checkNotNullParameter(intrinsicMeasureScope, "<this>");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        int minIntrinsicWidth = measurable.minIntrinsicWidth(i);
        long m6155getTargetConstraintsOenEA2s = m6155getTargetConstraintsOenEA2s(intrinsicMeasureScope);
        return RangesKt.coerceIn(minIntrinsicWidth, Constraints.m5309getMinWidthimpl(m6155getTargetConstraintsOenEA2s), Constraints.m5307getMaxWidthimpl(m6155getTargetConstraintsOenEA2s));
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable measurable, int i) {
        Intrinsics.checkNotNullParameter(intrinsicMeasureScope, "<this>");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        int maxIntrinsicWidth = measurable.maxIntrinsicWidth(i);
        long m6155getTargetConstraintsOenEA2s = m6155getTargetConstraintsOenEA2s(intrinsicMeasureScope);
        return RangesKt.coerceIn(maxIntrinsicWidth, Constraints.m5309getMinWidthimpl(m6155getTargetConstraintsOenEA2s), Constraints.m5307getMaxWidthimpl(m6155getTargetConstraintsOenEA2s));
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable measurable, int i) {
        Intrinsics.checkNotNullParameter(intrinsicMeasureScope, "<this>");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        int minIntrinsicHeight = measurable.minIntrinsicHeight(i);
        long m6155getTargetConstraintsOenEA2s = m6155getTargetConstraintsOenEA2s(intrinsicMeasureScope);
        return RangesKt.coerceIn(minIntrinsicHeight, Constraints.m5308getMinHeightimpl(m6155getTargetConstraintsOenEA2s), Constraints.m5306getMaxHeightimpl(m6155getTargetConstraintsOenEA2s));
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable measurable, int i) {
        Intrinsics.checkNotNullParameter(intrinsicMeasureScope, "<this>");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        int maxIntrinsicHeight = measurable.maxIntrinsicHeight(i);
        long m6155getTargetConstraintsOenEA2s = m6155getTargetConstraintsOenEA2s(intrinsicMeasureScope);
        return RangesKt.coerceIn(maxIntrinsicHeight, Constraints.m5308getMinHeightimpl(m6155getTargetConstraintsOenEA2s), Constraints.m5306getMaxHeightimpl(m6155getTargetConstraintsOenEA2s));
    }

    public /* synthetic */ InsetsSizeModifier(WindowInsets.Type type, HorizontalSide horizontalSide, float f, VerticalSide verticalSide, float f2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(type, (i & 2) != 0 ? null : horizontalSide, (i & 4) != 0 ? Dp.m5363constructorimpl(0) : f, (i & 8) != 0 ? null : verticalSide, (i & 16) != 0 ? Dp.m5363constructorimpl(0) : f2, null);
    }
}
