package androidx.constraintlayout.compose;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScope;
import androidx.compose.runtime.RememberObserver;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotStateObserver;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LookaheadLayoutCoordinates;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.Ref;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.IntRectKt;
import androidx.compose.ui.unit.IntSize;
import androidx.constraintlayout.core.state.CorePixelDp;
import androidx.constraintlayout.core.state.Transition;
import androidx.constraintlayout.core.state.WidgetFrame;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Motion.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "Landroidx/compose/ui/Modifier;", "invoke", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;"}, k = 3, mv = {1, 7, 1}, xi = 48)
/* loaded from: classes3.dex */
public final class MotionScope$motion$2 extends Lambda implements Function3<Modifier, Composer, Integer, Modifier> {
    final /* synthetic */ AnimationSpec<Float> $animationSpec;
    final /* synthetic */ boolean $ignoreAxisChanges;
    final /* synthetic */ Function1<MotionModifierScope, Unit> $motionDescription;
    final /* synthetic */ MotionScope this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MotionScope$motion$2(MotionScope motionScope, Function1<? super MotionModifierScope, Unit> function1, boolean z, AnimationSpec<Float> animationSpec) {
        super(3);
        this.this$0 = motionScope;
        this.$motionDescription = function1;
        this.$ignoreAxisChanges = z;
        this.$animationSpec = animationSpec;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: invoke$lambda-6$lambda-5  reason: not valid java name */
    public static final float m5746invoke$lambda6$lambda5(float f, float f2) {
        return f2 * f;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, Composer composer, Integer num) {
        return invoke(modifier, composer, num.intValue());
    }

    public final Modifier invoke(Modifier composed, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(composed, "$this$composed");
        composer.startReplaceableGroup(84853372);
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "C:CompositionLocal.kt#9igjgp");
        Object consume = composer.consume(CompositionLocalsKt.getLocalDensity());
        ComposerKt.sourceInformationMarkerEnd(composer);
        final float mo388toPx0680j_4 = ((Density) consume).mo388toPx0680j_4(Dp.m5363constructorimpl(1));
        MotionScope motionScope = this.this$0;
        composer.startReplaceableGroup(-492369756);
        ComposerKt.sourceInformation(composer, "C(remember):Composables.kt#9igjgp");
        Object rememberedValue = composer.rememberedValue();
        if (rememberedValue == Composer.Companion.getEmpty()) {
            i2 = motionScope.nextId;
            motionScope.nextId = i2 + 1;
            rememberedValue = Integer.valueOf(i2);
            composer.updateRememberedValue(rememberedValue);
        }
        composer.endReplaceableGroup();
        int intValue = ((Number) rememberedValue).intValue();
        composer.startReplaceableGroup(-492369756);
        ComposerKt.sourceInformation(composer, "C(remember):Composables.kt#9igjgp");
        Object rememberedValue2 = composer.rememberedValue();
        if (rememberedValue2 == Composer.Companion.getEmpty()) {
            rememberedValue2 = new MotionModifierScope(Integer.valueOf(intValue));
            composer.updateRememberedValue(rememberedValue2);
        }
        composer.endReplaceableGroup();
        final MotionModifierScope motionModifierScope = (MotionModifierScope) rememberedValue2;
        composer.startReplaceableGroup(-492369756);
        ComposerKt.sourceInformation(composer, "C(remember):Composables.kt#9igjgp");
        Object rememberedValue3 = composer.rememberedValue();
        if (rememberedValue3 == Composer.Companion.getEmpty()) {
            rememberedValue3 = new SnapshotStateObserver(new Function1<Function0<? extends Unit>, Unit>() { // from class: androidx.constraintlayout.compose.MotionScope$motion$2$snapshotObserver$1$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Function0<? extends Unit> function0) {
                    invoke2((Function0<Unit>) function0);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke  reason: avoid collision after fix types in other method */
                public final void invoke2(Function0<Unit> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    it.invoke();
                }
            });
            composer.updateRememberedValue(rememberedValue3);
        }
        composer.endReplaceableGroup();
        final SnapshotStateObserver snapshotStateObserver = (SnapshotStateObserver) rememberedValue3;
        composer.startReplaceableGroup(-492369756);
        ComposerKt.sourceInformation(composer, "C(remember):Composables.kt#9igjgp");
        if (composer.rememberedValue() == Composer.Companion.getEmpty()) {
            composer.updateRememberedValue(new RememberObserver() { // from class: androidx.constraintlayout.compose.MotionScope$motion$2$1$1
                @Override // androidx.compose.runtime.RememberObserver
                public void onAbandoned() {
                }

                @Override // androidx.compose.runtime.RememberObserver
                public void onForgotten() {
                    SnapshotStateObserver.this.stop();
                    SnapshotStateObserver.this.clear();
                }

                @Override // androidx.compose.runtime.RememberObserver
                public void onRemembered() {
                    SnapshotStateObserver.this.start();
                }
            });
        }
        composer.endReplaceableGroup();
        final Function1<MotionModifierScope, Unit> function1 = this.$motionDescription;
        snapshotStateObserver.observeReads(ComposablesKt.getCurrentRecomposeScope(composer, 0), new Function1<RecomposeScope, Unit>() { // from class: androidx.constraintlayout.compose.MotionScope$motion$2.2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(RecomposeScope recomposeScope) {
                invoke2(recomposeScope);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(RecomposeScope it) {
                Intrinsics.checkNotNullParameter(it, "it");
                it.invalidate();
            }
        }, new Function0<Unit>() { // from class: androidx.constraintlayout.compose.MotionScope$motion$2.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MotionModifierScope.this.reset$compose_release();
                function1.invoke(MotionModifierScope.this);
            }
        });
        composer.startReplaceableGroup(-492369756);
        ComposerKt.sourceInformation(composer, "C(remember):Composables.kt#9igjgp");
        Object rememberedValue4 = composer.rememberedValue();
        if (rememberedValue4 == Composer.Companion.getEmpty()) {
            rememberedValue4 = new TransitionImpl(motionModifierScope.getObject$compose_release(), new CorePixelDp() { // from class: androidx.constraintlayout.compose.MotionScope$motion$2$$ExternalSyntheticLambda0
                @Override // androidx.constraintlayout.core.state.CorePixelDp
                public final float toPixels(float f) {
                    float m5746invoke$lambda6$lambda5;
                    m5746invoke$lambda6$lambda5 = MotionScope$motion$2.m5746invoke$lambda6$lambda5(mo388toPx0680j_4, f);
                    return m5746invoke$lambda6$lambda5;
                }
            });
            composer.updateRememberedValue(rememberedValue4);
        }
        composer.endReplaceableGroup();
        TransitionImpl transitionImpl = (TransitionImpl) rememberedValue4;
        composer.startReplaceableGroup(-492369756);
        ComposerKt.sourceInformation(composer, "C(remember):Composables.kt#9igjgp");
        Object rememberedValue5 = composer.rememberedValue();
        Object obj = rememberedValue5;
        if (rememberedValue5 == Composer.Companion.getEmpty()) {
            androidx.constraintlayout.core.state.Transition transition = new androidx.constraintlayout.core.state.Transition();
            transitionImpl.applyAllTo(transition);
            Unit unit = Unit.INSTANCE;
            composer.updateRememberedValue(transition);
            obj = transition;
        }
        composer.endReplaceableGroup();
        final androidx.constraintlayout.core.state.Transition transition2 = (androidx.constraintlayout.core.state.Transition) obj;
        composer.startReplaceableGroup(-492369756);
        ComposerKt.sourceInformation(composer, "C(remember):Composables.kt#9igjgp");
        Object rememberedValue6 = composer.rememberedValue();
        Object obj2 = rememberedValue6;
        if (rememberedValue6 == Composer.Companion.getEmpty()) {
            ConstraintWidget constraintWidget = new ConstraintWidget();
            constraintWidget.stringId = String.valueOf(intValue);
            Unit unit2 = Unit.INSTANCE;
            composer.updateRememberedValue(constraintWidget);
            obj2 = constraintWidget;
        }
        composer.endReplaceableGroup();
        ConstraintWidget constraintWidget2 = (ConstraintWidget) obj2;
        composer.startReplaceableGroup(-492369756);
        ComposerKt.sourceInformation(composer, "C(remember):Composables.kt#9igjgp");
        Object rememberedValue7 = composer.rememberedValue();
        Object obj3 = rememberedValue7;
        if (rememberedValue7 == Composer.Companion.getEmpty()) {
            ConstraintWidget constraintWidget3 = new ConstraintWidget();
            constraintWidget3.stringId = String.valueOf(intValue);
            Unit unit3 = Unit.INSTANCE;
            composer.updateRememberedValue(constraintWidget3);
            obj3 = constraintWidget3;
        }
        composer.endReplaceableGroup();
        ConstraintWidget constraintWidget4 = (ConstraintWidget) obj3;
        composer.startReplaceableGroup(-492369756);
        ComposerKt.sourceInformation(composer, "C(remember):Composables.kt#9igjgp");
        Object rememberedValue8 = composer.rememberedValue();
        Object obj4 = rememberedValue8;
        if (rememberedValue8 == Composer.Companion.getEmpty()) {
            Transition.WidgetState widgetState = transition2.getWidgetState(String.valueOf(intValue), null, 0);
            widgetState.update(constraintWidget2, 0);
            widgetState.update(constraintWidget4, 1);
            Unit unit4 = Unit.INSTANCE;
            composer.updateRememberedValue(widgetState);
            obj4 = widgetState;
        }
        composer.endReplaceableGroup();
        Intrinsics.checkNotNullExpressionValue(obj4, "remember {\n            t…)\n            }\n        }");
        final Transition.WidgetState widgetState2 = (Transition.WidgetState) obj4;
        composer.startReplaceableGroup(-492369756);
        ComposerKt.sourceInformation(composer, "C(remember):Composables.kt#9igjgp");
        Object rememberedValue9 = composer.rememberedValue();
        if (rememberedValue9 == Composer.Companion.getEmpty()) {
            rememberedValue9 = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, null);
            composer.updateRememberedValue(rememberedValue9);
        }
        composer.endReplaceableGroup();
        final Animatable animatable = (Animatable) rememberedValue9;
        composer.startReplaceableGroup(-492369756);
        ComposerKt.sourceInformation(composer, "C(remember):Composables.kt#9igjgp");
        Object rememberedValue10 = composer.rememberedValue();
        if (rememberedValue10 == Composer.Companion.getEmpty()) {
            rememberedValue10 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(IntRect.Companion.getZero(), null, 2, null);
            composer.updateRememberedValue(rememberedValue10);
        }
        composer.endReplaceableGroup();
        final MutableState mutableState = (MutableState) rememberedValue10;
        composer.startReplaceableGroup(-492369756);
        ComposerKt.sourceInformation(composer, "C(remember):Composables.kt#9igjgp");
        Object rememberedValue11 = composer.rememberedValue();
        if (rememberedValue11 == Composer.Companion.getEmpty()) {
            rememberedValue11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(IntOffset.m5472boximpl(IntOffset.Companion.m5491getZeronOccac()), null, 2, null);
            composer.updateRememberedValue(rememberedValue11);
        }
        composer.endReplaceableGroup();
        final MutableState mutableState2 = (MutableState) rememberedValue11;
        composer.startReplaceableGroup(-492369756);
        ComposerKt.sourceInformation(composer, "C(remember):Composables.kt#9igjgp");
        Object rememberedValue12 = composer.rememberedValue();
        if (rememberedValue12 == Composer.Companion.getEmpty()) {
            rememberedValue12 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
            composer.updateRememberedValue(rememberedValue12);
        }
        composer.endReplaceableGroup();
        final MutableState mutableState3 = (MutableState) rememberedValue12;
        composer.startReplaceableGroup(-492369756);
        ComposerKt.sourceInformation(composer, "C(remember):Composables.kt#9igjgp");
        Object rememberedValue13 = composer.rememberedValue();
        if (rememberedValue13 == Composer.Companion.getEmpty()) {
            rememberedValue13 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
            composer.updateRememberedValue(rememberedValue13);
        }
        composer.endReplaceableGroup();
        final MutableState mutableState4 = (MutableState) rememberedValue13;
        composer.startReplaceableGroup(-492369756);
        ComposerKt.sourceInformation(composer, "C(remember):Composables.kt#9igjgp");
        Object rememberedValue14 = composer.rememberedValue();
        Object obj5 = rememberedValue14;
        if (rememberedValue14 == Composer.Companion.getEmpty()) {
            Ref ref = new Ref();
            ref.setValue(null);
            Unit unit5 = Unit.INSTANCE;
            composer.updateRememberedValue(ref);
            obj5 = ref;
        }
        composer.endReplaceableGroup();
        final Ref ref2 = (Ref) obj5;
        composer.startReplaceableGroup(-492369756);
        ComposerKt.sourceInformation(composer, "C(remember):Composables.kt#9igjgp");
        Object rememberedValue15 = composer.rememberedValue();
        Object obj6 = rememberedValue15;
        if (rememberedValue15 == Composer.Companion.getEmpty()) {
            Ref ref3 = new Ref();
            ref3.setValue(IntSize.m5515boximpl(IntSize.Companion.m5528getZeroYbymL2g()));
            Unit unit6 = Unit.INSTANCE;
            composer.updateRememberedValue(ref3);
            obj6 = ref3;
        }
        composer.endReplaceableGroup();
        final Ref ref4 = (Ref) obj6;
        composer.startReplaceableGroup(-492369756);
        ComposerKt.sourceInformation(composer, "C(remember):Composables.kt#9igjgp");
        Object rememberedValue16 = composer.rememberedValue();
        Object obj7 = rememberedValue16;
        if (rememberedValue16 == Composer.Companion.getEmpty()) {
            Ref ref5 = new Ref();
            ref5.setValue(null);
            Unit unit7 = Unit.INSTANCE;
            composer.updateRememberedValue(ref5);
            obj7 = ref5;
        }
        composer.endReplaceableGroup();
        final Ref ref6 = (Ref) obj7;
        EffectsKt.LaunchedEffect(Unit.INSTANCE, new AnonymousClass4(mutableState, this.this$0, transitionImpl, transition2, ref2, constraintWidget4, widgetState2, constraintWidget2, this.$ignoreAxisChanges, ref6, animatable, this.$animationSpec, null), composer, 64);
        MotionScope motionScope2 = this.this$0;
        Modifier intermediateLayout = motionScope2.intermediateLayout(motionScope2.onPlaced(composed, new Function2<LookaheadLayoutCoordinates, LookaheadLayoutCoordinates, Unit>() { // from class: androidx.constraintlayout.compose.MotionScope$motion$2.5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(LookaheadLayoutCoordinates lookaheadLayoutCoordinates, LookaheadLayoutCoordinates lookaheadLayoutCoordinates2) {
                invoke2(lookaheadLayoutCoordinates, lookaheadLayoutCoordinates2);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(LookaheadLayoutCoordinates lookaheadScopeCoordinates, LookaheadLayoutCoordinates layoutCoordinates) {
                Intrinsics.checkNotNullParameter(lookaheadScopeCoordinates, "lookaheadScopeCoordinates");
                Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
                ref4.setValue(IntSize.m5515boximpl(lookaheadScopeCoordinates.mo4327getSizeYbymL2g()));
                long j = lookaheadScopeCoordinates.mo4328localPositionOfR5De75A(layoutCoordinates, Offset.Companion.m2810getZeroF1C5BW0());
                long IntOffset = IntOffsetKt.IntOffset(MathKt.roundToInt(Offset.m2794getXimpl(j)), MathKt.roundToInt(Offset.m2795getYimpl(j)));
                UByte$$ExternalSyntheticBackport0.m();
                MotionScope$motion$2.m5743invoke$lambda24(mutableState3, IntOffset.m5472boximpl(IntOffsetKt.IntOffset(MathKt.roundToInt(Offset.m2794getXimpl(0L)), MathKt.roundToInt(Offset.m2795getYimpl(0L)))));
                MotionScope$motion$2.m5741invoke$lambda21(mutableState2, IntOffset);
                MutableState<IntRect> mutableState5 = mutableState;
                IntOffset m5742invoke$lambda23 = MotionScope$motion$2.m5742invoke$lambda23(mutableState3);
                Intrinsics.checkNotNull(m5742invoke$lambda23);
                long m5490unboximpl = m5742invoke$lambda23.m5490unboximpl();
                IntSize m5744invoke$lambda26 = MotionScope$motion$2.m5744invoke$lambda26(mutableState4);
                Intrinsics.checkNotNull(m5744invoke$lambda26);
                MotionScope$motion$2.invoke$commitLookAheadChanges(mutableState5, m5490unboximpl, m5744invoke$lambda26.m5527unboximpl());
            }
        }), new Function4<MeasureScope, Measurable, Constraints, IntSize, MeasureResult>() { // from class: androidx.constraintlayout.compose.MotionScope$motion$2.6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ MeasureResult invoke(MeasureScope measureScope, Measurable measurable, Constraints constraints, IntSize intSize) {
                return m5747invokeMx7yTv0(measureScope, measurable, constraints.m5313unboximpl(), intSize.m5527unboximpl());
            }

            /* renamed from: invoke-Mx7yTv0  reason: not valid java name */
            public final MeasureResult m5747invokeMx7yTv0(MeasureScope intermediateLayout2, Measurable measurable, long j, long j2) {
                int m5523getWidthimpl;
                int m5522getHeightimpl;
                Intrinsics.checkNotNullParameter(intermediateLayout2, "$this$intermediateLayout");
                Intrinsics.checkNotNullParameter(measurable, "measurable");
                MotionScope$motion$2.m5745invoke$lambda27(mutableState4, IntSize.m5515boximpl(j2));
                if (Intrinsics.areEqual(MotionScope$motion$2.m5738invoke$lambda17(mutableState), IntRect.Companion.getZero())) {
                    final Placeable mo4320measureBRTryo0 = measurable.mo4320measureBRTryo0(Constraints.Companion.m5315fixedJhjzzOo(IntSize.m5523getWidthimpl(j2), IntSize.m5522getHeightimpl(j2)));
                    int width = mo4320measureBRTryo0.getWidth();
                    int height = mo4320measureBRTryo0.getHeight();
                    final MutableState<IntOffset> mutableState5 = mutableState3;
                    final MutableState<IntOffset> mutableState6 = mutableState2;
                    return MeasureScope.CC.layout$default(intermediateLayout2, width, height, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.constraintlayout.compose.MotionScope.motion.2.6.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                            Placeable placeable = Placeable.this;
                            IntOffset m5742invoke$lambda23 = MotionScope$motion$2.m5742invoke$lambda23(mutableState5);
                            Intrinsics.checkNotNull(m5742invoke$lambda23);
                            long m5490unboximpl = m5742invoke$lambda23.m5490unboximpl();
                            long m5740invoke$lambda20 = MotionScope$motion$2.m5740invoke$lambda20(mutableState6);
                            Placeable.PlacementScope.m4379place70tqf50$default(layout, placeable, IntOffsetKt.IntOffset(IntOffset.m5481getXimpl(m5490unboximpl) - IntOffset.m5481getXimpl(m5740invoke$lambda20), IntOffset.m5482getYimpl(m5490unboximpl) - IntOffset.m5482getYimpl(m5740invoke$lambda20)), 0.0f, 2, null);
                        }
                    }, 4, null);
                }
                if (animatable.isRunning()) {
                    float abs = 1.0f - Math.abs(animatable.getValue().floatValue() - animatable.getTargetValue().floatValue());
                    Transition.WidgetState widgetState3 = widgetState2;
                    IntSize value = ref4.getValue();
                    Intrinsics.checkNotNull(value);
                    int m5523getWidthimpl2 = IntSize.m5523getWidthimpl(value.m5527unboximpl());
                    IntSize value2 = ref4.getValue();
                    Intrinsics.checkNotNull(value2);
                    widgetState3.interpolate(m5523getWidthimpl2, IntSize.m5522getHeightimpl(value2.m5527unboximpl()), abs, transition2);
                    m5523getWidthimpl = widgetState2.getFrame(2).width();
                    m5522getHeightimpl = widgetState2.getFrame(2).height();
                } else {
                    IntSize value3 = ref2.getValue();
                    m5523getWidthimpl = value3 != null ? IntSize.m5523getWidthimpl(value3.m5527unboximpl()) : MotionScope$motion$2.m5738invoke$lambda17(mutableState).getWidth();
                    IntSize value4 = ref2.getValue();
                    m5522getHeightimpl = value4 != null ? IntSize.m5522getHeightimpl(value4.m5527unboximpl()) : MotionScope$motion$2.m5738invoke$lambda17(mutableState).getHeight();
                }
                final Placeable mo4320measureBRTryo02 = measurable.mo4320measureBRTryo0(Constraints.Companion.m5315fixedJhjzzOo(m5523getWidthimpl, m5522getHeightimpl));
                int width2 = mo4320measureBRTryo02.getWidth();
                int height2 = mo4320measureBRTryo02.getHeight();
                final Animatable<Float, AnimationVector1D> animatable2 = animatable;
                final Transition.WidgetState widgetState4 = widgetState2;
                final Ref<IntOffset> ref7 = ref6;
                final MutableState<IntOffset> mutableState7 = mutableState2;
                return MeasureScope.CC.layout$default(intermediateLayout2, width2, height2, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.constraintlayout.compose.MotionScope.motion.2.6.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                        if (animatable2.isRunning()) {
                            Placeable placeable = mo4320measureBRTryo02;
                            WidgetFrame frame = widgetState4.getFrame(2);
                            Intrinsics.checkNotNullExpressionValue(frame, "widgetState.getFrame(2)");
                            ConstraintLayoutKt.m5665placeWithFrameTransformKtjjmr4(layout, placeable, frame, MotionScope$motion$2.m5740invoke$lambda20(mutableState7));
                            return;
                        }
                        IntOffset value5 = ref7.getValue();
                        long m5490unboximpl = value5 != null ? value5.m5490unboximpl() : IntOffset.Companion.m5491getZeronOccac();
                        long m5740invoke$lambda20 = MotionScope$motion$2.m5740invoke$lambda20(mutableState7);
                        long IntOffset = IntOffsetKt.IntOffset(IntOffset.m5481getXimpl(m5490unboximpl) - IntOffset.m5481getXimpl(m5740invoke$lambda20), IntOffset.m5482getYimpl(m5490unboximpl) - IntOffset.m5482getYimpl(m5740invoke$lambda20));
                        Placeable.PlacementScope.place$default(layout, mo4320measureBRTryo02, IntOffset.m5473component1impl(IntOffset), IntOffset.m5474component2impl(IntOffset), 0.0f, 4, null);
                    }
                }, 4, null);
            }
        });
        composer.endReplaceableGroup();
        return intermediateLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: invoke$lambda-17  reason: not valid java name */
    public static final IntRect m5738invoke$lambda17(MutableState<IntRect> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$commitLookAheadChanges(MutableState<IntRect> mutableState, long j, long j2) {
        mutableState.setValue(IntRectKt.m5513IntRectVbeCjmY(j, j2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: invoke$lambda-20  reason: not valid java name */
    public static final long m5740invoke$lambda20(MutableState<IntOffset> mutableState) {
        return mutableState.getValue().m5490unboximpl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: invoke$lambda-21  reason: not valid java name */
    public static final void m5741invoke$lambda21(MutableState<IntOffset> mutableState, long j) {
        mutableState.setValue(IntOffset.m5472boximpl(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: invoke$lambda-23  reason: not valid java name */
    public static final IntOffset m5742invoke$lambda23(MutableState<IntOffset> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: invoke$lambda-26  reason: not valid java name */
    public static final IntSize m5744invoke$lambda26(MutableState<IntSize> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: invoke$lambda-24  reason: not valid java name */
    public static final void m5743invoke$lambda24(MutableState<IntOffset> mutableState, IntOffset intOffset) {
        mutableState.setValue(intOffset);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: invoke$lambda-27  reason: not valid java name */
    public static final void m5745invoke$lambda27(MutableState<IntSize> mutableState, IntSize intSize) {
        mutableState.setValue(intSize);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Motion.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "androidx.constraintlayout.compose.MotionScope$motion$2$4", f = "Motion.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.constraintlayout.compose.MotionScope$motion$2$4  reason: invalid class name */
    /* loaded from: classes3.dex */
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AnimationSpec<Float> $animationSpec;
        final /* synthetic */ ConstraintWidget $endWidget;
        final /* synthetic */ boolean $ignoreAxisChanges;
        final /* synthetic */ Ref<IntOffset> $lastPosition;
        final /* synthetic */ Ref<IntSize> $lastSize;
        final /* synthetic */ Animatable<Float, AnimationVector1D> $progressAnimation;
        final /* synthetic */ ConstraintWidget $startWidget;
        final /* synthetic */ MutableState<IntRect> $targetBounds$delegate;
        final /* synthetic */ TransitionImpl $transitionImpl;
        final /* synthetic */ androidx.constraintlayout.core.state.Transition $transitionState;
        final /* synthetic */ Transition.WidgetState $widgetState;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ MotionScope this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(MutableState<IntRect> mutableState, MotionScope motionScope, TransitionImpl transitionImpl, androidx.constraintlayout.core.state.Transition transition, Ref<IntSize> ref, ConstraintWidget constraintWidget, Transition.WidgetState widgetState, ConstraintWidget constraintWidget2, boolean z, Ref<IntOffset> ref2, Animatable<Float, AnimationVector1D> animatable, AnimationSpec<Float> animationSpec, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$targetBounds$delegate = mutableState;
            this.this$0 = motionScope;
            this.$transitionImpl = transitionImpl;
            this.$transitionState = transition;
            this.$lastSize = ref;
            this.$endWidget = constraintWidget;
            this.$widgetState = widgetState;
            this.$startWidget = constraintWidget2;
            this.$ignoreAxisChanges = z;
            this.$lastPosition = ref2;
            this.$progressAnimation = animatable;
            this.$animationSpec = animationSpec;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.$targetBounds$delegate, this.this$0, this.$transitionImpl, this.$transitionState, this.$lastSize, this.$endWidget, this.$widgetState, this.$startWidget, this.$ignoreAxisChanges, this.$lastPosition, this.$progressAnimation, this.$animationSpec, continuation);
            anonymousClass4.L$0 = obj;
            return anonymousClass4;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: Motion.kt */
        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        @DebugMetadata(c = "androidx.constraintlayout.compose.MotionScope$motion$2$4$1", f = "Motion.kt", i = {}, l = {252}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: androidx.constraintlayout.compose.MotionScope$motion$2$4$1  reason: invalid class name */
        /* loaded from: classes3.dex */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ AnimationSpec<Float> $animationSpec;
            final /* synthetic */ ConstraintWidget $endWidget;
            final /* synthetic */ boolean $ignoreAxisChanges;
            final /* synthetic */ Ref<IntOffset> $lastPosition;
            final /* synthetic */ Ref<IntSize> $lastSize;
            final /* synthetic */ Animatable<Float, AnimationVector1D> $progressAnimation;
            final /* synthetic */ ConstraintWidget $startWidget;
            final /* synthetic */ MutableState<IntRect> $targetBounds$delegate;
            final /* synthetic */ TransitionImpl $transitionImpl;
            final /* synthetic */ androidx.constraintlayout.core.state.Transition $transitionState;
            final /* synthetic */ Transition.WidgetState $widgetState;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ MotionScope this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(MutableState<IntRect> mutableState, MotionScope motionScope, TransitionImpl transitionImpl, androidx.constraintlayout.core.state.Transition transition, Ref<IntSize> ref, ConstraintWidget constraintWidget, Transition.WidgetState widgetState, ConstraintWidget constraintWidget2, boolean z, Ref<IntOffset> ref2, Animatable<Float, AnimationVector1D> animatable, AnimationSpec<Float> animationSpec, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$targetBounds$delegate = mutableState;
                this.this$0 = motionScope;
                this.$transitionImpl = transitionImpl;
                this.$transitionState = transition;
                this.$lastSize = ref;
                this.$endWidget = constraintWidget;
                this.$widgetState = widgetState;
                this.$startWidget = constraintWidget2;
                this.$ignoreAxisChanges = z;
                this.$lastPosition = ref2;
                this.$progressAnimation = animatable;
                this.$animationSpec = animationSpec;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$targetBounds$delegate, this.this$0, this.$transitionImpl, this.$transitionState, this.$lastSize, this.$endWidget, this.$widgetState, this.$startWidget, this.$ignoreAxisChanges, this.$lastPosition, this.$progressAnimation, this.$animationSpec, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                    final MutableState<IntRect> mutableState = this.$targetBounds$delegate;
                    Flow snapshotFlow = SnapshotStateKt.snapshotFlow(new Function0<IntRect>() { // from class: androidx.constraintlayout.compose.MotionScope.motion.2.4.1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final IntRect invoke() {
                            return MotionScope$motion$2.m5738invoke$lambda17(mutableState);
                        }
                    });
                    final MotionScope motionScope = this.this$0;
                    final TransitionImpl transitionImpl = this.$transitionImpl;
                    final androidx.constraintlayout.core.state.Transition transition = this.$transitionState;
                    final Ref<IntSize> ref = this.$lastSize;
                    final ConstraintWidget constraintWidget = this.$endWidget;
                    final Transition.WidgetState widgetState = this.$widgetState;
                    final ConstraintWidget constraintWidget2 = this.$startWidget;
                    final boolean z = this.$ignoreAxisChanges;
                    final Ref<IntOffset> ref2 = this.$lastPosition;
                    final Animatable<Float, AnimationVector1D> animatable = this.$progressAnimation;
                    final AnimationSpec<Float> animationSpec = this.$animationSpec;
                    this.label = 1;
                    if (snapshotFlow.collect(new FlowCollector<IntRect>() { // from class: androidx.constraintlayout.compose.MotionScope.motion.2.4.1.2
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(IntRect intRect, Continuation continuation) {
                            return emit2(intRect, (Continuation<? super Unit>) continuation);
                        }

                        /* renamed from: emit  reason: avoid collision after fix types in other method */
                        public final Object emit2(IntRect intRect, Continuation<? super Unit> continuation) {
                            int i2;
                            int i3;
                            boolean z2;
                            int i4;
                            if (!Intrinsics.areEqual(intRect, IntRect.Companion.getZero())) {
                                i2 = MotionScope.this.nextId;
                                i3 = MotionScope.this.lastId;
                                if (i2 != i3) {
                                    MotionScope motionScope2 = MotionScope.this;
                                    i4 = motionScope2.nextId;
                                    motionScope2.lastId = i4;
                                    transitionImpl.applyAllTo(transition);
                                }
                                if (ref.getValue() != null) {
                                    MotionScope.this.applyBounds(constraintWidget, intRect);
                                    widgetState.update(constraintWidget2, 0);
                                    widgetState.update(constraintWidget, 1);
                                    long m5509getTopLeftnOccac = intRect.m5509getTopLeftnOccac();
                                    if (z) {
                                        IntOffset value = ref2.getValue();
                                        Intrinsics.checkNotNull(value);
                                        long m5490unboximpl = value.m5490unboximpl();
                                        long IntOffset = IntOffsetKt.IntOffset(IntOffset.m5481getXimpl(m5509getTopLeftnOccac) - IntOffset.m5481getXimpl(m5490unboximpl), IntOffset.m5482getYimpl(m5509getTopLeftnOccac) - IntOffset.m5482getYimpl(m5490unboximpl));
                                        z2 = (IntOffset.m5481getXimpl(IntOffset) != 0) ^ (IntOffset.m5482getYimpl(IntOffset) != 0);
                                    } else {
                                        z2 = false;
                                    }
                                    if (!z2) {
                                        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new MotionScope$motion$2$4$1$2$emit$2(animatable, animatable.getTargetValue().floatValue() == 1.0f ? 0.0f : 1.0f, animationSpec, null), 3, null);
                                    }
                                }
                                ref.setValue(IntSize.m5515boximpl(intRect.m5507getSizeYbymL2g()));
                                ref2.setValue(IntOffset.m5472boximpl(intRect.m5509getTopLeftnOccac()));
                            }
                            MotionScope.this.applyBounds(constraintWidget2, intRect);
                            return Unit.INSTANCE;
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                } else {
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                BuildersKt__Builders_commonKt.launch$default((CoroutineScope) this.L$0, null, null, new AnonymousClass1(this.$targetBounds$delegate, this.this$0, this.$transitionImpl, this.$transitionState, this.$lastSize, this.$endWidget, this.$widgetState, this.$startWidget, this.$ignoreAxisChanges, this.$lastPosition, this.$progressAnimation, this.$animationSpec, null), 3, null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
