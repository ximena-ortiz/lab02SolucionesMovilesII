package androidx.compose.compiler.plugins.kotlin.lower;

import androidx.compose.compiler.plugins.kotlin.inference.Item;
import androidx.compose.compiler.plugins.kotlin.inference.Open;
import androidx.compose.compiler.plugins.kotlin.inference.Scheme;
import androidx.compose.compiler.plugins.kotlin.inference.SchemeKt;
import io.sentry.protocol.SentryStackFrame;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.kotlin.ir.declarations.IrFunction;
import org.jetbrains.kotlin.ir.declarations.IrSimpleFunction;
import org.jetbrains.kotlin.ir.declarations.IrValueParameter;
import org.jetbrains.kotlin.ir.interpreter.UtilsKt;
import org.jetbrains.kotlin.ir.types.IrType;
import org.jetbrains.kotlin.ir.util.IrUtilsKt;
/* compiled from: ComposableTargetAnnotationsTransformer.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0096\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\u000e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u001bH\u0002J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0012H\u0016J\u0010\u0010\u001f\u001a\u00020\u00122\u0006\u0010 \u001a\u00020!H\u0016J\u0010\u0010\"\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0012H\u0016J\f\u0010#\u001a\u00020\u000e*\u00020\u0012H\u0002J\u0016\u0010$\u001a\u0004\u0018\u00010\u0012*\u00020\u00052\u0006\u0010 \u001a\u00020!H\u0002J\u0014\u0010%\u001a\u00020\u0012*\u00020\u00052\u0006\u0010 \u001a\u00020!H\u0002R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0011\u001a\u00020\u000e*\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006&"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/lower/InferenceFunctionDeclaration;", "Landroidx/compose/compiler/plugins/kotlin/lower/InferenceFunction;", "transformer", "Landroidx/compose/compiler/plugins/kotlin/lower/ComposableTargetAnnotationsTransformer;", SentryStackFrame.JsonKeys.FUNCTION, "Lorg/jetbrains/kotlin/ir/declarations/IrFunction;", "(Landroidx/compose/compiler/plugins/kotlin/lower/ComposableTargetAnnotationsTransformer;Lorg/jetbrains/kotlin/ir/declarations/IrFunction;)V", "getFunction", "()Lorg/jetbrains/kotlin/ir/declarations/IrFunction;", "name", "", "getName", "()Ljava/lang/String;", "schemeIsUpdatable", "", "getSchemeIsUpdatable", "()Z", "shouldSerialize", "Landroidx/compose/compiler/plugins/kotlin/inference/Scheme;", "getShouldSerialize", "(Landroidx/compose/compiler/plugins/kotlin/inference/Scheme;)Z", "equals", "other", "", "hashCode", "", "parameters", "", "recordScheme", "", "scheme", "toDeclaredScheme", "defaultTarget", "Landroidx/compose/compiler/plugins/kotlin/inference/Item;", "updateScheme", "allAnonymous", "ancestorScheme", "toScheme", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class InferenceFunctionDeclaration extends InferenceFunction {
    private final IrFunction function;

    @Override // androidx.compose.compiler.plugins.kotlin.lower.InferenceFunction
    public boolean getSchemeIsUpdatable() {
        return true;
    }

    public final IrFunction getFunction() {
        return this.function;
    }

    public InferenceFunctionDeclaration(ComposableTargetAnnotationsTransformer composableTargetAnnotationsTransformer, IrFunction irFunction) {
        super(composableTargetAnnotationsTransformer, null);
        this.function = irFunction;
    }

    @Override // androidx.compose.compiler.plugins.kotlin.lower.InferenceFunction
    public String getName() {
        return this.function.getName().toString();
    }

    @Override // androidx.compose.compiler.plugins.kotlin.lower.InferenceFunction
    public void recordScheme(Scheme scheme) {
        if (allAnonymous(scheme)) {
            return;
        }
        getTransformer().metricsFor(this.function).recordScheme(scheme.toString());
    }

    @Override // androidx.compose.compiler.plugins.kotlin.lower.InferenceFunction
    public void updateScheme(Scheme scheme) {
        if (getShouldSerialize(scheme)) {
            IrFunction irFunction = this.function;
            irFunction.setAnnotations(updatedAnnotations(irFunction.getAnnotations(), scheme));
            return;
        }
        IrFunction irFunction2 = this.function;
        irFunction2.setAnnotations(updatedAnnotations(irFunction2.getAnnotations(), scheme.getTarget()));
        List<InferenceFunction> parameters = parameters();
        List<Scheme> parameters2 = scheme.getParameters();
        Iterator<T> it = parameters.iterator();
        Iterator<T> it2 = parameters2.iterator();
        ArrayList arrayList = new ArrayList(Math.min(CollectionsKt.collectionSizeOrDefault(parameters, 10), CollectionsKt.collectionSizeOrDefault(parameters2, 10)));
        while (it.hasNext() && it2.hasNext()) {
            ((InferenceFunction) it.next()).updateScheme((Scheme) it2.next());
            arrayList.add(Unit.INSTANCE);
        }
    }

    @Override // androidx.compose.compiler.plugins.kotlin.lower.InferenceFunction
    public Scheme toDeclaredScheme(Item item) {
        Scheme scheme = getTransformer().getScheme(this.function);
        return scheme == null ? toScheme(this.function, item) : scheme;
    }

    private final Scheme toScheme(IrFunction irFunction, Item item) {
        Item item2;
        Scheme mergeWith;
        ComposableTargetAnnotationsTransformer transformer = getTransformer();
        Item target = transformer.getTarget(this.function.getAnnotations());
        if (target.isUnspecified$compiler_hosted() && this.function.getBody() == null) {
            item2 = item;
        } else {
            if (target.isUnspecified$compiler_hosted()) {
                target = transformer.getTarget(IrUtilsKt.getFile(this.function).getAnnotations());
            }
            item2 = target;
        }
        Open open = this.function.getBody() == null ? item : new Open(-1, true);
        IrType returnType = this.function.getReturnType();
        Scheme scheme = transformer.isOrHasComposableLambda$compiler_hosted(returnType) ? transformer.toScheme(returnType, open) : null;
        List<InferenceFunction> parameters = parameters();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(parameters, 10));
        for (InferenceFunction inferenceFunction : parameters) {
            arrayList.add(inferenceFunction.toDeclaredScheme(open));
        }
        Scheme scheme2 = new Scheme(item2, arrayList, scheme, false, 8, null);
        Scheme ancestorScheme = ancestorScheme(irFunction, item);
        return (ancestorScheme == null || (mergeWith = SchemeKt.mergeWith(scheme2, CollectionsKt.listOf(ancestorScheme))) == null) ? scheme2 : mergeWith;
    }

    private final Scheme ancestorScheme(IrFunction irFunction, Item item) {
        if ((irFunction instanceof IrSimpleFunction) && (!((IrSimpleFunction) irFunction).getOverriddenSymbols().isEmpty())) {
            return toScheme(UtilsKt.getLastOverridden(irFunction), item);
        }
        return null;
    }

    public int hashCode() {
        return this.function.hashCode() * 31;
    }

    public boolean equals(Object obj) {
        return (obj instanceof InferenceFunctionDeclaration) && Intrinsics.areEqual(((InferenceFunctionDeclaration) obj).function, this.function);
    }

    private final List<InferenceFunction> parameters() {
        ComposableTargetAnnotationsTransformer transformer = getTransformer();
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.function.getValueParameters()) {
            if (transformer.isOrHasComposableLambda$compiler_hosted(((IrValueParameter) obj).getType())) {
                arrayList.add(obj);
            }
        }
        ArrayList<IrValueParameter> arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (IrValueParameter irValueParameter : arrayList2) {
            arrayList3.add(new InferenceFunctionParameter(getTransformer(), irValueParameter));
        }
        ArrayList arrayList4 = arrayList3;
        IrValueParameter extensionReceiverParameter = this.function.getExtensionReceiverParameter();
        if (extensionReceiverParameter != null) {
            List<InferenceFunction> plus = transformer.isOrHasComposableLambda$compiler_hosted(extensionReceiverParameter.getType()) ? CollectionsKt.plus((Collection) arrayList4, (Iterable) CollectionsKt.listOf(new InferenceFunctionParameter(getTransformer(), extensionReceiverParameter))) : arrayList4;
            return plus == null ? arrayList4 : plus;
        }
        return arrayList4;
    }

    private final boolean getShouldSerialize(Scheme scheme) {
        return !scheme.getParameters().isEmpty();
    }

    private final boolean allAnonymous(Scheme scheme) {
        boolean z;
        if (scheme.getTarget().isAnonymous$compiler_hosted()) {
            if (scheme.getResult() == null || allAnonymous(scheme.getResult())) {
                List<Scheme> parameters = scheme.getParameters();
                if (!(parameters instanceof Collection) || !parameters.isEmpty()) {
                    for (Scheme scheme2 : parameters) {
                        if (!allAnonymous(scheme2)) {
                            z = false;
                            break;
                        }
                    }
                }
                z = true;
                return z;
            }
            return false;
        }
        return false;
    }
}
