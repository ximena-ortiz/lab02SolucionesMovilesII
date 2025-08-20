package androidx.compose.compiler.plugins.kotlin.k1;

import androidx.compose.compiler.plugins.kotlin.ComposeFqNames;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.kotlin.com.intellij.psi.PsiElement;
import org.jetbrains.kotlin.container.DslKt;
import org.jetbrains.kotlin.container.StorageComponentContainer;
import org.jetbrains.kotlin.descriptors.CallableDescriptor;
import org.jetbrains.kotlin.descriptors.DeclarationDescriptor;
import org.jetbrains.kotlin.descriptors.FunctionDescriptor;
import org.jetbrains.kotlin.descriptors.ModuleDescriptor;
import org.jetbrains.kotlin.descriptors.PropertyAccessorDescriptor;
import org.jetbrains.kotlin.descriptors.PropertyDescriptor;
import org.jetbrains.kotlin.descriptors.SimpleFunctionDescriptor;
import org.jetbrains.kotlin.descriptors.ValueParameterDescriptor;
import org.jetbrains.kotlin.descriptors.VariableDescriptor;
import org.jetbrains.kotlin.descriptors.VariableDescriptorWithAccessors;
import org.jetbrains.kotlin.descriptors.annotations.Annotated;
import org.jetbrains.kotlin.descriptors.annotations.AnnotationDescriptor;
import org.jetbrains.kotlin.descriptors.impl.LocalVariableDescriptor;
import org.jetbrains.kotlin.extensions.StorageComponentContainerContributor;
import org.jetbrains.kotlin.js.resolve.diagnostics.SourceLocationUtilsKt;
import org.jetbrains.kotlin.platform.TargetPlatform;
import org.jetbrains.kotlin.psi.KtAnnotatedExpression;
import org.jetbrains.kotlin.psi.KtCallableReferenceExpression;
import org.jetbrains.kotlin.psi.KtClass;
import org.jetbrains.kotlin.psi.KtElement;
import org.jetbrains.kotlin.psi.KtExpression;
import org.jetbrains.kotlin.psi.KtFile;
import org.jetbrains.kotlin.psi.KtFunction;
import org.jetbrains.kotlin.psi.KtFunctionLiteral;
import org.jetbrains.kotlin.psi.KtLambdaExpression;
import org.jetbrains.kotlin.psi.KtProperty;
import org.jetbrains.kotlin.psi.KtPropertyAccessor;
import org.jetbrains.kotlin.psi.KtTryExpression;
import org.jetbrains.kotlin.psi.ValueArgument;
import org.jetbrains.kotlin.psi.ValueArgumentName;
import org.jetbrains.kotlin.resolve.BindingContext;
import org.jetbrains.kotlin.resolve.calls.checkers.AdditionalTypeChecker;
import org.jetbrains.kotlin.resolve.calls.checkers.CallChecker;
import org.jetbrains.kotlin.resolve.calls.checkers.CallCheckerContext;
import org.jetbrains.kotlin.resolve.calls.context.ResolutionContext;
import org.jetbrains.kotlin.resolve.calls.model.ResolvedCall;
import org.jetbrains.kotlin.resolve.calls.model.VariableAsFunctionResolvedCall;
import org.jetbrains.kotlin.resolve.inline.InlineUtil;
import org.jetbrains.kotlin.resolve.source.PsiSourceElement;
import org.jetbrains.kotlin.types.FlexibleTypesKt;
import org.jetbrains.kotlin.types.KotlinType;
import org.jetbrains.kotlin.types.SimpleType;
import org.jetbrains.kotlin.types.TypeUtils;
import org.jetbrains.kotlin.types.typeUtil.TypeUtilsKt;
/* compiled from: ComposableCallChecker.kt */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J$\u0010\u0005\u001a\u00020\u00062\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J$\u0010\r\u001a\u00020\u00062\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J,\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u0015H\u0016J\u0018\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\nH\u0002J$\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\n2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\nH\u0002J\u0018\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\nH\u0002J\u0018\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0018\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J(\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010 \u001a\u00020\n2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"H\u0002J \u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0016J\u001c\u0010+\u001a\u00020\u00062\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\u000b\u001a\u00020\fH\u0002¨\u0006,"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/k1/ComposableCallChecker;", "Lorg/jetbrains/kotlin/resolve/calls/checkers/CallChecker;", "Lorg/jetbrains/kotlin/resolve/calls/checkers/AdditionalTypeChecker;", "Lorg/jetbrains/kotlin/extensions/StorageComponentContainerContributor;", "()V", "check", "", "resolvedCall", "Lorg/jetbrains/kotlin/resolve/calls/model/ResolvedCall;", "reportOn", "Lorg/jetbrains/kotlin/com/intellij/psi/PsiElement;", "context", "Lorg/jetbrains/kotlin/resolve/calls/checkers/CallCheckerContext;", "checkInlineLambdaCall", "checkType", "expression", "Lorg/jetbrains/kotlin/psi/KtExpression;", "expressionType", "Lorg/jetbrains/kotlin/types/KotlinType;", "expressionTypeWithSmartCast", "c", "Lorg/jetbrains/kotlin/resolve/calls/context/ResolutionContext;", "composableExpected", "functionEl", "illegalCall", "callEl", "illegalCallMustBeReadonly", "illegalComposableDelegate", "illegalComposableFunctionReference", "refExpr", "Lorg/jetbrains/kotlin/psi/KtCallableReferenceExpression;", "missingDisallowedComposableCallPropagation", "unmarkedParamEl", "unmarkedParamDescriptor", "Lorg/jetbrains/kotlin/descriptors/ValueParameterDescriptor;", "markedParamDescriptor", "registerModuleComponents", TtmlNode.RUBY_CONTAINER, "Lorg/jetbrains/kotlin/container/StorageComponentContainer;", "platform", "Lorg/jetbrains/kotlin/platform/TargetPlatform;", "moduleDescriptor", "Lorg/jetbrains/kotlin/descriptors/ModuleDescriptor;", "warnOnUnstableNamedArguments", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public class ComposableCallChecker implements CallChecker, AdditionalTypeChecker, StorageComponentContainerContributor {
    public void registerModuleComponents(StorageComponentContainer storageComponentContainer, TargetPlatform targetPlatform, ModuleDescriptor moduleDescriptor) {
        DslKt.useInstance(storageComponentContainer, this);
    }

    private final void checkInlineLambdaCall(ResolvedCall<?> resolvedCall, PsiElement psiElement, CallCheckerContext callCheckerContext) {
        ValueParameterDescriptor argumentDescriptor;
        PsiElement findPsi;
        Annotated type;
        if (resolvedCall instanceof VariableAsFunctionResolvedCall) {
            DeclarationDescriptor declarationDescriptor = (VariableDescriptor) ((VariableAsFunctionResolvedCall) resolvedCall).getVariableCall().getResultingDescriptor();
            if (declarationDescriptor instanceof ValueParameterDescriptor) {
                ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor) declarationDescriptor;
                if (AnnotationUtilsKt.hasDisallowComposableCallsAnnotation(valueParameterDescriptor.getType())) {
                    return;
                }
                FunctionDescriptor containingDeclaration = valueParameterDescriptor.getContainingDeclaration();
                if ((containingDeclaration instanceof FunctionDescriptor) && containingDeclaration.isInline() && ComposableCallCheckerKt.isMarkedAsComposable(containingDeclaration)) {
                    BindingContext bindingContext = callCheckerContext.getTrace().getBindingContext();
                    while (psiElement != null) {
                        if (psiElement instanceof KtLambdaExpression) {
                            argumentDescriptor = ComposableCallCheckerKt.getArgumentDescriptor(((KtLambdaExpression) psiElement).getFunctionLiteral(), bindingContext);
                            boolean z = false;
                            if (argumentDescriptor != null && (type = argumentDescriptor.getType()) != null && AnnotationUtilsKt.hasDisallowComposableCallsAnnotation(type)) {
                                z = true;
                            }
                            if (z && (findPsi = SourceLocationUtilsKt.findPsi(declarationDescriptor)) != null) {
                                missingDisallowedComposableCallPropagation(callCheckerContext, findPsi, valueParameterDescriptor, argumentDescriptor);
                            }
                        } else if ((psiElement instanceof KtFunction) && Intrinsics.areEqual((SimpleFunctionDescriptor) bindingContext.get(BindingContext.FUNCTION, psiElement), containingDeclaration)) {
                            return;
                        }
                        KtElement parent = psiElement.getParent();
                        psiElement = (PsiElement) (parent instanceof KtElement ? parent : null);
                    }
                }
            }
        }
    }

    public void check(ResolvedCall<?> resolvedCall, PsiElement psiElement, CallCheckerContext callCheckerContext) {
        ValueParameterDescriptor argumentDescriptor;
        Annotated type;
        BindingContext bindingContext = callCheckerContext.getTrace().getBindingContext();
        if (!ComposableCallCheckerKt.isComposableDelegateReference(resolvedCall, bindingContext) && !ComposableCallCheckerKt.isComposableInvocation(resolvedCall)) {
            checkInlineLambdaCall(resolvedCall, psiElement, callCheckerContext);
            return;
        }
        warnOnUnstableNamedArguments(resolvedCall, callCheckerContext);
        PsiElement psiElement2 = psiElement;
        while (psiElement2 != null) {
            if (!(psiElement2 instanceof KtFunctionLiteral)) {
                boolean z = false;
                if (psiElement2 instanceof KtLambdaExpression) {
                    KtLambdaExpression ktLambdaExpression = (KtLambdaExpression) psiElement2;
                    CallableDescriptor callableDescriptor = (SimpleFunctionDescriptor) bindingContext.get(BindingContext.FUNCTION, ktLambdaExpression.getFunctionLiteral());
                    if (callableDescriptor == null) {
                        illegalCall$default(this, callCheckerContext, psiElement, null, 4, null);
                        return;
                    } else if (ComposableCallCheckerKt.isComposableCallable(callableDescriptor, bindingContext)) {
                        return;
                    } else {
                        argumentDescriptor = ComposableCallCheckerKt.getArgumentDescriptor(ktLambdaExpression.getFunctionLiteral(), bindingContext);
                        if ((argumentDescriptor == null || (type = argumentDescriptor.getType()) == null || !AnnotationUtilsKt.hasDisallowComposableCallsAnnotation(type)) ? false : true) {
                            callCheckerContext.getTrace().record(FrontendWritableSlices.INSTANCE.getLAMBDA_CAPABLE_OF_COMPOSER_CAPTURE(), callableDescriptor, false);
                            callCheckerContext.getTrace().report(ComposeErrors.CAPTURED_COMPOSABLE_INVOCATION.on(psiElement, argumentDescriptor, argumentDescriptor.getContainingDeclaration()));
                            return;
                        } else if (!InlineUtil.isInlinedArgument(ktLambdaExpression.getFunctionLiteral(), bindingContext, true)) {
                            illegalCall$default(this, callCheckerContext, psiElement, null, 4, null);
                            return;
                        } else {
                            callCheckerContext.getTrace().record(FrontendWritableSlices.INSTANCE.getLAMBDA_CAPABLE_OF_COMPOSER_CAPTURE(), callableDescriptor, true);
                        }
                    }
                } else if (psiElement2 instanceof KtTryExpression) {
                    KtTryExpression ktTryExpression = (KtTryExpression) psiElement2;
                    PsiElement tryKeyword = ktTryExpression.getTryKeyword();
                    if (ktTryExpression.getTryBlock().getTextRange().contains(psiElement.getTextRange()) && tryKeyword != null) {
                        callCheckerContext.getTrace().report(ComposeErrors.ILLEGAL_TRY_CATCH_AROUND_COMPOSABLE.on(tryKeyword));
                    }
                } else if (psiElement2 instanceof KtFunction) {
                    Annotated annotated = (SimpleFunctionDescriptor) bindingContext.get(BindingContext.FUNCTION, psiElement2);
                    if (annotated == null) {
                        illegalCall$default(this, callCheckerContext, psiElement, null, 4, null);
                        return;
                    }
                    if (!ComposableCallCheckerKt.isComposableCallable((CallableDescriptor) annotated, bindingContext)) {
                        PsiElement nameIdentifier = ((KtFunction) psiElement2).getNameIdentifier();
                        if (nameIdentifier != null) {
                            psiElement2 = nameIdentifier;
                        }
                        illegalCall(callCheckerContext, psiElement, psiElement2);
                    }
                    if (!AnnotationUtilsKt.hasReadonlyComposableAnnotation(annotated) || ComposableCallCheckerKt.isReadOnlyComposableInvocation(resolvedCall)) {
                        return;
                    }
                    illegalCallMustBeReadonly(callCheckerContext, psiElement);
                    return;
                } else if (psiElement2 instanceof KtProperty) {
                    PropertyDescriptor propertyDescriptor = (DeclarationDescriptor) bindingContext.get(BindingContext.DECLARATION_TO_DESCRIPTOR, psiElement2);
                    if (ComposableCallCheckerKt.isComposableDelegateOperator(resolvedCall) && (propertyDescriptor instanceof VariableDescriptorWithAccessors)) {
                        VariableDescriptorWithAccessors variableDescriptorWithAccessors = (VariableDescriptorWithAccessors) propertyDescriptor;
                        if (variableDescriptorWithAccessors.isDelegated()) {
                            if (variableDescriptorWithAccessors.isVar()) {
                                illegalComposableDelegate(callCheckerContext, psiElement);
                            }
                            if (propertyDescriptor instanceof PropertyDescriptor) {
                                Annotated getter = propertyDescriptor.getGetter();
                                if (getter != null && AnnotationUtilsKt.hasComposableAnnotation(getter)) {
                                    z = true;
                                }
                                if (z) {
                                    return;
                                }
                                PsiElement nameIdentifier2 = ((KtProperty) psiElement2).getNameIdentifier();
                                if (nameIdentifier2 != null) {
                                    psiElement2 = nameIdentifier2;
                                }
                                composableExpected(callCheckerContext, psiElement2);
                                return;
                            }
                            return;
                        }
                    }
                    if (!(propertyDescriptor instanceof LocalVariableDescriptor) && ComposableCallCheckerKt.hasComposableAnnotation(((KtProperty) psiElement2).getAnnotationEntries(), bindingContext)) {
                        illegalCall$default(this, callCheckerContext, psiElement, null, 4, null);
                        return;
                    }
                } else if (psiElement2 instanceof KtPropertyAccessor) {
                    KtPropertyAccessor ktPropertyAccessor = (KtPropertyAccessor) psiElement2;
                    KtProperty property = ktPropertyAccessor.getProperty();
                    if (!ComposableCallCheckerKt.hasComposableAnnotation(ktPropertyAccessor.getAnnotationEntries(), bindingContext)) {
                        PsiElement nameIdentifier3 = property.getNameIdentifier();
                        if (nameIdentifier3 == null) {
                            nameIdentifier3 = (PsiElement) property;
                        }
                        illegalCall(callCheckerContext, psiElement, nameIdentifier3);
                    }
                    Annotated annotated2 = (PropertyAccessorDescriptor) bindingContext.get(BindingContext.PROPERTY_ACCESSOR, psiElement2);
                    if (annotated2 == null || !AnnotationUtilsKt.hasReadonlyComposableAnnotation(annotated2) || ComposableCallCheckerKt.isReadOnlyComposableInvocation(resolvedCall)) {
                        return;
                    }
                    illegalCallMustBeReadonly(callCheckerContext, psiElement);
                    return;
                } else if (psiElement2 instanceof KtCallableReferenceExpression) {
                    illegalComposableFunctionReference(callCheckerContext, (KtCallableReferenceExpression) psiElement2);
                    return;
                } else if (psiElement2 instanceof KtFile) {
                    illegalCall$default(this, callCheckerContext, psiElement, null, 4, null);
                    return;
                } else if (psiElement2 instanceof KtClass) {
                    illegalCall$default(this, callCheckerContext, psiElement, null, 4, null);
                    return;
                }
            }
            KtElement parent = psiElement2.getParent();
            psiElement2 = (PsiElement) (parent instanceof KtElement ? parent : null);
        }
    }

    private final void warnOnUnstableNamedArguments(ResolvedCall<?> resolvedCall, CallCheckerContext callCheckerContext) {
        PsiElement referenceExpression;
        CallableDescriptor candidateDescriptor = resolvedCall.getCandidateDescriptor();
        boolean z = false;
        if (candidateDescriptor != null && candidateDescriptor.hasStableParameterNames()) {
            z = true;
        }
        if (z) {
            return;
        }
        for (ValueArgument valueArgument : resolvedCall.getCall().getValueArguments()) {
            ValueArgumentName argumentName = valueArgument.getArgumentName();
            if (argumentName != null && (referenceExpression = argumentName.getReferenceExpression()) != null) {
                callCheckerContext.getTrace().report(ComposeErrors.NAMED_ARGUMENTS_NOT_ALLOWED.on(referenceExpression));
            }
        }
    }

    private final void missingDisallowedComposableCallPropagation(CallCheckerContext callCheckerContext, PsiElement psiElement, ValueParameterDescriptor valueParameterDescriptor, ValueParameterDescriptor valueParameterDescriptor2) {
        callCheckerContext.getTrace().report(ComposeErrors.MISSING_DISALLOW_COMPOSABLE_CALLS_ANNOTATION.on(psiElement, valueParameterDescriptor, valueParameterDescriptor2, valueParameterDescriptor2.getContainingDeclaration()));
    }

    static /* synthetic */ void illegalCall$default(ComposableCallChecker composableCallChecker, CallCheckerContext callCheckerContext, PsiElement psiElement, PsiElement psiElement2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: illegalCall");
        }
        if ((i & 4) != 0) {
            psiElement2 = null;
        }
        composableCallChecker.illegalCall(callCheckerContext, psiElement, psiElement2);
    }

    private final void illegalCall(CallCheckerContext callCheckerContext, PsiElement psiElement, PsiElement psiElement2) {
        callCheckerContext.getTrace().report(ComposeErrors.COMPOSABLE_INVOCATION.on(psiElement));
        if (psiElement2 != null) {
            composableExpected(callCheckerContext, psiElement2);
        }
    }

    private final void composableExpected(CallCheckerContext callCheckerContext, PsiElement psiElement) {
        callCheckerContext.getTrace().report(ComposeErrors.COMPOSABLE_EXPECTED.on(psiElement));
    }

    private final void illegalCallMustBeReadonly(CallCheckerContext callCheckerContext, PsiElement psiElement) {
        callCheckerContext.getTrace().report(ComposeErrors.NONREADONLY_CALL_IN_READONLY_COMPOSABLE.on(psiElement));
    }

    private final void illegalComposableFunctionReference(CallCheckerContext callCheckerContext, KtCallableReferenceExpression ktCallableReferenceExpression) {
        callCheckerContext.getTrace().report(ComposeErrors.COMPOSABLE_FUNCTION_REFERENCE.on((PsiElement) ktCallableReferenceExpression));
    }

    private final void illegalComposableDelegate(CallCheckerContext callCheckerContext, PsiElement psiElement) {
        callCheckerContext.getTrace().report(ComposeErrors.COMPOSE_INVALID_DELEGATE.on(psiElement));
    }

    public void checkType(KtExpression ktExpression, KotlinType kotlinType, KotlinType kotlinType2, ResolutionContext<?> resolutionContext) {
        SimpleType simpleType;
        CallableDescriptor callableDescriptor;
        boolean isComposableCallable;
        PsiElement psiElement;
        BindingContext bindingContext = resolutionContext.trace.getBindingContext();
        if (TypeUtilsKt.isNothing(kotlinType) || (simpleType = resolutionContext.expectedType) == TypeUtils.NO_EXPECTED_TYPE || simpleType == TypeUtils.UNIT_EXPECTED_TYPE || TypeUtilsKt.isAnyOrNullableAny(simpleType)) {
            return;
        }
        boolean hasComposableExpectedType = ComposableCallCheckerKt.hasComposableExpectedType(resolutionContext, ktExpression);
        if (ktExpression instanceof KtLambdaExpression) {
            KtLambdaExpression ktLambdaExpression = (KtLambdaExpression) ktExpression;
            CallableDescriptor callableDescriptor2 = (SimpleFunctionDescriptor) bindingContext.get(BindingContext.FUNCTION, ktLambdaExpression.getFunctionLiteral());
            if (callableDescriptor2 == null || hasComposableExpectedType == (isComposableCallable = ComposableCallCheckerKt.isComposableCallable((callableDescriptor = callableDescriptor2), bindingContext))) {
                return;
            }
            if (InlineUtil.isInlinedArgument(ktLambdaExpression.getFunctionLiteral(), resolutionContext.trace.getBindingContext(), true)) {
                if (hasComposableExpectedType || !ComposableCallCheckerKt.isMarkedAsComposable(callableDescriptor)) {
                    return;
                }
                AnnotationDescriptor findAnnotation = callableDescriptor2.getAnnotations().findAnnotation(ComposeFqNames.INSTANCE.getComposable());
                PsiSourceElement source = findAnnotation != null ? findAnnotation.getSource() : null;
                PsiSourceElement psiSourceElement = source instanceof PsiSourceElement ? source : null;
                if (psiSourceElement == null || (psiElement = psiSourceElement.getPsi()) == null) {
                    psiElement = (PsiElement) ktExpression;
                }
                resolutionContext.trace.report(ComposeErrors.REDUNDANT_COMPOSABLE_ANNOTATION.on(psiElement));
                return;
            } else if (!hasComposableExpectedType && isComposableCallable && Intrinsics.areEqual(resolutionContext.trace.getBindingContext().get(FrontendWritableSlices.INSTANCE.getINFERRED_COMPOSABLE_DESCRIPTOR(), callableDescriptor2), (Object) true)) {
                return;
            } else {
                if (ktLambdaExpression.getParent() instanceof KtAnnotatedExpression) {
                    PsiElement parent = ktLambdaExpression.getParent();
                    Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type org.jetbrains.kotlin.psi.KtExpression");
                    ktExpression = (KtExpression) parent;
                }
                resolutionContext.trace.report(ComposeErrors.TYPE_MISMATCH.on((PsiElement) ktExpression, simpleType, kotlinType2));
                return;
            }
        }
        SimpleType nullableAnyType = TypeUtilsKt.getBuiltIns(simpleType).getNullableAnyType();
        if (Intrinsics.areEqual(TypeUtilsKt.getBuiltIns(simpleType).getAnyType(), FlexibleTypesKt.lowerIfFlexible(simpleType)) && Intrinsics.areEqual(nullableAnyType, FlexibleTypesKt.upperIfFlexible(simpleType))) {
            return;
        }
        SimpleType nullableNothingType = TypeUtilsKt.getBuiltIns(simpleType).getNullableNothingType();
        if ((simpleType.isMarkedNullable() && Intrinsics.areEqual(kotlinType2, nullableNothingType)) || hasComposableExpectedType == AnnotationUtilsKt.hasComposableAnnotation(kotlinType)) {
            return;
        }
        if (ktExpression.getParent() instanceof KtAnnotatedExpression) {
            PsiElement parent2 = ktExpression.getParent();
            Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type org.jetbrains.kotlin.psi.KtExpression");
            ktExpression = (KtExpression) parent2;
        }
        resolutionContext.trace.report(ComposeErrors.TYPE_MISMATCH.on((PsiElement) ktExpression, simpleType, kotlinType2));
    }
}
