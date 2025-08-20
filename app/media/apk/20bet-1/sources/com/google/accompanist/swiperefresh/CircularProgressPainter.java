package com.google.accompanist.swiperefresh;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathFillType;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.motion.widget.Key;
import com.google.android.material.internal.ViewUtils;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CircularProgressPainter.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010D\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u0004H\u0014J$\u0010E\u001a\u00020F*\u00020G2\u0006\u0010H\u001a\u00020\u00042\u0006\u0010I\u001a\u00020\u00042\u0006\u0010J\u001a\u00020KH\u0002J\f\u0010L\u001a\u00020F*\u00020GH\u0014R+\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR4\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\f8F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R+\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u00178F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010\u000b\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR4\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\f8F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0012\n\u0004\b!\u0010\u000b\u001a\u0004\b\u001f\u0010\u0007\"\u0004\b \u0010\tR+\u0010\"\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b%\u0010\u000b\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\tR4\u0010&\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\f8F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0012\n\u0004\b)\u0010\u000b\u001a\u0004\b'\u0010\u0007\"\u0004\b(\u0010\tR4\u0010+\u001a\u00020*2\u0006\u0010\u0003\u001a\u00020*8F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0012\n\u0004\b0\u0010\u000b\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R+\u00101\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b4\u0010\u000b\u001a\u0004\b2\u0010\u0007\"\u0004\b3\u0010\tR\u001d\u00105\u001a\u0002068VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0006\u001a\u0004\b7\u0010-R+\u00108\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b;\u0010\u000b\u001a\u0004\b9\u0010\u0007\"\u0004\b:\u0010\tR+\u0010<\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b?\u0010\u000b\u001a\u0004\b=\u0010\u0007\"\u0004\b>\u0010\tR4\u0010@\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\f8F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0012\n\u0004\bC\u0010\u000b\u001a\u0004\bA\u0010\u0007\"\u0004\bB\u0010\t\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006M"}, d2 = {"Lcom/google/accompanist/swiperefresh/CircularProgressPainter;", "Landroidx/compose/ui/graphics/painter/Painter;", "()V", "<set-?>", "", "alpha", "getAlpha", "()F", "setAlpha", "(F)V", "alpha$delegate", "Landroidx/compose/runtime/MutableState;", "Landroidx/compose/ui/unit/Dp;", "arcRadius", "getArcRadius-D9Ej5fM", "setArcRadius-0680j_4", "arcRadius$delegate", "arrow", "Landroidx/compose/ui/graphics/Path;", "getArrow", "()Landroidx/compose/ui/graphics/Path;", "arrow$delegate", "Lkotlin/Lazy;", "", "arrowEnabled", "getArrowEnabled", "()Z", "setArrowEnabled", "(Z)V", "arrowEnabled$delegate", "arrowHeight", "getArrowHeight-D9Ej5fM", "setArrowHeight-0680j_4", "arrowHeight$delegate", "arrowScale", "getArrowScale", "setArrowScale", "arrowScale$delegate", "arrowWidth", "getArrowWidth-D9Ej5fM", "setArrowWidth-0680j_4", "arrowWidth$delegate", "Landroidx/compose/ui/graphics/Color;", "color", "getColor-0d7_KjU", "()J", "setColor-8_81llA", "(J)V", "color$delegate", "endTrim", "getEndTrim", "setEndTrim", "endTrim$delegate", "intrinsicSize", "Landroidx/compose/ui/geometry/Size;", "getIntrinsicSize-NH-jbRc", Key.ROTATION, "getRotation", "setRotation", "rotation$delegate", "startTrim", "getStartTrim", "setStartTrim", "startTrim$delegate", "strokeWidth", "getStrokeWidth-D9Ej5fM", "setStrokeWidth-0680j_4", "strokeWidth$delegate", "applyAlpha", "drawArrow", "", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "startAngle", "sweepAngle", "bounds", "Landroidx/compose/ui/geometry/Rect;", "onDraw", "swiperefresh_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class CircularProgressPainter extends Painter {
    private final MutableState alpha$delegate;
    private final MutableState arcRadius$delegate;
    private final Lazy arrow$delegate;
    private final MutableState arrowEnabled$delegate;
    private final MutableState arrowHeight$delegate;
    private final MutableState arrowScale$delegate;
    private final MutableState arrowWidth$delegate;
    private final MutableState color$delegate;
    private final MutableState endTrim$delegate;
    private final MutableState rotation$delegate;
    private final MutableState startTrim$delegate;
    private final MutableState strokeWidth$delegate;

    public CircularProgressPainter() {
        MutableState mutableStateOf$default;
        MutableState mutableStateOf$default2;
        MutableState mutableStateOf$default3;
        MutableState mutableStateOf$default4;
        MutableState mutableStateOf$default5;
        MutableState mutableStateOf$default6;
        MutableState mutableStateOf$default7;
        MutableState mutableStateOf$default8;
        MutableState mutableStateOf$default9;
        MutableState mutableStateOf$default10;
        MutableState mutableStateOf$default11;
        mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3056boximpl(Color.Companion.m3102getUnspecified0d7_KjU()), null, 2, null);
        this.color$delegate = mutableStateOf$default;
        Float valueOf = Float.valueOf(1.0f);
        mutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(valueOf, null, 2, null);
        this.alpha$delegate = mutableStateOf$default2;
        float f = 0;
        mutableStateOf$default3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Dp.m5361boximpl(Dp.m5363constructorimpl(f)), null, 2, null);
        this.arcRadius$delegate = mutableStateOf$default3;
        mutableStateOf$default4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Dp.m5361boximpl(Dp.m5363constructorimpl(5)), null, 2, null);
        this.strokeWidth$delegate = mutableStateOf$default4;
        mutableStateOf$default5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.arrowEnabled$delegate = mutableStateOf$default5;
        mutableStateOf$default6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Dp.m5361boximpl(Dp.m5363constructorimpl(f)), null, 2, null);
        this.arrowWidth$delegate = mutableStateOf$default6;
        mutableStateOf$default7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Dp.m5361boximpl(Dp.m5363constructorimpl(f)), null, 2, null);
        this.arrowHeight$delegate = mutableStateOf$default7;
        mutableStateOf$default8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(valueOf, null, 2, null);
        this.arrowScale$delegate = mutableStateOf$default8;
        this.arrow$delegate = LazyKt.lazy(new Function0<Path>() { // from class: com.google.accompanist.swiperefresh.CircularProgressPainter$arrow$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Path invoke() {
                Path Path = AndroidPath_androidKt.Path();
                Path.mo2929setFillTypeoQ8Xj4U(PathFillType.Companion.m3349getEvenOddRgk1Os());
                return Path;
            }
        });
        Float valueOf2 = Float.valueOf(0.0f);
        mutableStateOf$default9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(valueOf2, null, 2, null);
        this.startTrim$delegate = mutableStateOf$default9;
        mutableStateOf$default10 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(valueOf2, null, 2, null);
        this.endTrim$delegate = mutableStateOf$default10;
        mutableStateOf$default11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(valueOf2, null, 2, null);
        this.rotation$delegate = mutableStateOf$default11;
    }

    /* renamed from: getColor-0d7_KjU  reason: not valid java name */
    public final long m6192getColor0d7_KjU() {
        return ((Color) this.color$delegate.getValue()).m3076unboximpl();
    }

    /* renamed from: setColor-8_81llA  reason: not valid java name */
    public final void m6197setColor8_81llA(long j) {
        this.color$delegate.setValue(Color.m3056boximpl(j));
    }

    public final float getAlpha() {
        return ((Number) this.alpha$delegate.getValue()).floatValue();
    }

    public final void setAlpha(float f) {
        this.alpha$delegate.setValue(Float.valueOf(f));
    }

    /* renamed from: getArcRadius-D9Ej5fM  reason: not valid java name */
    public final float m6189getArcRadiusD9Ej5fM() {
        return ((Dp) this.arcRadius$delegate.getValue()).m5377unboximpl();
    }

    /* renamed from: setArcRadius-0680j_4  reason: not valid java name */
    public final void m6194setArcRadius0680j_4(float f) {
        this.arcRadius$delegate.setValue(Dp.m5361boximpl(f));
    }

    /* renamed from: getStrokeWidth-D9Ej5fM  reason: not valid java name */
    public final float m6193getStrokeWidthD9Ej5fM() {
        return ((Dp) this.strokeWidth$delegate.getValue()).m5377unboximpl();
    }

    /* renamed from: setStrokeWidth-0680j_4  reason: not valid java name */
    public final void m6198setStrokeWidth0680j_4(float f) {
        this.strokeWidth$delegate.setValue(Dp.m5361boximpl(f));
    }

    public final boolean getArrowEnabled() {
        return ((Boolean) this.arrowEnabled$delegate.getValue()).booleanValue();
    }

    public final void setArrowEnabled(boolean z) {
        this.arrowEnabled$delegate.setValue(Boolean.valueOf(z));
    }

    /* renamed from: getArrowWidth-D9Ej5fM  reason: not valid java name */
    public final float m6191getArrowWidthD9Ej5fM() {
        return ((Dp) this.arrowWidth$delegate.getValue()).m5377unboximpl();
    }

    /* renamed from: setArrowWidth-0680j_4  reason: not valid java name */
    public final void m6196setArrowWidth0680j_4(float f) {
        this.arrowWidth$delegate.setValue(Dp.m5361boximpl(f));
    }

    /* renamed from: getArrowHeight-D9Ej5fM  reason: not valid java name */
    public final float m6190getArrowHeightD9Ej5fM() {
        return ((Dp) this.arrowHeight$delegate.getValue()).m5377unboximpl();
    }

    /* renamed from: setArrowHeight-0680j_4  reason: not valid java name */
    public final void m6195setArrowHeight0680j_4(float f) {
        this.arrowHeight$delegate.setValue(Dp.m5361boximpl(f));
    }

    public final float getArrowScale() {
        return ((Number) this.arrowScale$delegate.getValue()).floatValue();
    }

    public final void setArrowScale(float f) {
        this.arrowScale$delegate.setValue(Float.valueOf(f));
    }

    private final Path getArrow() {
        return (Path) this.arrow$delegate.getValue();
    }

    public final float getStartTrim() {
        return ((Number) this.startTrim$delegate.getValue()).floatValue();
    }

    public final void setStartTrim(float f) {
        this.startTrim$delegate.setValue(Float.valueOf(f));
    }

    public final float getEndTrim() {
        return ((Number) this.endTrim$delegate.getValue()).floatValue();
    }

    public final void setEndTrim(float f) {
        this.endTrim$delegate.setValue(Float.valueOf(f));
    }

    public final float getRotation() {
        return ((Number) this.rotation$delegate.getValue()).floatValue();
    }

    public final void setRotation(float f) {
        this.rotation$delegate.setValue(Float.valueOf(f));
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    /* renamed from: getIntrinsicSize-NH-jbRc */
    public long mo3689getIntrinsicSizeNHjbRc() {
        return Size.Companion.m2871getUnspecifiedNHjbRc();
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    protected boolean applyAlpha(float f) {
        setAlpha(f);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.graphics.painter.Painter
    public void onDraw(DrawScope drawScope) {
        Intrinsics.checkNotNullParameter(drawScope, "<this>");
        float rotation = getRotation();
        long mo3536getCenterF1C5BW0 = drawScope.mo3536getCenterF1C5BW0();
        DrawContext drawContext = drawScope.getDrawContext();
        long mo3543getSizeNHjbRc = drawContext.mo3543getSizeNHjbRc();
        drawContext.getCanvas().save();
        drawContext.getTransform().mo3549rotateUv8p0NA(rotation, mo3536getCenterF1C5BW0);
        float f = drawScope.mo388toPx0680j_4(m6189getArcRadiusD9Ej5fM()) + (drawScope.mo388toPx0680j_4(m6193getStrokeWidthD9Ej5fM()) / 2.0f);
        Rect rect = new Rect(Offset.m2794getXimpl(SizeKt.m2873getCenteruvyYCjk(drawScope.mo3537getSizeNHjbRc())) - f, Offset.m2795getYimpl(SizeKt.m2873getCenteruvyYCjk(drawScope.mo3537getSizeNHjbRc())) - f, Offset.m2794getXimpl(SizeKt.m2873getCenteruvyYCjk(drawScope.mo3537getSizeNHjbRc())) + f, Offset.m2795getYimpl(SizeKt.m2873getCenteruvyYCjk(drawScope.mo3537getSizeNHjbRc())) + f);
        float f2 = 360;
        float startTrim = (getStartTrim() + getRotation()) * f2;
        float endTrim = ((getEndTrim() + getRotation()) * f2) - startTrim;
        DrawScope.CC.m3602drawArcyD3GUKo$default(drawScope, m6192getColor0d7_KjU(), startTrim, endTrim, false, rect.m2829getTopLeftF1C5BW0(), rect.m2827getSizeNHjbRc(), getAlpha(), new Stroke(drawScope.mo388toPx0680j_4(m6193getStrokeWidthD9Ej5fM()), 0.0f, StrokeCap.Companion.m3421getSquareKaPHkGw(), 0, null, 26, null), null, 0, ViewUtils.EDGE_TO_EDGE_FLAGS, null);
        if (getArrowEnabled()) {
            drawArrow(drawScope, startTrim, endTrim, rect);
        }
        drawContext.getCanvas().restore();
        drawContext.mo3544setSizeuvyYCjk(mo3543getSizeNHjbRc);
    }

    private final void drawArrow(DrawScope drawScope, float f, float f2, Rect rect) {
        getArrow().reset();
        getArrow().moveTo(0.0f, 0.0f);
        getArrow().lineTo(drawScope.mo388toPx0680j_4(m6191getArrowWidthD9Ej5fM()) * getArrowScale(), 0.0f);
        getArrow().lineTo((drawScope.mo388toPx0680j_4(m6191getArrowWidthD9Ej5fM()) * getArrowScale()) / 2, drawScope.mo388toPx0680j_4(m6190getArrowHeightD9Ej5fM()) * getArrowScale());
        getArrow().mo2931translatek4lQ0M(OffsetKt.Offset(((Math.min(rect.getWidth(), rect.getHeight()) / 2.0f) + Offset.m2794getXimpl(rect.m2824getCenterF1C5BW0())) - ((drawScope.mo388toPx0680j_4(m6191getArrowWidthD9Ej5fM()) * getArrowScale()) / 2.0f), Offset.m2795getYimpl(rect.m2824getCenterF1C5BW0()) + (drawScope.mo388toPx0680j_4(m6193getStrokeWidthD9Ej5fM()) / 2.0f)));
        getArrow().close();
        long mo3536getCenterF1C5BW0 = drawScope.mo3536getCenterF1C5BW0();
        DrawContext drawContext = drawScope.getDrawContext();
        long mo3543getSizeNHjbRc = drawContext.mo3543getSizeNHjbRc();
        drawContext.getCanvas().save();
        drawContext.getTransform().mo3549rotateUv8p0NA(f + f2, mo3536getCenterF1C5BW0);
        DrawScope.CC.m3613drawPathLG529CI$default(drawScope, getArrow(), m6192getColor0d7_KjU(), getAlpha(), null, null, 0, 56, null);
        drawContext.getCanvas().restore();
        drawContext.mo3544setSizeuvyYCjk(mo3543getSizeNHjbRc);
    }
}
