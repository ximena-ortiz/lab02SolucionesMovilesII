package androidx.compose.compiler.plugins.kotlin.lower;

import androidx.exifinterface.media.ExifInterface;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.IntRange;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import org.jetbrains.kotlin.ir.IrElement;
/* compiled from: IrSourcePrinter.kt */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a`\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00060\u0003j\u0002`\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2!\u0010\u000b\u001a\u001d\u0012\b\u0012\u00060\u0003j\u0002`\u0004\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00010\f¢\u0006\u0002\b\rH\u0082\b\u001a\u0014\u0010\u000e\u001a\u00020\b*\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011¨\u0006\u0012"}, d2 = {"appendListWith", "", ExifInterface.GPS_DIRECTION_TRUE, "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "list", "", "prefix", "", "postfix", "separator", "renderItem", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "dumpSrc", "Lorg/jetbrains/kotlin/ir/IrElement;", "useFir", "", "compiler-hosted"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class IrSourcePrinterKt {
    public static /* synthetic */ String dumpSrc$default(IrElement irElement, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return dumpSrc(irElement, z);
    }

    public static final String dumpSrc(IrElement irElement, boolean z) {
        StringBuilder sb = new StringBuilder();
        irElement.accept(new IrSourcePrinterVisitor(sb, "%tab%", z), (Object) null);
        Regex regex = new Regex("\\n(%tab%)+", RegexOption.MULTILINE);
        Regex regex2 = new Regex("%tab%", RegexOption.MULTILINE);
        Regex regex3 = new Regex("\\n(\\s)*$", RegexOption.MULTILINE);
        return new Regex("}\\n(\\s)*,", RegexOption.MULTILINE).replace(regex3.replace(regex2.replace(regex.replace(sb.toString(), new Function1<MatchResult, CharSequence>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.IrSourcePrinterKt$dumpSrc$1
            @Override // kotlin.jvm.functions.Function1
            public final CharSequence invoke(MatchResult matchResult) {
                String joinToString$default = CollectionsKt.joinToString$default(new IntRange(0, ((matchResult.getRange().getLast() - matchResult.getRange().getFirst()) - 1) / 5), "", null, null, 0, null, new Function1<Integer, CharSequence>() { // from class: androidx.compose.compiler.plugins.kotlin.lower.IrSourcePrinterKt$dumpSrc$1.1
                    public final CharSequence invoke(int i) {
                        return "  ";
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ CharSequence invoke(Integer num) {
                        return invoke(num.intValue());
                    }
                }, 30, null);
                return "\n" + joinToString$default;
            }
        }), ""), ""), "},");
    }

    private static final <T> void appendListWith(StringBuilder sb, List<? extends T> list, String str, String str2, String str3, Function2<? super StringBuilder, ? super T, Unit> function2) {
        sb.append(str);
        Iterator<? extends T> it = list.iterator();
        boolean z = true;
        while (it.hasNext()) {
            Object obj = (T) it.next();
            if (!z) {
                sb.append(str3);
            }
            function2.invoke(sb, obj);
            z = false;
        }
        sb.append(str2);
    }
}
