package androidx.compose.compiler.plugins.kotlin.inference;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
/* compiled from: LazyScheme.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 ,2\u00020\u0001:\u0001,B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%J\u0006\u0010(\u001a\u00020)J\u0006\u0010*\u001a\u00020\u0003J\b\u0010+\u001a\u00020\u0017H\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\rR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00000\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0000¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0019R\u0011\u0010\u001f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u0019¨\u0006-"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/inference/LazyScheme;", "", "scheme", "Landroidx/compose/compiler/plugins/kotlin/inference/Scheme;", "context", "", "Landroidx/compose/compiler/plugins/kotlin/inference/Binding;", "bindings", "Landroidx/compose/compiler/plugins/kotlin/inference/Bindings;", "(Landroidx/compose/compiler/plugins/kotlin/inference/Scheme;Ljava/util/List;Landroidx/compose/compiler/plugins/kotlin/inference/Bindings;)V", "anyParameters", "", "getAnyParameters", "()Z", "getBindings", "()Landroidx/compose/compiler/plugins/kotlin/inference/Bindings;", "closed", "getClosed", "parameters", "", "getParameters", "()Ljava/util/List;", "parametersStr", "", "getParametersStr", "()Ljava/lang/String;", "result", "getResult", "()Landroidx/compose/compiler/plugins/kotlin/inference/LazyScheme;", "resultStr", "getResultStr", TypedValues.AttributesType.S_TARGET, "getTarget", "()Landroidx/compose/compiler/plugins/kotlin/inference/Binding;", "targetStr", "getTargetStr", "onChange", "Lkotlin/Function0;", "", "callback", "toCallBindings", "Landroidx/compose/compiler/plugins/kotlin/inference/CallBindings;", "toScheme", "toString", "Companion", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class LazyScheme {
    public static final Companion Companion = new Companion(null);
    private final boolean anyParameters;
    private final Bindings bindings;
    private final List<LazyScheme> parameters;
    private final LazyScheme result;
    private final Binding target;

    public LazyScheme(Scheme scheme, List<Binding> list, Bindings bindings) {
        this.bindings = bindings;
        this.target = scheme.getTarget().toBinding$compiler_hosted(bindings, list);
        this.anyParameters = scheme.getAnyParameters();
        List<Scheme> parameters = scheme.getParameters();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(parameters, 10));
        for (Scheme scheme2 : parameters) {
            arrayList.add(new LazyScheme(scheme2, list, this.bindings));
        }
        this.parameters = arrayList;
        Scheme result = scheme.getResult();
        this.result = result != null ? new LazyScheme(result, list, this.bindings) : null;
    }

    public /* synthetic */ LazyScheme(Scheme scheme, ArrayList arrayList, Bindings bindings, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(scheme, (i & 2) != 0 ? new ArrayList() : arrayList, (i & 4) != 0 ? new Bindings() : bindings);
    }

    public final Bindings getBindings() {
        return this.bindings;
    }

    public final Binding getTarget() {
        return this.target;
    }

    public final boolean getAnyParameters() {
        return this.anyParameters;
    }

    public final List<LazyScheme> getParameters() {
        return this.parameters;
    }

    public final LazyScheme getResult() {
        return this.result;
    }

    public final boolean getClosed() {
        boolean z;
        if (this.target.getToken() != null) {
            LazyScheme lazyScheme = this.result;
            if (lazyScheme == null || lazyScheme.getClosed()) {
                List<LazyScheme> list = this.parameters;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    for (LazyScheme lazyScheme2 : list) {
                        if (!lazyScheme2.getClosed()) {
                            z = false;
                            break;
                        }
                    }
                }
                z = true;
                return z;
            }
            return false;
        }
        return false;
    }

    public final Scheme toScheme() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        toScheme$mapValues(linkedHashMap, new Ref.IntRef(), this);
        return toScheme$schemeOf(linkedHashMap, this);
    }

    private static final void toScheme$mapValues(Map<Value, Integer> map, Ref.IntRef intRef, LazyScheme lazyScheme) {
        Binding binding = lazyScheme.target;
        if (binding.getToken() == null) {
            Value value = binding.getValue();
            Integer num = map.get(value);
            if (num != null && num.intValue() == -1) {
                int i = intRef.element;
                intRef.element = i + 1;
                map.put(value, Integer.valueOf(i));
            } else if (num == null) {
                map.put(value, -1);
            }
        }
        for (LazyScheme lazyScheme2 : lazyScheme.parameters) {
            toScheme$mapValues(map, intRef, lazyScheme2);
        }
        LazyScheme lazyScheme3 = lazyScheme.result;
        if (lazyScheme3 != null) {
            toScheme$mapValues(map, intRef, lazyScheme3);
        }
    }

    private static final Item toScheme$itemOf(Map<Value, Integer> map, Binding binding) {
        String token = binding.getToken();
        if (token != null) {
            return new Token(token);
        }
        Integer num = map.get(binding.getValue());
        return num != null ? new Open(num.intValue(), false, 2, null) : new Open(-1, false, 2, null);
    }

    private static final Scheme toScheme$schemeOf(Map<Value, Integer> map, LazyScheme lazyScheme) {
        Item scheme$itemOf = toScheme$itemOf(map, lazyScheme.target);
        List<LazyScheme> list = lazyScheme.parameters;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (LazyScheme lazyScheme2 : list) {
            arrayList.add(toScheme$schemeOf(map, lazyScheme2));
        }
        ArrayList arrayList2 = arrayList;
        LazyScheme lazyScheme3 = lazyScheme.result;
        return new Scheme(scheme$itemOf, arrayList2, lazyScheme3 != null ? toScheme$schemeOf(map, lazyScheme3) : null, lazyScheme.anyParameters);
    }

    public final CallBindings toCallBindings() {
        Binding binding = this.target;
        List<LazyScheme> list = this.parameters;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (LazyScheme lazyScheme : list) {
            arrayList.add(lazyScheme.toCallBindings());
        }
        ArrayList arrayList2 = arrayList;
        LazyScheme lazyScheme2 = this.result;
        return new CallBindings(binding, arrayList2, lazyScheme2 != null ? lazyScheme2.toCallBindings() : null, this.anyParameters);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [androidx.compose.compiler.plugins.kotlin.inference.Scheme, T] */
    public final Function0<Unit> onChange(final Function0<Unit> function0) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = toScheme();
        return this.bindings.onChange(new Function0<Unit>() { // from class: androidx.compose.compiler.plugins.kotlin.inference.LazyScheme$onChange$1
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

            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.compiler.plugins.kotlin.inference.Scheme, T, java.lang.Object] */
            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ?? scheme = LazyScheme.this.toScheme();
                if (Intrinsics.areEqual((Object) scheme, objectRef.element)) {
                    return;
                }
                function0.invoke();
                objectRef.element = scheme;
            }
        });
    }

    public String toString() {
        String targetStr = getTargetStr();
        String parametersStr = getParametersStr();
        String resultStr = getResultStr();
        return "[" + targetStr + parametersStr + resultStr + "]";
    }

    private final String getTargetStr() {
        String token = this.target.getToken();
        return token == null ? String.valueOf(this.target.getValue().getIndex()) : token;
    }

    private final String getParametersStr() {
        if (!this.parameters.isEmpty()) {
            String joinToString$default = CollectionsKt.joinToString$default(this.parameters, ", ", null, null, 0, null, null, 62, null);
            return ", " + joinToString$default;
        }
        return "";
    }

    private final String getResultStr() {
        LazyScheme lazyScheme = this.result;
        if (lazyScheme != null) {
            String str = ":" + lazyScheme;
            if (str != null) {
                return str;
            }
        }
        return "";
    }

    /* compiled from: LazyScheme.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/inference/LazyScheme$Companion;", "", "()V", TtmlNode.TEXT_EMPHASIS_MARK_OPEN, "Landroidx/compose/compiler/plugins/kotlin/inference/LazyScheme;", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final LazyScheme open() {
            Open open = new Open(-1, false, 2, null);
            return new LazyScheme(new Scheme(open, null, new Scheme(open, null, null, false, 14, null), false, 10, null), null, null, 6, null);
        }
    }
}
