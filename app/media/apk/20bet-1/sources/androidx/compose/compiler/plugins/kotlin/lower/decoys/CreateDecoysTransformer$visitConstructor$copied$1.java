package androidx.compose.compiler.plugins.kotlin.lower.decoys;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.kotlin.ir.builders.declarations.DeclarationBuildersKt;
import org.jetbrains.kotlin.ir.builders.declarations.IrFunctionBuilder;
import org.jetbrains.kotlin.ir.declarations.IrConstructor;
import org.jetbrains.kotlin.ir.declarations.IrFactory;
/* compiled from: CreateDecoysTransformer.kt */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
/* synthetic */ class CreateDecoysTransformer$visitConstructor$copied$1 extends FunctionReferenceImpl implements Function1<Function1<? super IrFunctionBuilder, ? extends Unit>, IrConstructor> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public CreateDecoysTransformer$visitConstructor$copied$1(Object obj) {
        super(1, obj, DeclarationBuildersKt.class, "buildConstructor", "buildConstructor(Lorg/jetbrains/kotlin/ir/declarations/IrFactory;Lkotlin/jvm/functions/Function1;)Lorg/jetbrains/kotlin/ir/declarations/IrConstructor;", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ IrConstructor invoke(Function1<? super IrFunctionBuilder, ? extends Unit> function1) {
        return invoke2((Function1<? super IrFunctionBuilder, Unit>) function1);
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final IrConstructor invoke2(Function1<? super IrFunctionBuilder, Unit> function1) {
        IrFunctionBuilder irFunctionBuilder = new IrFunctionBuilder();
        function1.invoke(irFunctionBuilder);
        return DeclarationBuildersKt.buildConstructor((IrFactory) this.receiver, irFunctionBuilder);
    }
}
