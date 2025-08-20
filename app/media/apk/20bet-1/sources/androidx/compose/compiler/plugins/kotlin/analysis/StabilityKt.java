package androidx.compose.compiler.plugins.kotlin.analysis;

import androidx.compose.compiler.plugins.kotlin.ComposeFqNames;
import androidx.compose.compiler.plugins.kotlin.analysis.Stability;
import androidx.compose.compiler.plugins.kotlin.lower.AbstractComposeLoweringKt;
import androidx.compose.compiler.plugins.kotlin.lower.IrInlineReferenceLocatorKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.kotlin.backend.jvm.ir.JvmIrTypeUtilsKt;
import org.jetbrains.kotlin.ir.IrStatement;
import org.jetbrains.kotlin.ir.declarations.IrAnnotationContainer;
import org.jetbrains.kotlin.ir.declarations.IrClass;
import org.jetbrains.kotlin.ir.declarations.IrDeclarationOrigin;
import org.jetbrains.kotlin.ir.declarations.IrDeclarationWithName;
import org.jetbrains.kotlin.ir.declarations.IrField;
import org.jetbrains.kotlin.ir.declarations.IrProperty;
import org.jetbrains.kotlin.ir.declarations.IrSimpleFunction;
import org.jetbrains.kotlin.ir.declarations.IrTypeParameter;
import org.jetbrains.kotlin.ir.declarations.IrVariable;
import org.jetbrains.kotlin.ir.expressions.IrCall;
import org.jetbrains.kotlin.ir.expressions.IrComposite;
import org.jetbrains.kotlin.ir.expressions.IrConst;
import org.jetbrains.kotlin.ir.expressions.IrConstructorCall;
import org.jetbrains.kotlin.ir.expressions.IrExpression;
import org.jetbrains.kotlin.ir.expressions.IrGetValue;
import org.jetbrains.kotlin.ir.expressions.IrLocalDelegatedPropertyReference;
import org.jetbrains.kotlin.ir.symbols.IrClassSymbol;
import org.jetbrains.kotlin.ir.symbols.IrClassifierSymbol;
import org.jetbrains.kotlin.ir.symbols.IrTypeParameterSymbol;
import org.jetbrains.kotlin.ir.types.IrDynamicType;
import org.jetbrains.kotlin.ir.types.IrErrorType;
import org.jetbrains.kotlin.ir.types.IrSimpleType;
import org.jetbrains.kotlin.ir.types.IrStarProjection;
import org.jetbrains.kotlin.ir.types.IrType;
import org.jetbrains.kotlin.ir.types.IrTypeAbbreviation;
import org.jetbrains.kotlin.ir.types.IrTypeArgument;
import org.jetbrains.kotlin.ir.types.IrTypePredicatesKt;
import org.jetbrains.kotlin.ir.types.IrTypeProjection;
import org.jetbrains.kotlin.ir.types.IrTypesKt;
import org.jetbrains.kotlin.ir.util.AdditionalIrUtilsKt;
import org.jetbrains.kotlin.ir.util.InlineClassesKt;
import org.jetbrains.kotlin.ir.util.IrTypeUtilsKt;
import org.jetbrains.kotlin.ir.util.IrUtilsKt;
import org.jetbrains.kotlin.name.FqName;
/* compiled from: Stability.kt */
@Metadata(d1 = {"\u0000n\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a2\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002\u001a\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005H\u0002\u001a\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0010\u001a2\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\f2\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002\u001a\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0013\u001a2\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002\u001a2\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\t2\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002\u001a\u001e\u0010\u0016\u001a\u00020\u0017*\u00020\u00052\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00170\u0019\u001a\f\u0010\u001a\u001a\u00020\u0001*\u00020\u0003H\u0002\u001a\n\u0010\u001b\u001a\u00020\u0001*\u00020\u001c\u001a\n\u0010\u001d\u001a\u00020\u0001*\u00020\u0005\u001a\f\u0010\u001e\u001a\u00020\u0001*\u00020\u0003H\u0002\u001a\f\u0010\u001f\u001a\u00020\u0001*\u00020 H\u0002\u001a\n\u0010!\u001a\u00020\u0001*\u00020\u0005\u001a\n\u0010\"\u001a\u00020\u0001*\u00020\u0005\u001a\n\u0010#\u001a\u00020\u0001*\u00020\u0005\u001a\n\u0010$\u001a\u00020\u0005*\u00020\u0005\u001a\u0013\u0010%\u001a\u0004\u0018\u00010&*\u00020\u001cH\u0002¢\u0006\u0002\u0010'\u001a\u0018\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007*\u00020)H\u0002¨\u0006*"}, d2 = {"canInferStability", "", "declaration", "Lorg/jetbrains/kotlin/ir/declarations/IrClass;", "stabilityOf", "Landroidx/compose/compiler/plugins/kotlin/analysis/Stability;", "substitutions", "", "Lorg/jetbrains/kotlin/ir/symbols/IrTypeParameterSymbol;", "Lorg/jetbrains/kotlin/ir/types/IrTypeArgument;", "currentlyAnalyzing", "", "Lorg/jetbrains/kotlin/ir/symbols/IrClassifierSymbol;", "expr", "Lorg/jetbrains/kotlin/ir/expressions/IrCall;", "baseStability", "Lorg/jetbrains/kotlin/ir/expressions/IrExpression;", "classifier", "irType", "Lorg/jetbrains/kotlin/ir/types/IrType;", "type", "argument", "forEach", "", "callback", "Lkotlin/Function1;", "hasStableMarkedDescendant", "hasStableMarker", "Lorg/jetbrains/kotlin/ir/declarations/IrAnnotationContainer;", "isExpressible", "isProtobufType", "isStableMarker", "Lorg/jetbrains/kotlin/ir/expressions/IrConstructorCall;", "isUncertain", "knownStable", "knownUnstable", "normalize", "stabilityParamBitmask", "", "(Lorg/jetbrains/kotlin/ir/declarations/IrAnnotationContainer;)Ljava/lang/Integer;", "substitutionMap", "Lorg/jetbrains/kotlin/ir/types/IrSimpleType;", "compiler-hosted"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class StabilityKt {
    public static final boolean knownUnstable(Stability stability) {
        if (stability instanceof Stability.Certain) {
            if (!((Stability.Certain) stability).getStable()) {
                return true;
            }
        } else if (!(stability instanceof Stability.Runtime) && !(stability instanceof Stability.Unknown) && !(stability instanceof Stability.Parameter)) {
            if (stability instanceof Stability.Combined) {
                List<Stability> elements = ((Stability.Combined) stability).getElements();
                if (!(elements instanceof Collection) || !elements.isEmpty()) {
                    for (Stability stability2 : elements) {
                        if (knownUnstable(stability2)) {
                            return true;
                        }
                    }
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        return false;
    }

    public static final boolean knownStable(Stability stability) {
        if (stability instanceof Stability.Certain) {
            return ((Stability.Certain) stability).getStable();
        }
        if ((stability instanceof Stability.Runtime) || (stability instanceof Stability.Unknown) || (stability instanceof Stability.Parameter)) {
            return false;
        }
        if (stability instanceof Stability.Combined) {
            List<Stability> elements = ((Stability.Combined) stability).getElements();
            if (!(elements instanceof Collection) || !elements.isEmpty()) {
                for (Stability stability2 : elements) {
                    if (!knownStable(stability2)) {
                        return false;
                    }
                }
            }
            return true;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final boolean isUncertain(Stability stability) {
        if (stability instanceof Stability.Certain) {
            return false;
        }
        if ((stability instanceof Stability.Runtime) || (stability instanceof Stability.Unknown) || (stability instanceof Stability.Parameter)) {
            return true;
        }
        if (stability instanceof Stability.Combined) {
            List<Stability> elements = ((Stability.Combined) stability).getElements();
            if ((elements instanceof Collection) && elements.isEmpty()) {
                return false;
            }
            for (Stability stability2 : elements) {
                if (isUncertain(stability2)) {
                    return true;
                }
            }
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final boolean isExpressible(Stability stability) {
        if ((stability instanceof Stability.Certain) || (stability instanceof Stability.Runtime)) {
            return true;
        }
        if (stability instanceof Stability.Unknown) {
            return false;
        }
        if (stability instanceof Stability.Parameter) {
            return true;
        }
        if (stability instanceof Stability.Combined) {
            List<Stability> elements = ((Stability.Combined) stability).getElements();
            if ((elements instanceof Collection) && elements.isEmpty()) {
                return true;
            }
            for (Stability stability2 : elements) {
                if (!isExpressible(stability2)) {
                    return false;
                }
            }
            return true;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final Stability normalize(Stability stability) {
        if (stability instanceof Stability.Certain ? true : stability instanceof Stability.Parameter ? true : stability instanceof Stability.Runtime ? true : stability instanceof Stability.Unknown) {
            return stability;
        }
        boolean z = stability instanceof Stability.Combined;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = new ArrayList();
        List mutableListOf = CollectionsKt.mutableListOf(stability);
        while (!mutableListOf.isEmpty()) {
            Stability stability2 = (Stability) mutableListOf.remove(mutableListOf.size() - 1);
            if (stability2 instanceof Stability.Combined) {
                mutableListOf.addAll(((Stability.Combined) stability2).getElements());
            } else if (stability2 instanceof Stability.Certain) {
                if (!((Stability.Certain) stability2).getStable()) {
                    return Stability.Companion.getUnstable();
                }
            } else if (stability2 instanceof Stability.Parameter) {
                Stability.Parameter parameter = (Stability.Parameter) stability2;
                if (linkedHashSet.contains(parameter.getParameter().getSymbol())) {
                    linkedHashSet.add(parameter.getParameter().getSymbol());
                    arrayList.add(stability2);
                }
            } else if (stability2 instanceof Stability.Runtime) {
                arrayList.add(stability2);
            } else {
                boolean z2 = stability2 instanceof Stability.Unknown;
            }
        }
        return new Stability.Combined(arrayList);
    }

    public static final void forEach(Stability stability, Function1<? super Stability, Unit> function1) {
        if (!(stability instanceof Stability.Combined)) {
            function1.invoke(stability);
            return;
        }
        for (Stability stability2 : ((Stability.Combined) stability).getElements()) {
            forEach(stability2, function1);
        }
    }

    public static final boolean hasStableMarker(IrAnnotationContainer irAnnotationContainer) {
        List<IrConstructorCall> annotations = irAnnotationContainer.getAnnotations();
        if ((annotations instanceof Collection) && annotations.isEmpty()) {
            return false;
        }
        for (IrConstructorCall irConstructorCall : annotations) {
            if (isStableMarker(irConstructorCall)) {
                return true;
            }
        }
        return false;
    }

    private static final boolean isStableMarker(IrConstructorCall irConstructorCall) {
        IrAnnotationContainer irAnnotationContainer;
        IrClassSymbol annotationClass = AbstractComposeLoweringKt.getAnnotationClass(irConstructorCall);
        return (annotationClass == null || (irAnnotationContainer = (IrClass) annotationClass.getOwner()) == null || !IrUtilsKt.hasAnnotation(irAnnotationContainer, ComposeFqNames.INSTANCE.getStableMarker())) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0055 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final boolean hasStableMarkedDescendant(org.jetbrains.kotlin.ir.declarations.IrClass r4) {
        /*
            r0 = r4
            org.jetbrains.kotlin.ir.declarations.IrAnnotationContainer r0 = (org.jetbrains.kotlin.ir.declarations.IrAnnotationContainer) r0
            boolean r0 = hasStableMarker(r0)
            r1 = 1
            if (r0 == 0) goto Lb
            return r1
        Lb:
            java.util.List r4 = r4.getSuperTypes()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            boolean r0 = r4 instanceof java.util.Collection
            r2 = 0
            if (r0 == 0) goto L21
            r0 = r4
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L21
        L1f:
            r1 = r2
            goto L55
        L21:
            java.util.Iterator r4 = r4.iterator()
        L25:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L1f
            java.lang.Object r0 = r4.next()
            org.jetbrains.kotlin.ir.types.IrType r0 = (org.jetbrains.kotlin.ir.types.IrType) r0
            boolean r3 = org.jetbrains.kotlin.ir.types.IrTypePredicatesKt.isAny(r0)
            if (r3 != 0) goto L52
            org.jetbrains.kotlin.ir.symbols.IrClassSymbol r0 = org.jetbrains.kotlin.ir.types.IrTypesKt.getClassOrNull(r0)
            if (r0 == 0) goto L4d
            org.jetbrains.kotlin.ir.declarations.IrSymbolOwner r0 = r0.getOwner()
            org.jetbrains.kotlin.ir.declarations.IrClass r0 = (org.jetbrains.kotlin.ir.declarations.IrClass) r0
            if (r0 == 0) goto L4d
            boolean r0 = hasStableMarkedDescendant(r0)
            if (r0 != r1) goto L4d
            r0 = r1
            goto L4e
        L4d:
            r0 = r2
        L4e:
            if (r0 == 0) goto L52
            r0 = r1
            goto L53
        L52:
            r0 = r2
        L53:
            if (r0 == 0) goto L25
        L55:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.compiler.plugins.kotlin.analysis.StabilityKt.hasStableMarkedDescendant(org.jetbrains.kotlin.ir.declarations.IrClass):boolean");
    }

    private static final boolean isProtobufType(IrClass irClass) {
        String str;
        Object obj;
        IrClassSymbol classOrNull;
        IrDeclarationWithName irDeclarationWithName;
        FqName fqNameWhenAvailable;
        if (IrUtilsKt.isFinalClass(irClass)) {
            List superTypes = irClass.getSuperTypes();
            ListIterator listIterator = superTypes.listIterator(superTypes.size());
            while (true) {
                str = null;
                if (!listIterator.hasPrevious()) {
                    obj = null;
                    break;
                }
                obj = listIterator.previous();
                if (!IrTypeUtilsKt.isInterface((IrType) obj)) {
                    break;
                }
            }
            IrType irType = (IrType) obj;
            if (irType != null && (classOrNull = IrTypesKt.getClassOrNull(irType)) != null && (irDeclarationWithName = (IrClass) classOrNull.getOwner()) != null && (fqNameWhenAvailable = IrUtilsKt.getFqNameWhenAvailable(irDeclarationWithName)) != null) {
                str = fqNameWhenAvailable.toString();
            }
            return Intrinsics.areEqual(str, "com.google.protobuf.GeneratedMessageLite") || Intrinsics.areEqual(str, "com.google.protobuf.GeneratedMessage");
        }
        return false;
    }

    private static final Integer stabilityParamBitmask(IrAnnotationContainer irAnnotationContainer) {
        IrConstructorCall findAnnotation = AdditionalIrUtilsKt.findAnnotation(irAnnotationContainer.getAnnotations(), ComposeFqNames.INSTANCE.getStabilityInferred());
        IrExpression valueArgument = findAnnotation != null ? findAnnotation.getValueArgument(0) : null;
        IrConst irConst = valueArgument instanceof IrConst ? (IrConst) valueArgument : null;
        Object value = irConst != null ? irConst.getValue() : null;
        if (value instanceof Integer) {
            return (Integer) value;
        }
        return null;
    }

    public static final Stability stabilityOf(IrType irType) {
        return stabilityOf(irType, MapsKt.emptyMap(), SetsKt.emptySet());
    }

    private static final Stability stabilityOf(IrClass irClass, Map<IrTypeParameterSymbol, ? extends IrTypeArgument> map, Set<? extends IrClassifierSymbol> set) {
        int intValue;
        Stability.Runtime runtime;
        Stability.Parameter parameter;
        IrClassSymbol symbol = irClass.getSymbol();
        if (set.contains(symbol)) {
            return Stability.Companion.getUnstable();
        }
        if (hasStableMarkedDescendant(irClass)) {
            return Stability.Companion.getStable();
        }
        if (IrUtilsKt.isEnumClass(irClass) || IrUtilsKt.isEnumEntry(irClass)) {
            return Stability.Companion.getStable();
        }
        int i = 0;
        if (!IrTypePredicatesKt.isPrimitiveType$default(IrUtilsKt.getDefaultType(irClass), false, 1, (Object) null) && !isProtobufType(irClass)) {
            if (Intrinsics.areEqual(irClass.getOrigin(), IrDeclarationOrigin.IR_BUILTINS_STUB.INSTANCE)) {
                throw new IllegalStateException(("Builtins Stub: " + irClass.getName()).toString());
            }
            Set plus = SetsKt.plus((Set<? extends IrClassSymbol>) set, symbol);
            if (canInferStability(irClass)) {
                FqName fqNameWhenAvailable = IrUtilsKt.getFqNameWhenAvailable((IrDeclarationWithName) irClass);
                String str = (fqNameWhenAvailable == null || (str = fqNameWhenAvailable.toString()) == null) ? "" : "";
                if (KnownStableConstructs.INSTANCE.getStableTypes().containsKey(str)) {
                    Integer num = KnownStableConstructs.INSTANCE.getStableTypes().get(str);
                    intValue = num != null ? num.intValue() : 0;
                    runtime = Stability.Companion.getStable();
                } else {
                    Integer stabilityParamBitmask = stabilityParamBitmask((IrAnnotationContainer) irClass);
                    if (stabilityParamBitmask == null) {
                        return Stability.Companion.getUnstable();
                    }
                    intValue = stabilityParamBitmask.intValue();
                    runtime = new Stability.Runtime(irClass);
                }
                if (intValue == 0) {
                    return runtime;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : irClass.getTypeParameters()) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    IrTypeParameter irTypeParameter = (IrTypeParameter) obj;
                    if (((1 << i) & intValue) != 0) {
                        IrTypeArgument irTypeArgument = map.get(irTypeParameter.getSymbol());
                        if (irTypeArgument != null) {
                            parameter = stabilityOf(irTypeArgument, map, plus);
                        } else {
                            parameter = new Stability.Parameter(irTypeParameter);
                        }
                    } else {
                        parameter = null;
                    }
                    if (parameter != null) {
                        arrayList.add(parameter);
                    }
                    i = i2;
                }
                return runtime.plus(new Stability.Combined(arrayList));
            } else if (Intrinsics.areEqual(irClass.getOrigin(), IrDeclarationOrigin.IR_EXTERNAL_JAVA_DECLARATION_STUB.INSTANCE)) {
                return Stability.Companion.getUnstable();
            } else {
                if (IrUtilsKt.isInterface(irClass)) {
                    return new Stability.Unknown(irClass);
                }
                Stability stable = Stability.Companion.getStable();
                for (IrField irField : irClass.getDeclarations()) {
                    if (irField instanceof IrProperty) {
                        IrProperty irProperty = (IrProperty) irField;
                        IrField backingField = irProperty.getBackingField();
                        if (backingField == null) {
                            continue;
                        } else if (irProperty.isVar() && !irProperty.isDelegated()) {
                            return Stability.Companion.getUnstable();
                        } else {
                            stable = stable.plus(stabilityOf(backingField.getType(), map, plus));
                        }
                    } else if (irField instanceof IrField) {
                        stable = stable.plus(stabilityOf(irField.getType(), map, plus));
                    }
                }
                return stable;
            }
        }
        return Stability.Companion.getStable();
    }

    private static final boolean canInferStability(IrClass irClass) {
        FqName fqNameWhenAvailable = IrUtilsKt.getFqNameWhenAvailable((IrDeclarationWithName) irClass);
        return KnownStableConstructs.INSTANCE.getStableTypes().containsKey((fqNameWhenAvailable == null || (r0 = fqNameWhenAvailable.toString()) == null) ? "" : "") || Intrinsics.areEqual(irClass.getOrigin(), IrDeclarationOrigin.IR_EXTERNAL_DECLARATION_STUB.INSTANCE);
    }

    private static final Stability stabilityOf(IrClassifierSymbol irClassifierSymbol, Map<IrTypeParameterSymbol, ? extends IrTypeArgument> map, Set<? extends IrClassifierSymbol> set) {
        IrClass owner = irClassifierSymbol.getOwner();
        if (owner instanceof IrClass) {
            return stabilityOf(owner, map, set);
        }
        if (owner instanceof IrTypeParameter) {
            return Stability.Companion.getUnstable();
        }
        throw new IllegalStateException(("Unexpected IrClassifier: " + owner).toString());
    }

    private static final Stability stabilityOf(IrTypeArgument irTypeArgument, Map<IrTypeParameterSymbol, ? extends IrTypeArgument> map, Set<? extends IrClassifierSymbol> set) {
        if (irTypeArgument instanceof IrStarProjection) {
            return Stability.Companion.getUnstable();
        }
        if (irTypeArgument instanceof IrTypeProjection) {
            return stabilityOf(((IrTypeProjection) irTypeArgument).getType(), map, set);
        }
        throw new IllegalStateException(("Unexpected IrTypeArgument: " + irTypeArgument).toString());
    }

    private static final Stability stabilityOf(IrType irType, Map<IrTypeParameterSymbol, ? extends IrTypeArgument> map, Set<? extends IrClassifierSymbol> set) {
        if (!(irType instanceof IrErrorType) && !(irType instanceof IrDynamicType)) {
            if (IrTypePredicatesKt.isUnit(irType) || IrTypePredicatesKt.isPrimitiveType$default(irType, false, 1, (Object) null) || IrTypeUtilsKt.isFunctionOrKFunction(irType) || IrInlineReferenceLocatorKt.isSyntheticComposableFunction(irType) || IrTypePredicatesKt.isString(irType)) {
                return Stability.Companion.getStable();
            }
            if (IrTypeUtilsKt.isTypeParameter(irType)) {
                IrTypeParameterSymbol classifierOrNull = IrTypesKt.getClassifierOrNull(irType);
                Intrinsics.checkNotNull(classifierOrNull, "null cannot be cast to non-null type org.jetbrains.kotlin.ir.symbols.IrTypeParameterSymbol");
                IrTypeArgument irTypeArgument = map.get(classifierOrNull);
                if (irTypeArgument != null) {
                    return stabilityOf(irTypeArgument, map, set);
                }
                IrTypeParameter owner = IrTypesKt.getClassifierOrFail(irType).getOwner();
                Intrinsics.checkNotNull(owner, "null cannot be cast to non-null type org.jetbrains.kotlin.ir.declarations.IrTypeParameter");
                return new Stability.Parameter(owner);
            } else if (org.jetbrains.kotlin.ir.types.IrTypeUtilsKt.isNullable(irType)) {
                return stabilityOf(IrTypesKt.makeNotNull(irType), map, set);
            } else {
                if (JvmIrTypeUtilsKt.isInlineClassType(irType)) {
                    IrAnnotationContainer irAnnotationContainer = IrTypesKt.getClass(irType);
                    if (irAnnotationContainer == null) {
                        throw new IllegalStateException(("Failed to resolve the class definition of inline type " + irType).toString());
                    } else if (hasStableMarker(irAnnotationContainer)) {
                        return Stability.Companion.getStable();
                    } else {
                        return stabilityOf(InlineClassesKt.getInlineClassUnderlyingType(irAnnotationContainer), map, set);
                    }
                } else if (irType instanceof IrSimpleType) {
                    IrSimpleType irSimpleType = (IrSimpleType) irType;
                    return stabilityOf(irSimpleType.getClassifier(), MapsKt.plus(map, substitutionMap(irSimpleType)), set);
                } else if (irType instanceof IrTypeAbbreviation) {
                    return stabilityOf(((IrTypeAbbreviation) irType).getTypeAlias().getOwner().getExpandedType(), map, set);
                } else {
                    throw new IllegalStateException(("Unexpected IrType: " + irType).toString());
                }
            }
        }
        return Stability.Companion.getUnstable();
    }

    private static final Map<IrTypeParameterSymbol, IrTypeArgument> substitutionMap(IrSimpleType irSimpleType) {
        IrClassSymbol classOrNull = IrTypesKt.getClassOrNull((IrType) irSimpleType);
        if (classOrNull == null) {
            return MapsKt.emptyMap();
        }
        List<IrTypeParameter> typeParameters = classOrNull.getOwner().getTypeParameters();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(typeParameters, 10));
        for (IrTypeParameter irTypeParameter : typeParameters) {
            arrayList.add(irTypeParameter.getSymbol());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : CollectionsKt.zip(arrayList, irSimpleType.getArguments())) {
            Pair pair = (Pair) obj;
            IrTypeParameterSymbol irTypeParameterSymbol = (IrTypeParameterSymbol) pair.component1();
            IrSimpleType irSimpleType2 = (IrTypeArgument) pair.component2();
            IrSimpleType irSimpleType3 = irSimpleType2 instanceof IrSimpleType ? irSimpleType2 : null;
            if (!Intrinsics.areEqual(irTypeParameterSymbol, irSimpleType3 != null ? irSimpleType3.getClassifier() : null)) {
                arrayList2.add(obj);
            }
        }
        return MapsKt.toMap(arrayList2);
    }

    private static final Stability stabilityOf(IrCall irCall, Stability stability) {
        Stability stability2;
        Integer num = KnownStableConstructs.INSTANCE.getStableFunctions().get(AdditionalIrUtilsKt.getKotlinFqName((IrSimpleFunction) irCall.getSymbol().getOwner()).asString());
        if (num == null) {
            return stability;
        }
        if (num.intValue() == 0) {
            return Stability.Companion.getStable();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = RangesKt.until(0, irCall.getTypeArgumentsCount()).iterator();
        while (it.hasNext()) {
            int nextInt = ((IntIterator) it).nextInt();
            if ((num.intValue() & (1 << nextInt)) != 0) {
                IrType typeArgument = irCall.getTypeArgument(nextInt);
                if (typeArgument != null) {
                    stability2 = stabilityOf(typeArgument);
                } else {
                    stability2 = Stability.Companion.getUnstable();
                }
            } else {
                stability2 = null;
            }
            if (stability2 != null) {
                arrayList.add(stability2);
            }
        }
        return new Stability.Combined(arrayList);
    }

    public static final Stability stabilityOf(IrExpression irExpression) {
        boolean z;
        IrExpression initializer;
        Stability stabilityOf;
        Stability stabilityOf2 = stabilityOf(irExpression.getType());
        if (knownStable(stabilityOf2)) {
            return stabilityOf2;
        }
        if (irExpression instanceof IrConst) {
            return Stability.Companion.getStable();
        }
        if (irExpression instanceof IrCall) {
            return stabilityOf((IrCall) irExpression, stabilityOf2);
        }
        if (irExpression instanceof IrGetValue) {
            IrVariable owner = ((IrGetValue) irExpression).getSymbol().getOwner();
            if (owner instanceof IrVariable) {
                IrVariable irVariable = owner;
                return (irVariable.isVar() || (initializer = irVariable.getInitializer()) == null || (stabilityOf = stabilityOf(initializer)) == null) ? stabilityOf2 : stabilityOf;
            }
            return stabilityOf2;
        } else if (irExpression instanceof IrLocalDelegatedPropertyReference) {
            return Stability.Companion.getStable();
        } else {
            if (irExpression instanceof IrComposite) {
                List statements = ((IrComposite) irExpression).getStatements();
                boolean z2 = true;
                if (!(statements instanceof Collection) || !statements.isEmpty()) {
                    Iterator it = statements.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        IrExpression irExpression2 = (IrStatement) it.next();
                        if ((irExpression2 instanceof IrExpression) && knownStable(stabilityOf(irExpression2))) {
                            z = true;
                            continue;
                        } else {
                            z = false;
                            continue;
                        }
                        if (!z) {
                            z2 = false;
                            break;
                        }
                    }
                }
                return z2 ? Stability.Companion.getStable() : stabilityOf2;
            }
            return stabilityOf2;
        }
    }
}
