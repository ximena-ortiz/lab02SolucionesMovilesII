package androidx.compose.compiler.plugins.kotlin;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.kotlin.compiler.plugin.AbstractCliOption;
import org.jetbrains.kotlin.compiler.plugin.CliOption;
import org.jetbrains.kotlin.compiler.plugin.CliOptionProcessingException;
import org.jetbrains.kotlin.compiler.plugin.CommandLineProcessor;
import org.jetbrains.kotlin.config.CompilerConfiguration;
/* compiled from: ComposePlugin.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0005¢\u0006\u0002\u0010\u0002J \u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/ComposeCommandLineProcessor;", "Lorg/jetbrains/kotlin/compiler/plugin/CommandLineProcessor;", "()V", "pluginId", "", "getPluginId", "()Ljava/lang/String;", "pluginOptions", "", "Lorg/jetbrains/kotlin/compiler/plugin/CliOption;", "getPluginOptions", "()Ljava/util/List;", "processOption", "", "option", "Lorg/jetbrains/kotlin/compiler/plugin/AbstractCliOption;", "value", "configuration", "Lorg/jetbrains/kotlin/config/CompilerConfiguration;", "Companion", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ComposeCommandLineProcessor implements CommandLineProcessor {
    private final String pluginId = PLUGIN_ID;
    private final List<CliOption> pluginOptions = CollectionsKt.listOf((Object[]) new CliOption[]{LIVE_LITERALS_ENABLED_OPTION, LIVE_LITERALS_V2_ENABLED_OPTION, GENERATE_FUNCTION_KEY_META_CLASSES_OPTION, SOURCE_INFORMATION_ENABLED_OPTION, METRICS_DESTINATION_OPTION, REPORTS_DESTINATION_OPTION, INTRINSIC_REMEMBER_OPTIMIZATION_ENABLED_OPTION, SUPPRESS_KOTLIN_VERSION_CHECK_ENABLED_OPTION, DECOYS_ENABLED_OPTION});
    public static final Companion Companion = new Companion(null);
    private static final String PLUGIN_ID = "androidx.compose.compiler.plugins.kotlin";
    private static final CliOption LIVE_LITERALS_ENABLED_OPTION = new CliOption("liveLiterals", "<true|false>", "Enable Live Literals code generation", false, false);
    private static final CliOption LIVE_LITERALS_V2_ENABLED_OPTION = new CliOption("liveLiteralsEnabled", "<true|false>", "Enable Live Literals code generation (with per-file enabled flags)", false, false);
    private static final CliOption GENERATE_FUNCTION_KEY_META_CLASSES_OPTION = new CliOption("generateFunctionKeyMetaClasses", "<true|false>", "Generate function key meta classes with annotations indicating the functions and their group keys. Generally used for tooling.", false, false);
    private static final CliOption SOURCE_INFORMATION_ENABLED_OPTION = new CliOption("sourceInformation", "<true|false>", "Include source information in generated code", false, false);
    private static final CliOption METRICS_DESTINATION_OPTION = new CliOption("metricsDestination", "<path>", "Save compose build metrics to this folder", false, false);
    private static final CliOption REPORTS_DESTINATION_OPTION = new CliOption("reportsDestination", "<path>", "Save compose build reports to this folder", false, false);
    private static final CliOption INTRINSIC_REMEMBER_OPTIMIZATION_ENABLED_OPTION = new CliOption("intrinsicRemember", "<true|false>", "Include source information in generated code", false, false);
    private static final CliOption SUPPRESS_KOTLIN_VERSION_CHECK_ENABLED_OPTION = new CliOption("suppressKotlinVersionCompatibilityCheck", "<true|false>", "Suppress Kotlin version compatibility check", false, false);
    private static final CliOption DECOYS_ENABLED_OPTION = new CliOption("generateDecoys", "<true|false>", "Generate decoy methods in IR transform", false, false);

    /* compiled from: ComposePlugin.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0006R\u0011\u0010\r\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0006R\u0011\u0010\u000f\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u0012X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0006R\u0011\u0010\u0017\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0006R\u0011\u0010\u0019\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0006¨\u0006\u001b"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/ComposeCommandLineProcessor$Companion;", "", "()V", "DECOYS_ENABLED_OPTION", "Lorg/jetbrains/kotlin/compiler/plugin/CliOption;", "getDECOYS_ENABLED_OPTION", "()Lorg/jetbrains/kotlin/compiler/plugin/CliOption;", "GENERATE_FUNCTION_KEY_META_CLASSES_OPTION", "getGENERATE_FUNCTION_KEY_META_CLASSES_OPTION", "INTRINSIC_REMEMBER_OPTIMIZATION_ENABLED_OPTION", "getINTRINSIC_REMEMBER_OPTIMIZATION_ENABLED_OPTION", "LIVE_LITERALS_ENABLED_OPTION", "getLIVE_LITERALS_ENABLED_OPTION", "LIVE_LITERALS_V2_ENABLED_OPTION", "getLIVE_LITERALS_V2_ENABLED_OPTION", "METRICS_DESTINATION_OPTION", "getMETRICS_DESTINATION_OPTION", "PLUGIN_ID", "", "getPLUGIN_ID", "()Ljava/lang/String;", "REPORTS_DESTINATION_OPTION", "getREPORTS_DESTINATION_OPTION", "SOURCE_INFORMATION_ENABLED_OPTION", "getSOURCE_INFORMATION_ENABLED_OPTION", "SUPPRESS_KOTLIN_VERSION_CHECK_ENABLED_OPTION", "getSUPPRESS_KOTLIN_VERSION_CHECK_ENABLED_OPTION", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String getPLUGIN_ID() {
            return ComposeCommandLineProcessor.PLUGIN_ID;
        }

        public final CliOption getLIVE_LITERALS_ENABLED_OPTION() {
            return ComposeCommandLineProcessor.LIVE_LITERALS_ENABLED_OPTION;
        }

        public final CliOption getLIVE_LITERALS_V2_ENABLED_OPTION() {
            return ComposeCommandLineProcessor.LIVE_LITERALS_V2_ENABLED_OPTION;
        }

        public final CliOption getGENERATE_FUNCTION_KEY_META_CLASSES_OPTION() {
            return ComposeCommandLineProcessor.GENERATE_FUNCTION_KEY_META_CLASSES_OPTION;
        }

        public final CliOption getSOURCE_INFORMATION_ENABLED_OPTION() {
            return ComposeCommandLineProcessor.SOURCE_INFORMATION_ENABLED_OPTION;
        }

        public final CliOption getMETRICS_DESTINATION_OPTION() {
            return ComposeCommandLineProcessor.METRICS_DESTINATION_OPTION;
        }

        public final CliOption getREPORTS_DESTINATION_OPTION() {
            return ComposeCommandLineProcessor.REPORTS_DESTINATION_OPTION;
        }

        public final CliOption getINTRINSIC_REMEMBER_OPTIMIZATION_ENABLED_OPTION() {
            return ComposeCommandLineProcessor.INTRINSIC_REMEMBER_OPTIMIZATION_ENABLED_OPTION;
        }

        public final CliOption getSUPPRESS_KOTLIN_VERSION_CHECK_ENABLED_OPTION() {
            return ComposeCommandLineProcessor.SUPPRESS_KOTLIN_VERSION_CHECK_ENABLED_OPTION;
        }

        public final CliOption getDECOYS_ENABLED_OPTION() {
            return ComposeCommandLineProcessor.DECOYS_ENABLED_OPTION;
        }
    }

    public String getPluginId() {
        return this.pluginId;
    }

    public List<CliOption> getPluginOptions() {
        return this.pluginOptions;
    }

    public void processOption(AbstractCliOption abstractCliOption, String str, CompilerConfiguration compilerConfiguration) {
        if (Intrinsics.areEqual(abstractCliOption, LIVE_LITERALS_ENABLED_OPTION)) {
            compilerConfiguration.put(ComposeConfiguration.INSTANCE.getLIVE_LITERALS_ENABLED_KEY(), Boolean.valueOf(Intrinsics.areEqual(str, "true")));
        } else if (Intrinsics.areEqual(abstractCliOption, LIVE_LITERALS_V2_ENABLED_OPTION)) {
            compilerConfiguration.put(ComposeConfiguration.INSTANCE.getLIVE_LITERALS_V2_ENABLED_KEY(), Boolean.valueOf(Intrinsics.areEqual(str, "true")));
        } else if (Intrinsics.areEqual(abstractCliOption, GENERATE_FUNCTION_KEY_META_CLASSES_OPTION)) {
            compilerConfiguration.put(ComposeConfiguration.INSTANCE.getGENERATE_FUNCTION_KEY_META_CLASSES_KEY(), Boolean.valueOf(Intrinsics.areEqual(str, "true")));
        } else if (Intrinsics.areEqual(abstractCliOption, SOURCE_INFORMATION_ENABLED_OPTION)) {
            compilerConfiguration.put(ComposeConfiguration.INSTANCE.getSOURCE_INFORMATION_ENABLED_KEY(), Boolean.valueOf(Intrinsics.areEqual(str, "true")));
        } else if (Intrinsics.areEqual(abstractCliOption, METRICS_DESTINATION_OPTION)) {
            compilerConfiguration.put(ComposeConfiguration.INSTANCE.getMETRICS_DESTINATION_KEY(), str);
        } else if (Intrinsics.areEqual(abstractCliOption, REPORTS_DESTINATION_OPTION)) {
            compilerConfiguration.put(ComposeConfiguration.INSTANCE.getREPORTS_DESTINATION_KEY(), str);
        } else if (Intrinsics.areEqual(abstractCliOption, INTRINSIC_REMEMBER_OPTIMIZATION_ENABLED_OPTION)) {
            compilerConfiguration.put(ComposeConfiguration.INSTANCE.getINTRINSIC_REMEMBER_OPTIMIZATION_ENABLED_KEY(), Boolean.valueOf(Intrinsics.areEqual(str, "true")));
        } else if (Intrinsics.areEqual(abstractCliOption, SUPPRESS_KOTLIN_VERSION_CHECK_ENABLED_OPTION)) {
            compilerConfiguration.put(ComposeConfiguration.INSTANCE.getSUPPRESS_KOTLIN_VERSION_COMPATIBILITY_CHECK(), str);
        } else if (Intrinsics.areEqual(abstractCliOption, DECOYS_ENABLED_OPTION)) {
            compilerConfiguration.put(ComposeConfiguration.INSTANCE.getDECOYS_ENABLED_KEY(), Boolean.valueOf(Intrinsics.areEqual(str, "true")));
        } else {
            String optionName = abstractCliOption.getOptionName();
            throw new CliOptionProcessingException("Unknown option: " + optionName, (Throwable) null, 2, (DefaultConstructorMarker) null);
        }
    }
}
