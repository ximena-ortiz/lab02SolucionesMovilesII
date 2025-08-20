package androidx.compose.compiler.plugins.kotlin.inference;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: Bindings.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0012\u001a\u00020\u0006H\u0002J\u000e\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u000eJ\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\u0006\u0010\u0017\u001a\u00020\nJ\u0016\u0010\u0018\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nJ\u0018\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002R\u001a\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/inference/Bindings;", "", "()V", "listeners", "", "Lkotlin/Function0;", "", "bind", "", "a", "Landroidx/compose/compiler/plugins/kotlin/inference/Binding;", "b", "binding", "token", "", "bindingValueChanged", "value", "Landroidx/compose/compiler/plugins/kotlin/inference/Value;", "changed", "closed", TypedValues.AttributesType.S_TARGET, "onChange", "callback", TtmlNode.TEXT_EMPHASIS_MARK_OPEN, "unify", "unifyValues", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class Bindings {
    private final List<Function0<Unit>> listeners = new ArrayList();

    public final Binding open() {
        return new Binding(null, SetsKt.setOf(this), 1, null);
    }

    public final Binding closed(String str) {
        return new Binding(str, SetsKt.emptySet());
    }

    public final Function0<Unit> onChange(final Function0<Unit> function0) {
        this.listeners.add(function0);
        return new Function0<Unit>() { // from class: androidx.compose.compiler.plugins.kotlin.inference.Bindings$onChange$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2() {
                List list;
                list = Bindings.this.listeners;
                list.remove(function0);
            }
        };
    }

    public final boolean unify(Binding binding, Binding binding2) {
        String token = binding.getValue().getToken();
        String token2 = binding2.getValue().getToken();
        if (token == null || token2 != null) {
            if (token != null || token2 == null) {
                if (token != null && token2 != null) {
                    return Intrinsics.areEqual(token, token2);
                }
                return bind(binding, binding2);
            }
            return bind(binding, token2);
        }
        return bind(binding2, token);
    }

    private final void unifyValues(Binding binding, Value value) {
        binding.setValue(value);
        for (Binding next = binding.getNext(); !Intrinsics.areEqual(next, binding); next = next.getNext()) {
            next.setValue(value);
        }
    }

    private final boolean bind(Binding binding, Binding binding2) {
        Value value = binding.getValue();
        Value value2 = binding2.getValue();
        if (Intrinsics.areEqual(value, value2)) {
            return true;
        }
        int size = value.getSize();
        int size2 = value2.getSize();
        Set<Bindings> plus = SetsKt.plus((Set) value.getObservers(), (Iterable) value2.getObservers());
        if (size > size2) {
            value.setSize(value.getSize() + size2);
            value.setObservers(plus);
            unifyValues(binding2, value);
        } else {
            value2.setSize(value2.getSize() + size);
            value2.setObservers(plus);
            unifyValues(binding, value2);
        }
        Binding next = binding.getNext();
        binding.setNext(binding2.getNext());
        binding2.setNext(next);
        bindingValueChanged(binding.getValue());
        return true;
    }

    private final boolean bind(Binding binding, String str) {
        Value value = binding.getValue();
        value.setToken(str);
        bindingValueChanged(value);
        value.setObservers(SetsKt.emptySet());
        return true;
    }

    private final void bindingValueChanged(Value value) {
        for (Bindings bindings : value.getObservers()) {
            bindings.changed();
        }
    }

    private final void changed() {
        if (!this.listeners.isEmpty()) {
            for (Function0 function0 : CollectionsKt.toMutableList((Collection) this.listeners)) {
                function0.invoke();
            }
        }
    }
}
