package androidx.compose.compiler.plugins.kotlin.k1;

import kotlin.Metadata;
import org.jetbrains.kotlin.descriptors.annotations.Annotated;
import org.jetbrains.kotlin.descriptors.impl.AnonymousFunctionDescriptor;
import org.jetbrains.kotlin.extensions.internal.TypeResolutionInterceptorExtension;
import org.jetbrains.kotlin.psi.KtElement;
import org.jetbrains.kotlin.psi.KtExpression;
import org.jetbrains.kotlin.psi.KtLambdaExpression;
import org.jetbrains.kotlin.psi.psiUtil.KtPsiUtilKt;
import org.jetbrains.kotlin.resolve.calls.context.ResolutionContext;
import org.jetbrains.kotlin.resolve.descriptorUtil.DescriptorUtilsKt;
import org.jetbrains.kotlin.types.KotlinType;
import org.jetbrains.kotlin.types.TypeUtils;
import org.jetbrains.kotlin.types.expressions.ExpressionTypingContext;
/* compiled from: ComposeTypeResolutionInterceptorExtension.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004H\u0016J \u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016¨\u0006\u000f"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/k1/ComposeTypeResolutionInterceptorExtension;", "Lorg/jetbrains/kotlin/extensions/internal/TypeResolutionInterceptorExtension;", "()V", "interceptFunctionLiteralDescriptor", "Lorg/jetbrains/kotlin/descriptors/impl/AnonymousFunctionDescriptor;", "expression", "Lorg/jetbrains/kotlin/psi/KtLambdaExpression;", "context", "Lorg/jetbrains/kotlin/types/expressions/ExpressionTypingContext;", "descriptor", "interceptType", "Lorg/jetbrains/kotlin/types/KotlinType;", "element", "Lorg/jetbrains/kotlin/psi/KtElement;", "resultType", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public class ComposeTypeResolutionInterceptorExtension implements TypeResolutionInterceptorExtension {
    public AnonymousFunctionDescriptor interceptFunctionLiteralDescriptor(KtLambdaExpression ktLambdaExpression, ExpressionTypingContext expressionTypingContext, AnonymousFunctionDescriptor anonymousFunctionDescriptor) {
        if (anonymousFunctionDescriptor.isSuspend() || AnnotationUtilsKt.hasComposableAnnotation((Annotated) anonymousFunctionDescriptor) || !ComposableCallCheckerKt.hasComposableExpectedType((ResolutionContext) expressionTypingContext, (KtExpression) ktLambdaExpression)) {
            return anonymousFunctionDescriptor;
        }
        AnonymousFunctionDescriptor annotateAsComposable = AnnotationUtilsKt.annotateAsComposable(anonymousFunctionDescriptor, DescriptorUtilsKt.getModule(expressionTypingContext.scope.getOwnerDescriptor()));
        expressionTypingContext.trace.record(FrontendWritableSlices.INSTANCE.getINFERRED_COMPOSABLE_DESCRIPTOR(), annotateAsComposable, true);
        return annotateAsComposable;
    }

    public KotlinType interceptType(KtElement ktElement, ExpressionTypingContext expressionTypingContext, KotlinType kotlinType) {
        if (kotlinType == TypeUtils.NO_EXPECTED_TYPE || kotlinType == TypeUtils.UNIT_EXPECTED_TYPE || !(ktElement instanceof KtLambdaExpression)) {
            return kotlinType;
        }
        KtExpression ktExpression = (KtExpression) ktElement;
        if (ComposableCallCheckerKt.hasComposableAnnotation(KtPsiUtilKt.getAnnotationEntries(ktExpression), expressionTypingContext.trace.getBindingContext()) || ComposableCallCheckerKt.hasComposableExpectedType((ResolutionContext) expressionTypingContext, ktExpression)) {
            expressionTypingContext.trace.record(FrontendWritableSlices.INSTANCE.getINFERRED_COMPOSABLE_LITERAL(), ktElement, true);
            return AnnotationUtilsKt.makeComposable(kotlinType, DescriptorUtilsKt.getModule(expressionTypingContext.scope.getOwnerDescriptor()));
        }
        return kotlinType;
    }
}
