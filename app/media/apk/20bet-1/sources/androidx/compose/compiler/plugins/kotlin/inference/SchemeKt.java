package androidx.compose.compiler.plugins.kotlin.inference;

import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
/* compiled from: Scheme.kt */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\u001a\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005\u001a\b\u0010\u0006\u001a\u00020\u0007H\u0002\u001a\u001a\u0010\b\u001a\u00020\u0003*\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\nH\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"eos", "", "deserializeScheme", "Landroidx/compose/compiler/plugins/kotlin/inference/Scheme;", "value", "", "schemeParseError", "", "mergeWith", "schemes", "", "compiler-hosted"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class SchemeKt {
    private static final char eos = 0;

    /* compiled from: Scheme.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ItemKind.values().length];
            try {
                iArr[ItemKind.Token.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ItemKind.Number.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void schemeParseError() {
        throw new SchemeParseError();
    }

    public static final Scheme deserializeScheme(String str) {
        SchemeStringSerializationReader schemeStringSerializationReader = new SchemeStringSerializationReader(str);
        try {
            Scheme deserializeScheme$scheme = deserializeScheme$scheme(schemeStringSerializationReader);
            schemeStringSerializationReader.end();
            return deserializeScheme$scheme;
        } catch (SchemeParseError unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Item deserializeScheme$item(SchemeStringSerializationReader schemeStringSerializationReader) {
        int i = WhenMappings.$EnumSwitchMapping$0[schemeStringSerializationReader.getKind().ordinal()];
        if (i != 1) {
            if (i == 2) {
                return new Open(schemeStringSerializationReader.number(), false, 2, null);
            }
            schemeParseError();
            throw new KotlinNothingValueException();
        }
        return new Token(schemeStringSerializationReader.token());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> List<T> deserializeScheme$list(SchemeStringSerializationReader schemeStringSerializationReader, Function0<? extends T> function0) {
        if (schemeStringSerializationReader.getKind() != ItemKind.Open) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        while (schemeStringSerializationReader.getKind() == ItemKind.Open) {
            arrayList.add(function0.invoke());
        }
        return arrayList;
    }

    private static final <T> T deserializeScheme$delimited(SchemeStringSerializationReader schemeStringSerializationReader, ItemKind itemKind, ItemKind itemKind2, Function0<? extends T> function0) {
        schemeStringSerializationReader.expect(itemKind);
        T invoke = function0.invoke();
        schemeStringSerializationReader.expect(itemKind2);
        return invoke;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ Object deserializeScheme$optional$default(SchemeStringSerializationReader schemeStringSerializationReader, ItemKind itemKind, ItemKind itemKind2, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            itemKind2 = ItemKind.Invalid;
        }
        return deserializeScheme$optional(schemeStringSerializationReader, itemKind, itemKind2, function0);
    }

    private static final <T> T deserializeScheme$optional(SchemeStringSerializationReader schemeStringSerializationReader, ItemKind itemKind, ItemKind itemKind2, Function0<? extends T> function0) {
        if (schemeStringSerializationReader.getKind() == itemKind) {
            return (T) deserializeScheme$delimited(schemeStringSerializationReader, itemKind, itemKind2, function0);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean deserializeScheme$isItem(SchemeStringSerializationReader schemeStringSerializationReader, ItemKind itemKind) {
        if (schemeStringSerializationReader.getKind() == itemKind) {
            schemeStringSerializationReader.expect(itemKind);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Scheme deserializeScheme$scheme(final SchemeStringSerializationReader schemeStringSerializationReader) {
        return (Scheme) deserializeScheme$delimited(schemeStringSerializationReader, ItemKind.Open, ItemKind.Close, new Function0<Scheme>() { // from class: androidx.compose.compiler.plugins.kotlin.inference.SchemeKt$deserializeScheme$scheme$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Scheme invoke() {
                Item deserializeScheme$item;
                boolean deserializeScheme$isItem;
                List deserializeScheme$list;
                deserializeScheme$item = SchemeKt.deserializeScheme$item(SchemeStringSerializationReader.this);
                deserializeScheme$isItem = SchemeKt.deserializeScheme$isItem(SchemeStringSerializationReader.this, ItemKind.AnyParameters);
                if (!deserializeScheme$isItem) {
                    SchemeStringSerializationReader schemeStringSerializationReader2 = SchemeStringSerializationReader.this;
                    final SchemeStringSerializationReader schemeStringSerializationReader3 = SchemeStringSerializationReader.this;
                    deserializeScheme$list = SchemeKt.deserializeScheme$list(schemeStringSerializationReader2, new Function0<Scheme>() { // from class: androidx.compose.compiler.plugins.kotlin.inference.SchemeKt$deserializeScheme$scheme$1$parameters$1
                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final Scheme invoke() {
                            Scheme deserializeScheme$scheme;
                            deserializeScheme$scheme = SchemeKt.deserializeScheme$scheme(SchemeStringSerializationReader.this);
                            return deserializeScheme$scheme;
                        }
                    });
                } else {
                    deserializeScheme$list = CollectionsKt.emptyList();
                }
                SchemeStringSerializationReader schemeStringSerializationReader4 = SchemeStringSerializationReader.this;
                ItemKind itemKind = ItemKind.ResultPrefix;
                final SchemeStringSerializationReader schemeStringSerializationReader5 = SchemeStringSerializationReader.this;
                return new Scheme(deserializeScheme$item, deserializeScheme$list, (Scheme) SchemeKt.deserializeScheme$optional$default(schemeStringSerializationReader4, itemKind, null, new Function0<Scheme>() { // from class: androidx.compose.compiler.plugins.kotlin.inference.SchemeKt$deserializeScheme$scheme$1$result$1
                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final Scheme invoke() {
                        Scheme deserializeScheme$scheme;
                        deserializeScheme$scheme = SchemeKt.deserializeScheme$scheme(SchemeStringSerializationReader.this);
                        return deserializeScheme$scheme;
                    }
                }, 4, null), deserializeScheme$isItem);
            }
        });
    }

    public static final Scheme mergeWith(Scheme scheme, List<Scheme> list) {
        if (list.isEmpty()) {
            return scheme;
        }
        LazyScheme lazyScheme = new LazyScheme(scheme, null, null, 6, null);
        Bindings bindings = lazyScheme.getBindings();
        for (Scheme scheme2 : list) {
            mergeWith$unifySchemes(bindings, lazyScheme, new LazyScheme(scheme2, null, lazyScheme.getBindings(), 2, null));
        }
        return lazyScheme.toScheme();
    }

    private static final void mergeWith$unifySchemes(Bindings bindings, LazyScheme lazyScheme, LazyScheme lazyScheme2) {
        bindings.unify(lazyScheme.getTarget(), lazyScheme2.getTarget());
        for (Pair pair : CollectionsKt.zip(lazyScheme.getParameters(), lazyScheme2.getParameters())) {
            mergeWith$unifySchemes(bindings, (LazyScheme) pair.component1(), (LazyScheme) pair.component2());
        }
    }
}
