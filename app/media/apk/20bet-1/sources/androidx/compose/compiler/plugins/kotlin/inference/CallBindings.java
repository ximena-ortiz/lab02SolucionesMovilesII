package androidx.compose.compiler.plugins.kotlin.inference;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
/* compiled from: CallBindings.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0000\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0000¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/inference/CallBindings;", "", TypedValues.AttributesType.S_TARGET, "Landroidx/compose/compiler/plugins/kotlin/inference/Binding;", "parameters", "", "result", "anyParameters", "", "(Landroidx/compose/compiler/plugins/kotlin/inference/Binding;Ljava/util/List;Landroidx/compose/compiler/plugins/kotlin/inference/CallBindings;Z)V", "getAnyParameters", "()Z", "getParameters", "()Ljava/util/List;", "getResult", "()Landroidx/compose/compiler/plugins/kotlin/inference/CallBindings;", "getTarget", "()Landroidx/compose/compiler/plugins/kotlin/inference/Binding;", "toString", "", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class CallBindings {
    private final boolean anyParameters;
    private final List<CallBindings> parameters;
    private final CallBindings result;
    private final Binding target;

    public CallBindings(Binding binding, List<CallBindings> list, CallBindings callBindings, boolean z) {
        this.target = binding;
        this.parameters = list;
        this.result = callBindings;
        this.anyParameters = z;
    }

    public final Binding getTarget() {
        return this.target;
    }

    public /* synthetic */ CallBindings(Binding binding, List list, CallBindings callBindings, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(binding, (i & 2) != 0 ? CollectionsKt.emptyList() : list, callBindings, z);
    }

    public final List<CallBindings> getParameters() {
        return this.parameters;
    }

    public final CallBindings getResult() {
        return this.result;
    }

    public final boolean getAnyParameters() {
        return this.anyParameters;
    }

    public String toString() {
        String str;
        String str2 = "";
        if (this.parameters.isEmpty()) {
            str = "";
        } else {
            str = ", " + CollectionsKt.joinToString$default(this.parameters, ", ", null, null, 0, null, new Function1<CallBindings, CharSequence>() { // from class: androidx.compose.compiler.plugins.kotlin.inference.CallBindings$toString$paramsString$1
                @Override // kotlin.jvm.functions.Function1
                public final CharSequence invoke(CallBindings callBindings) {
                    return callBindings.toString();
                }
            }, 30, null);
        }
        String str3 = this.anyParameters ? "*" : "";
        CallBindings callBindings = this.result;
        if (callBindings != null) {
            String str4 = "-> " + callBindings;
            if (str4 != null) {
                str2 = str4;
            }
        }
        return "[" + this.target + str3 + str + str2 + "]";
    }
}
