package androidx.compose.compiler.plugins.kotlin.lower;

import androidx.compose.compiler.plugins.kotlin.ComposeClassIds;
import androidx.compose.compiler.plugins.kotlin.ModuleMetrics;
import androidx.compose.compiler.plugins.kotlin.WeakBindingTraceKt;
import androidx.compose.compiler.plugins.kotlin.analysis.ComposeWritableSlices;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.jetbrains.kotlin.backend.common.extensions.IrPluginContext;
import org.jetbrains.kotlin.backend.common.lower.DeclarationIrBuilder;
import org.jetbrains.kotlin.com.intellij.openapi.progress.ProcessCanceledException;
import org.jetbrains.kotlin.descriptors.ClassKind;
import org.jetbrains.kotlin.descriptors.DescriptorVisibilities;
import org.jetbrains.kotlin.descriptors.SourceElement;
import org.jetbrains.kotlin.ir.IrElement;
import org.jetbrains.kotlin.ir.IrStatement;
import org.jetbrains.kotlin.ir.builders.ExpressionHelpersKt;
import org.jetbrains.kotlin.ir.builders.IrBlockBodyBuilder;
import org.jetbrains.kotlin.ir.builders.IrBuilderWithScope;
import org.jetbrains.kotlin.ir.builders.declarations.DeclarationBuildersKt;
import org.jetbrains.kotlin.ir.builders.declarations.IrClassBuilder;
import org.jetbrains.kotlin.ir.builders.declarations.IrFunctionBuilder;
import org.jetbrains.kotlin.ir.declarations.IrAttributeContainer;
import org.jetbrains.kotlin.ir.declarations.IrClass;
import org.jetbrains.kotlin.ir.declarations.IrConstructor;
import org.jetbrains.kotlin.ir.declarations.IrDeclaration;
import org.jetbrains.kotlin.ir.declarations.IrDeclarationParent;
import org.jetbrains.kotlin.ir.declarations.IrDeclarationsKt;
import org.jetbrains.kotlin.ir.declarations.IrFactory;
import org.jetbrains.kotlin.ir.declarations.IrFile;
import org.jetbrains.kotlin.ir.declarations.IrModuleFragment;
import org.jetbrains.kotlin.ir.declarations.IrSimpleFunction;
import org.jetbrains.kotlin.ir.expressions.IrConstructorCall;
import org.jetbrains.kotlin.ir.expressions.IrStatementOrigin;
import org.jetbrains.kotlin.ir.expressions.impl.IrConstructorCallImpl;
import org.jetbrains.kotlin.ir.symbols.IrClassSymbol;
import org.jetbrains.kotlin.ir.symbols.IrClassifierSymbol;
import org.jetbrains.kotlin.ir.symbols.IrConstructorSymbol;
import org.jetbrains.kotlin.ir.types.IrTypesKt;
import org.jetbrains.kotlin.ir.util.DeepCopySymbolRemapper;
import org.jetbrains.kotlin.ir.util.IrUtilsKt;
import org.jetbrains.kotlin.ir.visitors.IrElementTransformerVoid;
import org.jetbrains.kotlin.ir.visitors.IrElementTransformerVoidKt;
import org.jetbrains.kotlin.load.kotlin.PackagePartClassUtils;
import org.jetbrains.kotlin.name.Name;
/* compiled from: DurableFunctionKeyTransformer.kt */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000bH\u0002J\u0010\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u0016H\u0002J\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fJ\u000e\u0010 \u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fJ\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"H\u0016J\u0010\u0010$\u001a\u00020%2\u0006\u0010#\u001a\u00020&H\u0016R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/lower/DurableFunctionKeyTransformer;", "Landroidx/compose/compiler/plugins/kotlin/lower/DurableKeyTransformer;", "context", "Lorg/jetbrains/kotlin/backend/common/extensions/IrPluginContext;", "symbolRemapper", "Lorg/jetbrains/kotlin/ir/util/DeepCopySymbolRemapper;", "metrics", "Landroidx/compose/compiler/plugins/kotlin/ModuleMetrics;", "(Lorg/jetbrains/kotlin/backend/common/extensions/IrPluginContext;Lorg/jetbrains/kotlin/ir/util/DeepCopySymbolRemapper;Landroidx/compose/compiler/plugins/kotlin/ModuleMetrics;)V", "currentKeys", "", "Landroidx/compose/compiler/plugins/kotlin/lower/KeyInfo;", "getCurrentKeys", "()Ljava/util/List;", "setCurrentKeys", "(Ljava/util/List;)V", "keyMetaAnnotation", "Lorg/jetbrains/kotlin/ir/symbols/IrClassSymbol;", "metaClassAnnotation", "buildClass", "Lorg/jetbrains/kotlin/ir/declarations/IrClass;", "filePath", "", "irKeyMetaAnnotation", "Lorg/jetbrains/kotlin/ir/expressions/IrConstructorCall;", "key", "irMetaClassAnnotation", "file", "realizeKeyMetaAnnotations", "", "moduleFragment", "Lorg/jetbrains/kotlin/ir/declarations/IrModuleFragment;", "removeKeyMetaClasses", "visitFile", "Lorg/jetbrains/kotlin/ir/declarations/IrFile;", "declaration", "visitSimpleFunction", "Lorg/jetbrains/kotlin/ir/IrStatement;", "Lorg/jetbrains/kotlin/ir/declarations/IrSimpleFunction;", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class DurableFunctionKeyTransformer extends DurableKeyTransformer {
    private List<KeyInfo> currentKeys;
    private final IrClassSymbol keyMetaAnnotation;
    private final IrClassSymbol metaClassAnnotation;

    public DurableFunctionKeyTransformer(IrPluginContext irPluginContext, DeepCopySymbolRemapper deepCopySymbolRemapper, ModuleMetrics moduleMetrics) {
        super(new DurableKeyVisitor(null, 1, null), irPluginContext, deepCopySymbolRemapper, moduleMetrics);
        this.currentKeys = new ArrayList();
        this.keyMetaAnnotation = getTopLevelClassOrNull(ComposeClassIds.INSTANCE.getFunctionKeyMeta());
        this.metaClassAnnotation = getTopLevelClassOrNull(ComposeClassIds.INSTANCE.getFunctionKeyMetaClass());
    }

    public final void removeKeyMetaClasses(IrModuleFragment irModuleFragment) {
        IrElementTransformerVoidKt.transformChildrenVoid((IrElement) irModuleFragment, new IrElementTransformerVoid() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableFunctionKeyTransformer$removeKeyMetaClasses$1
            public IrFile visitFile(IrFile irFile) {
                DurableFunctionKeyTransformer durableFunctionKeyTransformer = DurableFunctionKeyTransformer.this;
                try {
                    ArrayList<IrAttributeContainer> arrayList = new ArrayList();
                    for (Object obj : CollectionsKt.toList(irFile.getDeclarations())) {
                        if (obj instanceof IrClass) {
                            arrayList.add(obj);
                        }
                    }
                    for (IrAttributeContainer irAttributeContainer : arrayList) {
                        if (((List) WeakBindingTraceKt.getIrTrace(durableFunctionKeyTransformer.getContext()).get(ComposeWritableSlices.INSTANCE.getDURABLE_FUNCTION_KEYS(), irAttributeContainer)) != null) {
                            irFile.getDeclarations().remove(irAttributeContainer);
                        }
                    }
                    return irFile;
                } catch (ProcessCanceledException e) {
                    throw e;
                } catch (Exception e2) {
                    String name = IrDeclarationsKt.getName(irFile);
                    throw new Exception("IR lowering failed at: " + name, e2);
                }
            }
        });
    }

    public final void realizeKeyMetaAnnotations(IrModuleFragment irModuleFragment) {
        IrElementTransformerVoidKt.transformChildrenVoid((IrElement) irModuleFragment, new IrElementTransformerVoid() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableFunctionKeyTransformer$realizeKeyMetaAnnotations$1
            public IrFile visitFile(IrFile irFile) {
                IrConstructorCall irKeyMetaAnnotation;
                DurableFunctionKeyTransformer durableFunctionKeyTransformer = DurableFunctionKeyTransformer.this;
                try {
                    ArrayList<IrAttributeContainer> arrayList = new ArrayList();
                    for (Object obj : CollectionsKt.toList(irFile.getDeclarations())) {
                        if (obj instanceof IrClass) {
                            arrayList.add(obj);
                        }
                    }
                    for (IrAttributeContainer irAttributeContainer : arrayList) {
                        List list = (List) WeakBindingTraceKt.getIrTrace(durableFunctionKeyTransformer.getContext()).get(ComposeWritableSlices.INSTANCE.getDURABLE_FUNCTION_KEYS(), irAttributeContainer);
                        if (list != null) {
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj2 : list) {
                                if (((KeyInfo) obj2).getUsed()) {
                                    arrayList2.add(obj2);
                                }
                            }
                            ArrayList arrayList3 = arrayList2;
                            if (!arrayList3.isEmpty()) {
                                List annotations = irAttributeContainer.getAnnotations();
                                ArrayList<KeyInfo> arrayList4 = arrayList3;
                                ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
                                for (KeyInfo keyInfo : arrayList4) {
                                    irKeyMetaAnnotation = durableFunctionKeyTransformer.irKeyMetaAnnotation(keyInfo);
                                    arrayList5.add(irKeyMetaAnnotation);
                                }
                                irAttributeContainer.setAnnotations(CollectionsKt.plus((Collection) annotations, (Iterable) arrayList5));
                            } else {
                                irFile.getDeclarations().remove(irAttributeContainer);
                            }
                        }
                    }
                    return irFile;
                } catch (Exception e) {
                    String name = IrDeclarationsKt.getName(irFile);
                    throw new Exception("IR lowering failed at: " + name, e);
                } catch (ProcessCanceledException e2) {
                    throw e2;
                }
            }
        });
    }

    public final List<KeyInfo> getCurrentKeys() {
        return this.currentKeys;
    }

    public final void setCurrentKeys(List<KeyInfo> list) {
        this.currentKeys = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IrConstructorCall irKeyMetaAnnotation(KeyInfo keyInfo) {
        IrClassifierSymbol irClassifierSymbol = this.keyMetaAnnotation;
        Intrinsics.checkNotNull(irClassifierSymbol);
        IrConstructorCall irConstructorCallImpl = new IrConstructorCallImpl(-1, -1, IrTypesKt.getDefaultType(irClassifierSymbol), (IrConstructorSymbol) SequencesKt.single(IrUtilsKt.getConstructors(this.keyMetaAnnotation)), 0, 0, 3, (IrStatementOrigin) null, (SourceElement) null, 384, (DefaultConstructorMarker) null);
        irConstructorCallImpl.putValueArgument(0, irConst(keyInfo.getKey()));
        irConstructorCallImpl.putValueArgument(1, irConst(keyInfo.getStartOffset()));
        irConstructorCallImpl.putValueArgument(2, irConst(keyInfo.getEndOffset()));
        return irConstructorCallImpl;
    }

    private final IrConstructorCall irMetaClassAnnotation(String str) {
        IrClassifierSymbol irClassifierSymbol = this.metaClassAnnotation;
        Intrinsics.checkNotNull(irClassifierSymbol);
        IrConstructorCall irConstructorCallImpl = new IrConstructorCallImpl(-1, -1, IrTypesKt.getDefaultType(irClassifierSymbol), (IrConstructorSymbol) SequencesKt.single(IrUtilsKt.getConstructors(this.metaClassAnnotation)), 0, 0, 1, (IrStatementOrigin) null, (SourceElement) null, 384, (DefaultConstructorMarker) null);
        irConstructorCallImpl.putValueArgument(0, irConst(str));
        return irConstructorCallImpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IrClass buildClass(String str) {
        IrFactory irFactory = getContext().getIrFactory();
        IrClassBuilder irClassBuilder = new IrClassBuilder();
        irClassBuilder.setKind(ClassKind.CLASS);
        irClassBuilder.setVisibility(DescriptorVisibilities.INTERNAL);
        String filePartShortName = PackagePartClassUtils.getFilePartShortName((String) CollectionsKt.last((List<? extends Object>) StringsKt.split$default((CharSequence) str, new char[]{'/'}, false, 0, 6, (Object) null)));
        irClassBuilder.setName(Name.identifier(filePartShortName + "$KeyMeta"));
        IrDeclarationParent buildClass = DeclarationBuildersKt.buildClass(irFactory, irClassBuilder);
        IrUtilsKt.createParameterDeclarations(buildClass);
        if (this.metaClassAnnotation != null) {
            buildClass.setAnnotations(CollectionsKt.plus((Collection<? extends IrConstructorCall>) buildClass.getAnnotations(), irMetaClassAnnotation(str)));
        }
        IrFactory factory = buildClass.getFactory();
        IrFunctionBuilder irFunctionBuilder = new IrFunctionBuilder();
        irFunctionBuilder.setPrimary(true);
        irFunctionBuilder.setReturnType(IrUtilsKt.getDefaultType(buildClass));
        IrConstructor buildConstructor = DeclarationBuildersKt.buildConstructor(factory, irFunctionBuilder);
        buildClass.getDeclarations().add(buildConstructor);
        buildConstructor.setParent(buildClass);
        IrBuilderWithScope declarationIrBuilder = new DeclarationIrBuilder(getContext(), buildClass.getSymbol(), 0, 0, 12, (DefaultConstructorMarker) null);
        IrBuilderWithScope irBlockBodyBuilder = new IrBlockBodyBuilder(declarationIrBuilder.getContext(), declarationIrBuilder.getScope(), declarationIrBuilder.getStartOffset(), declarationIrBuilder.getEndOffset());
        IrConstructor primaryConstructor = IrUtilsKt.getPrimaryConstructor(irBlockBodyBuilder.getContext().getIrBuiltIns().getAnyClass().getOwner());
        Intrinsics.checkNotNull(primaryConstructor);
        irBlockBodyBuilder.unaryPlus(ExpressionHelpersKt.irDelegatingConstructorCall(irBlockBodyBuilder, primaryConstructor));
        buildConstructor.setBody(irBlockBodyBuilder.doBuild());
        return buildClass;
    }

    @Override // androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer
    public IrFile visitFile(final IrFile irFile) {
        try {
            return (IrFile) root(new LinkedHashSet(), new Function0<IrFile>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.DurableFunctionKeyTransformer$visitFile$1$1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final IrFile invoke() {
                    IrDeclaration buildClass;
                    IrFile visitFile;
                    buildClass = DurableFunctionKeyTransformer.this.buildClass(irFile.getFileEntry().getName());
                    List<KeyInfo> currentKeys = DurableFunctionKeyTransformer.this.getCurrentKeys();
                    ArrayList arrayList = new ArrayList();
                    try {
                        DurableFunctionKeyTransformer.this.setCurrentKeys(arrayList);
                        visitFile = super/*androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer*/.visitFile(irFile);
                        return visitFile;
                    } finally {
                        WeakBindingTraceKt.getIrTrace(DurableFunctionKeyTransformer.this.getContext()).record(ComposeWritableSlices.INSTANCE.getDURABLE_FUNCTION_KEYS(), (IrAttributeContainer) buildClass, arrayList);
                        IrUtilsKt.addChild(irFile, buildClass);
                        DurableFunctionKeyTransformer.this.setCurrentKeys(currentKeys);
                    }
                }
            });
        } catch (Exception e) {
            String name = IrDeclarationsKt.getName(irFile);
            throw new Exception("IR lowering failed at: " + name, e);
        } catch (ProcessCanceledException e2) {
            throw e2;
        }
    }

    @Override // androidx.compose.compiler.plugins.kotlin.lower.DurableKeyTransformer
    public IrStatement visitSimpleFunction(IrSimpleFunction irSimpleFunction) {
        String signatureString = signatureString(irSimpleFunction);
        Pair buildKey$default = DurableKeyTransformer.buildKey$default(this, "fun-" + signatureString, null, null, 6, null);
        KeyInfo keyInfo = new KeyInfo((String) buildKey$default.component1(), irSimpleFunction.getStartOffset(), irSimpleFunction.getEndOffset(), ((Boolean) buildKey$default.component2()).booleanValue() ^ true);
        this.currentKeys.add(keyInfo);
        WeakBindingTraceKt.getIrTrace(getContext()).record(ComposeWritableSlices.INSTANCE.getDURABLE_FUNCTION_KEY(), (IrAttributeContainer) irSimpleFunction, keyInfo);
        return super.visitSimpleFunction(irSimpleFunction);
    }
}
