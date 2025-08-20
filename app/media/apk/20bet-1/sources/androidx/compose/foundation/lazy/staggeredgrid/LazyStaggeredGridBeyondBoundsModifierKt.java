package androidx.compose.foundation.lazy.staggeredgrid;

import io.sentry.protocol.Device;
import kotlin.Metadata;
/* compiled from: LazyStaggeredGridBeyondBoundsModifier.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a)\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"lazyStaggeredGridBeyondBoundsModifier", "Landroidx/compose/ui/Modifier;", "state", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "reverseLayout", "", Device.JsonKeys.ORIENTATION, "Landroidx/compose/foundation/gestures/Orientation;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;ZLandroidx/compose/foundation/gestures/Orientation;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class LazyStaggeredGridBeyondBoundsModifierKt {
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00a3, code lost:
        if (r0 == androidx.compose.runtime.Composer.Companion.getEmpty()) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.ui.Modifier lazyStaggeredGridBeyondBoundsModifier(androidx.compose.ui.Modifier r7, androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r8, boolean r9, androidx.compose.foundation.gestures.Orientation r10, androidx.compose.runtime.Composer r11, int r12) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "state"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "orientation"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r0 = -1763226771(0xffffffff96e74b6d, float:-3.7367663E-25)
            r11.startReplaceableGroup(r0)
            java.lang.String r1 = "C(lazyStaggeredGridBeyondBoundsModifier)P(2,1)37@1484L7,38@1520L73,41@1615L335:LazyStaggeredGridBeyondBoundsModifier.kt#fzvcnm"
            androidx.compose.runtime.ComposerKt.sourceInformation(r11, r1)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L29
            r1 = -1
            java.lang.String r2 = "androidx.compose.foundation.lazy.staggeredgrid.lazyStaggeredGridBeyondBoundsModifier (LazyStaggeredGridBeyondBoundsModifier.kt:32)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r12, r1, r2)
        L29:
            androidx.compose.runtime.ProvidableCompositionLocal r12 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()
            androidx.compose.runtime.CompositionLocal r12 = (androidx.compose.runtime.CompositionLocal) r12
            r0 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r1 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r0, r1)
            java.lang.Object r12 = r11.consume(r12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            r4 = r12
            androidx.compose.ui.unit.LayoutDirection r4 = (androidx.compose.ui.unit.LayoutDirection) r4
            r12 = 1157296644(0x44faf204, float:2007.563)
            r11.startReplaceableGroup(r12)
            java.lang.String r12 = "CC(remember)P(1):Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformation(r11, r12)
            boolean r0 = r11.changed(r8)
            java.lang.Object r1 = r11.rememberedValue()
            if (r0 != 0) goto L5e
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto L66
        L5e:
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridBeyondBoundsState r1 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridBeyondBoundsState
            r1.<init>(r8)
            r11.updateRememberedValue(r1)
        L66:
            r11.endReplaceableGroup()
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridBeyondBoundsState r1 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridBeyondBoundsState) r1
            r0 = 5
            java.lang.Object[] r2 = new java.lang.Object[r0]
            r3 = 0
            r2[r3] = r1
            r5 = 1
            r2[r5] = r8
            r5 = 2
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r9)
            r2[r5] = r6
            r5 = 3
            r2[r5] = r4
            r5 = 4
            r2[r5] = r10
            r5 = -568225417(0xffffffffde219177, float:-2.91055434E18)
            r11.startReplaceableGroup(r5)
            androidx.compose.runtime.ComposerKt.sourceInformation(r11, r12)
            r12 = r3
        L8b:
            if (r3 >= r0) goto L97
            r5 = r2[r3]
            boolean r5 = r11.changed(r5)
            r12 = r12 | r5
            int r3 = r3 + 1
            goto L8b
        L97:
            java.lang.Object r0 = r11.rememberedValue()
            if (r12 != 0) goto La5
            androidx.compose.runtime.Composer$Companion r12 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r12 = r12.getEmpty()
            if (r0 != r12) goto Lb6
        La5:
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocal r12 = new androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocal
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState r1 = (androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState) r1
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo r2 = r8.getBeyondBoundsInfo$foundation_release()
            r0 = r12
            r3 = r9
            r5 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            r11.updateRememberedValue(r12)
        Lb6:
            r11.endReplaceableGroup()
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r7 = r7.then(r0)
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto Lc8
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lc8:
            r11.endReplaceableGroup()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridBeyondBoundsModifierKt.lazyStaggeredGridBeyondBoundsModifier(androidx.compose.ui.Modifier, androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState, boolean, androidx.compose.foundation.gestures.Orientation, androidx.compose.runtime.Composer, int):androidx.compose.ui.Modifier");
    }
}
