package androidx.compose.compiler.plugins.kotlin.lower.decoys;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.kotlin.backend.common.extensions.IrPluginContext;
import org.jetbrains.kotlin.backend.common.extensions.IrPluginContextImpl;
import org.jetbrains.kotlin.backend.common.serialization.signature.IdSignatureSerializer;
import org.jetbrains.kotlin.descriptors.ModuleDescriptor;
import org.jetbrains.kotlin.ir.declarations.IrAnnotationContainer;
import org.jetbrains.kotlin.ir.declarations.IrDeclaration;
import org.jetbrains.kotlin.ir.declarations.IrDeclarationContainer;
import org.jetbrains.kotlin.ir.declarations.IrFunction;
import org.jetbrains.kotlin.ir.expressions.IrConst;
import org.jetbrains.kotlin.ir.expressions.IrConstructorCall;
import org.jetbrains.kotlin.ir.expressions.IrExpression;
import org.jetbrains.kotlin.ir.expressions.IrVararg;
import org.jetbrains.kotlin.ir.expressions.impl.IrVarargImpl;
import org.jetbrains.kotlin.ir.interpreter.IrTreeBuildUtilsKt;
import org.jetbrains.kotlin.ir.linkage.IrDeserializer;
import org.jetbrains.kotlin.ir.symbols.IrClassifierSymbol;
import org.jetbrains.kotlin.ir.symbols.IrFunctionSymbol;
import org.jetbrains.kotlin.ir.symbols.IrSimpleFunctionSymbol;
import org.jetbrains.kotlin.ir.symbols.IrSymbol;
import org.jetbrains.kotlin.ir.types.IrType;
import org.jetbrains.kotlin.ir.types.IrTypeAbbreviation;
import org.jetbrains.kotlin.ir.types.IrTypeArgument;
import org.jetbrains.kotlin.ir.types.impl.IrSimpleTypeImpl;
import org.jetbrains.kotlin.ir.util.AdditionalIrUtilsKt;
import org.jetbrains.kotlin.ir.util.IdSignature;
import org.jetbrains.kotlin.ir.util.IrUtilsKt;
/* compiled from: DecoyTransformBase.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\b`\u0018\u00002\u00020\u0001J\u0016\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016J\f\u0010\u000f\u001a\u00020\u0010*\u00020\u0011H\u0016J\u001c\u0010\u0012\u001a\u00020\u0013*\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a*\u00020\u0011H\u0016¢\u0006\u0002\u0010\u001bJ\u000e\u0010\u001c\u001a\u0004\u0018\u00010\u000e*\u00020\u0011H\u0016J\u0012\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000e0\r*\u00020\u0011H\u0002J\f\u0010\u001e\u001a\u00020\u000e*\u00020\u0011H\u0002J\f\u0010\u001f\u001a\u00020\u001a*\u00020\u0011H\u0016J\f\u0010\u001f\u001a\u00020\u001a*\u00020\u0018H\u0002R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006 À\u0006\u0003"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/lower/decoys/DecoyTransformBase;", "", "context", "Lorg/jetbrains/kotlin/backend/common/extensions/IrPluginContext;", "getContext", "()Lorg/jetbrains/kotlin/backend/common/extensions/IrPluginContext;", "signatureBuilder", "Lorg/jetbrains/kotlin/backend/common/serialization/signature/IdSignatureSerializer;", "getSignatureBuilder", "()Lorg/jetbrains/kotlin/backend/common/serialization/signature/IdSignatureSerializer;", "irVarargString", "Lorg/jetbrains/kotlin/ir/expressions/IrExpression;", "valueArguments", "", "", "getComposableForDecoy", "Lorg/jetbrains/kotlin/ir/symbols/IrFunctionSymbol;", "Lorg/jetbrains/kotlin/ir/declarations/IrFunction;", "getDeclaration", "Lorg/jetbrains/kotlin/ir/symbols/IrSymbol;", "Lorg/jetbrains/kotlin/ir/linkage/IrDeserializer;", "moduleDescriptor", "Lorg/jetbrains/kotlin/descriptors/ModuleDescriptor;", "idSignature", "Lorg/jetbrains/kotlin/ir/util/IdSignature;", "getDecoyImplementationId", "", "(Lorg/jetbrains/kotlin/ir/declarations/IrFunction;)Ljava/lang/Long;", "getDecoyImplementationName", "getDecoySignature", "getDecoyTargetName", "getSignatureId", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public interface DecoyTransformBase {
    IrFunctionSymbol getComposableForDecoy(IrFunction irFunction);

    IrPluginContext getContext();

    Long getDecoyImplementationId(IrFunction irFunction);

    String getDecoyImplementationName(IrFunction irFunction);

    IdSignatureSerializer getSignatureBuilder();

    long getSignatureId(IrFunction irFunction);

    IrExpression irVarargString(List<String> list);

    /* compiled from: DecoyTransformBase.kt */
    /* renamed from: androidx.compose.compiler.plugins.kotlin.lower.decoys.DecoyTransformBase$-CC  reason: invalid class name */
    /* loaded from: classes.dex */
    public final /* synthetic */ class CC {
        public static long $default$getSignatureId(DecoyTransformBase _this, IrFunction irFunction) {
            IdSignature signature = irFunction.getSymbol().getSignature();
            if (signature == null) {
                signature = _this.getSignatureBuilder().composeSignatureForDeclaration((IrDeclaration) irFunction, false);
            }
            return $private$getSignatureId(_this, signature);
        }

        public static long $private$getSignatureId(DecoyTransformBase _this, IdSignature idSignature) {
            if (idSignature instanceof IdSignature.AccessorSignature) {
                Long id = ((IdSignature.AccessorSignature) idSignature).getAccessorSignature().getId();
                Intrinsics.checkNotNull(id);
                return id.longValue();
            } else if (idSignature instanceof IdSignature.FileLocalSignature) {
                return ((IdSignature.FileLocalSignature) idSignature).getId();
            } else {
                if (idSignature instanceof IdSignature.ScopeLocalDeclaration) {
                    return ((IdSignature.ScopeLocalDeclaration) idSignature).getId();
                }
                if (idSignature instanceof IdSignature.SpecialFakeOverrideSignature) {
                    return $private$getSignatureId(_this, ((IdSignature.SpecialFakeOverrideSignature) idSignature).getMemberSignature());
                }
                if (idSignature instanceof IdSignature.LoweredDeclarationSignature) {
                    throw new NotImplementedError(null, 1, null);
                }
                if (idSignature instanceof IdSignature.FileSignature) {
                    throw new NotImplementedError(null, 1, null);
                }
                if (idSignature instanceof IdSignature.CommonSignature) {
                    Long id2 = ((IdSignature.CommonSignature) idSignature).getId();
                    Intrinsics.checkNotNull(id2);
                    return id2.longValue();
                } else if (idSignature instanceof IdSignature.CompositeSignature) {
                    return $private$getSignatureId(_this, idSignature.nearestPublicSig());
                } else {
                    if (idSignature instanceof IdSignature.LocalSignature) {
                        return $private$getSignatureId(_this, idSignature);
                    }
                    throw new NoWhenBranchMatchedException();
                }
            }
        }

        public static IrExpression $default$irVarargString(DecoyTransformBase _this, List list) {
            IrClassifierSymbol arrayClass = _this.getContext().getIrBuiltIns().getArrayClass();
            IrTypeArgument stringType = _this.getContext().getIrBuiltIns().getStringType();
            Intrinsics.checkNotNull(stringType, "null cannot be cast to non-null type org.jetbrains.kotlin.ir.types.IrTypeArgument");
            IrType irSimpleTypeImpl = new IrSimpleTypeImpl(arrayClass, false, CollectionsKt.listOf(stringType), CollectionsKt.emptyList(), (IrTypeAbbreviation) null, 16, (DefaultConstructorMarker) null);
            IrType stringType2 = _this.getContext().getIrBuiltIns().getStringType();
            List<String> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (String str : list2) {
                arrayList.add(IrTreeBuildUtilsKt.toIrConst$default(str, _this.getContext().getIrBuiltIns().getStringType(), 0, 0, 6, (Object) null));
            }
            return new IrVarargImpl(-1, -1, irSimpleTypeImpl, stringType2, arrayList);
        }

        public static IrFunctionSymbol $default$getComposableForDecoy(DecoyTransformBase _this, IrFunction irFunction) {
            IrFunction irFunction2;
            List declarations;
            Object obj;
            List declarations2;
            Object obj2;
            boolean z;
            Long decoyImplementationId;
            String $private$getDecoyTargetName = $private$getDecoyTargetName(_this, irFunction);
            long signatureId = _this.getSignatureId(irFunction);
            IrDeclarationContainer parent = irFunction.getParent();
            IrDeclarationContainer irDeclarationContainer = parent instanceof IrDeclarationContainer ? parent : null;
            if (irDeclarationContainer == null || (declarations2 = irDeclarationContainer.getDeclarations()) == null) {
                irFunction2 = null;
            } else {
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : declarations2) {
                    if (obj3 instanceof IrFunction) {
                        arrayList.add(obj3);
                    }
                }
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = it.next();
                    IrFunction irFunction3 = (IrFunction) obj2;
                    if (Intrinsics.areEqual(_this.getDecoyImplementationName(irFunction3), $private$getDecoyTargetName) && (decoyImplementationId = _this.getDecoyImplementationId(irFunction3)) != null && decoyImplementationId.longValue() == signatureId) {
                        z = true;
                        continue;
                    } else {
                        z = false;
                        continue;
                    }
                    if (z) {
                        break;
                    }
                }
                irFunction2 = (IrFunction) obj2;
            }
            if (irFunction2 != null) {
                return irFunction2.getSymbol();
            }
            List $private$getDecoySignature = $private$getDecoySignature(_this, irFunction);
            if (!($private$getDecoySignature.size() == 4)) {
                throw new IllegalArgumentException(("Could not find local implementation for " + $private$getDecoyTargetName).toString());
            }
            IdSignature commonSignature = new IdSignature.CommonSignature((String) $private$getDecoySignature.get(0), (String) $private$getDecoySignature.get(1), StringsKt.toLongOrNull((String) $private$getDecoySignature.get(2)), Long.parseLong((String) $private$getDecoySignature.get(3)));
            IrPluginContextImpl context = _this.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type org.jetbrains.kotlin.backend.common.extensions.IrPluginContextImpl");
            IrDeserializer linker = context.getLinker();
            IrDeclaration irDeclaration = (IrDeclaration) irFunction;
            if (IrUtilsKt.isTopLevel(irDeclaration)) {
                IrSimpleFunctionSymbol $private$getDeclaration = $private$getDeclaration(_this, linker, AdditionalIrUtilsKt.getModule(irDeclaration), commonSignature);
                r5 = (IrFunctionSymbol) ($private$getDeclaration instanceof IrSimpleFunctionSymbol ? $private$getDeclaration : null);
            } else {
                IrDeclarationContainer parent2 = irFunction.getParent();
                IrDeclarationContainer irDeclarationContainer2 = parent2 instanceof IrDeclarationContainer ? parent2 : null;
                if (irDeclarationContainer2 != null && (declarations = irDeclarationContainer2.getDeclarations()) != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj4 : declarations) {
                        if (obj4 instanceof IrFunction) {
                            arrayList2.add(obj4);
                        }
                    }
                    Iterator it2 = arrayList2.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it2.next();
                        if (Intrinsics.areEqual(((IrFunction) obj).getSymbol().getSignature(), commonSignature)) {
                            break;
                        }
                    }
                    IrFunction irFunction4 = (IrFunction) obj;
                    if (irFunction4 != null) {
                        r5 = irFunction4.getSymbol();
                    }
                }
            }
            if (r5 != null) {
                return r5;
            }
            throw new IllegalStateException(("Couldn't find implementation for " + irFunction.getName()).toString());
        }

        public static String $default$getDecoyImplementationName(DecoyTransformBase _this, IrFunction irFunction) {
            IrConstructorCall annotation = IrUtilsKt.getAnnotation((IrAnnotationContainer) irFunction, DecoyFqNames.INSTANCE.getDecoyImplementation());
            if (annotation == null) {
                return null;
            }
            IrConst valueArgument = annotation.getValueArgument(0);
            Intrinsics.checkNotNull(valueArgument, "null cannot be cast to non-null type org.jetbrains.kotlin.ir.expressions.IrConst<kotlin.String>");
            return (String) valueArgument.getValue();
        }

        public static Long $default$getDecoyImplementationId(DecoyTransformBase _this, IrFunction irFunction) {
            IrConstructorCall annotation = IrUtilsKt.getAnnotation((IrAnnotationContainer) irFunction, DecoyFqNames.INSTANCE.getDecoyImplementation());
            if (annotation == null) {
                return null;
            }
            IrConst valueArgument = annotation.getValueArgument(1);
            Intrinsics.checkNotNull(valueArgument, "null cannot be cast to non-null type org.jetbrains.kotlin.ir.expressions.IrConst<kotlin.Long>");
            return (Long) valueArgument.getValue();
        }

        public static String $private$getDecoyTargetName(DecoyTransformBase _this, IrFunction irFunction) {
            IrConstructorCall annotation = IrUtilsKt.getAnnotation((IrAnnotationContainer) irFunction, DecoyFqNames.INSTANCE.getDecoy());
            Intrinsics.checkNotNull(annotation);
            IrConst valueArgument = annotation.getValueArgument(0);
            Intrinsics.checkNotNull(valueArgument, "null cannot be cast to non-null type org.jetbrains.kotlin.ir.expressions.IrConst<kotlin.String>");
            return (String) valueArgument.getValue();
        }

        public static List $private$getDecoySignature(DecoyTransformBase _this, IrFunction irFunction) {
            IrConstructorCall annotation = IrUtilsKt.getAnnotation((IrAnnotationContainer) irFunction, DecoyFqNames.INSTANCE.getDecoy());
            Intrinsics.checkNotNull(annotation);
            IrVararg valueArgument = annotation.getValueArgument(1);
            Intrinsics.checkNotNull(valueArgument, "null cannot be cast to non-null type org.jetbrains.kotlin.ir.expressions.IrVararg");
            List<IrConst> elements = valueArgument.getElements();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(elements, 10));
            for (IrConst irConst : elements) {
                Intrinsics.checkNotNull(irConst, "null cannot be cast to non-null type org.jetbrains.kotlin.ir.expressions.IrConst<kotlin.String>");
                arrayList.add((String) irConst.getValue());
            }
            return arrayList;
        }

        public static IrSymbol $private$getDeclaration(DecoyTransformBase _this, IrDeserializer irDeserializer, ModuleDescriptor moduleDescriptor, IdSignature idSignature) {
            return irDeserializer.resolveBySignatureInModule(idSignature, IrDeserializer.TopLevelSymbolKind.FUNCTION_SYMBOL, moduleDescriptor.getName());
        }
    }

    /* compiled from: DecoyTransformBase.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class DefaultImpls {
        @Deprecated
        public static long getSignatureId(DecoyTransformBase decoyTransformBase, IrFunction irFunction) {
            return CC.$default$getSignatureId(decoyTransformBase, irFunction);
        }

        @Deprecated
        public static IrExpression irVarargString(DecoyTransformBase decoyTransformBase, List<String> list) {
            return CC.$default$irVarargString(decoyTransformBase, list);
        }

        @Deprecated
        public static IrFunctionSymbol getComposableForDecoy(DecoyTransformBase decoyTransformBase, IrFunction irFunction) {
            return CC.$default$getComposableForDecoy(decoyTransformBase, irFunction);
        }

        @Deprecated
        public static String getDecoyImplementationName(DecoyTransformBase decoyTransformBase, IrFunction irFunction) {
            return CC.$default$getDecoyImplementationName(decoyTransformBase, irFunction);
        }

        @Deprecated
        public static Long getDecoyImplementationId(DecoyTransformBase decoyTransformBase, IrFunction irFunction) {
            return CC.$default$getDecoyImplementationId(decoyTransformBase, irFunction);
        }
    }
}
