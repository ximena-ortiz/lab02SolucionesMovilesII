package androidx.compose.compiler.plugins.kotlin.lower;

import androidx.compose.compiler.plugins.kotlin.ComposeFqNames;
import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.kotlin.backend.common.extensions.IrPluginContext;
import org.jetbrains.kotlin.backend.common.extensions.IrPluginContextImpl;
import org.jetbrains.kotlin.com.intellij.openapi.progress.ProcessCanceledException;
import org.jetbrains.kotlin.descriptors.SourceElement;
import org.jetbrains.kotlin.ir.IrElement;
import org.jetbrains.kotlin.ir.builders.declarations.DeclarationBuildersKt;
import org.jetbrains.kotlin.ir.declarations.IrAttributeContainer;
import org.jetbrains.kotlin.ir.declarations.IrClass;
import org.jetbrains.kotlin.ir.declarations.IrConstructor;
import org.jetbrains.kotlin.ir.declarations.IrDeclaration;
import org.jetbrains.kotlin.ir.declarations.IrDeclarationOrigin;
import org.jetbrains.kotlin.ir.declarations.IrDeclarationParent;
import org.jetbrains.kotlin.ir.declarations.IrDeclarationsKt;
import org.jetbrains.kotlin.ir.declarations.IrFile;
import org.jetbrains.kotlin.ir.declarations.IrFunction;
import org.jetbrains.kotlin.ir.declarations.IrProperty;
import org.jetbrains.kotlin.ir.declarations.IrSimpleFunction;
import org.jetbrains.kotlin.ir.declarations.IrValueParameter;
import org.jetbrains.kotlin.ir.expressions.IrBranch;
import org.jetbrains.kotlin.ir.expressions.IrCall;
import org.jetbrains.kotlin.ir.expressions.IrConstructorCall;
import org.jetbrains.kotlin.ir.expressions.IrExpression;
import org.jetbrains.kotlin.ir.expressions.IrMemberAccessExpression;
import org.jetbrains.kotlin.ir.expressions.IrWhen;
import org.jetbrains.kotlin.ir.expressions.impl.IrCallImpl;
import org.jetbrains.kotlin.ir.expressions.impl.IrConstructorCallImpl;
import org.jetbrains.kotlin.ir.expressions.impl.IrIfThenElseImpl;
import org.jetbrains.kotlin.ir.symbols.IrFunctionSymbol;
import org.jetbrains.kotlin.ir.symbols.IrPropertySymbol;
import org.jetbrains.kotlin.ir.symbols.IrSimpleFunctionSymbol;
import org.jetbrains.kotlin.ir.types.IrSimpleType;
import org.jetbrains.kotlin.ir.types.IrType;
import org.jetbrains.kotlin.ir.types.IrTypeArgument;
import org.jetbrains.kotlin.ir.types.IrTypesKt;
import org.jetbrains.kotlin.ir.util.AdditionalIrUtilsKt;
import org.jetbrains.kotlin.ir.util.DeepCopySymbolRemapper;
import org.jetbrains.kotlin.ir.util.IrTypeUtilsKt;
import org.jetbrains.kotlin.ir.util.IrUtilsKt;
import org.jetbrains.kotlin.ir.util.PatchDeclarationParentsKt;
import org.jetbrains.kotlin.ir.util.SymbolRemapper;
import org.jetbrains.kotlin.ir.util.SymbolRenamer;
import org.jetbrains.kotlin.ir.util.TypeRemapper;
import org.jetbrains.kotlin.ir.visitors.IrElementTransformer;
/* compiled from: ComposableTypeRemapper.kt */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0002J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0016J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0011\u001a\u00020\u001fH\u0016J\u001c\u0010 \u001a\u00020!*\u0006\u0012\u0002\b\u00030\"2\n\u0010#\u001a\u0006\u0012\u0002\b\u00030\"H\u0002J\f\u0010$\u001a\u00020\f*\u00020\u0013H\u0002J\f\u0010%\u001a\u00020\f*\u00020\u000eH\u0002J\f\u0010&\u001a\u00020\f*\u00020\u0013H\u0002J\f\u0010\u000b\u001a\u00020\f*\u00020'H\u0002J'\u0010(\u001a\u0002H)\"\f\b\u0000\u0010)*\u0006\u0012\u0002\b\u00030\"*\u0002H)2\u0006\u0010*\u001a\u0002H)H\u0002¢\u0006\u0002\u0010+J'\u0010,\u001a\u00020!\"\f\b\u0000\u0010)*\u0006\u0012\u0002\b\u00030\"*\u0002H)2\u0006\u0010*\u001a\u0002H)H\u0002¢\u0006\u0002\u0010-R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/lower/DeepCopyIrTreeWithRemappedComposableTypes;", "Landroidx/compose/compiler/plugins/kotlin/lower/DeepCopyPreservingMetadata;", "context", "Lorg/jetbrains/kotlin/backend/common/extensions/IrPluginContext;", "symbolRemapper", "Lorg/jetbrains/kotlin/ir/util/DeepCopySymbolRemapper;", "typeRemapper", "Lorg/jetbrains/kotlin/ir/util/TypeRemapper;", "symbolRenamer", "Lorg/jetbrains/kotlin/ir/util/SymbolRenamer;", "(Lorg/jetbrains/kotlin/backend/common/extensions/IrPluginContext;Lorg/jetbrains/kotlin/ir/util/DeepCopySymbolRemapper;Lorg/jetbrains/kotlin/ir/util/TypeRemapper;Lorg/jetbrains/kotlin/ir/util/SymbolRenamer;)V", "needsComposableRemapping", "", "type", "Lorg/jetbrains/kotlin/ir/types/IrType;", "shallowCopyCall", "Lorg/jetbrains/kotlin/ir/expressions/IrCall;", "expression", "newCallee", "Lorg/jetbrains/kotlin/ir/symbols/IrSimpleFunctionSymbol;", "visitCall", "visitConstructorCall", "Lorg/jetbrains/kotlin/ir/expressions/IrConstructorCall;", "visitFile", "Lorg/jetbrains/kotlin/ir/declarations/IrFile;", "declaration", "visitProperty", "Lorg/jetbrains/kotlin/ir/declarations/IrProperty;", "visitSimpleFunction", "Lorg/jetbrains/kotlin/ir/declarations/IrSimpleFunction;", "visitWhen", "Lorg/jetbrains/kotlin/ir/expressions/IrWhen;", "copyRemappedTypeArgumentsFrom", "", "Lorg/jetbrains/kotlin/ir/expressions/IrMemberAccessExpression;", "other", "isBoundButNotRemapped", "isComposable", "isRemappedAndBound", "Lorg/jetbrains/kotlin/ir/declarations/IrFunction;", "transformReceiverArguments", ExifInterface.GPS_DIRECTION_TRUE, "original", "(Lorg/jetbrains/kotlin/ir/expressions/IrMemberAccessExpression;Lorg/jetbrains/kotlin/ir/expressions/IrMemberAccessExpression;)Lorg/jetbrains/kotlin/ir/expressions/IrMemberAccessExpression;", "transformValueArguments", "(Lorg/jetbrains/kotlin/ir/expressions/IrMemberAccessExpression;Lorg/jetbrains/kotlin/ir/expressions/IrMemberAccessExpression;)V", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class DeepCopyIrTreeWithRemappedComposableTypes extends DeepCopyPreservingMetadata {
    private final IrPluginContext context;
    private final DeepCopySymbolRemapper symbolRemapper;

    public /* synthetic */ DeepCopyIrTreeWithRemappedComposableTypes(IrPluginContext irPluginContext, DeepCopySymbolRemapper deepCopySymbolRemapper, TypeRemapper typeRemapper, SymbolRenamer symbolRenamer, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(irPluginContext, deepCopySymbolRemapper, typeRemapper, (i & 8) != 0 ? (SymbolRenamer) SymbolRenamer.DEFAULT.INSTANCE : symbolRenamer);
    }

    public DeepCopyIrTreeWithRemappedComposableTypes(IrPluginContext irPluginContext, DeepCopySymbolRemapper deepCopySymbolRemapper, TypeRemapper typeRemapper, SymbolRenamer symbolRenamer) {
        super((SymbolRemapper) deepCopySymbolRemapper, typeRemapper, symbolRenamer);
        this.context = irPluginContext;
        this.symbolRemapper = deepCopySymbolRemapper;
    }

    @Override // androidx.compose.compiler.plugins.kotlin.lower.DeepCopyPreservingMetadata
    public IrSimpleFunction visitSimpleFunction(IrSimpleFunction irSimpleFunction) {
        if (isRemappedAndBound(irSimpleFunction.getSymbol())) {
            return this.symbolRemapper.getReferencedSimpleFunction(irSimpleFunction.getSymbol()).getOwner();
        }
        if (isBoundButNotRemapped(irSimpleFunction.getSymbol())) {
            this.symbolRemapper.visitSimpleFunction(irSimpleFunction);
        }
        IrSimpleFunction visitSimpleFunction = super.visitSimpleFunction(irSimpleFunction);
        visitSimpleFunction.setCorrespondingPropertySymbol(irSimpleFunction.getCorrespondingPropertySymbol());
        return visitSimpleFunction;
    }

    @Override // androidx.compose.compiler.plugins.kotlin.lower.DeepCopyPreservingMetadata
    public IrProperty visitProperty(IrProperty irProperty) {
        IrAttributeContainer visitProperty = super.visitProperty(irProperty);
        IrDeclarationsKt.copyAttributes(visitProperty, (IrAttributeContainer) irProperty);
        return visitProperty;
    }

    @Override // androidx.compose.compiler.plugins.kotlin.lower.DeepCopyPreservingMetadata
    public IrFile visitFile(IrFile irFile) {
        try {
            return super.visitFile(irFile);
        } catch (Exception e) {
            String name = IrDeclarationsKt.getName(irFile);
            throw new Exception("IR lowering failed at: " + name, e);
        } catch (ProcessCanceledException e2) {
            throw e2;
        }
    }

    public IrWhen visitWhen(IrWhen irWhen) {
        if (irWhen instanceof IrIfThenElseImpl) {
            IrAttributeContainer irIfThenElseImpl = new IrIfThenElseImpl(irWhen.getStartOffset(), irWhen.getEndOffset(), remapType(irWhen.getType()), mapStatementOrigin(irWhen.getOrigin()));
            List branches = irIfThenElseImpl.getBranches();
            for (IrElement irElement : irWhen.getBranches()) {
                IrBranch transform = irElement.transform((IrElementTransformer) this, (Object) null);
                if (transform != null) {
                    branches.add((IrElement) transform);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type org.jetbrains.kotlin.ir.expressions.IrBranch");
                }
            }
            return IrDeclarationsKt.copyAttributes(irIfThenElseImpl, (IrAttributeContainer) irWhen);
        }
        return super.visitWhen(irWhen);
    }

    /* renamed from: visitConstructorCall */
    public IrConstructorCall m186visitConstructorCall(IrConstructorCall irConstructorCall) {
        if (!irConstructorCall.getSymbol().isBound()) {
            IrPluginContextImpl irPluginContextImpl = this.context;
            Intrinsics.checkNotNull(irPluginContextImpl, "null cannot be cast to non-null type org.jetbrains.kotlin.backend.common.extensions.IrPluginContextImpl");
            irPluginContextImpl.getLinker().getDeclaration(irConstructorCall.getSymbol());
        }
        IrConstructor owner = irConstructorCall.getSymbol().getOwner();
        IrConstructor irConstructor = owner instanceof IrConstructor ? owner : null;
        if (irConstructor != null && Intrinsics.areEqual(irConstructor.getOrigin(), IrDeclarationOrigin.IR_EXTERNAL_DECLARATION_STUB.INSTANCE) && needsComposableRemapping((IrFunction) irConstructor)) {
            if (Intrinsics.areEqual(this.symbolRemapper.getReferencedConstructor(irConstructor.getSymbol()), irConstructor.getSymbol())) {
                this.symbolRemapper.visitConstructor(irConstructor);
                PatchDeclarationParentsKt.patchDeclarationParents(super.visitConstructor(irConstructor), irConstructor.getParent());
            }
            IrAttributeContainer irConstructorCallImpl = new IrConstructorCallImpl(irConstructorCall.getStartOffset(), irConstructorCall.getEndOffset(), remapType(irConstructorCall.getType()), this.symbolRemapper.getReferencedConstructor(irConstructor.getSymbol()), irConstructorCall.getTypeArgumentsCount(), irConstructorCall.getConstructorTypeArgumentsCount(), irConstructorCall.getValueArgumentsCount(), mapStatementOrigin(irConstructorCall.getOrigin()), (SourceElement) null, 256, (DefaultConstructorMarker) null);
            IrMemberAccessExpression<?> irMemberAccessExpression = (IrMemberAccessExpression) irConstructorCallImpl;
            IrMemberAccessExpression<?> irMemberAccessExpression2 = (IrMemberAccessExpression) irConstructorCall;
            copyRemappedTypeArgumentsFrom(irMemberAccessExpression, irMemberAccessExpression2);
            transformValueArguments(irMemberAccessExpression, irMemberAccessExpression2);
            return IrDeclarationsKt.copyAttributes(irConstructorCallImpl, (IrAttributeContainer) irConstructorCall);
        }
        return super.visitConstructorCall(irConstructorCall);
    }

    private final boolean needsComposableRemapping(IrFunction irFunction) {
        IrValueParameter dispatchReceiverParameter = irFunction.getDispatchReceiverParameter();
        if (!needsComposableRemapping(dispatchReceiverParameter != null ? dispatchReceiverParameter.getType() : null)) {
            IrValueParameter extensionReceiverParameter = irFunction.getExtensionReceiverParameter();
            if (!needsComposableRemapping(extensionReceiverParameter != null ? extensionReceiverParameter.getType() : null) && !needsComposableRemapping(irFunction.getReturnType())) {
                for (IrValueParameter irValueParameter : irFunction.getValueParameters()) {
                    if (needsComposableRemapping(irValueParameter.getType())) {
                        return true;
                    }
                }
                return false;
            }
        }
        return true;
    }

    private final boolean needsComposableRemapping(IrType irType) {
        boolean z;
        if (irType != null && (irType instanceof IrSimpleType)) {
            if (isComposable(irType)) {
                return true;
            }
            List<IrTypeArgument> arguments = ((IrSimpleType) irType).getArguments();
            if (!(arguments instanceof Collection) || !arguments.isEmpty()) {
                for (IrTypeArgument irTypeArgument : arguments) {
                    if (needsComposableRemapping(IrTypesKt.getTypeOrNull(irTypeArgument))) {
                        z = true;
                        break;
                    }
                }
            }
            z = false;
            return z;
        }
        return false;
    }

    /* renamed from: visitCall */
    public IrCall m185visitCall(IrCall irCall) {
        IrType type;
        IrSimpleFunction owner = irCall.getSymbol().getOwner();
        IrSimpleFunction irSimpleFunction = owner instanceof IrSimpleFunction ? owner : null;
        IrClass parentClassOrNull = irSimpleFunction != null ? IrUtilsKt.getParentClassOrNull((IrDeclaration) irSimpleFunction) : null;
        boolean z = false;
        if (parentClassOrNull != null && Intrinsics.areEqual(irSimpleFunction.getOrigin(), IrDeclarationOrigin.FAKE_OVERRIDE.INSTANCE) && IrTypeUtilsKt.isFunction(IrUtilsKt.getDefaultType(parentClassOrNull))) {
            IrExpression dispatchReceiver = irCall.getDispatchReceiver();
            if ((dispatchReceiver == null || (type = dispatchReceiver.getType()) == null || !isComposable(type)) ? false : true) {
                int size = parentClassOrNull.getTypeParameters().size() - 1;
                IrDeclarationParent irDeclarationParent = (IrClass) AbstractComposeLoweringKt.function(this.context, size + 1 + ComposableFunctionBodyTransformerKt.changedParamCount(size, 0)).getOwner();
                for (Object obj : IrUtilsKt.getFunctions(irDeclarationParent)) {
                    IrSimpleFunction irSimpleFunction2 = (IrSimpleFunction) obj;
                    if (Intrinsics.areEqual(irSimpleFunction2.getName(), irSimpleFunction.getName())) {
                        Object obj2 = obj;
                        if (Intrinsics.areEqual(this.symbolRemapper.getReferencedSimpleFunction(irSimpleFunction2.getSymbol()), irSimpleFunction2.getSymbol())) {
                            this.symbolRemapper.visitSimpleFunction(irSimpleFunction2);
                            IrFunction visitSimpleFunction = super.visitSimpleFunction(irSimpleFunction2);
                            List<IrSimpleFunctionSymbol> overriddenSymbols = irSimpleFunction.getOverriddenSymbols();
                            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(overriddenSymbols, 10));
                            for (IrSimpleFunctionSymbol irSimpleFunctionSymbol : overriddenSymbols) {
                                arrayList.add(irSimpleFunctionSymbol);
                            }
                            visitSimpleFunction.setOverriddenSymbols(arrayList);
                            visitSimpleFunction.setDispatchReceiverParameter(irSimpleFunction.getDispatchReceiverParameter());
                            visitSimpleFunction.setExtensionReceiverParameter(irSimpleFunction.getExtensionReceiverParameter());
                            for (IrValueParameter irValueParameter : irSimpleFunction2.getValueParameters()) {
                                DeclarationBuildersKt.addValueParameter$default(visitSimpleFunction, irValueParameter.getName().getIdentifier(), irValueParameter.getType(), (IrDeclarationOrigin) null, 4, (Object) null);
                            }
                            PatchDeclarationParentsKt.patchDeclarationParents((IrElement) visitSimpleFunction, irDeclarationParent);
                            visitSimpleFunction.getBody();
                            obj2 = visitSimpleFunction;
                        }
                        IrCall shallowCopyCall = shallowCopyCall(irCall, this.symbolRemapper.getReferencedSimpleFunction(((IrSimpleFunction) obj2).getSymbol()));
                        IrMemberAccessExpression<?> irMemberAccessExpression = (IrMemberAccessExpression) shallowCopyCall;
                        IrMemberAccessExpression<?> irMemberAccessExpression2 = (IrMemberAccessExpression) irCall;
                        copyRemappedTypeArgumentsFrom(irMemberAccessExpression, irMemberAccessExpression2);
                        transformValueArguments(irMemberAccessExpression, irMemberAccessExpression2);
                        return shallowCopyCall;
                    }
                }
                throw new NoSuchElementException("Sequence contains no element matching the predicate.");
            }
        }
        if (irSimpleFunction != null && Intrinsics.areEqual(irSimpleFunction.getOrigin(), IrDeclarationOrigin.IR_EXTERNAL_DECLARATION_STUB.INSTANCE)) {
            if (irSimpleFunction.getCorrespondingPropertySymbol() != null) {
                IrPropertySymbol correspondingPropertySymbol = irSimpleFunction.getCorrespondingPropertySymbol();
                Intrinsics.checkNotNull(correspondingPropertySymbol);
                IrAttributeContainer irAttributeContainer = (IrProperty) correspondingPropertySymbol.getOwner();
                if (!Intrinsics.areEqual(irAttributeContainer.getOrigin(), IrDeclarationOrigin.IR_EXTERNAL_JAVA_DECLARATION_STUB.INSTANCE)) {
                    IrSimpleFunction getter = irAttributeContainer.getGetter();
                    if (getter != null && needsComposableRemapping((IrFunction) getter)) {
                        z = true;
                    }
                    if (z && Intrinsics.areEqual(this.symbolRemapper.getReferencedProperty(irAttributeContainer.getSymbol()), irAttributeContainer.getSymbol())) {
                        this.symbolRemapper.visitProperty(irAttributeContainer);
                        IrAttributeContainer visitProperty = visitProperty((IrProperty) irAttributeContainer);
                        IrSimpleFunction getter2 = visitProperty.getGetter();
                        if (getter2 != null) {
                            getter2.setCorrespondingPropertySymbol(visitProperty.getSymbol());
                        }
                        IrSimpleFunction setter = visitProperty.getSetter();
                        if (setter != null) {
                            setter.setCorrespondingPropertySymbol(visitProperty.getSymbol());
                        }
                        PatchDeclarationParentsKt.patchDeclarationParents((IrElement) visitProperty, irSimpleFunction.getParent());
                        IrDeclarationsKt.copyAttributes(visitProperty, irAttributeContainer);
                    }
                }
            } else if (needsComposableRemapping((IrFunction) irSimpleFunction) && Intrinsics.areEqual(this.symbolRemapper.getReferencedSimpleFunction(irSimpleFunction.getSymbol()), irSimpleFunction.getSymbol())) {
                this.symbolRemapper.visitSimpleFunction(irSimpleFunction);
                IrElement visitSimpleFunction2 = visitSimpleFunction(irSimpleFunction);
                visitSimpleFunction2.setCorrespondingPropertySymbol((IrPropertySymbol) null);
                PatchDeclarationParentsKt.patchDeclarationParents(visitSimpleFunction2, irSimpleFunction.getParent());
            }
            IrCall shallowCopyCall2 = shallowCopyCall(irCall, this.symbolRemapper.getReferencedSimpleFunction(irSimpleFunction.getSymbol()));
            IrMemberAccessExpression<?> irMemberAccessExpression3 = (IrMemberAccessExpression) shallowCopyCall2;
            IrMemberAccessExpression<?> irMemberAccessExpression4 = (IrMemberAccessExpression) irCall;
            copyRemappedTypeArgumentsFrom(irMemberAccessExpression3, irMemberAccessExpression4);
            transformValueArguments(irMemberAccessExpression3, irMemberAccessExpression4);
            return shallowCopyCall2;
        } else if (irSimpleFunction != null && needsComposableRemapping((IrFunction) irSimpleFunction)) {
            IrElement visitSimpleFunction3 = visitSimpleFunction(irSimpleFunction);
            List<IrSimpleFunctionSymbol> overriddenSymbols2 = irSimpleFunction.getOverriddenSymbols();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(overriddenSymbols2, 10));
            for (IrSimpleFunctionSymbol irSimpleFunctionSymbol2 : overriddenSymbols2) {
                if (irSimpleFunctionSymbol2.isBound()) {
                    IrElement visitSimpleFunction4 = visitSimpleFunction((IrSimpleFunction) irSimpleFunctionSymbol2.getOwner());
                    PatchDeclarationParentsKt.patchDeclarationParents(visitSimpleFunction4, irSimpleFunctionSymbol2.getOwner().getParent());
                    irSimpleFunctionSymbol2 = visitSimpleFunction4.getSymbol();
                }
                arrayList2.add(irSimpleFunctionSymbol2);
            }
            visitSimpleFunction3.setOverriddenSymbols(arrayList2);
            PatchDeclarationParentsKt.patchDeclarationParents(visitSimpleFunction3, irSimpleFunction.getParent());
            IrCall shallowCopyCall3 = shallowCopyCall(irCall, this.symbolRemapper.getReferencedSimpleFunction(visitSimpleFunction3.getSymbol()));
            IrMemberAccessExpression<?> irMemberAccessExpression5 = (IrMemberAccessExpression) shallowCopyCall3;
            IrMemberAccessExpression<?> irMemberAccessExpression6 = (IrMemberAccessExpression) irCall;
            copyRemappedTypeArgumentsFrom(irMemberAccessExpression5, irMemberAccessExpression6);
            transformValueArguments(irMemberAccessExpression5, irMemberAccessExpression6);
            return shallowCopyCall3;
        } else {
            return super.visitCall(irCall);
        }
    }

    private final boolean isBoundButNotRemapped(IrSimpleFunctionSymbol irSimpleFunctionSymbol) {
        return irSimpleFunctionSymbol.isBound() && Intrinsics.areEqual(this.symbolRemapper.getReferencedFunction((IrFunctionSymbol) irSimpleFunctionSymbol), irSimpleFunctionSymbol);
    }

    private final boolean isRemappedAndBound(IrSimpleFunctionSymbol irSimpleFunctionSymbol) {
        IrFunctionSymbol referencedFunction = this.symbolRemapper.getReferencedFunction((IrFunctionSymbol) irSimpleFunctionSymbol);
        return referencedFunction.isBound() && !Intrinsics.areEqual(referencedFunction, irSimpleFunctionSymbol);
    }

    private final IrCall shallowCopyCall(IrCall irCall, IrSimpleFunctionSymbol irSimpleFunctionSymbol) {
        IrAttributeContainer irCallImpl = new IrCallImpl(irCall.getStartOffset(), irCall.getEndOffset(), remapType(irCall.getType()), irSimpleFunctionSymbol, irCall.getTypeArgumentsCount(), irCall.getValueArgumentsCount(), mapStatementOrigin(irCall.getOrigin()), this.symbolRemapper.getReferencedClassOrNull(irCall.getSuperQualifierSymbol()));
        copyRemappedTypeArgumentsFrom((IrMemberAccessExpression) irCallImpl, (IrMemberAccessExpression) irCall);
        return IrDeclarationsKt.copyAttributes(irCallImpl, (IrAttributeContainer) irCall);
    }

    private final void copyRemappedTypeArgumentsFrom(IrMemberAccessExpression<?> irMemberAccessExpression, IrMemberAccessExpression<?> irMemberAccessExpression2) {
        irMemberAccessExpression.getTypeArgumentsCount();
        irMemberAccessExpression2.getTypeArgumentsCount();
        int typeArgumentsCount = irMemberAccessExpression.getTypeArgumentsCount();
        for (int i = 0; i < typeArgumentsCount; i++) {
            IrType typeArgument = irMemberAccessExpression2.getTypeArgument(i);
            irMemberAccessExpression.putTypeArgument(i, typeArgument != null ? remapType(typeArgument) : null);
        }
    }

    private final <T extends IrMemberAccessExpression<?>> void transformValueArguments(T t, T t2) {
        transformReceiverArguments(t, t2);
        int valueArgumentsCount = t2.getValueArgumentsCount();
        for (int i = 0; i < valueArgumentsCount; i++) {
            IrElement valueArgument = t2.getValueArgument(i);
            IrExpression irExpression = null;
            if (valueArgument != null) {
                IrElement transform = valueArgument.transform((IrElementTransformer) this, (Object) null);
                if (transform == null) {
                    throw new NullPointerException("null cannot be cast to non-null type org.jetbrains.kotlin.ir.expressions.IrExpression");
                }
                irExpression = (IrExpression) ((IrExpression) transform);
            }
            t.putValueArgument(i, irExpression);
        }
    }

    private final <T extends IrMemberAccessExpression<?>> T transformReceiverArguments(T t, T t2) {
        IrExpression irExpression;
        IrElement dispatchReceiver = t2.getDispatchReceiver();
        IrExpression irExpression2 = null;
        if (dispatchReceiver != null) {
            IrElement transform = dispatchReceiver.transform((IrElementTransformer) this, (Object) null);
            if (transform == null) {
                throw new NullPointerException("null cannot be cast to non-null type org.jetbrains.kotlin.ir.expressions.IrExpression");
            }
            irExpression = (IrExpression) ((IrExpression) transform);
        } else {
            irExpression = null;
        }
        t.setDispatchReceiver(irExpression);
        IrElement extensionReceiver = t2.getExtensionReceiver();
        if (extensionReceiver != null) {
            IrElement transform2 = extensionReceiver.transform((IrElementTransformer) this, (Object) null);
            if (transform2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type org.jetbrains.kotlin.ir.expressions.IrExpression");
            }
            irExpression2 = (IrExpression) ((IrExpression) transform2);
        }
        t.setExtensionReceiver(irExpression2);
        return t;
    }

    private final boolean isComposable(IrType irType) {
        return AdditionalIrUtilsKt.hasAnnotation(irType.getAnnotations(), ComposeFqNames.INSTANCE.getComposable());
    }
}
