package com.softlabs.core_ui.presentation.ui.theme;

import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import org.objectweb.asm.Opcodes;
/* compiled from: Dimensions.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\n\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000b\u0010\u0006R\u001c\u0010\f\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\r\u0010\u0006R\u001c\u0010\u000e\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000f\u0010\u0006\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0010"}, d2 = {"Lcom/softlabs/core_ui/presentation/ui/theme/Dimensions;", "", "()V", "bigProgressBarHeight", "Landroidx/compose/ui/unit/Dp;", "getBigProgressBarHeight-D9Ej5fM", "()F", "F", "buttonHeight", "getButtonHeight-D9Ej5fM", "extraPaddingWithCoupon", "getExtraPaddingWithCoupon-D9Ej5fM", "myBetsLoadersHeight", "getMyBetsLoadersHeight-D9Ej5fM", "progressBarHeight", "getProgressBarHeight-D9Ej5fM", "core-ui_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class Dimensions {
    public static final int $stable = 0;
    private static final float bigProgressBarHeight;
    private static final float buttonHeight;
    public static final Dimensions INSTANCE = new Dimensions();
    private static final float progressBarHeight = Dp.m5363constructorimpl(16);
    private static final float myBetsLoadersHeight = Dp.m5363constructorimpl((float) Opcodes.I2B);
    private static final float extraPaddingWithCoupon = Dp.m5363constructorimpl(88);

    private Dimensions() {
    }

    /* renamed from: getProgressBarHeight-D9Ej5fM  reason: not valid java name */
    public final float m7185getProgressBarHeightD9Ej5fM() {
        return progressBarHeight;
    }

    /* renamed from: getBigProgressBarHeight-D9Ej5fM  reason: not valid java name */
    public final float m7181getBigProgressBarHeightD9Ej5fM() {
        return bigProgressBarHeight;
    }

    /* renamed from: getButtonHeight-D9Ej5fM  reason: not valid java name */
    public final float m7182getButtonHeightD9Ej5fM() {
        return buttonHeight;
    }

    /* renamed from: getMyBetsLoadersHeight-D9Ej5fM  reason: not valid java name */
    public final float m7184getMyBetsLoadersHeightD9Ej5fM() {
        return myBetsLoadersHeight;
    }

    /* renamed from: getExtraPaddingWithCoupon-D9Ej5fM  reason: not valid java name */
    public final float m7183getExtraPaddingWithCouponD9Ej5fM() {
        return extraPaddingWithCoupon;
    }

    static {
        float f = 48;
        bigProgressBarHeight = Dp.m5363constructorimpl(f);
        buttonHeight = Dp.m5363constructorimpl(f);
    }
}
