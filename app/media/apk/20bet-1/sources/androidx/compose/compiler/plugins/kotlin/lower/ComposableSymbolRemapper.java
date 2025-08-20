package androidx.compose.compiler.plugins.kotlin.lower;

import androidx.compose.compiler.plugins.kotlin.k1.AnnotationUtilsKt;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.kotlin.descriptors.ClassConstructorDescriptor;
import org.jetbrains.kotlin.descriptors.ClassDescriptor;
import org.jetbrains.kotlin.descriptors.DeclarationDescriptor;
import org.jetbrains.kotlin.descriptors.FunctionDescriptor;
import org.jetbrains.kotlin.descriptors.PackageFragmentDescriptor;
import org.jetbrains.kotlin.descriptors.ParameterDescriptor;
import org.jetbrains.kotlin.descriptors.PropertyDescriptor;
import org.jetbrains.kotlin.descriptors.ScriptDescriptor;
import org.jetbrains.kotlin.descriptors.TypeAliasDescriptor;
import org.jetbrains.kotlin.descriptors.TypeParameterDescriptor;
import org.jetbrains.kotlin.descriptors.ValueParameterDescriptor;
import org.jetbrains.kotlin.descriptors.VariableDescriptor;
import org.jetbrains.kotlin.descriptors.VariableDescriptorWithAccessors;
import org.jetbrains.kotlin.ir.descriptors.IrBasedDeclarationDescriptor;
import org.jetbrains.kotlin.ir.util.DeepCopySymbolRemapper;
import org.jetbrains.kotlin.ir.util.DescriptorsRemapper;
import org.jetbrains.kotlin.types.KotlinType;
import org.jetbrains.kotlin.types.TypeProjection;
/* compiled from: ComposableSymbolRemapper.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/lower/ComposableSymbolRemapper;", "Lorg/jetbrains/kotlin/ir/util/DeepCopySymbolRemapper;", "()V", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ComposableSymbolRemapper extends DeepCopySymbolRemapper {
    public ComposableSymbolRemapper() {
        super(new DescriptorsRemapper() { // from class: androidx.compose.compiler.plugins.kotlin.lower.ComposableSymbolRemapper.1
            public ClassDescriptor remapDeclaredClass(ClassDescriptor classDescriptor) {
                return DescriptorsRemapper.DefaultImpls.remapDeclaredClass(this, classDescriptor);
            }

            public ClassDescriptor remapDeclaredEnumEntry(ClassDescriptor classDescriptor) {
                return DescriptorsRemapper.DefaultImpls.remapDeclaredEnumEntry(this, classDescriptor);
            }

            public PackageFragmentDescriptor remapDeclaredExternalPackageFragment(PackageFragmentDescriptor packageFragmentDescriptor) {
                return DescriptorsRemapper.DefaultImpls.remapDeclaredExternalPackageFragment(this, packageFragmentDescriptor);
            }

            public PropertyDescriptor remapDeclaredField(PropertyDescriptor propertyDescriptor) {
                return DescriptorsRemapper.DefaultImpls.remapDeclaredField(this, propertyDescriptor);
            }

            public PackageFragmentDescriptor remapDeclaredFilePackageFragment(PackageFragmentDescriptor packageFragmentDescriptor) {
                return DescriptorsRemapper.DefaultImpls.remapDeclaredFilePackageFragment(this, packageFragmentDescriptor);
            }

            public VariableDescriptorWithAccessors remapDeclaredLocalDelegatedProperty(VariableDescriptorWithAccessors variableDescriptorWithAccessors) {
                return DescriptorsRemapper.DefaultImpls.remapDeclaredLocalDelegatedProperty(this, variableDescriptorWithAccessors);
            }

            public PropertyDescriptor remapDeclaredProperty(PropertyDescriptor propertyDescriptor) {
                return DescriptorsRemapper.DefaultImpls.remapDeclaredProperty(this, propertyDescriptor);
            }

            public ScriptDescriptor remapDeclaredScript(ScriptDescriptor scriptDescriptor) {
                return DescriptorsRemapper.DefaultImpls.remapDeclaredScript(this, scriptDescriptor);
            }

            public TypeAliasDescriptor remapDeclaredTypeAlias(TypeAliasDescriptor typeAliasDescriptor) {
                return DescriptorsRemapper.DefaultImpls.remapDeclaredTypeAlias(this, typeAliasDescriptor);
            }

            public VariableDescriptor remapDeclaredVariable(VariableDescriptor variableDescriptor) {
                return DescriptorsRemapper.DefaultImpls.remapDeclaredVariable(this, variableDescriptor);
            }

            public ClassConstructorDescriptor remapDeclaredConstructor(ClassConstructorDescriptor classConstructorDescriptor) {
                if (isTransformed(classConstructorDescriptor)) {
                    return null;
                }
                return classConstructorDescriptor;
            }

            public FunctionDescriptor remapDeclaredSimpleFunction(FunctionDescriptor functionDescriptor) {
                if (isTransformed(functionDescriptor)) {
                    return null;
                }
                return functionDescriptor;
            }

            public ParameterDescriptor remapDeclaredValueParameter(ParameterDescriptor parameterDescriptor) {
                if (isTransformed(parameterDescriptor)) {
                    return null;
                }
                return parameterDescriptor;
            }

            public TypeParameterDescriptor remapDeclaredTypeParameter(TypeParameterDescriptor typeParameterDescriptor) {
                if (isTransformed(typeParameterDescriptor)) {
                    return null;
                }
                return typeParameterDescriptor;
            }

            private final boolean isTransformed(ClassConstructorDescriptor classConstructorDescriptor) {
                boolean z;
                if (classConstructorDescriptor instanceof IrBasedDeclarationDescriptor) {
                    return true;
                }
                List<ValueParameterDescriptor> valueParameters = classConstructorDescriptor.getValueParameters();
                if (!(valueParameters instanceof Collection) || !valueParameters.isEmpty()) {
                    for (ValueParameterDescriptor valueParameterDescriptor : valueParameters) {
                        if (containsComposable(valueParameterDescriptor.getType())) {
                            z = true;
                            break;
                        }
                    }
                }
                z = false;
                return z;
            }

            private final boolean isTransformed(FunctionDescriptor functionDescriptor) {
                boolean z;
                if (functionDescriptor instanceof IrBasedDeclarationDescriptor) {
                    return true;
                }
                List<ValueParameterDescriptor> valueParameters = functionDescriptor.getValueParameters();
                if (!(valueParameters instanceof Collection) || !valueParameters.isEmpty()) {
                    for (ValueParameterDescriptor valueParameterDescriptor : valueParameters) {
                        if (containsComposable(valueParameterDescriptor.getType())) {
                            z = true;
                            break;
                        }
                    }
                }
                z = false;
                if (z) {
                    return true;
                }
                KotlinType returnType = functionDescriptor.getReturnType();
                return returnType != null && containsComposable(returnType);
            }

            private final boolean isTransformed(ParameterDescriptor parameterDescriptor) {
                if ((parameterDescriptor instanceof IrBasedDeclarationDescriptor) || containsComposable(parameterDescriptor.getType())) {
                    return true;
                }
                DeclarationDescriptor containingDeclaration = parameterDescriptor.getContainingDeclaration();
                return (containingDeclaration instanceof FunctionDescriptor) && isTransformed((FunctionDescriptor) containingDeclaration);
            }

            private final boolean isTransformed(TypeParameterDescriptor typeParameterDescriptor) {
                if (typeParameterDescriptor instanceof IrBasedDeclarationDescriptor) {
                    return true;
                }
                DeclarationDescriptor containingDeclaration = typeParameterDescriptor.getContainingDeclaration();
                return (containingDeclaration instanceof FunctionDescriptor) && isTransformed((FunctionDescriptor) containingDeclaration);
            }

            private final boolean containsComposable(KotlinType kotlinType) {
                boolean z;
                if (AnnotationUtilsKt.hasComposableAnnotation(kotlinType)) {
                    return true;
                }
                List<TypeProjection> arguments = kotlinType.getArguments();
                if (!(arguments instanceof Collection) || !arguments.isEmpty()) {
                    for (TypeProjection typeProjection : arguments) {
                        if (AnnotationUtilsKt.hasComposableAnnotation(typeProjection.getType())) {
                            z = true;
                            break;
                        }
                    }
                }
                z = false;
                return z;
            }
        });
    }
}
