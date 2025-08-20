package com.softlabs.core_ui.presentation.components.text;

import android.animation.TimeInterpolator;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.MaterialTheme;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ScaleKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.softlabs.bet20.architecture.features.fullLeague.data.FullLeagueRepositoryKt;
import com.softlabs.core_ui.presentation.ui.theme.color.ColorKt;
import com.softlabs.core_ui.utils.ColorUrilsKt;
import io.sentry.protocol.ViewHierarchyNode;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
/* compiled from: FlyingText.kt */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\u001a7\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\tH\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a;\u0010\f\u001a\u00020\u00012\u0012\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u000f0\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\tH\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a\n\u0010\u0012\u001a\u00020\u0013*\u00020\u0014\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0015²\u0006\n\u0010\u0016\u001a\u00020\u0007X\u008a\u0084\u0002²\u0006\n\u0010\u0017\u001a\u00020\u0018X\u008a\u0084\u0002"}, d2 = {"FlyingText", "", "modifier", "Landroidx/compose/ui/Modifier;", "odd", "Lcom/softlabs/core_ui/presentation/components/text/ComboBoostFlyingOdd;", ViewHierarchyNode.JsonKeys.HEIGHT, "Landroidx/compose/ui/unit/Dp;", "boostTextId", "", "FlyingText-6a0pyJM", "(Landroidx/compose/ui/Modifier;Lcom/softlabs/core_ui/presentation/components/text/ComboBoostFlyingOdd;FILandroidx/compose/runtime/Composer;I)V", "FlyingTextContainer", FullLeagueRepositoryKt.RELATION_ODDS, "Landroidx/compose/runtime/MutableState;", "", "FlyingTextContainer-rAjV9yQ", "(Landroidx/compose/runtime/MutableState;FILandroidx/compose/runtime/Composer;I)V", "toEasing", "Landroidx/compose/animation/core/Easing;", "Landroid/animation/TimeInterpolator;", "core-ui_bet20com_productionRelease", "offsetYAnimation", "scale", ""}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class FlyingTextKt {

    /* compiled from: FlyingText.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FlyingTextState.values().length];
            try {
                iArr[FlyingTextState.Show.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FlyingTextState.Hide.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* renamed from: FlyingTextContainer-rAjV9yQ  reason: not valid java name */
    public static final void m7169FlyingTextContainerrAjV9yQ(final MutableState<List<ComboBoostFlyingOdd>> odds, final float f, final int i, Composer composer, final int i2) {
        Intrinsics.checkNotNullParameter(odds, "odds");
        Composer startRestartGroup = composer.startRestartGroup(-1399602305);
        ComposerKt.sourceInformation(startRestartGroup, "C(FlyingTextContainer)P(2,1:c#ui.unit.Dp)");
        int i3 = (i2 & 14) == 0 ? (startRestartGroup.changed(odds) ? 4 : 2) | i2 : i2;
        if ((i2 & 112) == 0) {
            i3 |= startRestartGroup.changed(f) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i3 |= startRestartGroup.changed(i) ? 256 : 128;
        }
        int i4 = i3;
        if ((i4 & 731) != 146 || !startRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1399602305, i4, -1, "com.softlabs.core_ui.presentation.components.text.FlyingTextContainer (FlyingText.kt:27)");
            }
            Modifier m581height3ABfNKs = SizeKt.m581height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null), f);
            startRestartGroup.startReplaceableGroup(733328855);
            ComposerKt.sourceInformation(startRestartGroup, "CC(Box)P(2,1,3)69@3214L67,70@3286L130:Box.kt#2w3rfo");
            MeasurePolicy rememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.Companion.getTopStart(), false, startRestartGroup, 0);
            startRestartGroup.startReplaceableGroup(-1323940314);
            ComposerKt.sourceInformation(startRestartGroup, "CC(Layout)P(!1,2)72@2761L341:Layout.kt#80mrfh");
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor = ComposeUiNode.Companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> modifierMaterializerOf = LayoutKt.modifierMaterializerOf(m581height3ABfNKs);
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor);
            } else {
                startRestartGroup.useNode();
            }
            Composer m2666constructorimpl = Updater.m2666constructorimpl(startRestartGroup);
            Updater.m2673setimpl(m2666constructorimpl, rememberBoxMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.m2673setimpl(m2666constructorimpl, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            modifierMaterializerOf.invoke(SkippableUpdater.m2657boximpl(SkippableUpdater.m2658constructorimpl(startRestartGroup)), startRestartGroup, 0);
            startRestartGroup.startReplaceableGroup(2058660585);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1253629358, "C71@3331L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            startRestartGroup.startReplaceableGroup(797251770);
            for (ComboBoostFlyingOdd comboBoostFlyingOdd : odds.getValue()) {
                int i5 = i4 << 3;
                m7168FlyingText6a0pyJM(boxScopeInstance.align(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, null), Alignment.Companion.getBottomEnd()), comboBoostFlyingOdd, f, i, startRestartGroup, (i5 & 896) | (i5 & 7168));
            }
            startRestartGroup.endReplaceableGroup();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endReplaceableGroup();
            startRestartGroup.endNode();
            startRestartGroup.endReplaceableGroup();
            startRestartGroup.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
            return;
        }
        endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.core_ui.presentation.components.text.FlyingTextKt$FlyingTextContainer$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                invoke(composer2, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer2, int i6) {
                FlyingTextKt.m7169FlyingTextContainerrAjV9yQ(odds, f, i, composer2, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
            }
        });
    }

    /* renamed from: FlyingText-6a0pyJM  reason: not valid java name */
    public static final void m7168FlyingText6a0pyJM(final Modifier modifier, final ComboBoostFlyingOdd odd, final float f, final int i, Composer composer, final int i2) {
        int i3;
        float f2;
        Object obj;
        FlyingTextKt$FlyingText$1$1 flyingTextKt$FlyingText$1$1;
        Composer composer2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(odd, "odd");
        Composer startRestartGroup = composer.startRestartGroup(2084322727);
        ComposerKt.sourceInformation(startRestartGroup, "C(FlyingText)P(2,3,1:c#ui.unit.Dp)");
        if ((i2 & 14) == 0) {
            i3 = (startRestartGroup.changed(modifier) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= startRestartGroup.changed(odd) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i3 |= startRestartGroup.changed(f) ? 256 : 128;
        }
        if ((i2 & 7168) == 0) {
            i3 |= startRestartGroup.changed(i) ? 2048 : 1024;
        }
        final int i4 = i3;
        if ((i4 & 5851) != 1170 || !startRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2084322727, i4, -1, "com.softlabs.core_ui.presentation.components.text.FlyingText (FlyingText.kt:45)");
            }
            startRestartGroup.startReplaceableGroup(-492369756);
            ComposerKt.sourceInformation(startRestartGroup, "CC(remember):Composables.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.Companion.getEmpty()) {
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(FlyingTextState.Show, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            startRestartGroup.endReplaceableGroup();
            MutableState mutableState = (MutableState) rememberedValue;
            startRestartGroup.startReplaceableGroup(-492369756);
            ComposerKt.sourceInformation(startRestartGroup, "CC(remember):Composables.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.Companion.getEmpty()) {
                rememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(1.0f), null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            startRestartGroup.endReplaceableGroup();
            MutableState mutableState2 = (MutableState) rememberedValue2;
            int i5 = WhenMappings.$EnumSwitchMapping$0[((FlyingTextState) mutableState.getValue()).ordinal()];
            if (i5 == 1) {
                f2 = f;
            } else if (i5 != 2) {
                throw new NoWhenBranchMatchedException();
            } else {
                f2 = Dp.m5363constructorimpl(0);
            }
            final State<Dp> m120animateDpAsStateAjpBEmI = AnimateAsStateKt.m120animateDpAsStateAjpBEmI(f2, AnimationSpecKt.tween$default(2000, 0, new CubicBezierEasing(0.0f, 0.0f, 1.0f, 1.0f), 2, null), null, null, startRestartGroup, 48, 12);
            final State<Float> animateFloatAsState = AnimateAsStateKt.animateFloatAsState(((Number) mutableState2.getValue()).floatValue(), AnimationSpecKt.m133repeatable91I0pcU$default(1, AnimationSpecKt.tween(150, 0, EasingKt.getFastOutLinearInEasing()), RepeatMode.Reverse, 0L, 8, null), 0.0f, null, null, startRestartGroup, 0, 28);
            startRestartGroup.startReplaceableGroup(1618982084);
            ComposerKt.sourceInformation(startRestartGroup, "CC(remember)P(1,2,3):Composables.kt#9igjgp");
            boolean changed = startRestartGroup.changed((Object) 150) | startRestartGroup.changed(mutableState) | startRestartGroup.changed(mutableState2);
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (changed || rememberedValue3 == Composer.Companion.getEmpty()) {
                obj = null;
                flyingTextKt$FlyingText$1$1 = new FlyingTextKt$FlyingText$1$1(mutableState, mutableState2, 150, null);
                startRestartGroup.updateRememberedValue(flyingTextKt$FlyingText$1$1);
            } else {
                flyingTextKt$FlyingText$1$1 = rememberedValue3;
                obj = null;
            }
            startRestartGroup.endReplaceableGroup();
            EffectsKt.LaunchedEffect(mutableState, flyingTextKt$FlyingText$1$1, startRestartGroup, 70);
            Modifier.Companion companion = Modifier.Companion;
            boolean z = mutableState.getValue() == FlyingTextState.Show;
            composer2 = startRestartGroup;
            AnimatedVisibilityKt.AnimatedVisibility(z, companion, (EnterTransition) null, EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(2000, 0, EasingKt.getFastOutLinearInEasing(), 2, obj), 0.0f, 2, obj), (String) null, ComposableLambdaKt.composableLambda(startRestartGroup, -1684333105, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.softlabs.core_ui.presentation.components.text.FlyingTextKt$FlyingText$2
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer3, Integer num) {
                    invoke(animatedVisibilityScope, composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer composer3, int i6) {
                    float FlyingText_6a0pyJM$lambda$4;
                    float FlyingText_6a0pyJM$lambda$5;
                    Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1684333105, i6, -1, "com.softlabs.core_ui.presentation.components.text.FlyingText.<anonymous> (FlyingText.kt:95)");
                    }
                    String stringResource = StringResources_androidKt.stringResource(i, composer3, (i4 >> 9) & 14);
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String format = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(odd.getOdd())}, 1));
                    Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
                    String str = stringResource + " x" + format;
                    Modifier modifier2 = modifier;
                    float m5363constructorimpl = Dp.m5363constructorimpl(0);
                    FlyingText_6a0pyJM$lambda$4 = FlyingTextKt.FlyingText_6a0pyJM$lambda$4(m120animateDpAsStateAjpBEmI);
                    Modifier m508offsetVpY3zN4 = OffsetKt.m508offsetVpY3zN4(modifier2, m5363constructorimpl, FlyingText_6a0pyJM$lambda$4);
                    FlyingText_6a0pyJM$lambda$5 = FlyingTextKt.FlyingText_6a0pyJM$lambda$5(animateFloatAsState);
                    TextKt.m1333Text4IGK_g(str, ScaleKt.scale(m508offsetVpY3zN4, FlyingText_6a0pyJM$lambda$5), ColorUrilsKt.composeColorFromGradientList$default((List) ColorKt.getComboBoostProgressColors(), odd.getPosition(), odd.getTotalCount(), 0, 4, (Object) null), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m5238boximpl(TextAlign.Companion.m5245getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getH4(), composer3, 0, 0, 65016);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }), composer2, 196656, 20);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
            composer2 = startRestartGroup;
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
            return;
        }
        endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.core_ui.presentation.components.text.FlyingTextKt$FlyingText$3
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                invoke(composer3, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer3, int i6) {
                FlyingTextKt.m7168FlyingText6a0pyJM(Modifier.this, odd, f, i, composer3, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ba A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object FlyingText_6a0pyJM$scaleStates(androidx.compose.runtime.MutableState<java.lang.Float> r10, int r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            boolean r0 = r12 instanceof com.softlabs.core_ui.presentation.components.text.FlyingTextKt$FlyingText$scaleStates$1
            if (r0 == 0) goto L14
            r0 = r12
            com.softlabs.core_ui.presentation.components.text.FlyingTextKt$FlyingText$scaleStates$1 r0 = (com.softlabs.core_ui.presentation.components.text.FlyingTextKt$FlyingText$scaleStates$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r12 = r0.label
            int r12 = r12 - r2
            r0.label = r12
            goto L19
        L14:
            com.softlabs.core_ui.presentation.components.text.FlyingTextKt$FlyingText$scaleStates$1 r0 = new com.softlabs.core_ui.presentation.components.text.FlyingTextKt$FlyingText$scaleStates$1
            r0.<init>(r12)
        L19:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1065353216(0x3f800000, float:1.0)
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 1
            if (r2 == 0) goto L63
            if (r2 == r7) goto L59
            if (r2 == r6) goto L4f
            if (r2 == r5) goto L42
            if (r2 != r4) goto L3a
            java.lang.Object r10 = r0.L$0
            androidx.compose.runtime.MutableState r10 = (androidx.compose.runtime.MutableState) r10
            kotlin.ResultKt.throwOnFailure(r12)
            goto Lbb
        L3a:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L42:
            int r10 = r0.I$0
            java.lang.Object r11 = r0.L$0
            androidx.compose.runtime.MutableState r11 = (androidx.compose.runtime.MutableState) r11
            kotlin.ResultKt.throwOnFailure(r12)
        L4b:
            r9 = r11
            r11 = r10
            r10 = r9
            goto La5
        L4f:
            int r10 = r0.I$0
            java.lang.Object r11 = r0.L$0
            androidx.compose.runtime.MutableState r11 = (androidx.compose.runtime.MutableState) r11
            kotlin.ResultKt.throwOnFailure(r12)
            goto L90
        L59:
            int r11 = r0.I$0
            java.lang.Object r10 = r0.L$0
            androidx.compose.runtime.MutableState r10 = (androidx.compose.runtime.MutableState) r10
            kotlin.ResultKt.throwOnFailure(r12)
            goto L75
        L63:
            kotlin.ResultKt.throwOnFailure(r12)
            r0.L$0 = r10
            r0.I$0 = r11
            r0.label = r7
            r7 = 250(0xfa, double:1.235E-321)
            java.lang.Object r12 = kotlinx.coroutines.DelayKt.delay(r7, r0)
            if (r12 != r1) goto L75
            return r1
        L75:
            r12 = 1067030938(0x3f99999a, float:1.2)
            java.lang.Float r12 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r12)
            r10.setValue(r12)
            long r7 = (long) r11
            r0.L$0 = r10
            r0.I$0 = r11
            r0.label = r6
            java.lang.Object r12 = kotlinx.coroutines.DelayKt.delay(r7, r0)
            if (r12 != r1) goto L8d
            return r1
        L8d:
            r9 = r11
            r11 = r10
            r10 = r9
        L90:
            java.lang.Float r12 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r3)
            r11.setValue(r12)
            long r6 = (long) r10
            r0.L$0 = r11
            r0.I$0 = r10
            r0.label = r5
            java.lang.Object r12 = kotlinx.coroutines.DelayKt.delay(r6, r0)
            if (r12 != r1) goto L4b
            return r1
        La5:
            r12 = 1065772646(0x3f866666, float:1.05)
            java.lang.Float r12 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r12)
            r10.setValue(r12)
            long r11 = (long) r11
            r0.L$0 = r10
            r0.label = r4
            java.lang.Object r11 = kotlinx.coroutines.DelayKt.delay(r11, r0)
            if (r11 != r1) goto Lbb
            return r1
        Lbb:
            java.lang.Float r11 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r3)
            r10.setValue(r11)
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.core_ui.presentation.components.text.FlyingTextKt.FlyingText_6a0pyJM$scaleStates(androidx.compose.runtime.MutableState, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final Easing toEasing(final TimeInterpolator timeInterpolator) {
        Intrinsics.checkNotNullParameter(timeInterpolator, "<this>");
        return new Easing() { // from class: com.softlabs.core_ui.presentation.components.text.FlyingTextKt$toEasing$1
            @Override // androidx.compose.animation.core.Easing
            public final float transform(float f) {
                return timeInterpolator.getInterpolation(f);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float FlyingText_6a0pyJM$lambda$4(State<Dp> state) {
        return state.getValue().m5377unboximpl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float FlyingText_6a0pyJM$lambda$5(State<Float> state) {
        return state.getValue().floatValue();
    }
}
