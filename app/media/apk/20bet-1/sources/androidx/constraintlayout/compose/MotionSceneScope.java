package androidx.constraintlayout.compose;

import androidx.compose.ui.graphics.ColorKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.core.state.CorePixelDp;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: MotionSceneScope.kt */
@ExperimentalMotionApi
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0017\u001a\u00020\bJ\u001a\u0010\u0018\u001a\u00020\u00192\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001a\u001a\u00020\u0011J7\u0010\u0017\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00152\u0017\u0010\u001c\u001a\u0013\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00190\u001d¢\u0006\u0002\b\u001fJ\u000e\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0001J1\u0010#\u001a\u00020\u00192\u0006\u0010$\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\u00152\u0019\b\u0002\u0010&\u001a\u0013\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u00190\u001d¢\u0006\u0002\b\u001fJ\b\u0010(\u001a\u00020\u0007H\u0002J\r\u0010)\u001a\u00020\u0019H\u0000¢\u0006\u0002\b*J;\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00072\u0006\u0010$\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\u00152\u0017\u0010&\u001a\u0013\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u00190\u001d¢\u0006\u0002\b\u001fJ'\u0010+\u001a\u00020\u0019*\u00020,2\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010-\u001a\u00020.ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b/\u00100J\u001a\u00101\u001a\u00020\u0019*\u00020,2\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010-\u001a\u000202R6\u0010\u0005\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b`\tX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R6\u0010\u0010\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00110\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0011`\tX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\r\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u00063"}, d2 = {"Landroidx/constraintlayout/compose/MotionSceneScope;", "", "dpToPixel", "Landroidx/constraintlayout/core/state/CorePixelDp;", "(Landroidx/constraintlayout/core/state/CorePixelDp;)V", "constraintSetsByName", "Ljava/util/HashMap;", "", "Landroidx/constraintlayout/compose/ConstraintSet;", "Lkotlin/collections/HashMap;", "getConstraintSetsByName$compose_release", "()Ljava/util/HashMap;", "setConstraintSetsByName$compose_release", "(Ljava/util/HashMap;)V", "generatedCount", "", "transitionsByName", "Landroidx/constraintlayout/compose/Transition;", "getTransitionsByName$compose_release", "setTransitionsByName$compose_release", "addConstraintSet", "Landroidx/constraintlayout/compose/ConstraintSetRef;", "name", "constraintSet", "addTransition", "", "transition", "extendConstraintSet", "constraintSetContent", "Lkotlin/Function1;", "Landroidx/constraintlayout/compose/ConstraintSetScope;", "Lkotlin/ExtensionFunctionType;", "createRefFor", "Landroidx/constraintlayout/compose/ConstrainedLayoutReference;", "id", "defaultTransition", "from", TypedValues.TransitionType.S_TO, "transitionContent", "Landroidx/constraintlayout/compose/TransitionScope;", "nextName", "reset", "reset$compose_release", "customColor", "Landroidx/constraintlayout/compose/ConstrainScope;", "value", "Landroidx/compose/ui/graphics/Color;", "customColor-mxwnekA", "(Landroidx/constraintlayout/compose/ConstrainScope;Ljava/lang/String;J)V", "customFloat", "", "compose_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
/* loaded from: classes3.dex */
public final class MotionSceneScope {
    public static final int $stable = 8;
    private HashMap<String, ConstraintSet> constraintSetsByName;
    private final CorePixelDp dpToPixel;
    private int generatedCount;
    private HashMap<String, Transition> transitionsByName;

    public MotionSceneScope(CorePixelDp dpToPixel) {
        Intrinsics.checkNotNullParameter(dpToPixel, "dpToPixel");
        this.dpToPixel = dpToPixel;
        this.constraintSetsByName = new HashMap<>();
        this.transitionsByName = new HashMap<>();
    }

    private final String nextName() {
        StringBuilder sb = new StringBuilder("androidx.constraintlayout");
        int i = this.generatedCount;
        this.generatedCount = i + 1;
        sb.append(i);
        return sb.toString();
    }

    public final HashMap<String, ConstraintSet> getConstraintSetsByName$compose_release() {
        return this.constraintSetsByName;
    }

    public final void setConstraintSetsByName$compose_release(HashMap<String, ConstraintSet> hashMap) {
        Intrinsics.checkNotNullParameter(hashMap, "<set-?>");
        this.constraintSetsByName = hashMap;
    }

    public final HashMap<String, Transition> getTransitionsByName$compose_release() {
        return this.transitionsByName;
    }

    public final void setTransitionsByName$compose_release(HashMap<String, Transition> hashMap) {
        Intrinsics.checkNotNullParameter(hashMap, "<set-?>");
        this.transitionsByName = hashMap;
    }

