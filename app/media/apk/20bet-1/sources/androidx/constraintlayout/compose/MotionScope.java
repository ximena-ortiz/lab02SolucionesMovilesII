package androidx.constraintlayout.compose;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LookaheadLayoutCoordinates;
import androidx.compose.ui.layout.LookaheadLayoutScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.IntSize;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: Motion.kt */
@ExperimentalMotionApi
@MotionDslScope
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003J\u0014\u0010\u0007\u001a\u00020\b*\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002JB\u0010\f\u001a\u00020\b*3\u0012/\u0012-\u0012\u0004\u0012\u00020\u0000\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\b0\u000e¢\u0006\u0002\b\u0012¢\u0006\u0002\b\u00130\rH\u0007¢\u0006\u0002\u0010\u0014Jh\u0010\u0015\u001a\u00020\u0016*\u00020\u00162V\u0010\u0017\u001aR\u0012\u0004\u0012\u00020\u0019\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u001d\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020 0\u0018¢\u0006\u0002\b\u0013H\u0096\u0001ø\u0001\u0000J?\u0010!\u001a\u00020\u0016*\u00020\u00162\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#2\b\b\u0002\u0010%\u001a\u00020&2\u0019\b\u0002\u0010'\u001a\u0013\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\b0(¢\u0006\u0002\b\u0013JE\u0010*\u001a\u00020\u0016*\u00020\u001626\u0010*\u001a2\u0012\u0013\u0012\u00110+¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(,\u0012\u0013\u0012\u00110+¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(-\u0012\u0004\u0012\u00020\b0\u000eH\u0096\u0001R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006."}, d2 = {"Landroidx/constraintlayout/compose/MotionScope;", "Landroidx/compose/ui/layout/LookaheadLayoutScope;", "lookaheadLayoutScope", "(Landroidx/compose/ui/layout/LookaheadLayoutScope;)V", "lastId", "", "nextId", "applyBounds", "", "Landroidx/constraintlayout/core/widgets/ConstraintWidget;", "rect", "Landroidx/compose/ui/unit/IntRect;", "emit", "", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", FirebaseAnalytics.Param.INDEX, "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Ljava/util/List;Landroidx/compose/runtime/Composer;I)V", "intermediateLayout", "Landroidx/compose/ui/Modifier;", "measure", "Lkotlin/Function4;", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "measurable", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Landroidx/compose/ui/unit/IntSize;", "lookaheadSize", "Landroidx/compose/ui/layout/MeasureResult;", "motion", "animationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "", "ignoreAxisChanges", "", "motionDescription", "Lkotlin/Function1;", "Landroidx/constraintlayout/compose/MotionModifierScope;", "onPlaced", "Landroidx/compose/ui/layout/LookaheadLayoutCoordinates;", "lookaheadScopeCoordinates", "layoutCoordinates", "compose_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
/* loaded from: classes3.dex */
public final class MotionScope implements LookaheadLayoutScope {
    public static final int $stable = 8;
    private final /* synthetic */ LookaheadLayoutScope $$delegate_0;
    private int lastId;
    private int nextId;

    public Modifier intermediateLayout(Modifier modifier, Function4<? super MeasureScope, ? super Measurable, ? super Constraints, ? super IntSize, ? extends MeasureResult> measure) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(measure, "measure");
        return this.$$delegate_0.intermediateLayout(modifier, measure);
    }

    @Override // androidx.compose.ui.layout.LookaheadLayoutScope
    public Modifier onPlaced(Modifier modifier, Function2<? super LookaheadLayoutCoordinates, ? super LookaheadLayoutCoordinates, Unit> onPlaced) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(onPlaced, "onPlaced");
        return this.$$delegate_0.onPlaced(modifier, onPlaced);
    }

    public MotionScope(LookaheadLayoutScope lookaheadLayoutScope) {
        Intrinsics.checkNotNullParameter(lookaheadLayoutScope, "lookaheadLayoutScope");
        this.$$delegate_0 = lookaheadLayoutScope;
        this.nextId = 1000;
        this.lastId = 1000;
    }

    public final void emit(final List<? extends Function4<? super MotionScope, ? super Integer, ? super Composer, ? super Integer, Unit>> list, Composer composer, final int i) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Composer startRestartGroup = composer.startRestartGroup(1945635083);
        ComposerKt.sourceInformation(startRestartGroup, "C(emit)");
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ((Function4) obj).invoke(this, Integer.valueOf(i2), startRestartGroup, 8);
            i2 = i3;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
            return;
        }
        endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionScope$emit$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                invoke(composer2, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer2, int i4) {
                MotionScope.this.emit(list, composer2, i | 1);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Modifier motion$default(MotionScope motionScope, Modifier modifier, AnimationSpec animationSpec, boolean z, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            animationSpec = AnimationSpecKt.spring$default(0.0f, 0.0f, null, 7, null);
        }
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            function1 = new Function1<MotionModifierScope, Unit>() { // from class: androidx.constraintlayout.compose.MotionScope$motion$1
                /* renamed from: invoke  reason: avoid collision after fix types in other method */
                public final void invoke2(MotionModifierScope motionModifierScope) {
                    Intrinsics.checkNotNullParameter(motionModifierScope, "$this$null");
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(MotionModifierScope motionModifierScope) {
                    invoke2(motionModifierScope);
                    return Unit.INSTANCE;
                }
            };
        }
        return motionScope.motion(modifier, animationSpec, z, function1);
    }

    public final Modifier motion(Modifier modifier, AnimationSpec<Float> animationSpec, boolean z, Function1<? super MotionModifierScope, Unit> motionDescription) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(animationSpec, "animationSpec");
        Intrinsics.checkNotNullParameter(motionDescription, "motionDescription");
        return ComposedModifierKt.composed$default(modifier, null, new MotionScope$motion$2(this, motionDescription, z, animationSpec), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyBounds(ConstraintWidget constraintWidget, IntRect intRect) {
        long m5509getTopLeftnOccac = intRect.m5509getTopLeftnOccac();
        constraintWidget.setX(IntOffset.m5481getXimpl(m5509getTopLeftnOccac));
        constraintWidget.setY(IntOffset.m5482getYimpl(m5509getTopLeftnOccac));
        constraintWidget.setWidth(intRect.getWidth());
        constraintWidget.setHeight(intRect.getHeight());
    }
}
