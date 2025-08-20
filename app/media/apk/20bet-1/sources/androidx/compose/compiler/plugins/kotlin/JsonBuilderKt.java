package androidx.compose.compiler.plugins.kotlin;

import io.sentry.instrumentation.file.SentryFileOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.Charsets;
/* compiled from: JsonBuilder.kt */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a#\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0002\b\u0006\u001a#\u0010\u0007\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0002\b\u0006\u001a#\u0010\t\u001a\u00020\u0001*\u00020\n2\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0002\b\u0006¨\u0006\f"}, d2 = {"appendCsv", "", "Ljava/lang/Appendable;", "fn", "Lkotlin/Function1;", "Landroidx/compose/compiler/plugins/kotlin/CsvBuilder;", "Lkotlin/ExtensionFunctionType;", "appendJson", "Landroidx/compose/compiler/plugins/kotlin/JsonBuilder;", "write", "Ljava/io/File;", "Ljava/io/OutputStreamWriter;", "compiler-hosted"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class JsonBuilderKt {
    public static final void appendJson(Appendable appendable, Function1<? super JsonBuilder, Unit> function1) {
        new JsonBuilder(appendable, 1).with(function1);
    }

    public static final void write(File file, Function1<? super OutputStreamWriter, Unit> function1) {
        if (!file.exists()) {
            file.getParentFile().mkdirs();
            file.createNewFile();
        }
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(SentryFileOutputStream.Factory.create(new FileOutputStream(file), file), Charsets.UTF_8);
        try {
            function1.invoke(outputStreamWriter);
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(outputStreamWriter, null);
        } finally {
        }
    }

    public static final void appendCsv(Appendable appendable, Function1<? super CsvBuilder, Unit> function1) {
        function1.invoke(new CsvBuilder(appendable));
    }
}
