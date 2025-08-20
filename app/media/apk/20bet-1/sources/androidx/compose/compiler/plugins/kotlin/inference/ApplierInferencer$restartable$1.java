package androidx.compose.compiler.plugins.kotlin.inference;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: Add missing generic type declarations: [Node] */
/* compiled from: ApplierInferencer.kt */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public /* synthetic */ class ApplierInferencer$restartable$1<Node> extends FunctionReferenceImpl implements Function1<Node, CallBindings> {
    final /* synthetic */ Bindings $bindings;
    final /* synthetic */ Function3<Bindings, Binding, Function1<? super Node, CallBindings>, Unit> $block;
    final /* synthetic */ Node $node;
    final /* synthetic */ ApplierInferencer<Type, Node> this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ApplierInferencer$restartable$1(ApplierInferencer<Type, Node> applierInferencer, Bindings bindings, Node node, Function3<? super Bindings, ? super Binding, ? super Function1<? super Node, CallBindings>, Unit> function3) {
        super(1, Intrinsics.Kotlin.class, "callBindingsOf", "restartable$callBindingsOf(Landroidx/compose/compiler/plugins/kotlin/inference/ApplierInferencer;Landroidx/compose/compiler/plugins/kotlin/inference/Bindings;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;Ljava/lang/Object;)Landroidx/compose/compiler/plugins/kotlin/inference/CallBindings;", 0);
        this.this$0 = applierInferencer;
        this.$bindings = bindings;
        this.$node = node;
        this.$block = function3;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function1
    public final CallBindings invoke(Node node) {
        CallBindings restartable$callBindingsOf;
        restartable$callBindingsOf = ApplierInferencer.restartable$callBindingsOf(this.this$0, this.$bindings, this.$node, this.$block, node);
        return restartable$callBindingsOf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ CallBindings invoke(Object obj) {
        return invoke((ApplierInferencer$restartable$1<Node>) obj);
    }
}
