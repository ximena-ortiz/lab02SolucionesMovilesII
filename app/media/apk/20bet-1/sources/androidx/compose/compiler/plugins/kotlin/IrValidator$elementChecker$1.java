package androidx.compose.compiler.plugins.kotlin;

import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.kotlin.ir.IrElement;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: IrValidator.kt */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public /* synthetic */ class IrValidator$elementChecker$1 extends FunctionReferenceImpl implements Function2<IrElement, String, Unit> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public IrValidator$elementChecker$1(Object obj) {
        super(2, obj, IrValidator.class, Constants.IPC_BUNDLE_KEY_SEND_ERROR, "error(Lorg/jetbrains/kotlin/ir/IrElement;Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(IrElement irElement, String str) {
        invoke2(irElement, str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2(IrElement irElement, String str) {
        ((IrValidator) this.receiver).error(irElement, str);
    }
}
