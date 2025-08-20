package androidx.compose.compiler.plugins.kotlin;

import androidx.compose.compiler.plugins.kotlin.ModuleMetrics;
import androidx.compose.compiler.plugins.kotlin.analysis.Stability;
import androidx.compose.compiler.plugins.kotlin.analysis.StabilityKt;
import androidx.compose.compiler.plugins.kotlin.lower.ComposableFunctionBodyTransformer;
import androidx.compose.compiler.plugins.kotlin.lower.IrSourcePrinterVisitor;
import io.sentry.protocol.SentryRuntime;
import io.sentry.protocol.SentryStackFrame;
import java.io.File;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.kotlin.ir.declarations.IrClass;
import org.jetbrains.kotlin.ir.declarations.IrFunction;
import org.jetbrains.kotlin.ir.expressions.IrCall;
/* compiled from: BuildMetrics.kt */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001GB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u0003H\u0016J\u0010\u0010)\u001a\u00020\f2\u0006\u0010*\u001a\u00020+H\u0016J \u0010,\u001a\u00020'2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u000202H\u0016J\u001e\u00103\u001a\u00020'2\u0006\u00104\u001a\u0002052\f\u00106\u001a\b\u0012\u0004\u0012\u00020807H\u0016J\u0010\u00109\u001a\u00020'2\u0006\u0010*\u001a\u00020\fH\u0016J \u0010:\u001a\u00020'2\u0006\u0010;\u001a\u0002002\u0006\u0010<\u001a\u0002002\u0006\u0010=\u001a\u000200H\u0016J\u0010\u0010>\u001a\u00020'2\u0006\u0010?\u001a\u00020\u0003H\u0016J\u0010\u0010@\u001a\u00020'2\u0006\u0010?\u001a\u00020\u0003H\u0016J\u0010\u0010A\u001a\u00020'*\u00060Bj\u0002`CH\u0016J\u0010\u0010D\u001a\u00020'*\u00060Bj\u0002`CH\u0016J\u0010\u0010E\u001a\u00020'*\u00060Bj\u0002`CH\u0016J\u0010\u0010F\u001a\u00020'*\u00060Bj\u0002`CH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0007\u001a\f\u0012\b\u0012\u00060\tR\u00020\u00000\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0004R\u000e\u0010\u0019\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006H"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/ModuleMetricsImpl;", "Landroidx/compose/compiler/plugins/kotlin/ModuleMetrics;", "name", "", "(Ljava/lang/String;)V", "certainArguments", "", "classes", "", "Landroidx/compose/compiler/plugins/kotlin/ModuleMetricsImpl$ClassMetrics;", "composableLambdas", "composables", "Landroidx/compose/compiler/plugins/kotlin/FunctionMetrics;", "effectivelyStableClasses", "inferredStableClasses", "inferredUncertainClasses", "inferredUnstableClasses", "knownStableArguments", "knownUnstableArguments", "logMessages", "markedStableClasses", "memoizedLambdas", "getName", "()Ljava/lang/String;", "setName", "readonlyComposables", "restartGroups", "restartableComposables", "singletonComposableLambdas", "singletonLambdas", "skippableComposables", "staticArguments", "totalArguments", "totalClasses", "totalComposables", "totalGroups", "totalLambdas", "unknownStableArguments", "log", "", "message", "makeFunctionMetrics", SentryStackFrame.JsonKeys.FUNCTION, "Lorg/jetbrains/kotlin/ir/declarations/IrFunction;", "recordClass", "declaration", "Lorg/jetbrains/kotlin/ir/declarations/IrClass;", "marked", "", "stability", "Landroidx/compose/compiler/plugins/kotlin/analysis/Stability;", "recordComposableCall", "expression", "Lorg/jetbrains/kotlin/ir/expressions/IrCall;", "paramMeta", "", "Landroidx/compose/compiler/plugins/kotlin/lower/ComposableFunctionBodyTransformer$ParamMeta;", "recordFunction", "recordLambda", "composable", "memoized", "singleton", "saveMetricsTo", "directory", "saveReportsTo", "appendClassesTxt", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "appendComposablesCsv", "appendComposablesTxt", "appendModuleJson", "ClassMetrics", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ModuleMetricsImpl implements ModuleMetrics {
    private int certainArguments;
    private int composableLambdas;
    private int effectivelyStableClasses;
    private int inferredStableClasses;
    private int inferredUncertainClasses;
    private int inferredUnstableClasses;
    private int knownStableArguments;
    private int knownUnstableArguments;
    private int markedStableClasses;
    private int memoizedLambdas;
    private String name;
    private int readonlyComposables;
    private int restartGroups;
    private int restartableComposables;
    private int singletonComposableLambdas;
    private int singletonLambdas;
    private int skippableComposables;
    private int staticArguments;
    private int totalArguments;
    private int totalClasses;
    private int totalComposables;
    private int totalGroups;
    private int totalLambdas;
    private int unknownStableArguments;
    private final List<FunctionMetrics> composables = new ArrayList();
    private final List<ClassMetrics> classes = new ArrayList();
    private final List<String> logMessages = new ArrayList();

    @Override // androidx.compose.compiler.plugins.kotlin.ModuleMetrics
    public /* synthetic */ boolean isEmpty() {
        return ModuleMetrics.CC.$default$isEmpty(this);
    }

    public ModuleMetricsImpl(String str) {
        this.name = str;
    }

    public final String getName() {
        return this.name;
    }

    public final void setName(String str) {
        this.name = str;
    }

    /* compiled from: BuildMetrics.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u001e\u0010\u000f\u001a\u00060\u0010j\u0002`\u00112\n\u0010\u0012\u001a\u00060\u0010j\u0002`\u00112\u0006\u0010\u0013\u001a\u00020\u0014J\f\u0010\u0015\u001a\u00020\u0016*\u00020\u0007H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0017"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/ModuleMetricsImpl$ClassMetrics;", "", "declaration", "Lorg/jetbrains/kotlin/ir/declarations/IrClass;", "marked", "", "stability", "Landroidx/compose/compiler/plugins/kotlin/analysis/Stability;", "(Landroidx/compose/compiler/plugins/kotlin/ModuleMetricsImpl;Lorg/jetbrains/kotlin/ir/declarations/IrClass;ZLandroidx/compose/compiler/plugins/kotlin/analysis/Stability;)V", "getDeclaration", "()Lorg/jetbrains/kotlin/ir/declarations/IrClass;", "getMarked", "()Z", "getStability", "()Landroidx/compose/compiler/plugins/kotlin/analysis/Stability;", "print", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "out", "src", "Landroidx/compose/compiler/plugins/kotlin/lower/IrSourcePrinterVisitor;", "simpleHumanReadable", "", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    private final class ClassMetrics {
        private final IrClass declaration;
        private final boolean marked;
        private final Stability stability;

        public ClassMetrics(IrClass irClass, boolean z, Stability stability) {
            this.declaration = irClass;
            this.marked = z;
            this.stability = stability;
        }

        public final IrClass getDeclaration() {
            return this.declaration;
        }

        public final boolean getMarked() {
            return this.marked;
        }

        public final Stability getStability() {
            return this.stability;
        }

        private final String simpleHumanReadable(Stability stability) {
            return StabilityKt.knownStable(stability) ? "stable" : StabilityKt.knownUnstable(stability) ? "unstable" : SentryRuntime.TYPE;
        }

        /* JADX WARN: Removed duplicated region for block: B:34:0x0097 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0057 A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Appendable print(java.lang.Appendable r10, androidx.compose.compiler.plugins.kotlin.lower.IrSourcePrinterVisitor r11) {
            /*
                Method dump skipped, instructions count: 302
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.compiler.plugins.kotlin.ModuleMetricsImpl.ClassMetrics.print(java.lang.Appendable, androidx.compose.compiler.plugins.kotlin.lower.IrSourcePrinterVisitor):java.lang.Appendable");
        }
    }

    @Override // androidx.compose.compiler.plugins.kotlin.ModuleMetrics
    public void recordFunction(FunctionMetrics functionMetrics) {
        if (functionMetrics.getComposable()) {
            this.totalComposables++;
            if (!functionMetrics.isLambda()) {
                this.composables.add(functionMetrics);
            }
            if (functionMetrics.getReadonly()) {
                this.readonlyComposables++;
            }
            if (functionMetrics.getSkippable()) {
                this.skippableComposables++;
            }
            if (functionMetrics.getRestartable()) {
                this.restartableComposables++;
                this.restartGroups++;
            }
            this.totalGroups += functionMetrics.getGroups();
        }
    }

    @Override // androidx.compose.compiler.plugins.kotlin.ModuleMetrics
    public void recordClass(IrClass irClass, boolean z, Stability stability) {
        this.classes.add(new ClassMetrics(irClass, z, stability));
        this.totalClasses++;
        if (z) {
            this.markedStableClasses++;
            this.effectivelyStableClasses++;
        } else if (StabilityKt.knownStable(stability)) {
            this.inferredStableClasses++;
            this.effectivelyStableClasses++;
        } else if (StabilityKt.knownUnstable(stability)) {
            this.inferredUnstableClasses++;
        } else {
            this.inferredUncertainClasses++;
        }
    }

    @Override // androidx.compose.compiler.plugins.kotlin.ModuleMetrics
    public void recordLambda(boolean z, boolean z2, boolean z3) {
        this.totalLambdas++;
        if (z) {
            this.composableLambdas++;
        }
        if (z2) {
            this.memoizedLambdas++;
        }
        if (z && z3) {
            this.singletonComposableLambdas++;
        }
        if (z || !z3) {
            return;
        }
        this.singletonLambdas++;
    }

    @Override // androidx.compose.compiler.plugins.kotlin.ModuleMetrics
    public void recordComposableCall(IrCall irCall, List<ComposableFunctionBodyTransformer.ParamMeta> list) {
        for (ComposableFunctionBodyTransformer.ParamMeta paramMeta : list) {
            this.totalArguments++;
            if (paramMeta.isCertain()) {
                this.certainArguments++;
            }
            if (paramMeta.isStatic()) {
                this.staticArguments++;
            }
            if (StabilityKt.knownStable(paramMeta.getStability())) {
                this.knownStableArguments++;
            } else if (StabilityKt.knownUnstable(paramMeta.getStability())) {
                this.knownUnstableArguments++;
            } else {
                this.unknownStableArguments++;
            }
        }
    }

    @Override // androidx.compose.compiler.plugins.kotlin.ModuleMetrics
    public void log(String str) {
        this.logMessages.add(str);
    }

    @Override // androidx.compose.compiler.plugins.kotlin.ModuleMetrics
    public void appendModuleJson(Appendable appendable) {
        JsonBuilderKt.appendJson(appendable, new Function1<JsonBuilder, Unit>() { // from class: androidx.compose.compiler.plugins.kotlin.ModuleMetricsImpl$appendModuleJson$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(JsonBuilder jsonBuilder) {
                invoke2(jsonBuilder);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(JsonBuilder jsonBuilder) {
                int i;
                int i2;
                int i3;
                int i4;
                int i5;
                int i6;
                int i7;
                int i8;
                int i9;
                int i10;
                int i11;
                int i12;
                int i13;
                int i14;
                int i15;
                int i16;
                int i17;
                int i18;
                int i19;
                int i20;
                int i21;
                int i22;
                int i23;
                i = ModuleMetricsImpl.this.skippableComposables;
                jsonBuilder.entry("skippableComposables", i);
                i2 = ModuleMetricsImpl.this.restartableComposables;
                jsonBuilder.entry("restartableComposables", i2);
                i3 = ModuleMetricsImpl.this.readonlyComposables;
                jsonBuilder.entry("readonlyComposables", i3);
                i4 = ModuleMetricsImpl.this.totalComposables;
                jsonBuilder.entry("totalComposables", i4);
                i5 = ModuleMetricsImpl.this.restartGroups;
                jsonBuilder.entry("restartGroups", i5);
                i6 = ModuleMetricsImpl.this.totalGroups;
                jsonBuilder.entry("totalGroups", i6);
                i7 = ModuleMetricsImpl.this.staticArguments;
                jsonBuilder.entry("staticArguments", i7);
                i8 = ModuleMetricsImpl.this.certainArguments;
                jsonBuilder.entry("certainArguments", i8);
                i9 = ModuleMetricsImpl.this.knownStableArguments;
                jsonBuilder.entry("knownStableArguments", i9);
                i10 = ModuleMetricsImpl.this.knownUnstableArguments;
                jsonBuilder.entry("knownUnstableArguments", i10);
                i11 = ModuleMetricsImpl.this.unknownStableArguments;
                jsonBuilder.entry("unknownStableArguments", i11);
                i12 = ModuleMetricsImpl.this.totalArguments;
                jsonBuilder.entry("totalArguments", i12);
                i13 = ModuleMetricsImpl.this.markedStableClasses;
                jsonBuilder.entry("markedStableClasses", i13);
                i14 = ModuleMetricsImpl.this.inferredStableClasses;
                jsonBuilder.entry("inferredStableClasses", i14);
                i15 = ModuleMetricsImpl.this.inferredUnstableClasses;
                jsonBuilder.entry("inferredUnstableClasses", i15);
                i16 = ModuleMetricsImpl.this.inferredUncertainClasses;
                jsonBuilder.entry("inferredUncertainClasses", i16);
                i17 = ModuleMetricsImpl.this.effectivelyStableClasses;
                jsonBuilder.entry("effectivelyStableClasses", i17);
                i18 = ModuleMetricsImpl.this.totalClasses;
                jsonBuilder.entry("totalClasses", i18);
                i19 = ModuleMetricsImpl.this.memoizedLambdas;
                jsonBuilder.entry("memoizedLambdas", i19);
                i20 = ModuleMetricsImpl.this.singletonLambdas;
                jsonBuilder.entry("singletonLambdas", i20);
                i21 = ModuleMetricsImpl.this.singletonComposableLambdas;
                jsonBuilder.entry("singletonComposableLambdas", i21);
                i22 = ModuleMetricsImpl.this.composableLambdas;
                jsonBuilder.entry("composableLambdas", i22);
                i23 = ModuleMetricsImpl.this.totalLambdas;
                jsonBuilder.entry("totalLambdas", i23);
            }
        });
    }

    @Override // androidx.compose.compiler.plugins.kotlin.ModuleMetrics
    public void appendComposablesCsv(Appendable appendable) {
        JsonBuilderKt.appendCsv(appendable, new Function1<CsvBuilder, Unit>() { // from class: androidx.compose.compiler.plugins.kotlin.ModuleMetricsImpl$appendComposablesCsv$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CsvBuilder csvBuilder) {
                invoke2(csvBuilder);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(CsvBuilder csvBuilder) {
                List<FunctionMetrics> list;
                csvBuilder.row(new Function1<CsvBuilder, Unit>() { // from class: androidx.compose.compiler.plugins.kotlin.ModuleMetricsImpl$appendComposablesCsv$1.1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(CsvBuilder csvBuilder2) {
                        invoke2(csvBuilder2);
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke  reason: avoid collision after fix types in other method */
                    public final void invoke2(CsvBuilder csvBuilder2) {
                        csvBuilder2.col(SentryStackFrame.JsonKeys.PACKAGE);
                        csvBuilder2.col("name");
                        csvBuilder2.col("composable");
                        csvBuilder2.col("skippable");
                        csvBuilder2.col("restartable");
                        csvBuilder2.col("readonly");
                        csvBuilder2.col("inline");
                        csvBuilder2.col("isLambda");
                        csvBuilder2.col("hasDefaults");
                        csvBuilder2.col("defaultsGroup");
                        csvBuilder2.col("groups");
                        csvBuilder2.col("calls");
                    }
                });
                list = ModuleMetricsImpl.this.composables;
                for (final FunctionMetrics functionMetrics : list) {
                    csvBuilder.row(new Function1<CsvBuilder, Unit>() { // from class: androidx.compose.compiler.plugins.kotlin.ModuleMetricsImpl$appendComposablesCsv$1.2
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(CsvBuilder csvBuilder2) {
                            invoke2(csvBuilder2);
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke  reason: avoid collision after fix types in other method */
                        public final void invoke2(CsvBuilder csvBuilder2) {
                            csvBuilder2.col(FunctionMetrics.this.getPackageName().asString());
                            csvBuilder2.col(FunctionMetrics.this.getName());
                            csvBuilder2.col(FunctionMetrics.this.getComposable());
                            csvBuilder2.col(FunctionMetrics.this.getSkippable());
                            csvBuilder2.col(FunctionMetrics.this.getRestartable());
                            csvBuilder2.col(FunctionMetrics.this.getReadonly());
                            csvBuilder2.col(FunctionMetrics.this.getInline());
                            csvBuilder2.col(FunctionMetrics.this.isLambda());
                            csvBuilder2.col(FunctionMetrics.this.getHasDefaults());
                            csvBuilder2.col(FunctionMetrics.this.getDefaultsGroup());
                            csvBuilder2.col(FunctionMetrics.this.getGroups());
                            csvBuilder2.col(FunctionMetrics.this.getCalls());
                        }
                    });
                }
            }
        });
    }

    @Override // androidx.compose.compiler.plugins.kotlin.ModuleMetrics
    public void appendComposablesTxt(Appendable appendable) {
        IrSourcePrinterVisitor irSourcePrinterVisitor = new IrSourcePrinterVisitor(appendable, null, false, 6, null);
        for (FunctionMetrics functionMetrics : this.composables) {
            functionMetrics.print(appendable, irSourcePrinterVisitor);
        }
    }

    @Override // androidx.compose.compiler.plugins.kotlin.ModuleMetrics
    public void appendClassesTxt(Appendable appendable) {
        IrSourcePrinterVisitor irSourcePrinterVisitor = new IrSourcePrinterVisitor(appendable, null, false, 6, null);
        for (ClassMetrics classMetrics : this.classes) {
            classMetrics.print(appendable, irSourcePrinterVisitor);
        }
    }

    @Override // androidx.compose.compiler.plugins.kotlin.ModuleMetrics
    public void saveMetricsTo(String str) {
        File file = new File(str);
        String replace$default = StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(this.name, '.', '_', false, 4, (Object) null), "<", "", false, 4, (Object) null), ">", "", false, 4, (Object) null);
        JsonBuilderKt.write(new File(file, replace$default + "-module.json"), new Function1<OutputStreamWriter, Unit>() { // from class: androidx.compose.compiler.plugins.kotlin.ModuleMetricsImpl$saveMetricsTo$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(OutputStreamWriter outputStreamWriter) {
                invoke2(outputStreamWriter);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(OutputStreamWriter outputStreamWriter) {
                ModuleMetricsImpl.this.appendModuleJson(outputStreamWriter);
            }
        });
    }

    @Override // androidx.compose.compiler.plugins.kotlin.ModuleMetrics
    public void saveReportsTo(String str) {
        File file = new File(str);
        String replace$default = StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(this.name, '.', '_', false, 4, (Object) null), "<", "", false, 4, (Object) null), ">", "", false, 4, (Object) null);
        JsonBuilderKt.write(new File(file, replace$default + "-composables.csv"), new Function1<OutputStreamWriter, Unit>() { // from class: androidx.compose.compiler.plugins.kotlin.ModuleMetricsImpl$saveReportsTo$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(OutputStreamWriter outputStreamWriter) {
                invoke2(outputStreamWriter);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(OutputStreamWriter outputStreamWriter) {
                ModuleMetricsImpl.this.appendComposablesCsv(outputStreamWriter);
            }
        });
        JsonBuilderKt.write(new File(file, replace$default + "-composables.txt"), new Function1<OutputStreamWriter, Unit>() { // from class: androidx.compose.compiler.plugins.kotlin.ModuleMetricsImpl$saveReportsTo$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(OutputStreamWriter outputStreamWriter) {
                invoke2(outputStreamWriter);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(OutputStreamWriter outputStreamWriter) {
                ModuleMetricsImpl.this.appendComposablesTxt(outputStreamWriter);
            }
        });
        if (!this.logMessages.isEmpty()) {
            JsonBuilderKt.write(new File(file, replace$default + "-composables.log"), new Function1<OutputStreamWriter, Unit>() { // from class: androidx.compose.compiler.plugins.kotlin.ModuleMetricsImpl$saveReportsTo$3
                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(OutputStreamWriter outputStreamWriter) {
                    invoke2(outputStreamWriter);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke  reason: avoid collision after fix types in other method */
                public final void invoke2(OutputStreamWriter outputStreamWriter) {
                    List<String> list;
                    list = ModuleMetricsImpl.this.logMessages;
                    for (String str2 : list) {
                        Appendable append = outputStreamWriter.append((CharSequence) str2);
                        Intrinsics.checkNotNullExpressionValue(append, "append(value)");
                        Intrinsics.checkNotNullExpressionValue(append.append('\n'), "append('\\n')");
                    }
                }
            });
        }
        JsonBuilderKt.write(new File(file, replace$default + "-classes.txt"), new Function1<OutputStreamWriter, Unit>() { // from class: androidx.compose.compiler.plugins.kotlin.ModuleMetricsImpl$saveReportsTo$4
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(OutputStreamWriter outputStreamWriter) {
                invoke2(outputStreamWriter);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(OutputStreamWriter outputStreamWriter) {
                ModuleMetricsImpl.this.appendClassesTxt(outputStreamWriter);
            }
        });
    }

    @Override // androidx.compose.compiler.plugins.kotlin.ModuleMetrics
    public FunctionMetrics makeFunctionMetrics(IrFunction irFunction) {
        return new FunctionMetricsImpl(irFunction);
    }
}
