package com.skydoves.balloon;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: BalloonCenterAlign.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/skydoves/balloon/BalloonCenterAlign;", "", "(Ljava/lang/String;I)V", "START", "END", "TOP", "BOTTOM", "Companion", "balloon_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public enum BalloonCenterAlign {
    START,
    END,
    TOP,
    BOTTOM;
    
    public static final Companion Companion = new Companion(null);

    /* compiled from: BalloonCenterAlign.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0019\u0010\u0003\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/skydoves/balloon/BalloonCenterAlign$Companion;", "", "()V", "getRTLSupportAlign", "Lcom/skydoves/balloon/BalloonCenterAlign;", "isRtlLayout", "", "getRTLSupportAlign$balloon_release", "balloon_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {

        /* compiled from: BalloonCenterAlign.kt */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        /* loaded from: classes5.dex */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[BalloonCenterAlign.values().length];
                try {
                    iArr[BalloonCenterAlign.START.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[BalloonCenterAlign.END.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final BalloonCenterAlign getRTLSupportAlign$balloon_release(BalloonCenterAlign balloonCenterAlign, boolean z) {
            Intrinsics.checkNotNullParameter(balloonCenterAlign, "<this>");
            if (z) {
                int i = WhenMappings.$EnumSwitchMapping$0[balloonCenterAlign.ordinal()];
                if (i != 1) {
                    return i != 2 ? balloonCenterAlign : BalloonCenterAlign.START;
                }
                return BalloonCenterAlign.END;
            }
            return balloonCenterAlign;
        }
    }
}
