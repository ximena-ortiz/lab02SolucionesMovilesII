package com.softlabs.core_ui.utils;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPaint_androidKt;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerScopeKt;
import androidx.compose.ui.graphics.Paint;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.unit.Dp;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: Modifier.kt */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u001aS\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a_\u0010\r\u001a\u00020\u0001*\u00020\u00012\u001e\b\u0002\u0010\u000e\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u00060\u0007j\u0002`\u00110\u00100\u000f2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001aQ\u0010\u0014\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0015\u001a\u00020\u00072\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001d\u0010\u001e*\n\u0010\u001f\"\u00020\u00072\u00020\u0007\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006 "}, d2 = {"advancedShadow", "Landroidx/compose/ui/Modifier;", "color", "Landroidx/compose/ui/graphics/Color;", "alpha", "", "cornersRadius", "Landroidx/compose/ui/unit/Dp;", "shadowBlurRadius", "offsetY", "offsetX", "advancedShadow-PRYyx80", "(Landroidx/compose/ui/Modifier;JFFFFF)Landroidx/compose/ui/Modifier;", "comboShadow", "shadowColors", "", "Lkotlin/Pair;", "Lcom/softlabs/core_ui/utils/BlurDp;", "comboShadow-K3kv9t0", "(Landroidx/compose/ui/Modifier;Ljava/util/List;FFFF)Landroidx/compose/ui/Modifier;", "shadowCard", "elevation", "shape", "Landroidx/compose/ui/graphics/Shape;", "clip", "", "ambientColor", "spotColor", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "shadowCard-ms2NJ1s", "(Landroidx/compose/ui/Modifier;FLandroidx/compose/ui/graphics/Shape;ZJJJ)Landroidx/compose/ui/Modifier;", "BlurDp", "core-ui_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ModifierKt {
    /* renamed from: shadowCard-ms2NJ1s  reason: not valid java name */
    public static final Modifier m7191shadowCardms2NJ1s(Modifier shadowCard, float f, Shape shape, boolean z, long j, long j2, long j3) {
        Intrinsics.checkNotNullParameter(shadowCard, "$this$shadowCard");
        Intrinsics.checkNotNullParameter(shape, "shape");
        return BackgroundKt.m220backgroundbw27NRU(ShadowKt.m2705shadows4CzXII(shadowCard, f, shape, z, j, j2), j3, shape);
    }

    /* renamed from: advancedShadow-PRYyx80  reason: not valid java name */
    public static final Modifier m7187advancedShadowPRYyx80(Modifier advancedShadow, final long j, final float f, final float f2, final float f3, final float f4, final float f5) {
        Intrinsics.checkNotNullParameter(advancedShadow, "$this$advancedShadow");
        return DrawModifierKt.drawBehind(advancedShadow, new Function1<DrawScope, Unit>() { // from class: com.softlabs.core_ui.utils.ModifierKt$advancedShadow$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DrawScope drawScope) {
                invoke2(drawScope);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(DrawScope drawBehind) {
                Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
                int m3120toArgb8_81llA = ColorKt.m3120toArgb8_81llA(j);
                int m3120toArgb8_81llA2 = ColorKt.m3120toArgb8_81llA(Color.m3065copywmQWz5c$default(j, f, 0.0f, 0.0f, 0.0f, 14, null));
                float f6 = f3;
                float f7 = f5;
                float f8 = f4;
                float f9 = f2;
                Canvas canvas = drawBehind.getDrawContext().getCanvas();
                Paint Paint = AndroidPaint_androidKt.Paint();
                android.graphics.Paint asFrameworkPaint = Paint.asFrameworkPaint();
                asFrameworkPaint.setColor(m3120toArgb8_81llA2);
                asFrameworkPaint.setShadowLayer(drawBehind.mo388toPx0680j_4(f6), drawBehind.mo388toPx0680j_4(f7), drawBehind.mo388toPx0680j_4(f8), m3120toArgb8_81llA);
                canvas.drawRoundRect(0.0f, 0.0f, Size.m2863getWidthimpl(drawBehind.mo3537getSizeNHjbRc()), Size.m2860getHeightimpl(drawBehind.mo3537getSizeNHjbRc()), drawBehind.mo388toPx0680j_4(f9), drawBehind.mo388toPx0680j_4(f9), Paint);
            }
        });
    }

    /* renamed from: comboShadow-K3kv9t0$default  reason: not valid java name */
    public static /* synthetic */ Modifier m7190comboShadowK3kv9t0$default(Modifier modifier, List list, float f, float f2, float f3, float f4, int i, Object obj) {
        if ((i & 1) != 0) {
            list = CollectionsKt.listOf(TuplesKt.to(Color.m3056boximpl(Color.Companion.m3092getBlack0d7_KjU()), Dp.m5361boximpl(Dp.m5363constructorimpl(8))));
        }
        if ((i & 2) != 0) {
            f = 0.0f;
        }
        float f5 = f;
        if ((i & 4) != 0) {
            f2 = Dp.m5363constructorimpl(0);
        }
        float f6 = f2;
        if ((i & 8) != 0) {
            f3 = Dp.m5363constructorimpl(0);
        }
        float f7 = f3;
        if ((i & 16) != 0) {
            f4 = Dp.m5363constructorimpl(0);
        }
        return m7189comboShadowK3kv9t0(modifier, list, f5, f6, f7, f4);
    }

    /* renamed from: comboShadow-K3kv9t0  reason: not valid java name */
    public static final Modifier m7189comboShadowK3kv9t0(Modifier comboShadow, List<Pair<Color, Dp>> shadowColors, float f, float f2, float f3, float f4) {
        Intrinsics.checkNotNullParameter(comboShadow, "$this$comboShadow");
        Intrinsics.checkNotNullParameter(shadowColors, "shadowColors");
        if (shadowColors.isEmpty()) {
            return comboShadow;
        }
        Modifier m7187advancedShadowPRYyx80 = m7187advancedShadowPRYyx80(comboShadow, ((Color) ((Pair) CollectionsKt.first((List<? extends Object>) shadowColors)).getFirst()).m3076unboximpl(), f, f2, ((Dp) ((Pair) CollectionsKt.first((List<? extends Object>) shadowColors)).getSecond()).m5377unboximpl(), f3, f4);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : shadowColors) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Pair pair = (Pair) obj;
            if (i != 0) {
                arrayList.add(obj);
            }
            i = i2;
        }
        return m7189comboShadowK3kv9t0(m7187advancedShadowPRYyx80, arrayList, f, f2, f3, f4);
    }

    /* renamed from: shadowCard-ms2NJ1s$default  reason: not valid java name */
    public static /* synthetic */ Modifier m7192shadowCardms2NJ1s$default(Modifier modifier, float f, Shape shape, boolean z, long j, long j2, long j3, int i, Object obj) {
        boolean z2;
        float m5363constructorimpl = (i & 1) != 0 ? Dp.m5363constructorimpl(4) : f;
        Shape rectangleShape = (i & 2) != 0 ? RectangleShapeKt.getRectangleShape() : shape;
        if ((i & 4) != 0) {
            z2 = Dp.m5362compareTo0680j_4(m5363constructorimpl, Dp.m5363constructorimpl((float) 0)) > 0;
        } else {
            z2 = z;
        }
        return m7191shadowCardms2NJ1s(modifier, m5363constructorimpl, rectangleShape, z2, (i & 8) != 0 ? GraphicsLayerScopeKt.getDefaultShadowColor() : j, (i & 16) != 0 ? GraphicsLayerScopeKt.getDefaultShadowColor() : j2, j3);
    }
}
