package androidx.compose.compiler.plugins.kotlin;

import androidx.compose.compiler.plugins.kotlin.k1.ComposableCallChecker;
import androidx.compose.compiler.plugins.kotlin.k1.ComposableDeclarationChecker;
import androidx.compose.compiler.plugins.kotlin.k1.ComposableTargetChecker;
import androidx.compose.compiler.plugins.kotlin.k1.ComposeDiagnosticSuppressor;
import androidx.compose.compiler.plugins.kotlin.k1.ComposeTypeResolutionInterceptorExtension;
import androidx.compose.compiler.plugins.kotlin.k2.ComposeFirExtensionRegistrar;
import androidx.compose.compiler.plugins.kotlin.lower.ClassStabilityFieldSerializationPlugin;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.kotlin.backend.common.extensions.IrGenerationExtension;
import org.jetbrains.kotlin.cli.common.CLIConfigurationKeys;
import org.jetbrains.kotlin.cli.common.messages.CompilerMessageSeverity;
import org.jetbrains.kotlin.cli.common.messages.CompilerMessageSourceLocation;
import org.jetbrains.kotlin.cli.common.messages.MessageCollector;
import org.jetbrains.kotlin.compiler.plugin.CompilerPluginRegistrar;
import org.jetbrains.kotlin.config.CommonConfigurationKeys;
import org.jetbrains.kotlin.config.CompilerConfiguration;
import org.jetbrains.kotlin.config.JVMConfigurationKeys;
import org.jetbrains.kotlin.config.KotlinCompilerVersion;
import org.jetbrains.kotlin.extensions.StorageComponentContainerContributor;
import org.jetbrains.kotlin.extensions.internal.TypeResolutionInterceptor;
import org.jetbrains.kotlin.fir.extensions.FirExtensionRegistrarAdapter;
import org.jetbrains.kotlin.serialization.DescriptorSerializerPlugin;
/* compiled from: ComposePlugin.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0007\u001a\u00020\b*\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0014\u0010\u0003\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\r"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/ComposePluginRegistrar;", "Lorg/jetbrains/kotlin/compiler/plugin/CompilerPluginRegistrar;", "()V", "supportsK2", "", "getSupportsK2", "()Z", "registerExtensions", "", "Lorg/jetbrains/kotlin/compiler/plugin/CompilerPluginRegistrar$ExtensionStorage;", "configuration", "Lorg/jetbrains/kotlin/config/CompilerConfiguration;", "Companion", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ComposePluginRegistrar extends CompilerPluginRegistrar {
    public static final Companion Companion = new Companion(null);

    public boolean getSupportsK2() {
        return true;
    }

    public void registerExtensions(CompilerPluginRegistrar.ExtensionStorage extensionStorage, CompilerConfiguration compilerConfiguration) {
        Companion companion = Companion;
        if (companion.checkCompilerVersion(compilerConfiguration)) {
            companion.registerCommonExtensions(extensionStorage);
            extensionStorage.registerExtension(IrGenerationExtension.Companion, companion.createComposeIrExtension(compilerConfiguration));
        }
    }

    /* compiled from: ComposePlugin.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0006J\n\u0010\t\u001a\u00020\n*\u00020\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/ComposePluginRegistrar$Companion;", "", "()V", "checkCompilerVersion", "", "configuration", "Lorg/jetbrains/kotlin/config/CompilerConfiguration;", "createComposeIrExtension", "Landroidx/compose/compiler/plugins/kotlin/ComposeIrGenerationExtension;", "registerCommonExtensions", "", "Lorg/jetbrains/kotlin/compiler/plugin/CompilerPluginRegistrar$ExtensionStorage;", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean checkCompilerVersion(CompilerConfiguration compilerConfiguration) {
            try {
                String version = KotlinCompilerVersion.getVersion();
                if (version != null) {
                    MessageCollector messageCollector = (MessageCollector) compilerConfiguration.get(CLIConfigurationKeys.MESSAGE_COLLECTOR_KEY);
                    String str = (String) compilerConfiguration.get(ComposeConfiguration.INSTANCE.getSUPPRESS_KOTLIN_VERSION_COMPATIBILITY_CHECK());
                    if (str != null && !Intrinsics.areEqual(str, version)) {
                        if (Intrinsics.areEqual(str, "true")) {
                            if (messageCollector != null) {
                                CompilerMessageSeverity compilerMessageSeverity = CompilerMessageSeverity.STRONG_WARNING;
                                MessageCollector.report$default(messageCollector, compilerMessageSeverity, " `suppressKotlinVersionCompatibilityCheck` should specify the version of Kotlin for which you want the compatibility check to be disabled. For example, `suppressKotlinVersionCompatibilityCheck=" + version + "`", (CompilerMessageSourceLocation) null, 4, (Object) null);
                            }
                        } else if (messageCollector != null) {
                            CompilerMessageSeverity compilerMessageSeverity2 = CompilerMessageSeverity.STRONG_WARNING;
                            MessageCollector.report$default(messageCollector, compilerMessageSeverity2, " `suppressKotlinVersionCompatibilityCheck` is set to a version of Kotlin (" + str + ") that you are not using and should be set properly. (you are using Kotlin " + version + ")", (CompilerMessageSourceLocation) null, 4, (Object) null);
                        }
                    }
                    if (Intrinsics.areEqual(str, "1.9.0") && messageCollector != null) {
                        CompilerMessageSeverity compilerMessageSeverity3 = CompilerMessageSeverity.STRONG_WARNING;
                        MessageCollector.report$default(messageCollector, compilerMessageSeverity3, " `suppressKotlinVersionCompatibilityCheck` is set to the same version of Kotlin that the Compose Compiler was already expecting (Kotlin " + str + "), and thus has no effect and should be removed.", (CompilerMessageSourceLocation) null, 4, (Object) null);
                    }
                    if (Intrinsics.areEqual(str, "true") || Intrinsics.areEqual(version, "1.9.0") || Intrinsics.areEqual(version, str)) {
                        return true;
                    }
                    if (messageCollector != null) {
                        CompilerMessageSeverity compilerMessageSeverity4 = CompilerMessageSeverity.ERROR;
                        MessageCollector.report$default(messageCollector, compilerMessageSeverity4, "This version (1.5.1) of the Compose Compiler requires Kotlin version 1.9.0 but you appear to be using Kotlin version " + version + " which is not known to be compatible.  Please consult the Compose-Kotlin compatibility map located at https://developer.android.com/jetpack/androidx/releases/compose-kotlin to choose a compatible version pair (or `suppressKotlinVersionCompatibilityCheck` but don't say I didn't warn you!).", (CompilerMessageSourceLocation) null, 4, (Object) null);
                        return false;
                    }
                    return false;
                }
                return true;
            } catch (Throwable th) {
                throw new Error("Something went wrong while checking for version compatibility between the Compose Compiler and the Kotlin Compiler.  It is possible that the versions are incompatible.  Please verify your kotlin version  and consult the Compose-Kotlin compatibility map located at https://developer.android.com/jetpack/androidx/releases/compose-kotlin", th);
            }
        }

        public final void registerCommonExtensions(CompilerPluginRegistrar.ExtensionStorage extensionStorage) {
            extensionStorage.registerExtension(StorageComponentContainerContributor.Companion, new ComposableCallChecker());
            extensionStorage.registerExtension(StorageComponentContainerContributor.Companion, new ComposableDeclarationChecker());
            extensionStorage.registerExtension(StorageComponentContainerContributor.Companion, new ComposableTargetChecker());
            ComposeDiagnosticSuppressor.Companion.registerExtension(new ComposeDiagnosticSuppressor());
            extensionStorage.registerExtension(TypeResolutionInterceptor.Companion, new ComposeTypeResolutionInterceptorExtension());
            extensionStorage.registerExtension(DescriptorSerializerPlugin.Companion, new ClassStabilityFieldSerializationPlugin());
            extensionStorage.registerExtension(FirExtensionRegistrarAdapter.Companion, new ComposeFirExtensionRegistrar());
        }

        public final ComposeIrGenerationExtension createComposeIrExtension(CompilerConfiguration compilerConfiguration) {
            boolean z = compilerConfiguration.getBoolean(ComposeConfiguration.INSTANCE.getLIVE_LITERALS_ENABLED_KEY());
            boolean z2 = compilerConfiguration.getBoolean(ComposeConfiguration.INSTANCE.getLIVE_LITERALS_V2_ENABLED_KEY());
            boolean z3 = compilerConfiguration.getBoolean(ComposeConfiguration.INSTANCE.getGENERATE_FUNCTION_KEY_META_CLASSES_KEY());
            boolean z4 = compilerConfiguration.getBoolean(ComposeConfiguration.INSTANCE.getSOURCE_INFORMATION_ENABLED_KEY());
            boolean booleanValue = ((Boolean) compilerConfiguration.get(ComposeConfiguration.INSTANCE.getINTRINSIC_REMEMBER_OPTIMIZATION_ENABLED_KEY(), false)).booleanValue();
            boolean z5 = compilerConfiguration.getBoolean(ComposeConfiguration.INSTANCE.getDECOYS_ENABLED_KEY());
            CharSequence charSequence = (CharSequence) compilerConfiguration.get(ComposeConfiguration.INSTANCE.getMETRICS_DESTINATION_KEY(), "");
            if (StringsKt.isBlank(charSequence)) {
                charSequence = null;
            }
            String str = (String) charSequence;
            CharSequence charSequence2 = (CharSequence) compilerConfiguration.get(ComposeConfiguration.INSTANCE.getREPORTS_DESTINATION_KEY(), "");
            return new ComposeIrGenerationExtension(z, z2, z3, z4, booleanValue, z5, str, StringsKt.isBlank(charSequence2) ? null : charSequence2, compilerConfiguration.getBoolean(JVMConfigurationKeys.VALIDATE_IR), compilerConfiguration.getBoolean(CommonConfigurationKeys.USE_FIR));
        }
    }
}
