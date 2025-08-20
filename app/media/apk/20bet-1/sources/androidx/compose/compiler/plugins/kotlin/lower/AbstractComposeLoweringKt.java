package androidx.compose.compiler.plugins.kotlin.lower;

import androidx.compose.compiler.plugins.kotlin.ComposeFqNames;
import androidx.compose.compiler.plugins.kotlin.KtxNameConventions;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import io.sentry.protocol.SentryStackFrame;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import org.jetbrains.kotlin.backend.common.extensions.IrPluginContext;
import org.jetbrains.kotlin.com.intellij.openapi.progress.ProcessCanceledException;
import org.jetbrains.kotlin.descriptors.ClassDescriptor;
import org.jetbrains.kotlin.descriptors.DeclarationDescriptor;
import org.jetbrains.kotlin.ir.declarations.IrAnnotationContainer;
import org.jetbrains.kotlin.ir.declarations.IrDeclarationsKt;
import org.jetbrains.kotlin.ir.declarations.IrFile;
import org.jetbrains.kotlin.ir.declarations.IrFunction;
import org.jetbrains.kotlin.ir.declarations.IrValueParameter;
import org.jetbrains.kotlin.ir.expressions.IrConstructorCall;
import org.jetbrains.kotlin.ir.symbols.IrClassSymbol;
import org.jetbrains.kotlin.ir.types.IrTypesKt;
import org.jetbrains.kotlin.name.ClassId;
import org.jetbrains.kotlin.name.FqName;
import org.jetbrains.kotlin.name.Name;
import org.jetbrains.kotlin.resolve.descriptorUtil.DescriptorUtilsKt;
/* compiled from: AbstractComposeLowering.kt */
@Metadata(d1 = {"\u0000P\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u001a*\u0010\u0007\u001a\u0002H\b\"\u0004\b\u0000\u0010\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\b0\fH\u0086\b¢\u0006\u0002\u0010\r\u001a\f\u0010\u000e\u001a\u0004\u0018\u00010\u000f*\u00020\u0010\u001a\u0012\u0010\u0011\u001a\u00020\u0003*\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014\u001a\u0012\u0010\u0015\u001a\u00020\u0016*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019\u001a\n\u0010\u001a\u001a\u00020\u0016*\u00020\u000f\u001a\n\u0010\u001b\u001a\u00020\u001c*\u00020\u0019\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0017\u0010\u0002\u001a\u0004\u0018\u00010\u0003*\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u001d"}, d2 = {"unsafeSymbolsRegex", "Lkotlin/text/Regex;", "annotationClass", "Lorg/jetbrains/kotlin/ir/symbols/IrClassSymbol;", "Lorg/jetbrains/kotlin/ir/expressions/IrConstructorCall;", "getAnnotationClass", "(Lorg/jetbrains/kotlin/ir/expressions/IrConstructorCall;)Lorg/jetbrains/kotlin/ir/symbols/IrClassSymbol;", "includeFileNameInExceptionTrace", ExifInterface.GPS_DIRECTION_TRUE, "file", "Lorg/jetbrains/kotlin/ir/declarations/IrFile;", TtmlNode.TAG_BODY, "Lkotlin/Function0;", "(Lorg/jetbrains/kotlin/ir/declarations/IrFile;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "composerParam", "Lorg/jetbrains/kotlin/ir/declarations/IrValueParameter;", "Lorg/jetbrains/kotlin/ir/declarations/IrFunction;", SentryStackFrame.JsonKeys.FUNCTION, "Lorg/jetbrains/kotlin/backend/common/extensions/IrPluginContext;", "arity", "", "hasAnnotationSafe", "", "Lorg/jetbrains/kotlin/ir/declarations/IrAnnotationContainer;", "fqName", "Lorg/jetbrains/kotlin/name/FqName;", "isComposerParam", "topLevelName", "", "compiler-hosted"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class AbstractComposeLoweringKt {
    private static final Regex unsafeSymbolsRegex = new Regex("[ <>]");

    public static final IrValueParameter composerParam(IrFunction irFunction) {
        for (IrValueParameter irValueParameter : CollectionsKt.asReversed(irFunction.getValueParameters())) {
            if (isComposerParam(irValueParameter)) {
                return irValueParameter;
            }
            if (!StringsKt.startsWith$default((CharSequence) irValueParameter.getName().asString(), (char) Typography.dollar, false, 2, (Object) null)) {
                break;
            }
        }
        return null;
    }

    public static final boolean isComposerParam(IrValueParameter irValueParameter) {
        return Intrinsics.areEqual(irValueParameter.getName(), KtxNameConventions.INSTANCE.getCOMPOSER_PARAMETER()) && Intrinsics.areEqual(IrTypesKt.getClassFqName(irValueParameter.getType()), ComposeFqNames.INSTANCE.getComposer());
    }

    public static final IrClassSymbol function(IrPluginContext irPluginContext, int i) {
        FqName fqName = new FqName("kotlin");
        IrClassSymbol referenceClass = irPluginContext.referenceClass(new ClassId(fqName, Name.identifier("Function" + i)));
        Intrinsics.checkNotNull(referenceClass);
        return referenceClass;
    }

    public static final boolean hasAnnotationSafe(IrAnnotationContainer irAnnotationContainer, FqName fqName) {
        DeclarationDescriptor declarationDescriptor;
        List<IrConstructorCall> annotations = irAnnotationContainer.getAnnotations();
        if ((annotations instanceof Collection) && annotations.isEmpty()) {
            return false;
        }
        for (IrConstructorCall irConstructorCall : annotations) {
            IrClassSymbol annotationClass = getAnnotationClass(irConstructorCall);
            if (Intrinsics.areEqual(fqName, (annotationClass == null || (declarationDescriptor = (ClassDescriptor) annotationClass.getDescriptor()) == null) ? null : DescriptorUtilsKt.getFqNameSafe(declarationDescriptor))) {
                return true;
            }
        }
        return false;
    }

    public static final IrClassSymbol getAnnotationClass(IrConstructorCall irConstructorCall) {
        return IrTypesKt.getClassOrNull(irConstructorCall.getType());
    }

    public static final <T> T includeFileNameInExceptionTrace(IrFile irFile, Function0<? extends T> function0) {
        try {
            return function0.invoke();
        } catch (Exception e) {
            String name = IrDeclarationsKt.getName(irFile);
            throw new Exception("IR lowering failed at: " + name, e);
        } catch (ProcessCanceledException e2) {
            throw e2;
        }
    }

    public static final String topLevelName(FqName fqName) {
        return StringsKt.substringBefore$default(fqName.asString(), ".", (String) null, 2, (Object) null);
    }
}
