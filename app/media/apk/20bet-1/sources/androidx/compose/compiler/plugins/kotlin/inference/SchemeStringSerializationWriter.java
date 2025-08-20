package androidx.compose.compiler.plugins.kotlin.inference;

import kotlin.Metadata;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
/* compiled from: Scheme.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\b\u0010\n\u001a\u00020\tH\u0016J\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\fJ\u000e\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\fJ\u0006\u0010\u0012\u001a\u00020\fJ\u000e\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\tR\u0012\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/inference/SchemeStringSerializationWriter;", "", "builder", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "(Ljava/lang/StringBuilder;)V", "isNormal", "", "value", "", "toString", "writeAnyParameters", "", "writeClose", "writeNumber", "number", "", "writeOpen", "writeResultPrefix", "writeToken", "token", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class SchemeStringSerializationWriter {
    private final StringBuilder builder;

    public SchemeStringSerializationWriter(StringBuilder sb) {
        this.builder = sb;
    }

    public final void writeToken(String str) {
        if (isNormal(str)) {
            this.builder.append(str);
            return;
        }
        this.builder.append(Typography.quote);
        this.builder.append(StringsKt.replace$default(StringsKt.replace$default(str, "\\", "\\\\", false, 4, (Object) null), "\"", "\\\"", false, 4, (Object) null));
        this.builder.append(Typography.quote);
    }

    public final void writeNumber(int i) {
        if (i < 0) {
            this.builder.append('_');
        } else {
            this.builder.append(i);
        }
    }

    public final void writeOpen() {
        this.builder.append('[');
    }

    public final void writeClose() {
        this.builder.append(']');
    }

    public final void writeResultPrefix() {
        this.builder.append(':');
    }

    public final void writeAnyParameters() {
        this.builder.append('*');
    }

    public String toString() {
        return this.builder.toString();
    }

    private final boolean isNormal(String str) {
        String str2 = str;
        int i = 0;
        while (true) {
            boolean z = true;
            if (i >= str2.length()) {
                return true;
            }
            char charAt = str2.charAt(i);
            if (charAt != '.' && !Character.isLetter(charAt)) {
                z = false;
            }
            if (!z) {
                return false;
            }
            i++;
        }
    }
}
