package androidx.compose.compiler.plugins.kotlin.k1;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import io.sentry.protocol.SentryThread;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.kotlin.builtins.FunctionTypesKt;
import org.jetbrains.kotlin.com.intellij.psi.PsiElement;
import org.jetbrains.kotlin.container.DslKt;
import org.jetbrains.kotlin.container.StorageComponentContainer;
import org.jetbrains.kotlin.descriptors.CallableDescriptor;
import org.jetbrains.kotlin.descriptors.ClassDescriptor;
import org.jetbrains.kotlin.descriptors.DeclarationDescriptor;
import org.jetbrains.kotlin.descriptors.FunctionDescriptor;
import org.jetbrains.kotlin.descriptors.MemberDescriptor;
import org.jetbrains.kotlin.descriptors.Modality;
import org.jetbrains.kotlin.descriptors.ModuleDescriptor;
import org.jetbrains.kotlin.descriptors.PropertyAccessorDescriptor;
import org.jetbrains.kotlin.descriptors.PropertyDescriptor;
import org.jetbrains.kotlin.descriptors.ValueParameterDescriptor;
import org.jetbrains.kotlin.descriptors.annotations.Annotated;
import org.jetbrains.kotlin.diagnostics.DiagnosticFactory0;
import org.jetbrains.kotlin.extensions.StorageComponentContainerContributor;
import org.jetbrains.kotlin.idea.MainFunctionDetector;
import org.jetbrains.kotlin.platform.TargetPlatform;
import org.jetbrains.kotlin.psi.KtDeclaration;
import org.jetbrains.kotlin.psi.KtExpression;
import org.jetbrains.kotlin.psi.KtFunction;
import org.jetbrains.kotlin.psi.KtParameter;
import org.jetbrains.kotlin.psi.KtProperty;
import org.jetbrains.kotlin.psi.KtPropertyAccessor;
import org.jetbrains.kotlin.psi.KtTypeReference;
import org.jetbrains.kotlin.resolve.BindingTrace;
import org.jetbrains.kotlin.resolve.checkers.DeclarationChecker;
import org.jetbrains.kotlin.resolve.checkers.DeclarationCheckerContext;
import org.jetbrains.kotlin.resolve.multiplatform.ExpectedActualResolverKt;
import org.jetbrains.kotlin.types.KotlinType;
import org.jetbrains.kotlin.types.typeUtil.TypeUtilsKt;
import org.jetbrains.kotlin.util.OperatorNameConventions;
/* compiled from: ComposableDeclarationChecker.kt */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J \u0010\u0011\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J \u0010\u0013\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J \u0010\u0016\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J \u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J \u0010\u001e\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0016R\u0018\u0010\u0004\u001a\u00020\u0005*\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006%"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/k1/ComposableDeclarationChecker;", "Lorg/jetbrains/kotlin/resolve/checkers/DeclarationChecker;", "Lorg/jetbrains/kotlin/extensions/StorageComponentContainerContributor;", "()V", "arity", "", "Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;", "getArity", "(Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;)I", "check", "", "declaration", "Lorg/jetbrains/kotlin/psi/KtDeclaration;", "descriptor", "Lorg/jetbrains/kotlin/descriptors/DeclarationDescriptor;", "context", "Lorg/jetbrains/kotlin/resolve/checkers/DeclarationCheckerContext;", "checkFunction", "Lorg/jetbrains/kotlin/psi/KtFunction;", "checkProperty", "Lorg/jetbrains/kotlin/psi/KtProperty;", "Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;", "checkPropertyAccessor", "Lorg/jetbrains/kotlin/psi/KtPropertyAccessor;", "Lorg/jetbrains/kotlin/descriptors/PropertyAccessorDescriptor;", "checkType", "type", "Lorg/jetbrains/kotlin/types/KotlinType;", "element", "Lorg/jetbrains/kotlin/com/intellij/psi/PsiElement;", "registerModuleComponents", TtmlNode.RUBY_CONTAINER, "Lorg/jetbrains/kotlin/container/StorageComponentContainer;", "platform", "Lorg/jetbrains/kotlin/platform/TargetPlatform;", "moduleDescriptor", "Lorg/jetbrains/kotlin/descriptors/ModuleDescriptor;", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ComposableDeclarationChecker implements DeclarationChecker, StorageComponentContainerContributor {
    public void registerModuleComponents(StorageComponentContainer storageComponentContainer, TargetPlatform targetPlatform, ModuleDescriptor moduleDescriptor) {
        DslKt.useInstance(storageComponentContainer, this);
    }

    public void check(KtDeclaration ktDeclaration, DeclarationDescriptor declarationDescriptor, DeclarationCheckerContext declarationCheckerContext) {
        if ((ktDeclaration instanceof KtProperty) && (declarationDescriptor instanceof PropertyDescriptor)) {
            checkProperty((KtProperty) ktDeclaration, (PropertyDescriptor) declarationDescriptor, declarationCheckerContext);
        } else if ((ktDeclaration instanceof KtPropertyAccessor) && (declarationDescriptor instanceof PropertyAccessorDescriptor)) {
            checkPropertyAccessor((KtPropertyAccessor) ktDeclaration, (PropertyAccessorDescriptor) declarationDescriptor, declarationCheckerContext);
        } else if ((ktDeclaration instanceof KtFunction) && (declarationDescriptor instanceof FunctionDescriptor)) {
            checkFunction((KtFunction) ktDeclaration, (FunctionDescriptor) declarationDescriptor, declarationCheckerContext);
        }
    }

    private final void checkFunction(KtFunction ktFunction, FunctionDescriptor functionDescriptor, DeclarationCheckerContext declarationCheckerContext) {
        Annotated annotated;
        boolean hasComposableAnnotation;
        boolean z;
        boolean z2;
        boolean hasComposableAnnotation2 = AnnotationUtilsKt.hasComposableAnnotation((Annotated) functionDescriptor);
        if (!functionDescriptor.getOverriddenDescriptors().isEmpty()) {
            Annotated annotated2 = (FunctionDescriptor) CollectionsKt.first(functionDescriptor.getOverriddenDescriptors());
            if (functionDescriptor.isOperator() && Intrinsics.areEqual(functionDescriptor.getName(), OperatorNameConventions.INVOKE)) {
                if (!AnnotationUtilsKt.hasComposableAnnotation(annotated2)) {
                    ClassDescriptor containingDeclaration = functionDescriptor.getContainingDeclaration();
                    ClassDescriptor classDescriptor = containingDeclaration instanceof ClassDescriptor ? containingDeclaration : null;
                    if (classDescriptor != null) {
                        Collection<KotlinType> supertypes = TypeUtilsKt.supertypes(classDescriptor.getDefaultType());
                        if (!(supertypes instanceof Collection) || !supertypes.isEmpty()) {
                            for (KotlinType kotlinType : supertypes) {
                                if (FunctionTypesKt.isFunctionType(kotlinType) && kotlinType.getArguments().size() == getArity(functionDescriptor) + 1 && AnnotationUtilsKt.hasComposableAnnotation(kotlinType)) {
                                    z2 = true;
                                    continue;
                                } else {
                                    z2 = false;
                                    continue;
                                }
                                if (z2) {
                                    z = true;
                                    break;
                                }
                            }
                        }
                    }
                    z = false;
                    if (!z) {
                        hasComposableAnnotation = false;
                    }
                }
                hasComposableAnnotation = true;
            } else {
                hasComposableAnnotation = AnnotationUtilsKt.hasComposableAnnotation(annotated2);
            }
            if (hasComposableAnnotation != hasComposableAnnotation2) {
                declarationCheckerContext.getTrace().report(ComposeErrors.CONFLICTING_OVERLOADS.on((PsiElement) ktFunction, CollectionsKt.listOf((Object[]) new FunctionDescriptor[]{functionDescriptor, annotated2})));
            } else if (!ComposableTargetCheckerKt.toScheme((CallableDescriptor) functionDescriptor, null).canOverride(ComposableTargetCheckerKt.toScheme((CallableDescriptor) annotated2, null))) {
                declarationCheckerContext.getTrace().report(ComposeErrors.COMPOSE_APPLIER_DECLARATION_MISMATCH.on((PsiElement) ktFunction));
            }
            for (ValueParameterDescriptor valueParameterDescriptor : functionDescriptor.getValueParameters()) {
                ValueParameterDescriptor valueParameterDescriptor2 = (ValueParameterDescriptor) CollectionsKt.firstOrNull(valueParameterDescriptor.getOverriddenDescriptors());
                if (valueParameterDescriptor2 != null && AnnotationUtilsKt.hasComposableAnnotation(valueParameterDescriptor.getType()) != AnnotationUtilsKt.hasComposableAnnotation(valueParameterDescriptor2.getType())) {
                    declarationCheckerContext.getTrace().report(ComposeErrors.CONFLICTING_OVERLOADS.on((PsiElement) ktFunction, CollectionsKt.listOf((Object[]) new ValueParameterDescriptor[]{valueParameterDescriptor, valueParameterDescriptor2})));
                }
            }
        }
        if (functionDescriptor.isSuspend() && hasComposableAnnotation2) {
            BindingTrace trace = declarationCheckerContext.getTrace();
            DiagnosticFactory0<PsiElement> diagnosticFactory0 = ComposeErrors.COMPOSABLE_SUSPEND_FUN;
            PsiElement nameIdentifier = ktFunction.getNameIdentifier();
            if (nameIdentifier == null) {
                nameIdentifier = (PsiElement) ktFunction;
            }
            trace.report(diagnosticFactory0.on(nameIdentifier));
        }
        if (functionDescriptor.isActual() && (annotated = (MemberDescriptor) CollectionsKt.singleOrNull((List<? extends Object>) ExpectedActualResolverKt.findCompatibleExpectsForActual$default((MemberDescriptor) functionDescriptor, (Function1) null, 1, (Object) null))) != null && AnnotationUtilsKt.hasComposableAnnotation(annotated) != hasComposableAnnotation2) {
            BindingTrace trace2 = declarationCheckerContext.getTrace();
            DiagnosticFactory0<PsiElement> diagnosticFactory02 = ComposeErrors.MISMATCHED_COMPOSABLE_IN_EXPECT_ACTUAL;
            PsiElement nameIdentifier2 = ktFunction.getNameIdentifier();
            if (nameIdentifier2 == null) {
                nameIdentifier2 = (PsiElement) ktFunction;
            }
            trace2.report(diagnosticFactory02.on(nameIdentifier2));
        }
        if (hasComposableAnnotation2 && functionDescriptor.getModality() == Modality.ABSTRACT) {
            for (KtParameter ktParameter : ktFunction.getValueParameters()) {
                PsiElement defaultValue = ktParameter.getDefaultValue();
                if (defaultValue != null) {
                    declarationCheckerContext.getTrace().report(ComposeErrors.ABSTRACT_COMPOSABLE_DEFAULT_PARAMETER_VALUE.on(defaultValue));
                }
            }
        }
        List valueParameters = functionDescriptor.getValueParameters();
        List valueParameters2 = ktFunction.getValueParameters();
        if (valueParameters.size() == valueParameters2.size()) {
            for (Pair pair : CollectionsKt.zip(valueParameters, valueParameters2)) {
                ValueParameterDescriptor valueParameterDescriptor3 = (ValueParameterDescriptor) pair.component1();
                KtTypeReference typeReference = ((KtParameter) pair.component2()).getTypeReference();
                if (typeReference != null) {
                    checkType(valueParameterDescriptor3.getType(), (PsiElement) typeReference, declarationCheckerContext);
                }
            }
        }
        if (hasComposableAnnotation2 && Intrinsics.areEqual(functionDescriptor.getName().asString(), SentryThread.JsonKeys.MAIN) && MainFunctionDetector.isMain$default(new MainFunctionDetector(declarationCheckerContext.getTrace().getBindingContext(), declarationCheckerContext.getLanguageVersionSettings()), (DeclarationDescriptor) functionDescriptor, false, false, false, 14, (Object) null)) {
            BindingTrace trace3 = declarationCheckerContext.getTrace();
            DiagnosticFactory0<PsiElement> diagnosticFactory03 = ComposeErrors.COMPOSABLE_FUN_MAIN;
            PsiElement nameIdentifier3 = ktFunction.getNameIdentifier();
            if (nameIdentifier3 == null) {
                nameIdentifier3 = (PsiElement) ktFunction;
            }
            trace3.report(diagnosticFactory03.on(nameIdentifier3));
        }
        if (hasComposableAnnotation2 && functionDescriptor.isOperator() && Intrinsics.areEqual(functionDescriptor.getName(), OperatorNameConventions.SET_VALUE)) {
            BindingTrace trace4 = declarationCheckerContext.getTrace();
            DiagnosticFactory0<PsiElement> diagnosticFactory04 = ComposeErrors.COMPOSE_INVALID_DELEGATE;
            PsiElement nameIdentifier4 = ktFunction.getNameIdentifier();
            if (nameIdentifier4 == null) {
                nameIdentifier4 = (PsiElement) ktFunction;
            }
            trace4.report(diagnosticFactory04.on(nameIdentifier4));
        }
    }

    private final void checkType(KotlinType kotlinType, PsiElement psiElement, DeclarationCheckerContext declarationCheckerContext) {
        if (AnnotationUtilsKt.hasComposableAnnotation(kotlinType) && FunctionTypesKt.isSuspendFunctionType(kotlinType)) {
            declarationCheckerContext.getTrace().report(ComposeErrors.COMPOSABLE_SUSPEND_FUN.on(psiElement));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void checkProperty(org.jetbrains.kotlin.psi.KtProperty r9, org.jetbrains.kotlin.descriptors.PropertyDescriptor r10, org.jetbrains.kotlin.resolve.checkers.DeclarationCheckerContext r11) {
        /*
            r8 = this;
            org.jetbrains.kotlin.descriptors.PropertyGetterDescriptor r0 = r10.getGetter()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L12
            org.jetbrains.kotlin.descriptors.annotations.Annotated r0 = (org.jetbrains.kotlin.descriptors.annotations.Annotated) r0
            boolean r0 = androidx.compose.compiler.plugins.kotlin.k1.AnnotationUtilsKt.hasComposableAnnotation(r0)
            if (r0 != r2) goto L12
            r0 = r2
            goto L13
        L12:
            r0 = r1
        L13:
            java.util.Collection r3 = r10.getOverriddenDescriptors()
            boolean r3 = r3.isEmpty()
            r3 = r3 ^ r2
            if (r3 == 0) goto L69
            java.util.Collection r3 = r10.getOverriddenDescriptors()
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.lang.Object r3 = kotlin.collections.CollectionsKt.first(r3)
            org.jetbrains.kotlin.descriptors.PropertyDescriptor r3 = (org.jetbrains.kotlin.descriptors.PropertyDescriptor) r3
            r4 = r3
            org.jetbrains.kotlin.descriptors.annotations.Annotated r4 = (org.jetbrains.kotlin.descriptors.annotations.Annotated) r4
            boolean r4 = androidx.compose.compiler.plugins.kotlin.k1.AnnotationUtilsKt.hasComposableAnnotation(r4)
            if (r4 != 0) goto L49
            org.jetbrains.kotlin.descriptors.PropertyGetterDescriptor r4 = r3.getGetter()
            if (r4 == 0) goto L43
            org.jetbrains.kotlin.descriptors.annotations.Annotated r4 = (org.jetbrains.kotlin.descriptors.annotations.Annotated) r4
            boolean r4 = androidx.compose.compiler.plugins.kotlin.k1.AnnotationUtilsKt.hasComposableAnnotation(r4)
            if (r4 != r2) goto L43
            r4 = r2
            goto L44
        L43:
            r4 = r1
        L44:
            if (r4 == 0) goto L47
            goto L49
        L47:
            r4 = r1
            goto L4a
        L49:
            r4 = r2
        L4a:
            if (r4 == r0) goto L69
            org.jetbrains.kotlin.resolve.BindingTrace r4 = r11.getTrace()
            org.jetbrains.kotlin.diagnostics.DiagnosticFactory1<org.jetbrains.kotlin.com.intellij.psi.PsiElement, java.util.Collection<org.jetbrains.kotlin.descriptors.DeclarationDescriptor>> r5 = androidx.compose.compiler.plugins.kotlin.k1.ComposeErrors.CONFLICTING_OVERLOADS
            r6 = r9
            org.jetbrains.kotlin.com.intellij.psi.PsiElement r6 = (org.jetbrains.kotlin.com.intellij.psi.PsiElement) r6
            r7 = 2
            org.jetbrains.kotlin.descriptors.PropertyDescriptor[] r7 = new org.jetbrains.kotlin.descriptors.PropertyDescriptor[r7]
            r7[r1] = r10
            r7[r2] = r3
            java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r7)
            org.jetbrains.kotlin.diagnostics.ParametrizedDiagnostic r1 = r5.on(r6, r1)
            org.jetbrains.kotlin.diagnostics.Diagnostic r1 = (org.jetbrains.kotlin.diagnostics.Diagnostic) r1
            r4.report(r1)
        L69:
            if (r0 != 0) goto L6c
            return
        L6c:
            org.jetbrains.kotlin.psi.KtExpression r0 = r9.getInitializer()
            org.jetbrains.kotlin.com.intellij.psi.PsiElement r9 = r9.getNameIdentifier()
            if (r0 == 0) goto L87
            if (r9 == 0) goto L87
            org.jetbrains.kotlin.resolve.BindingTrace r0 = r11.getTrace()
            org.jetbrains.kotlin.diagnostics.DiagnosticFactory0<org.jetbrains.kotlin.com.intellij.psi.PsiElement> r1 = androidx.compose.compiler.plugins.kotlin.k1.ComposeErrors.COMPOSABLE_PROPERTY_BACKING_FIELD
            org.jetbrains.kotlin.diagnostics.SimpleDiagnostic r1 = r1.on(r9)
            org.jetbrains.kotlin.diagnostics.Diagnostic r1 = (org.jetbrains.kotlin.diagnostics.Diagnostic) r1
            r0.report(r1)
        L87:
            boolean r10 = r10.isVar()
            if (r10 == 0) goto L9e
            if (r9 == 0) goto L9e
            org.jetbrains.kotlin.resolve.BindingTrace r10 = r11.getTrace()
            org.jetbrains.kotlin.diagnostics.DiagnosticFactory0<org.jetbrains.kotlin.com.intellij.psi.PsiElement> r11 = androidx.compose.compiler.plugins.kotlin.k1.ComposeErrors.COMPOSABLE_VAR
            org.jetbrains.kotlin.diagnostics.SimpleDiagnostic r9 = r11.on(r9)
            org.jetbrains.kotlin.diagnostics.Diagnostic r9 = (org.jetbrains.kotlin.diagnostics.Diagnostic) r9
            r10.report(r9)
        L9e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.compiler.plugins.kotlin.k1.ComposableDeclarationChecker.checkProperty(org.jetbrains.kotlin.psi.KtProperty, org.jetbrains.kotlin.descriptors.PropertyDescriptor, org.jetbrains.kotlin.resolve.checkers.DeclarationCheckerContext):void");
    }

    private final void checkPropertyAccessor(KtPropertyAccessor ktPropertyAccessor, PropertyAccessorDescriptor propertyAccessorDescriptor, DeclarationCheckerContext declarationCheckerContext) {
        PropertyDescriptor correspondingProperty = propertyAccessorDescriptor.getCorrespondingProperty();
        KtProperty parent = ktPropertyAccessor.getParent();
        KtProperty ktProperty = parent instanceof KtProperty ? parent : null;
        if (ktProperty == null) {
            return;
        }
        PsiElement nameIdentifier = ktProperty.getNameIdentifier();
        KtExpression initializer = ktProperty.getInitializer();
        boolean hasComposableAnnotation = AnnotationUtilsKt.hasComposableAnnotation((Annotated) propertyAccessorDescriptor);
        if (!propertyAccessorDescriptor.getOverriddenDescriptors().isEmpty()) {
            PropertyAccessorDescriptor propertyAccessorDescriptor2 = (PropertyAccessorDescriptor) CollectionsKt.first(propertyAccessorDescriptor.getOverriddenDescriptors());
            if (AnnotationUtilsKt.hasComposableAnnotation((Annotated) propertyAccessorDescriptor2) != hasComposableAnnotation) {
                declarationCheckerContext.getTrace().report(ComposeErrors.CONFLICTING_OVERLOADS.on((PsiElement) ktPropertyAccessor, CollectionsKt.listOf((Object[]) new PropertyAccessorDescriptor[]{propertyAccessorDescriptor, propertyAccessorDescriptor2})));
            }
        }
        if (hasComposableAnnotation) {
            if (initializer != null && nameIdentifier != null) {
                declarationCheckerContext.getTrace().report(ComposeErrors.COMPOSABLE_PROPERTY_BACKING_FIELD.on(nameIdentifier));
            }
            if (!correspondingProperty.isVar() || nameIdentifier == null) {
                return;
            }
            declarationCheckerContext.getTrace().report(ComposeErrors.COMPOSABLE_VAR.on(nameIdentifier));
        }
    }

    private final int getArity(FunctionDescriptor functionDescriptor) {
        if (functionDescriptor.getExtensionReceiverParameter() != null) {
            return 1;
        }
        return functionDescriptor.getValueParameters().size() + functionDescriptor.getContextReceiverParameters().size() + 0;
    }
}
