package androidx.compose.compiler.plugins.kotlin.inference;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.NotificationCompat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
/* compiled from: ApplierInferencer.kt */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003BC\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u000b¢\u0006\u0002\u0010\fJC\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00028\u00012,\u0010\u001a\u001a(\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0015\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001d\u0012\u0004\u0012\u00020\u001f0\u001bH\u0002¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\"2\u0006\u0010\u0019\u001a\u00028\u0001¢\u0006\u0002\u0010#J)\u0010$\u001a\u00020\u00122\u0006\u0010%\u001a\u00028\u00012\u0006\u0010&\u001a\u00028\u00012\f\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00010(¢\u0006\u0002\u0010)J\u001b\u0010*\u001a\u00020\u00122\u0006\u0010+\u001a\u00028\u00012\u0006\u0010,\u001a\u00028\u0001¢\u0006\u0002\u0010-J$\u0010.\u001a\u00020\u001e*\u00020\"2\u0006\u0010/\u001a\u00020\u001c2\u000e\b\u0002\u00100\u001a\b\u0012\u0004\u0012\u00020\u00150\u0010H\u0002J\u001b\u00101\u001a\u000202*\u00028\u00012\b\b\u0002\u0010/\u001a\u00020\u001cH\u0002¢\u0006\u0002\u00103J+\u00104\u001a\u00020\u0012*\u00020\u001c2\b\u0010%\u001a\u0004\u0018\u00018\u00012\u0006\u00105\u001a\u00020\u001e2\u0006\u00106\u001a\u00020\u001eH\u0002¢\u0006\u0002\u00107R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0013\u001a\u00020\u0014*\u00020\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u00068"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/inference/ApplierInferencer;", "Type", "Node", "", "typeAdapter", "Landroidx/compose/compiler/plugins/kotlin/inference/TypeAdapter;", "nodeAdapter", "Landroidx/compose/compiler/plugins/kotlin/inference/NodeAdapter;", "lazySchemeStorage", "Landroidx/compose/compiler/plugins/kotlin/inference/LazySchemeStorage;", "errorReporter", "Landroidx/compose/compiler/plugins/kotlin/inference/ErrorReporter;", "(Landroidx/compose/compiler/plugins/kotlin/inference/TypeAdapter;Landroidx/compose/compiler/plugins/kotlin/inference/NodeAdapter;Landroidx/compose/compiler/plugins/kotlin/inference/LazySchemeStorage;Landroidx/compose/compiler/plugins/kotlin/inference/ErrorReporter;)V", "inProgress", "", "pending", "", "Lkotlin/Function0;", "", "safeToken", "", "Landroidx/compose/compiler/plugins/kotlin/inference/Binding;", "getSafeToken", "(Landroidx/compose/compiler/plugins/kotlin/inference/Binding;)Ljava/lang/String;", "restartable", "node", "block", "Lkotlin/Function3;", "Landroidx/compose/compiler/plugins/kotlin/inference/Bindings;", "Lkotlin/Function1;", "Landroidx/compose/compiler/plugins/kotlin/inference/CallBindings;", "", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)Z", "toFinalScheme", "Landroidx/compose/compiler/plugins/kotlin/inference/Scheme;", "(Ljava/lang/Object;)Landroidx/compose/compiler/plugins/kotlin/inference/Scheme;", "visitCall", NotificationCompat.CATEGORY_CALL, TypedValues.AttributesType.S_TARGET, "arguments", "", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/List;)Z", "visitVariable", "variable", "initializer", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "toCallBindings", "bindings", "context", "toLazyScheme", "Landroidx/compose/compiler/plugins/kotlin/inference/LazyScheme;", "(Ljava/lang/Object;Landroidx/compose/compiler/plugins/kotlin/inference/Bindings;)Landroidx/compose/compiler/plugins/kotlin/inference/LazyScheme;", "unify", "a", "b", "(Landroidx/compose/compiler/plugins/kotlin/inference/Bindings;Ljava/lang/Object;Landroidx/compose/compiler/plugins/kotlin/inference/CallBindings;Landroidx/compose/compiler/plugins/kotlin/inference/CallBindings;)Z", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ApplierInferencer<Type, Node> {
    private final ErrorReporter<Node> errorReporter;
    private final LazySchemeStorage<Node> lazySchemeStorage;
    private final NodeAdapter<Type, Node> nodeAdapter;
    private final TypeAdapter<Type> typeAdapter;
    private final Set<Node> inProgress = new LinkedHashSet();
    private final List<Function0<Boolean>> pending = new ArrayList();

    /* compiled from: ApplierInferencer.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NodeKind.values().length];
            try {
                iArr[NodeKind.ParameterReference.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NodeKind.Lambda.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NodeKind.Variable.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[NodeKind.Expression.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[NodeKind.Function.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ApplierInferencer(TypeAdapter<Type> typeAdapter, NodeAdapter<Type, Node> nodeAdapter, LazySchemeStorage<Node> lazySchemeStorage, ErrorReporter<Node> errorReporter) {
        this.typeAdapter = typeAdapter;
        this.nodeAdapter = nodeAdapter;
        this.lazySchemeStorage = lazySchemeStorage;
        this.errorReporter = errorReporter;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ LazyScheme toLazyScheme$default(ApplierInferencer applierInferencer, Object obj, Bindings bindings, int i, Object obj2) {
        if ((i & 1) != 0) {
            bindings = new Bindings();
        }
        return applierInferencer.toLazyScheme(obj, bindings);
    }

    private final LazyScheme toLazyScheme(Node node, Bindings bindings) {
        LazySchemeStorage<Node> lazySchemeStorage = this.lazySchemeStorage;
        LazyScheme lazyScheme = lazySchemeStorage.getLazyScheme(node);
        if (lazyScheme == null) {
            Node referencedContainerOf = this.nodeAdapter.referencedContainerOf(node);
            if (referencedContainerOf != null) {
                LazySchemeStorage<Node> lazySchemeStorage2 = this.lazySchemeStorage;
                LazyScheme lazyScheme2 = lazySchemeStorage2.getLazyScheme(referencedContainerOf);
                if (lazyScheme2 == null) {
                    lazyScheme2 = toLazyScheme$lambda$2$declaredSchemeOf(this, bindings, referencedContainerOf);
                    lazySchemeStorage2.storeLazyScheme(referencedContainerOf, lazyScheme2);
                }
                lazyScheme = lazyScheme2;
            } else {
                lazyScheme = toLazyScheme$lambda$2$declaredSchemeOf(this, bindings, node);
            }
            lazySchemeStorage.storeLazyScheme(node, lazyScheme);
        }
        return lazyScheme;
    }

    private static final <Node, Type> LazyScheme toLazyScheme$lambda$2$declaredSchemeOf(final ApplierInferencer<Type, Node> applierInferencer, Bindings bindings, Node node) {
        final Type typeOf = ((ApplierInferencer) applierInferencer).nodeAdapter.typeOf(node);
        if (typeOf == null) {
            return LazyScheme.Companion.open();
        }
        final LazyScheme lazyScheme = new LazyScheme(((ApplierInferencer) applierInferencer).typeAdapter.declaredSchemaOf(typeOf), null, bindings, 2, null);
        if (((ApplierInferencer) applierInferencer).typeAdapter.currentInferredSchemeOf(typeOf) != null) {
            lazyScheme.onChange(new Function0<Unit>(applierInferencer) { // from class: androidx.compose.compiler.plugins.kotlin.inference.ApplierInferencer$toLazyScheme$1$declaredSchemeOf$1$1
                final /* synthetic */ ApplierInferencer<Type, Node> this$0;

                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                    this.this$0 = applierInferencer;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke  reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    TypeAdapter typeAdapter;
                    TypeAdapter typeAdapter2;
                    typeAdapter = ((ApplierInferencer) this.this$0).typeAdapter;
                    Scheme currentInferredSchemeOf = typeAdapter.currentInferredSchemeOf(typeOf);
                    Scheme scheme = lazyScheme.toScheme();
                    if (Intrinsics.areEqual(scheme, currentInferredSchemeOf)) {
                        return;
                    }
                    typeAdapter2 = ((ApplierInferencer) this.this$0).typeAdapter;
                    typeAdapter2.updatedInferredScheme(typeOf, scheme);
                }
            });
        }
        return lazyScheme;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ CallBindings toCallBindings$default(ApplierInferencer applierInferencer, Scheme scheme, Bindings bindings, List list, int i, Object obj) {
        if ((i & 2) != 0) {
            list = new ArrayList();
        }
        return applierInferencer.toCallBindings(scheme, bindings, list);
    }

    private final CallBindings toCallBindings(Scheme scheme, Bindings bindings, List<Binding> list) {
        Binding binding$compiler_hosted = scheme.getTarget().toBinding$compiler_hosted(bindings, list);
        List<Scheme> parameters = scheme.getParameters();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(parameters, 10));
        for (Scheme scheme2 : parameters) {
            arrayList.add(toCallBindings(scheme2, bindings, list));
        }
        ArrayList arrayList2 = arrayList;
        Scheme result = scheme.getResult();
        return new CallBindings(binding$compiler_hosted, arrayList2, result != null ? toCallBindings(result, bindings, list) : null, scheme.getAnyParameters());
    }

    private final String getSafeToken(Binding binding) {
        String token = binding.getToken();
        return token == null ? "unbound" : token;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean unify(Bindings bindings, Node node, CallBindings callBindings, CallBindings callBindings2) {
        int size;
        if (!bindings.unify(callBindings.getTarget(), callBindings2.getTarget())) {
            if (node != null) {
                this.errorReporter.reportCallError(node, getSafeToken(callBindings.getTarget()), getSafeToken(callBindings2.getTarget()));
            }
            return false;
        }
        if (callBindings.getParameters().size() != callBindings2.getParameters().size()) {
            if (node != null) {
                ErrorReporter<Node> errorReporter = this.errorReporter;
                errorReporter.log(node, "Type disagreement " + callBindings + " <=> " + callBindings2);
            }
            size = (callBindings.getParameters().size() > callBindings2.getParameters().size() ? callBindings2.getParameters() : callBindings.getParameters()).size();
        } else {
            size = callBindings.getParameters().size();
        }
        for (int i = 0; i < size; i++) {
            CallBindings callBindings3 = callBindings.getParameters().get(i);
            CallBindings callBindings4 = callBindings2.getParameters().get(i);
            if (!unify(bindings, null, callBindings3, callBindings4) && node != null) {
                String token = callBindings3.getTarget().getToken();
                String token2 = callBindings4.getTarget().getToken();
                if (token != null && token2 != null) {
                    ErrorReporter<Node> errorReporter2 = this.errorReporter;
                    String token3 = callBindings4.getTarget().getToken();
                    Intrinsics.checkNotNull(token3);
                    String token4 = callBindings3.getTarget().getToken();
                    Intrinsics.checkNotNull(token4);
                    errorReporter2.reportParameterError(node, i, token3, token4);
                } else {
                    unify(bindings, node, callBindings3, callBindings4);
                }
            }
        }
        CallBindings result = callBindings.getResult();
        CallBindings result2 = callBindings2.getResult();
        if (result == null || result2 == null) {
            return true;
        }
        return unify(bindings, null, result, result2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean restartable(Node node, Function3<? super Bindings, ? super Binding, ? super Function1<? super Node, CallBindings>, Unit> function3) {
        if (this.inProgress.contains(node)) {
            return false;
        }
        this.inProgress.add(node);
        try {
            LazyScheme lazyScheme$default = toLazyScheme$default(this, this.nodeAdapter.containerOf(node), null, 1, null);
            Bindings bindings = lazyScheme$default.getBindings();
            function3.invoke(bindings, lazyScheme$default.getTarget(), new ApplierInferencer$restartable$1(this, bindings, node, function3));
            if (!this.pending.isEmpty()) {
                ArrayList<Function0<Boolean>> arrayList = new ArrayList();
                while (!this.pending.isEmpty()) {
                    Function0 function0 = (Function0) CollectionsKt.removeLast(this.pending);
                    if (!((Boolean) function0.invoke()).booleanValue()) {
                        arrayList.add(function0);
                    }
                }
                for (Function0<Boolean> function02 : arrayList) {
                    this.pending.add(function02);
                }
            }
            return true;
        } finally {
            this.inProgress.remove(node);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, androidx.compose.compiler.plugins.kotlin.inference.ApplierInferencer$restartable$observed$remove$1] */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, kotlin.jvm.functions.Function0] */
    private static final <Type, Node> LazyScheme restartable$observed(Bindings bindings, final ApplierInferencer<Type, Node> applierInferencer, final Node node, final Function3<? super Bindings, ? super Binding, ? super Function1<? super Node, CallBindings>, Unit> function3, LazyScheme lazyScheme) {
        if (!Intrinsics.areEqual(lazyScheme.getBindings(), bindings) && !lazyScheme.getClosed()) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = new Function0<Unit>() { // from class: androidx.compose.compiler.plugins.kotlin.inference.ApplierInferencer$restartable$observed$remove$1
                /* renamed from: invoke  reason: avoid collision after fix types in other method */
                public final void invoke2() {
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }
            };
            objectRef.element = lazyScheme.onChange(new Function0<Unit>(applierInferencer) { // from class: androidx.compose.compiler.plugins.kotlin.inference.ApplierInferencer$restartable$observed$result$1
                final /* synthetic */ ApplierInferencer<Type, Node> this$0;

                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                    this.this$0 = applierInferencer;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke  reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    Set set;
                    List list;
                    set = ((ApplierInferencer) this.this$0).inProgress;
                    if (set.contains(node)) {
                        return;
                    }
                    objectRef.element.invoke();
                    list = ((ApplierInferencer) this.this$0).pending;
                    final ApplierInferencer<Type, Node> applierInferencer2 = this.this$0;
                    final Node node2 = node;
                    final Function3<Bindings, Binding, Function1<? super Node, CallBindings>, Unit> function32 = function3;
                    list.add(new Function0<Boolean>() { // from class: androidx.compose.compiler.plugins.kotlin.inference.ApplierInferencer$restartable$observed$result$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final Boolean invoke() {
                            boolean restartable;
                            restartable = applierInferencer2.restartable(node2, function32);
                            return Boolean.valueOf(restartable);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Boolean invoke() {
                            return invoke();
                        }
                    });
                }
            });
        }
        return lazyScheme;
    }

    private static final <Node, Type> Scheme restartable$schemeOf(ApplierInferencer<Type, Node> applierInferencer, Bindings bindings, Node node, Function3<? super Bindings, ? super Binding, ? super Function1<? super Node, CallBindings>, Unit> function3, Node node2) {
        return restartable$observed(bindings, applierInferencer, node, function3, toLazyScheme$default(applierInferencer, node2, null, 1, null)).toScheme();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <Node, Type> CallBindings restartable$callBindingsOf(ApplierInferencer<Type, Node> applierInferencer, Bindings bindings, Node node, Function3<? super Bindings, ? super Binding, ? super Function1<? super Node, CallBindings>, Unit> function3, Node node2) {
        int i = WhenMappings.$EnumSwitchMapping$0[((ApplierInferencer) applierInferencer).nodeAdapter.kindOf(node2).ordinal()];
        boolean z = true;
        if (i != 1) {
            if (i == 2 || i == 3 || i == 4) {
                return restartable$observed(bindings, applierInferencer, node, function3, applierInferencer.toLazyScheme(node2, bindings)).toCallBindings();
            }
            if (i == 5) {
                return toCallBindings$default(applierInferencer, restartable$schemeOf(applierInferencer, bindings, node, function3, node2), bindings, null, 2, null);
            }
            throw new NoWhenBranchMatchedException();
        }
        Node containerOf = ((ApplierInferencer) applierInferencer).nodeAdapter.containerOf(node2);
        LazyScheme lazyScheme$default = toLazyScheme$default(applierInferencer, containerOf, null, 1, null);
        int schemeParameterIndexOf = ((ApplierInferencer) applierInferencer).nodeAdapter.schemeParameterIndexOf(node2, containerOf);
        if (schemeParameterIndexOf < 0 || schemeParameterIndexOf >= lazyScheme$default.getParameters().size()) {
            z = false;
        }
        if (z) {
            return lazyScheme$default.getParameters().get(schemeParameterIndexOf).toCallBindings();
        }
        return null;
    }

    public final boolean visitVariable(final Node node, final Node node2) {
        return restartable(node, new Function3<Bindings, Binding, Function1<? super Node, ? extends CallBindings>, Unit>() { // from class: androidx.compose.compiler.plugins.kotlin.inference.ApplierInferencer$visitVariable$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Bindings bindings, Binding binding, Object obj) {
                invoke(bindings, binding, (Function1) ((Function1) obj));
                return Unit.INSTANCE;
            }

            public final void invoke(Bindings bindings, Binding binding, Function1<? super Node, CallBindings> function1) {
                CallBindings invoke;
                CallBindings invoke2 = function1.invoke((Node) node2);
                if (invoke2 == null || (invoke = function1.invoke((Node) node)) == null) {
                    return;
                }
                this.unify(bindings, node, invoke, invoke2);
            }
        });
    }

    public final boolean visitCall(final Node node, final Node node2, final List<? extends Node> list) {
        return restartable(node, new Function3<Bindings, Binding, Function1<? super Node, ? extends CallBindings>, Unit>() { // from class: androidx.compose.compiler.plugins.kotlin.inference.ApplierInferencer$visitCall$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Bindings bindings, Binding binding, Object obj) {
                invoke(bindings, binding, (Function1) ((Function1) obj));
                return Unit.INSTANCE;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final void invoke(Bindings bindings, Binding binding, Function1<? super Node, CallBindings> function1) {
                boolean z;
                boolean z2;
                NodeAdapter nodeAdapter;
                NodeAdapter nodeAdapter2;
                ErrorReporter errorReporter;
                ErrorReporter errorReporter2;
                CallBindings invoke = function1.invoke((Node) node2);
                if (invoke == null) {
                    ApplierInferencer<Type, Node> applierInferencer = this;
                    Node node3 = node;
                    errorReporter2 = ((ApplierInferencer) applierInferencer).errorReporter;
                    errorReporter2.log(node3, "Cannot find target");
                    return;
                }
                List<Node> list2 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                for (Node node4 : list2) {
                    arrayList.add(function1.invoke(node4));
                }
                ArrayList<CallBindings> arrayList2 = arrayList;
                int i = 0;
                if (!(arrayList2 instanceof Collection) || !arrayList2.isEmpty()) {
                    for (CallBindings callBindings : arrayList2) {
                        if (callBindings == null) {
                            z = true;
                            continue;
                        } else {
                            z = false;
                            continue;
                        }
                        if (z) {
                            z2 = true;
                            break;
                        }
                    }
                }
                z2 = false;
                if (z2) {
                    errorReporter = ((ApplierInferencer) this).errorReporter;
                    errorReporter.log(node, "Cannot determine a parameter scheme");
                    return;
                }
                CallBindings callBindings2 = new CallBindings(binding, CollectionsKt.filterNotNull(arrayList2), invoke.getResult() != null ? function1.invoke((Node) node) : null, false);
                this.unify(bindings, node, callBindings2, invoke);
                if (callBindings2.getParameters().size() == list.size()) {
                    ApplierInferencer<Type, Node> applierInferencer2 = this;
                    for (Object obj : list) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        nodeAdapter2 = ((ApplierInferencer) applierInferencer2).nodeAdapter;
                        if (nodeAdapter2.kindOf(obj) == NodeKind.Lambda) {
                            Binding target = callBindings2.getParameters().get(i).getTarget();
                            if (target.getToken() == null) {
                                bindings.unify(target, binding);
                            }
                        }
                        i = i2;
                    }
                }
                for (Pair pair : CollectionsKt.zip(callBindings2.getParameters(), list)) {
                    CallBindings callBindings3 = (CallBindings) pair.component1();
                    Object component2 = pair.component2();
                    nodeAdapter = ((ApplierInferencer) this).nodeAdapter;
                    if (nodeAdapter.kindOf(component2) == NodeKind.Lambda && callBindings3.getTarget().getToken() != null) {
                        LazyScheme lazyScheme$default = ApplierInferencer.toLazyScheme$default(this, component2, null, 1, null);
                        if (lazyScheme$default.getTarget().getToken() == null) {
                            lazyScheme$default.getBindings().unify(lazyScheme$default.getTarget(), callBindings3.getTarget());
                        }
                    }
                }
            }
        });
    }

    public final Scheme toFinalScheme(Node node) {
        return toLazyScheme$default(this, node, null, 1, null).toScheme();
    }
}
