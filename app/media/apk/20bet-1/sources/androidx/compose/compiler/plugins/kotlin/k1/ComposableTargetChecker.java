package androidx.compose.compiler.plugins.kotlin.k1;

import androidx.compose.compiler.plugins.kotlin.inference.ApplierInferencer;
import androidx.compose.compiler.plugins.kotlin.inference.ErrorReporter;
import androidx.compose.compiler.plugins.kotlin.inference.LazyScheme;
import androidx.compose.compiler.plugins.kotlin.inference.LazySchemeStorage;
import androidx.compose.compiler.plugins.kotlin.inference.NodeAdapter;
import androidx.compose.compiler.plugins.kotlin.inference.NodeKind;
import androidx.compose.compiler.plugins.kotlin.inference.Scheme;
import androidx.compose.compiler.plugins.kotlin.inference.TypeAdapter;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.kotlin.com.intellij.psi.PsiElement;
import org.jetbrains.kotlin.container.DslKt;
import org.jetbrains.kotlin.container.StorageComponentContainer;
import org.jetbrains.kotlin.descriptors.CallableDescriptor;
import org.jetbrains.kotlin.descriptors.ModuleDescriptor;
import org.jetbrains.kotlin.descriptors.ValueParameterDescriptor;
import org.jetbrains.kotlin.extensions.StorageComponentContainerContributor;
import org.jetbrains.kotlin.platform.TargetPlatform;
import org.jetbrains.kotlin.psi.KtExpression;
import org.jetbrains.kotlin.psi.KtFunctionLiteral;
import org.jetbrains.kotlin.psi.KtLabeledExpression;
import org.jetbrains.kotlin.psi.KtLambdaArgument;
import org.jetbrains.kotlin.psi.KtLambdaExpression;
import org.jetbrains.kotlin.psi.KtReferenceExpression;
import org.jetbrains.kotlin.resolve.BindingContext;
import org.jetbrains.kotlin.resolve.calls.checkers.CallChecker;
import org.jetbrains.kotlin.resolve.calls.checkers.CallCheckerContext;
import org.jetbrains.kotlin.resolve.calls.model.ResolvedCall;
import org.jetbrains.kotlin.resolve.calls.model.VariableAsFunctionResolvedCall;
import org.jetbrains.kotlin.resolve.scopes.receivers.ExpressionReceiver;
/* compiled from: ComposableTargetChecker.kt */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J$\u0010\u000f\u001a\u00020\u00102\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u00122\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0005H\u0016J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0018\u0010\u0018\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u001a\u0010\u001a\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0018\u0010\u001d\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J \u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0016J\u0014\u0010%\u001a\u00020\t2\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0012H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/k1/ComposableTargetChecker;", "Lorg/jetbrains/kotlin/resolve/calls/checkers/CallChecker;", "Lorg/jetbrains/kotlin/extensions/StorageComponentContainerContributor;", "()V", "callContext", "Lorg/jetbrains/kotlin/resolve/calls/checkers/CallCheckerContext;", "infer", "Landroidx/compose/compiler/plugins/kotlin/inference/ApplierInferencer;", "Landroidx/compose/compiler/plugins/kotlin/k1/InferenceNodeType;", "Landroidx/compose/compiler/plugins/kotlin/k1/InferenceNode;", "argumentToInferenceNode", "descriptor", "Lorg/jetbrains/kotlin/descriptors/ValueParameterDescriptor;", "element", "Lorg/jetbrains/kotlin/com/intellij/psi/PsiElement;", "check", "", "resolvedCall", "Lorg/jetbrains/kotlin/resolve/calls/model/ResolvedCall;", "reportOn", "context", "containerNodeOf", "Landroidx/compose/compiler/plugins/kotlin/k1/PsiElementNode;", "containerOf", "descriptorToInferenceNode", "Lorg/jetbrains/kotlin/descriptors/CallableDescriptor;", "findParameterReferenceOrNull", "lambdaOrNull", "Lorg/jetbrains/kotlin/psi/KtFunctionLiteral;", "parameterDescriptorToInferenceNode", "registerModuleComponents", TtmlNode.RUBY_CONTAINER, "Lorg/jetbrains/kotlin/container/StorageComponentContainer;", "platform", "Lorg/jetbrains/kotlin/platform/TargetPlatform;", "moduleDescriptor", "Lorg/jetbrains/kotlin/descriptors/ModuleDescriptor;", "resolvedCallToInferenceNode", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ComposableTargetChecker implements CallChecker, StorageComponentContainerContributor {
    private CallCheckerContext callContext;
    private final ApplierInferencer<InferenceNodeType, InferenceNode> infer = new ApplierInferencer<>(new TypeAdapter<InferenceNodeType>() { // from class: androidx.compose.compiler.plugins.kotlin.k1.ComposableTargetChecker$infer$1
        @Override // androidx.compose.compiler.plugins.kotlin.inference.TypeAdapter
        public Scheme currentInferredSchemeOf(InferenceNodeType inferenceNodeType) {
            return null;
        }

        @Override // androidx.compose.compiler.plugins.kotlin.inference.TypeAdapter
        public void updatedInferredScheme(InferenceNodeType inferenceNodeType, Scheme scheme) {
        }

        @Override // androidx.compose.compiler.plugins.kotlin.inference.TypeAdapter
        public Scheme declaredSchemaOf(InferenceNodeType inferenceNodeType) {
            CallCheckerContext callCheckerContext;
            callCheckerContext = ComposableTargetChecker.this.callContext;
            if (callCheckerContext == null) {
                Intrinsics.throwUninitializedPropertyAccessException("callContext");
                callCheckerContext = null;
            }
            return inferenceNodeType.toScheme(callCheckerContext);
        }
    }, new NodeAdapter<InferenceNodeType, InferenceNode>() { // from class: androidx.compose.compiler.plugins.kotlin.k1.ComposableTargetChecker$infer$2
        @Override // androidx.compose.compiler.plugins.kotlin.inference.NodeAdapter
        public InferenceNode referencedContainerOf(InferenceNode inferenceNode) {
            return null;
        }

        @Override // androidx.compose.compiler.plugins.kotlin.inference.NodeAdapter
        public InferenceNode containerOf(InferenceNode inferenceNode) {
            PsiElementNode containerNodeOf;
            containerNodeOf = ComposableTargetChecker.this.containerNodeOf(inferenceNode.getElement());
            return containerNodeOf != null ? containerNodeOf : inferenceNode;
        }

        @Override // androidx.compose.compiler.plugins.kotlin.inference.NodeAdapter
        public NodeKind kindOf(InferenceNode inferenceNode) {
            return inferenceNode.getKind();
        }

        @Override // androidx.compose.compiler.plugins.kotlin.inference.NodeAdapter
        public int schemeParameterIndexOf(InferenceNode inferenceNode, InferenceNode inferenceNode2) {
            ResolvedPsiParameterReference resolvedPsiParameterReference = inferenceNode instanceof ResolvedPsiParameterReference ? (ResolvedPsiParameterReference) inferenceNode : null;
            if (resolvedPsiParameterReference == null || !Intrinsics.areEqual(resolvedPsiParameterReference.getContainer(), inferenceNode2.getElement())) {
                return -1;
            }
            return resolvedPsiParameterReference.getIndex();
        }

        @Override // androidx.compose.compiler.plugins.kotlin.inference.NodeAdapter
        public InferenceNodeType typeOf(InferenceNode inferenceNode) {
            return inferenceNode.getType();
        }
    }, new LazySchemeStorage<InferenceNode>() { // from class: androidx.compose.compiler.plugins.kotlin.k1.ComposableTargetChecker$infer$4
        @Override // androidx.compose.compiler.plugins.kotlin.inference.LazySchemeStorage
        public LazyScheme getLazyScheme(InferenceNode inferenceNode) {
            CallCheckerContext callCheckerContext;
            callCheckerContext = ComposableTargetChecker.this.callContext;
            if (callCheckerContext == null) {
                Intrinsics.throwUninitializedPropertyAccessException("callContext");
                callCheckerContext = null;
            }
            return (LazyScheme) callCheckerContext.getTrace().getBindingContext().get(FrontendWritableSlices.INSTANCE.getCOMPOSE_LAZY_SCHEME(), inferenceNode.getType());
        }

        @Override // androidx.compose.compiler.plugins.kotlin.inference.LazySchemeStorage
        public void storeLazyScheme(InferenceNode inferenceNode, LazyScheme lazyScheme) {
            CallCheckerContext callCheckerContext;
            callCheckerContext = ComposableTargetChecker.this.callContext;
            if (callCheckerContext == null) {
                Intrinsics.throwUninitializedPropertyAccessException("callContext");
                callCheckerContext = null;
            }
            callCheckerContext.getTrace().record(FrontendWritableSlices.INSTANCE.getCOMPOSE_LAZY_SCHEME(), inferenceNode.getType(), lazyScheme);
        }
    }, new ErrorReporter<InferenceNode>() { // from class: androidx.compose.compiler.plugins.kotlin.k1.ComposableTargetChecker$infer$3
        @Override // androidx.compose.compiler.plugins.kotlin.inference.ErrorReporter
        public void log(InferenceNode inferenceNode, String str) {
        }

        /* JADX WARN: Removed duplicated region for block: B:30:0x007f A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private final java.lang.String descriptionFrom(java.lang.String r6) {
            /*
                r5 = this;
                org.jetbrains.kotlin.name.FqName r0 = new org.jetbrains.kotlin.name.FqName
                r0.<init>(r6)
                androidx.compose.compiler.plugins.kotlin.k1.ComposableTargetChecker r1 = androidx.compose.compiler.plugins.kotlin.k1.ComposableTargetChecker.this
                org.jetbrains.kotlin.resolve.calls.checkers.CallCheckerContext r1 = androidx.compose.compiler.plugins.kotlin.k1.ComposableTargetChecker.access$getCallContext$p(r1)
                r2 = 0
                if (r1 != 0) goto L15
                java.lang.String r1 = "callContext"
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
                r1 = r2
            L15:
                org.jetbrains.kotlin.descriptors.ModuleDescriptor r1 = r1.getModuleDescriptor()
                org.jetbrains.kotlin.name.ClassId r0 = org.jetbrains.kotlin.name.ClassId.topLevel(r0)
                org.jetbrains.kotlin.descriptors.ClassDescriptor r0 = org.jetbrains.kotlin.descriptors.FindClassInModuleKt.findClassAcrossModuleDependencies(r1, r0)
                if (r0 == 0) goto L84
                org.jetbrains.kotlin.descriptors.annotations.Annotations r0 = r0.getAnnotations()
                androidx.compose.compiler.plugins.kotlin.ComposeFqNames r1 = androidx.compose.compiler.plugins.kotlin.ComposeFqNames.INSTANCE
                org.jetbrains.kotlin.name.FqName r1 = r1.getComposableTargetMarker()
                org.jetbrains.kotlin.descriptors.annotations.AnnotationDescriptor r0 = r0.findAnnotation(r1)
                if (r0 == 0) goto L80
                java.util.Map r0 = r0.getAllValueArguments()
                java.util.Set r0 = r0.entrySet()
                java.util.Iterator r0 = r0.iterator()
            L3f:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L80
                java.lang.Object r1 = r0.next()
                java.util.Map$Entry r1 = (java.util.Map.Entry) r1
                java.lang.Object r3 = r1.getKey()
                org.jetbrains.kotlin.name.Name r3 = (org.jetbrains.kotlin.name.Name) r3
                boolean r4 = r3.isSpecial()
                if (r4 != 0) goto L7c
                java.lang.String r3 = r3.getIdentifier()
                androidx.compose.compiler.plugins.kotlin.ComposeFqNames r4 = androidx.compose.compiler.plugins.kotlin.ComposeFqNames.INSTANCE
                java.lang.String r4 = r4.getComposableTargetMarkerDescription()
                boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
                if (r3 == 0) goto L7c
                java.lang.Object r1 = r1.getValue()
                boolean r3 = r1 instanceof org.jetbrains.kotlin.resolve.constants.StringValue
                if (r3 == 0) goto L72
                org.jetbrains.kotlin.resolve.constants.StringValue r1 = (org.jetbrains.kotlin.resolve.constants.StringValue) r1
                goto L73
            L72:
                r1 = r2
            L73:
                if (r1 == 0) goto L7c
                java.lang.Object r1 = r1.getValue()
                java.lang.String r1 = (java.lang.String) r1
                goto L7d
            L7c:
                r1 = r2
            L7d:
                if (r1 == 0) goto L3f
                r2 = r1
            L80:
                if (r2 != 0) goto L83
                goto L84
            L83:
                r6 = r2
            L84:
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.compiler.plugins.kotlin.k1.ComposableTargetChecker$infer$3.descriptionFrom(java.lang.String):java.lang.String");
        }

        @Override // androidx.compose.compiler.plugins.kotlin.inference.ErrorReporter
        public void reportCallError(InferenceNode inferenceNode, String str, String str2) {
            CallCheckerContext callCheckerContext;
            if (Intrinsics.areEqual(str, str2)) {
                return;
            }
            String descriptionFrom = descriptionFrom(str);
            String descriptionFrom2 = descriptionFrom(str2);
            callCheckerContext = ComposableTargetChecker.this.callContext;
            if (callCheckerContext == null) {
                Intrinsics.throwUninitializedPropertyAccessException("callContext");
                callCheckerContext = null;
            }
            callCheckerContext.getTrace().report(ComposeErrors.COMPOSE_APPLIER_CALL_MISMATCH.on(inferenceNode.getElement(), descriptionFrom, descriptionFrom2));
        }

        @Override // androidx.compose.compiler.plugins.kotlin.inference.ErrorReporter
        public void reportParameterError(InferenceNode inferenceNode, int i, String str, String str2) {
            CallCheckerContext callCheckerContext;
            if (Intrinsics.areEqual(str, str2)) {
                return;
            }
            String descriptionFrom = descriptionFrom(str);
            String descriptionFrom2 = descriptionFrom(str2);
            callCheckerContext = ComposableTargetChecker.this.callContext;
            if (callCheckerContext == null) {
                Intrinsics.throwUninitializedPropertyAccessException("callContext");
                callCheckerContext = null;
            }
            callCheckerContext.getTrace().report(ComposeErrors.COMPOSE_APPLIER_PARAMETER_MISMATCH.on(inferenceNode.getElement(), descriptionFrom, descriptionFrom2));
        }
    });

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0037, code lost:
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final org.jetbrains.kotlin.com.intellij.psi.PsiElement containerOf(org.jetbrains.kotlin.com.intellij.psi.PsiElement r4) {
        /*
            r3 = this;
            org.jetbrains.kotlin.com.intellij.psi.PsiElement r4 = r4.getParent()
        L4:
            r0 = 0
            if (r4 == 0) goto L37
            boolean r1 = r4 instanceof org.jetbrains.kotlin.psi.KtLambdaExpression
            r2 = 1
            if (r1 == 0) goto Le
            r1 = r2
            goto L10
        Le:
            boolean r1 = r4 instanceof org.jetbrains.kotlin.psi.KtFunction
        L10:
            if (r1 == 0) goto L14
            r1 = r2
            goto L16
        L14:
            boolean r1 = r4 instanceof org.jetbrains.kotlin.psi.KtProperty
        L16:
            if (r1 == 0) goto L1a
            r1 = r2
            goto L1c
        L1a:
            boolean r1 = r4 instanceof org.jetbrains.kotlin.psi.KtPropertyAccessor
        L1c:
            if (r1 == 0) goto L1f
            return r4
        L1f:
            boolean r1 = r4 instanceof org.jetbrains.kotlin.psi.KtClass
            if (r1 == 0) goto L24
            goto L26
        L24:
            boolean r2 = r4 instanceof org.jetbrains.kotlin.psi.KtFile
        L26:
            if (r2 != 0) goto L37
            org.jetbrains.kotlin.com.intellij.psi.PsiElement r4 = r4.getParent()
            boolean r1 = r4 instanceof org.jetbrains.kotlin.psi.KtElement
            if (r1 == 0) goto L33
            r0 = r4
            org.jetbrains.kotlin.psi.KtElement r0 = (org.jetbrains.kotlin.psi.KtElement) r0
        L33:
            r4 = r0
            org.jetbrains.kotlin.com.intellij.psi.PsiElement r4 = (org.jetbrains.kotlin.com.intellij.psi.PsiElement) r4
            goto L4
        L37:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.compiler.plugins.kotlin.k1.ComposableTargetChecker.containerOf(org.jetbrains.kotlin.com.intellij.psi.PsiElement):org.jetbrains.kotlin.com.intellij.psi.PsiElement");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PsiElementNode containerNodeOf(PsiElement psiElement) {
        PsiElement containerOf = containerOf(psiElement);
        CallCheckerContext callCheckerContext = null;
        if (containerOf != null) {
            CallCheckerContext callCheckerContext2 = this.callContext;
            if (callCheckerContext2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("callContext");
            } else {
                callCheckerContext = callCheckerContext2;
            }
            return new PsiElementNode(containerOf, callCheckerContext.getTrace().getBindingContext());
        }
        return null;
    }

    public void registerModuleComponents(StorageComponentContainer storageComponentContainer, TargetPlatform targetPlatform, ModuleDescriptor moduleDescriptor) {
        DslKt.useInstance(storageComponentContainer, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x005c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0030 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void check(org.jetbrains.kotlin.resolve.calls.model.ResolvedCall<?> r8, org.jetbrains.kotlin.com.intellij.psi.PsiElement r9, org.jetbrains.kotlin.resolve.calls.checkers.CallCheckerContext r10) {
        /*
            r7 = this;
            boolean r0 = androidx.compose.compiler.plugins.kotlin.k1.ComposableCallCheckerKt.isComposableInvocation(r8)
            if (r0 != 0) goto L7
            return
        L7:
            r7.callContext = r10
            r0 = 0
            if (r10 != 0) goto L13
            java.lang.String r10 = "callContext"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r10)
            r10 = r0
        L13:
            org.jetbrains.kotlin.resolve.BindingTrace r10 = r10.getTrace()
            org.jetbrains.kotlin.resolve.BindingContext r10 = r10.getBindingContext()
            org.jetbrains.kotlin.descriptors.CallableDescriptor r1 = r8.getCandidateDescriptor()
            java.util.List r1 = r1.getValueParameters()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Collection r2 = (java.util.Collection) r2
            java.util.Iterator r1 = r1.iterator()
        L30:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L60
            java.lang.Object r3 = r1.next()
            r4 = r3
            org.jetbrains.kotlin.descriptors.ValueParameterDescriptor r4 = (org.jetbrains.kotlin.descriptors.ValueParameterDescriptor) r4
            org.jetbrains.kotlin.types.KotlinType r5 = r4.getType()
            boolean r5 = org.jetbrains.kotlin.builtins.FunctionTypesKt.isFunctionType(r5)
            if (r5 == 0) goto L51
            org.jetbrains.kotlin.types.KotlinType r5 = r4.getType()
            boolean r5 = androidx.compose.compiler.plugins.kotlin.k1.AnnotationUtilsKt.hasComposableAnnotation(r5)
            if (r5 != 0) goto L57
        L51:
            boolean r4 = androidx.compose.compiler.plugins.kotlin.k1.ComposableTargetCheckerKt.access$isSamComposable(r4)
            if (r4 == 0) goto L59
        L57:
            r4 = 1
            goto L5a
        L59:
            r4 = 0
        L5a:
            if (r4 == 0) goto L30
            r2.add(r3)
            goto L30
        L60:
            java.util.List r2 = (java.util.List) r2
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r1 = new java.util.ArrayList
            r3 = 10
            int r3 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r2, r3)
            r1.<init>(r3)
            java.util.Collection r1 = (java.util.Collection) r1
            java.util.Iterator r2 = r2.iterator()
        L75:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto Le0
            java.lang.Object r3 = r2.next()
            org.jetbrains.kotlin.descriptors.ValueParameterDescriptor r3 = (org.jetbrains.kotlin.descriptors.ValueParameterDescriptor) r3
            java.util.Map r4 = r8.getValueArguments()
            java.util.Set r4 = r4.entrySet()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L8f:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto Lad
            java.lang.Object r5 = r4.next()
            r6 = r5
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            java.lang.Object r6 = r6.getKey()
            org.jetbrains.kotlin.descriptors.ValueParameterDescriptor r6 = (org.jetbrains.kotlin.descriptors.ValueParameterDescriptor) r6
            org.jetbrains.kotlin.descriptors.ValueParameterDescriptor r6 = r6.getOriginal()
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r3)
            if (r6 == 0) goto L8f
            goto Lae
        Lad:
            r5 = r0
        Lae:
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            if (r5 == 0) goto Lb9
            java.lang.Object r4 = r5.getValue()
            org.jetbrains.kotlin.resolve.calls.model.ResolvedValueArgument r4 = (org.jetbrains.kotlin.resolve.calls.model.ResolvedValueArgument) r4
            goto Lba
        Lb9:
            r4 = r0
        Lba:
            boolean r5 = r4 instanceof org.jetbrains.kotlin.resolve.calls.model.ExpressionValueArgument
            if (r5 == 0) goto Ld5
            org.jetbrains.kotlin.resolve.calls.model.ExpressionValueArgument r4 = (org.jetbrains.kotlin.resolve.calls.model.ExpressionValueArgument) r4
            org.jetbrains.kotlin.psi.ValueArgument r4 = r4.getValueArgument()
            if (r4 == 0) goto Lcf
            org.jetbrains.kotlin.psi.KtElement r4 = r4.asElement()
            if (r4 == 0) goto Lcf
            org.jetbrains.kotlin.com.intellij.psi.PsiElement r4 = (org.jetbrains.kotlin.com.intellij.psi.PsiElement) r4
            goto Ld0
        Lcf:
            r4 = r9
        Ld0:
            androidx.compose.compiler.plugins.kotlin.k1.InferenceNode r3 = r7.argumentToInferenceNode(r3, r4)
            goto Ldc
        Ld5:
            androidx.compose.compiler.plugins.kotlin.k1.PsiElementNode r3 = new androidx.compose.compiler.plugins.kotlin.k1.PsiElementNode
            r3.<init>(r9, r10)
            androidx.compose.compiler.plugins.kotlin.k1.InferenceNode r3 = (androidx.compose.compiler.plugins.kotlin.k1.InferenceNode) r3
        Ldc:
            r1.add(r3)
            goto L75
        Le0:
            java.util.List r1 = (java.util.List) r1
            androidx.compose.compiler.plugins.kotlin.inference.ApplierInferencer<androidx.compose.compiler.plugins.kotlin.k1.InferenceNodeType, androidx.compose.compiler.plugins.kotlin.k1.InferenceNode> r0 = r7.infer
            androidx.compose.compiler.plugins.kotlin.k1.PsiElementNode r2 = new androidx.compose.compiler.plugins.kotlin.k1.PsiElementNode
            r2.<init>(r9, r10)
            androidx.compose.compiler.plugins.kotlin.k1.InferenceNode r8 = r7.resolvedCallToInferenceNode(r8)
            r0.visitCall(r2, r8, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.compiler.plugins.kotlin.k1.ComposableTargetChecker.check(org.jetbrains.kotlin.resolve.calls.model.ResolvedCall, org.jetbrains.kotlin.com.intellij.psi.PsiElement, org.jetbrains.kotlin.resolve.calls.checkers.CallCheckerContext):void");
    }

    private final InferenceNode resolvedCallToInferenceNode(ResolvedCall<?> resolvedCall) {
        if (resolvedCall instanceof VariableAsFunctionResolvedCall) {
            return descriptorToInferenceNode(((VariableAsFunctionResolvedCall) resolvedCall).getVariableCall().getCandidateDescriptor(), (PsiElement) resolvedCall.getCall().getCallElement());
        }
        ExpressionReceiver dispatchReceiver = resolvedCall.getDispatchReceiver();
        InferenceNode inferenceNode = null;
        ExpressionReceiver expressionReceiver = dispatchReceiver instanceof ExpressionReceiver ? dispatchReceiver : null;
        KtExpression expression = expressionReceiver != null ? expressionReceiver.getExpression() : null;
        KtReferenceExpression ktReferenceExpression = expression instanceof KtReferenceExpression ? (KtReferenceExpression) expression : null;
        if (ktReferenceExpression != null) {
            CallCheckerContext callCheckerContext = this.callContext;
            if (callCheckerContext == null) {
                Intrinsics.throwUninitializedPropertyAccessException("callContext");
                callCheckerContext = null;
            }
            Object obj = callCheckerContext.getTrace().get(BindingContext.REFERENCE_TARGET, ktReferenceExpression);
            CallableDescriptor callableDescriptor = obj instanceof CallableDescriptor ? (CallableDescriptor) obj : null;
            if (callableDescriptor != null) {
                inferenceNode = descriptorToInferenceNode(callableDescriptor, (PsiElement) resolvedCall.getCall().getCallElement());
            }
        }
        return inferenceNode == null ? descriptorToInferenceNode(resolvedCall.getResultingDescriptor(), (PsiElement) resolvedCall.getCall().getCallElement()) : inferenceNode;
    }

    private final InferenceNode argumentToInferenceNode(ValueParameterDescriptor valueParameterDescriptor, PsiElement psiElement) {
        CallCheckerContext callCheckerContext = this.callContext;
        if (callCheckerContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callContext");
            callCheckerContext = null;
        }
        BindingContext bindingContext = callCheckerContext.getTrace().getBindingContext();
        PsiElement lambdaOrNull = lambdaOrNull(psiElement);
        if (lambdaOrNull != null) {
            return new PsiElementNode(lambdaOrNull, bindingContext);
        }
        InferenceNode findParameterReferenceOrNull = findParameterReferenceOrNull(valueParameterDescriptor, psiElement);
        return findParameterReferenceOrNull != null ? findParameterReferenceOrNull : new PsiElementNode(psiElement, bindingContext);
    }

    private final KtFunctionLiteral lambdaOrNull(PsiElement psiElement) {
        PsiElement[] children;
        KtLambdaArgument ktLambdaArgument = psiElement instanceof KtLambdaArgument ? (KtLambdaArgument) psiElement : null;
        PsiElement psiElement2 = (ktLambdaArgument == null || (children = ktLambdaArgument.getChildren()) == null) ? null : (PsiElement) ArraysKt.singleOrNull(children);
        while (psiElement2 != null) {
            if (psiElement2 instanceof KtLabeledExpression) {
                psiElement2 = ((KtLabeledExpression) psiElement2).getLastChild();
            } else if (psiElement2 instanceof KtFunctionLiteral) {
                return (KtFunctionLiteral) psiElement2;
            } else {
                if (!(psiElement2 instanceof KtLambdaExpression)) {
                    Class<?> cls = psiElement2.getClass();
                    throw new Error("Unknown type: " + cls);
                }
                psiElement2 = (PsiElement) ArraysKt.single(((KtLambdaExpression) psiElement2).getChildren());
            }
        }
        return null;
    }

    private final InferenceNode descriptorToInferenceNode(CallableDescriptor callableDescriptor, PsiElement psiElement) {
        if (callableDescriptor instanceof ValueParameterDescriptor) {
            return parameterDescriptorToInferenceNode((ValueParameterDescriptor) callableDescriptor, psiElement);
        }
        CallableDescriptor original = callableDescriptor.getOriginal();
        if (original instanceof ValueParameterDescriptor) {
            return parameterDescriptorToInferenceNode((ValueParameterDescriptor) original, psiElement);
        }
        return new ResolvedPsiElementNode(psiElement, new InferenceDescriptorType(callableDescriptor));
    }

    private final InferenceNode parameterDescriptorToInferenceNode(ValueParameterDescriptor valueParameterDescriptor, PsiElement psiElement) {
        InferenceNode findParameterReferenceOrNull = findParameterReferenceOrNull(valueParameterDescriptor, psiElement);
        if (findParameterReferenceOrNull == null) {
            CallCheckerContext callCheckerContext = this.callContext;
            if (callCheckerContext == null) {
                Intrinsics.throwUninitializedPropertyAccessException("callContext");
                callCheckerContext = null;
            }
            return new PsiElementNode(psiElement, callCheckerContext.getTrace().getBindingContext());
        }
        return findParameterReferenceOrNull;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x003b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final androidx.compose.compiler.plugins.kotlin.k1.InferenceNode findParameterReferenceOrNull(org.jetbrains.kotlin.descriptors.ValueParameterDescriptor r8, org.jetbrains.kotlin.com.intellij.psi.PsiElement r9) {
        /*
            r7 = this;
            org.jetbrains.kotlin.resolve.calls.checkers.CallCheckerContext r0 = r7.callContext
            r1 = 0
            if (r0 != 0) goto Lc
            java.lang.String r0 = "callContext"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r1
        Lc:
            org.jetbrains.kotlin.resolve.BindingTrace r0 = r0.getTrace()
            org.jetbrains.kotlin.resolve.BindingContext r0 = r0.getBindingContext()
            org.jetbrains.kotlin.descriptors.CallableDescriptor r2 = r8.getContainingDeclaration()
            androidx.compose.compiler.plugins.kotlin.k1.PsiElementNode r3 = r7.containerNodeOf(r9)
            androidx.compose.compiler.plugins.kotlin.k1.InferenceNode r3 = (androidx.compose.compiler.plugins.kotlin.k1.InferenceNode) r3
        L1e:
            if (r3 == 0) goto L87
            androidx.compose.compiler.plugins.kotlin.k1.InferenceNodeType r4 = r3.getType()
            boolean r4 = r4.isTypeFor(r2)
            if (r4 == 0) goto L7c
            java.util.List r1 = r2.getValueParameters()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Collection r2 = (java.util.Collection) r2
            java.util.Iterator r1 = r1.iterator()
        L3b:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L61
            java.lang.Object r4 = r1.next()
            r5 = r4
            org.jetbrains.kotlin.descriptors.ValueParameterDescriptor r5 = (org.jetbrains.kotlin.descriptors.ValueParameterDescriptor) r5
            r6 = r5
            org.jetbrains.kotlin.descriptors.CallableDescriptor r6 = (org.jetbrains.kotlin.descriptors.CallableDescriptor) r6
            boolean r6 = androidx.compose.compiler.plugins.kotlin.k1.ComposableCallCheckerKt.isComposableCallable(r6, r0)
            if (r6 != 0) goto L5a
            boolean r5 = androidx.compose.compiler.plugins.kotlin.k1.ComposableTargetCheckerKt.access$isSamComposable(r5)
            if (r5 == 0) goto L58
            goto L5a
        L58:
            r5 = 0
            goto L5b
        L5a:
            r5 = 1
        L5b:
            if (r5 == 0) goto L3b
            r2.add(r4)
            goto L3b
        L61:
            java.util.List r2 = (java.util.List) r2
            int r0 = r2.indexOf(r8)
            androidx.compose.compiler.plugins.kotlin.k1.ResolvedPsiParameterReference r1 = new androidx.compose.compiler.plugins.kotlin.k1.ResolvedPsiParameterReference
            androidx.compose.compiler.plugins.kotlin.k1.InferenceDescriptorType r2 = new androidx.compose.compiler.plugins.kotlin.k1.InferenceDescriptorType
            org.jetbrains.kotlin.descriptors.CallableDescriptor r8 = (org.jetbrains.kotlin.descriptors.CallableDescriptor) r8
            r2.<init>(r8)
            androidx.compose.compiler.plugins.kotlin.k1.InferenceNodeType r2 = (androidx.compose.compiler.plugins.kotlin.k1.InferenceNodeType) r2
            org.jetbrains.kotlin.com.intellij.psi.PsiElement r8 = r3.getElement()
            r1.<init>(r9, r2, r0, r8)
            androidx.compose.compiler.plugins.kotlin.k1.InferenceNode r1 = (androidx.compose.compiler.plugins.kotlin.k1.InferenceNode) r1
            return r1
        L7c:
            org.jetbrains.kotlin.com.intellij.psi.PsiElement r3 = r3.getElement()
            androidx.compose.compiler.plugins.kotlin.k1.PsiElementNode r3 = r7.containerNodeOf(r3)
            androidx.compose.compiler.plugins.kotlin.k1.InferenceNode r3 = (androidx.compose.compiler.plugins.kotlin.k1.InferenceNode) r3
            goto L1e
        L87:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.compiler.plugins.kotlin.k1.ComposableTargetChecker.findParameterReferenceOrNull(org.jetbrains.kotlin.descriptors.ValueParameterDescriptor, org.jetbrains.kotlin.com.intellij.psi.PsiElement):androidx.compose.compiler.plugins.kotlin.k1.InferenceNode");
    }
}
