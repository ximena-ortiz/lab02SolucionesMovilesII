package com.google.accompanist.swiperefresh;

import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
/* compiled from: SwipeRefreshIndicator.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0083\b\u0018\u00002\u00020\u0001B0\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0002\u0010\bJ\u0019\u0010\u0010\u001a\u00020\u0003HÆ\u0003ø\u0001\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\nJ\u0019\u0010\u0012\u001a\u00020\u0003HÆ\u0003ø\u0001\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\nJ\u0019\u0010\u0014\u001a\u00020\u0003HÆ\u0003ø\u0001\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\nJ\u0019\u0010\u0016\u001a\u00020\u0003HÆ\u0003ø\u0001\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\nJ\u0019\u0010\u0018\u001a\u00020\u0003HÆ\u0003ø\u0001\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\nJH\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001R\u001c\u0010\u0004\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0007\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\nR\u001c\u0010\u0006\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\r\u0010\nR\u001c\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u000e\u0010\nR\u001c\u0010\u0005\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u000f\u0010\n\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006$"}, d2 = {"Lcom/google/accompanist/swiperefresh/SwipeRefreshIndicatorSizes;", "", "size", "Landroidx/compose/ui/unit/Dp;", "arcRadius", "strokeWidth", "arrowWidth", "arrowHeight", "(FFFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getArcRadius-D9Ej5fM", "()F", "F", "getArrowHeight-D9Ej5fM", "getArrowWidth-D9Ej5fM", "getSize-D9Ej5fM", "getStrokeWidth-D9Ej5fM", "component1", "component1-D9Ej5fM", "component2", "component2-D9Ej5fM", "component3", "component3-D9Ej5fM", "component4", "component4-D9Ej5fM", "component5", "component5-D9Ej5fM", "copy", "copy-RyVG9vg", "(FFFFF)Lcom/google/accompanist/swiperefresh/SwipeRefreshIndicatorSizes;", "equals", "", "other", "hashCode", "", "toString", "", "swiperefresh_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
final class SwipeRefreshIndicatorSizes {
    private final float arcRadius;
    private final float arrowHeight;
    private final float arrowWidth;
    private final float size;
    private final float strokeWidth;

    public /* synthetic */ SwipeRefreshIndicatorSizes(float f, float f2, float f3, float f4, float f5, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, f2, f3, f4, f5);
    }

    /* renamed from: copy-RyVG9vg$default  reason: not valid java name */
    public static /* synthetic */ SwipeRefreshIndicatorSizes m6202copyRyVG9vg$default(SwipeRefreshIndicatorSizes swipeRefreshIndicatorSizes, float f, float f2, float f3, float f4, float f5, int i, Object obj) {
        if ((i & 1) != 0) {
            f = swipeRefreshIndicatorSizes.size;
        }
        if ((i & 2) != 0) {
            f2 = swipeRefreshIndicatorSizes.arcRadius;
        }
        float f6 = f2;
        if ((i & 4) != 0) {
            f3 = swipeRefreshIndicatorSizes.strokeWidth;
        }
        float f7 = f3;
        if ((i & 8) != 0) {
            f4 = swipeRefreshIndicatorSizes.arrowWidth;
        }
        float f8 = f4;
        if ((i & 16) != 0) {
            f5 = swipeRefreshIndicatorSizes.arrowHeight;
        }
        return swipeRefreshIndicatorSizes.m6208copyRyVG9vg(f, f6, f7, f8, f5);
    }

    /* renamed from: component1-D9Ej5fM  reason: not valid java name */
    public final float m6203component1D9Ej5fM() {
        return this.size;
    }

    /* renamed from: component2-D9Ej5fM  reason: not valid java name */
    public final float m6204component2D9Ej5fM() {
        return this.arcRadius;
    }

    /* renamed from: component3-D9Ej5fM  reason: not valid java name */
    public final float m6205component3D9Ej5fM() {
        return this.strokeWidth;
    }

    /* renamed from: component4-D9Ej5fM  reason: not valid java name */
    public final float m6206component4D9Ej5fM() {
        return this.arrowWidth;
    }

    /* renamed from: component5-D9Ej5fM  reason: not valid java name */
    public final float m6207component5D9Ej5fM() {
        return this.arrowHeight;
    }

    /* renamed from: copy-RyVG9vg  reason: not valid java name */
    public final SwipeRefreshIndicatorSizes m6208copyRyVG9vg(float f, float f2, float f3, float f4, float f5) {
        return new SwipeRefreshIndicatorSizes(f, f2, f3, f4, f5, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SwipeRefreshIndicatorSizes) {
            SwipeRefreshIndicatorSizes swipeRefreshIndicatorSizes = (SwipeRefreshIndicatorSizes) obj;
            return Dp.m5368equalsimpl0(this.size, swipeRefreshIndicatorSizes.size) && Dp.m5368equalsimpl0(this.arcRadius, swipeRefreshIndicatorSizes.arcRadius) && Dp.m5368equalsimpl0(this.strokeWidth, swipeRefreshIndicatorSizes.strokeWidth) && Dp.m5368equalsimpl0(this.arrowWidth, swipeRefreshIndicatorSizes.arrowWidth) && Dp.m5368equalsimpl0(this.arrowHeight, swipeRefreshIndicatorSizes.arrowHeight);
        }
        return false;
    }

    public int hashCode() {
        return (((((((Dp.m5369hashCodeimpl(this.size) * 31) + Dp.m5369hashCodeimpl(this.arcRadius)) * 31) + Dp.m5369hashCodeimpl(this.strokeWidth)) * 31) + Dp.m5369hashCodeimpl(this.arrowWidth)) * 31) + Dp.m5369hashCodeimpl(this.arrowHeight);
    }

    public String toString() {
        return "SwipeRefreshIndicatorSizes(size=" + ((Object) Dp.m5374toStringimpl(this.size)) + ", arcRadius=" + ((Object) Dp.m5374toStringimpl(this.arcRadius)) + ", strokeWidth=" + ((Object) Dp.m5374toStringimpl(this.strokeWidth)) + ", arrowWidth=" + ((Object) Dp.m5374toStringimpl(this.arrowWidth)) + ", arrowHeight=" + ((Object) Dp.m5374toStringimpl(this.arrowHeight)) + ')';
    }

    private SwipeRefreshIndicatorSizes(float f, float f2, float f3, float f4, float f5) {
        this.size = f;
        this.arcRadius = f2;
        this.strokeWidth = f3;
        this.arrowWidth = f4;
        this.arrowHeight = f5;
    }

    /* renamed from: getSize-D9Ej5fM  reason: not valid java name */
    public final float m6212getSizeD9Ej5fM() {
        return this.size;
    }

    /* renamed from: getArcRadius-D9Ej5fM  reason: not valid java name */
    public final float m6209getArcRadiusD9Ej5fM() {
        return this.arcRadius;
    }

    /* renamed from: getStrokeWidth-D9Ej5fM  reason: not valid java name */
    public final float m6213getStrokeWidthD9Ej5fM() {
        return this.strokeWidth;
    }

    /* renamed from: getArrowWidth-D9Ej5fM  reason: not valid java name */
    public final float m6211getArrowWidthD9Ej5fM() {
        return this.arrowWidth;
    }

    /* renamed from: getArrowHeight-D9Ej5fM  reason: not valid java name */
    public final float m6210getArrowHeightD9Ej5fM() {
        return this.arrowHeight;
    }
}