    public final void reset$compose_release() {
        this.generatedCount = 0;
        this.constraintSetsByName.clear();
        this.transitionsByName.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void defaultTransition$default(MotionSceneScope motionSceneScope, ConstraintSetRef constraintSetRef, ConstraintSetRef constraintSetRef2, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = new Function1<TransitionScope, Unit>() { // from class: androidx.constraintlayout.compose.MotionSceneScope$defaultTransition$1
                /* renamed from: invoke  reason: avoid collision after fix types in other method */
                public final void invoke2(TransitionScope transitionScope) {
                    Intrinsics.checkNotNullParameter(transitionScope, "$this$null");
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(TransitionScope transitionScope) {
                    invoke2(transitionScope);
                    return Unit.INSTANCE;
                }
            };
        }
        motionSceneScope.defaultTransition(constraintSetRef, constraintSetRef2, function1);
    }

    public final void defaultTransition(ConstraintSetRef from, ConstraintSetRef to, Function1<? super TransitionScope, Unit> transitionContent) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(transitionContent, "transitionContent");
        transition("default", from, to, transitionContent);
    }

    public static /* synthetic */ ConstraintSetRef constraintSet$default(MotionSceneScope motionSceneScope, String str, ConstraintSetRef constraintSetRef, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            constraintSetRef = null;
        }
        return motionSceneScope.constraintSet(str, constraintSetRef, function1);
    }

    public final ConstraintSetRef constraintSet(String str, ConstraintSetRef constraintSetRef, Function1<? super ConstraintSetScope, Unit> constraintSetContent) {
        Intrinsics.checkNotNullParameter(constraintSetContent, "constraintSetContent");
        return addConstraintSet(str, new DslConstraintSet(constraintSetContent, constraintSetRef != null ? this.constraintSetsByName.get(constraintSetRef.getName$compose_release()) : null));
    }

    public static /* synthetic */ void transition$default(MotionSceneScope motionSceneScope, String str, ConstraintSetRef constraintSetRef, ConstraintSetRef constraintSetRef2, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        motionSceneScope.transition(str, constraintSetRef, constraintSetRef2, function1);
    }

    public final void transition(String str, ConstraintSetRef from, ConstraintSetRef to, Function1<? super TransitionScope, Unit> transitionContent) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(transitionContent, "transitionContent");
        if (str == null) {
            str = nextName();
        }
        TransitionScope transitionScope = new TransitionScope(from.getName$compose_release(), to.getName$compose_release());
        transitionContent.invoke(transitionScope);
        this.transitionsByName.put(str, new TransitionImpl(transitionScope.getObject$compose_release(), this.dpToPixel));
    }

    public static /* synthetic */ ConstraintSetRef addConstraintSet$default(MotionSceneScope motionSceneScope, String str, ConstraintSet constraintSet, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return motionSceneScope.addConstraintSet(str, constraintSet);
    }

    public final ConstraintSetRef addConstraintSet(String str, ConstraintSet constraintSet) {
        Intrinsics.checkNotNullParameter(constraintSet, "constraintSet");
        if (str == null) {
            str = nextName();
        }
        this.constraintSetsByName.put(str, constraintSet);
        return new ConstraintSetRef(str);
    }

    public static /* synthetic */ void addTransition$default(MotionSceneScope motionSceneScope, String str, Transition transition, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        motionSceneScope.addTransition(str, transition);
    }

    public final void addTransition(String str, Transition transition) {
        Intrinsics.checkNotNullParameter(transition, "transition");
        if (str == null) {
            str = nextName();
        }
        this.transitionsByName.put(str, transition);
    }

    public final ConstrainedLayoutReference createRefFor(Object id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new ConstrainedLayoutReference(id);
    }

    public final void customFloat(final ConstrainScope constrainScope, final String name, final float f) {
        Intrinsics.checkNotNullParameter(constrainScope, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        constrainScope.getTasks$compose_release().add(new Function1<State, Unit>() { // from class: androidx.constraintlayout.compose.MotionSceneScope$customFloat$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(State state) {
                invoke2(state);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(State state) {
                Intrinsics.checkNotNullParameter(state, "state");
                state.constraints(ConstrainScope.this.getId$compose_release()).addCustomFloat(name, f);
            }
        });
    }

    /* renamed from: customColor-mxwnekA  reason: not valid java name */
    public final void m5727customColormxwnekA(final ConstrainScope customColor, final String name, final long j) {
        Intrinsics.checkNotNullParameter(customColor, "$this$customColor");
        Intrinsics.checkNotNullParameter(name, "name");
        customColor.getTasks$compose_release().add(new Function1<State, Unit>() { // from class: androidx.constraintlayout.compose.MotionSceneScope$customColor$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(State state) {
                invoke2(state);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(State state) {
                Intrinsics.checkNotNullParameter(state, "state");
                state.constraints(ConstrainScope.this.getId$compose_release()).addCustomColor(name, ColorKt.m3120toArgb8_81llA(j));
            }
        });
    }
}
