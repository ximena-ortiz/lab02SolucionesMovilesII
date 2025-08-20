package androidx.compose.compiler.plugins.kotlin.inference;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
/* compiled from: Scheme.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0000\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\u0018\u001a\u00020\u0000H\u0002J\u000e\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0000J\u0013\u0010\u001b\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\u0006\u0010\u001e\u001a\u00020\u000fJ\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0002J\u0010\u0010#\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0000H\u0002J\u0010\u0010$\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0000H\u0002J\b\u0010%\u001a\u00020\u001dH\u0002J\b\u0010&\u001a\u00020\u000fH\u0016J\u0012\u0010'\u001a\u00020\u001d*\b\u0012\u0004\u0012\u00020\u00000\u0005H\u0002R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0000¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006("}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/inference/Scheme;", "", TypedValues.AttributesType.S_TARGET, "Landroidx/compose/compiler/plugins/kotlin/inference/Item;", "parameters", "", "result", "anyParameters", "", "(Landroidx/compose/compiler/plugins/kotlin/inference/Item;Ljava/util/List;Landroidx/compose/compiler/plugins/kotlin/inference/Scheme;Z)V", "getAnyParameters", "()Z", "getParameters", "()Ljava/util/List;", "parametersStr", "", "getParametersStr", "()Ljava/lang/String;", "getResult", "()Landroidx/compose/compiler/plugins/kotlin/inference/Scheme;", "resultStr", "getResultStr", "getTarget", "()Landroidx/compose/compiler/plugins/kotlin/inference/Item;", "alphaRename", "canOverride", "other", "equals", "hashCode", "", "serialize", "serializeTo", "", "writer", "Landroidx/compose/compiler/plugins/kotlin/inference/SchemeStringSerializationWriter;", "simpleCanOverride", "simpleEquals", "simpleHashCode", "toString", "hashOfElements", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class Scheme {
    private final boolean anyParameters;
    private final List<Scheme> parameters;
    private final Scheme result;
    private final Item target;

    public Scheme(Item item, List<Scheme> list, Scheme scheme, boolean z) {
        this.target = item;
        this.parameters = list;
        this.result = scheme;
        this.anyParameters = z;
        if (!(!z || list.isEmpty())) {
            throw new IllegalStateException("`anyParameters` == true must have empty parameters".toString());
        }
    }

    public final Item getTarget() {
        return this.target;
    }

    public /* synthetic */ Scheme(Item item, List list, Scheme scheme, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(item, (i & 2) != 0 ? CollectionsKt.emptyList() : list, (i & 4) != 0 ? null : scheme, (i & 8) != 0 ? false : z);
    }

    public final List<Scheme> getParameters() {
        return this.parameters;
    }

    public final Scheme getResult() {
        return this.result;
    }

    public final boolean getAnyParameters() {
        return this.anyParameters;
    }

    public final String serialize() {
        StringBuilder sb = new StringBuilder();
        serializeTo(new SchemeStringSerializationWriter(sb));
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }

    public String toString() {
        Item item = this.target;
        String parametersStr = getParametersStr();
        String resultStr = getResultStr();
        return "[" + item + parametersStr + resultStr + "]";
    }

    private final String getParametersStr() {
        if (this.parameters.isEmpty()) {
            return "";
        }
        String joinToString$default = CollectionsKt.joinToString$default(this.parameters, ", ", null, null, 0, null, new Function1<Scheme, CharSequence>() { // from class: androidx.compose.compiler.plugins.kotlin.inference.Scheme$parametersStr$1
            @Override // kotlin.jvm.functions.Function1
            public final CharSequence invoke(Scheme scheme) {
                return scheme.toString();
            }
        }, 30, null);
        return ", " + joinToString$default;
    }

    private final String getResultStr() {
        Scheme scheme = this.result;
        if (scheme != null) {
            String str = ": " + scheme;
            if (str != null) {
                return str;
            }
        }
        return "";
    }

    public boolean equals(Object obj) {
        Scheme scheme = obj instanceof Scheme ? (Scheme) obj : null;
        if (scheme == null) {
            return false;
        }
        return alphaRename().simpleEquals(scheme.alphaRename());
    }

    public final boolean canOverride(Scheme scheme) {
        return alphaRename().simpleCanOverride(scheme.alphaRename());
    }

    public int hashCode() {
        return alphaRename().simpleHashCode();
    }

    private final boolean simpleCanOverride(Scheme scheme) {
        boolean z;
        Scheme scheme2;
        Scheme scheme3;
        Item item = scheme.target;
        if (!(item instanceof Open) ? !(this.target.isUnspecified$compiler_hosted() || Intrinsics.areEqual(this.target, scheme.target)) : !((this.target instanceof Open) && ((Open) item).getIndex() == ((Open) this.target).getIndex())) {
            List<Pair> zip = CollectionsKt.zip(this.parameters, scheme.parameters);
            if (!(zip instanceof Collection) || !zip.isEmpty()) {
                for (Pair pair : zip) {
                    if (!((Scheme) pair.component1()).simpleCanOverride((Scheme) pair.component2())) {
                        z = false;
                        break;
                    }
                }
            }
            z = true;
            if (z) {
                return Intrinsics.areEqual(this.result, scheme.result) || !((scheme2 = scheme.result) == null || (scheme3 = this.result) == null || !scheme3.canOverride(scheme2));
            }
            return false;
        }
        return false;
    }

    private final boolean simpleEquals(Scheme scheme) {
        boolean z;
        if (Intrinsics.areEqual(this.target, scheme.target)) {
            List<Pair> zip = CollectionsKt.zip(this.parameters, scheme.parameters);
            if (!(zip instanceof Collection) || !zip.isEmpty()) {
                for (Pair pair : zip) {
                    if (!Intrinsics.areEqual((Scheme) pair.component1(), (Scheme) pair.component2())) {
                        z = false;
                        break;
                    }
                }
            }
            z = true;
            if (z) {
                Scheme scheme2 = this.result;
                return Intrinsics.areEqual(scheme2, scheme2);
            }
            return false;
        }
        return false;
    }

    private final int simpleHashCode() {
        int hashCode = (this.target.hashCode() * 31) + hashOfElements(this.parameters);
        Scheme scheme = this.result;
        return hashCode + (scheme != null ? scheme.hashCode() : 0);
    }

    private final int hashOfElements(List<Scheme> list) {
        if (list.isEmpty()) {
            return 0;
        }
        List<Scheme> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (Scheme scheme : list2) {
            arrayList.add(Integer.valueOf(scheme.simpleHashCode()));
        }
        ArrayList arrayList2 = arrayList;
        ListIterator listIterator = arrayList2.listIterator(arrayList2.size());
        if (!listIterator.hasPrevious()) {
            throw new UnsupportedOperationException("Empty list can't be reduced.");
        }
        Object previous = listIterator.previous();
        while (listIterator.hasPrevious()) {
            previous = Integer.valueOf(((Number) listIterator.previous()).intValue() + (((Number) previous).intValue() * 31));
        }
        return ((Number) previous).intValue();
    }

    private final void serializeTo(SchemeStringSerializationWriter schemeStringSerializationWriter) {
        schemeStringSerializationWriter.writeOpen();
        this.target.serializeTo$compiler_hosted(schemeStringSerializationWriter);
        if (this.anyParameters) {
            schemeStringSerializationWriter.writeAnyParameters();
        } else {
            for (Scheme scheme : this.parameters) {
                scheme.serializeTo(schemeStringSerializationWriter);
            }
        }
        if (this.result != null) {
            schemeStringSerializationWriter.writeResultPrefix();
            this.result.serializeTo(schemeStringSerializationWriter);
        }
        schemeStringSerializationWriter.writeClose();
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0014, code lost:
        if (r2 != false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final androidx.compose.compiler.plugins.kotlin.inference.Scheme alphaRename() {
        /*
            r3 = this;
            androidx.compose.compiler.plugins.kotlin.inference.Item r0 = r3.target
            boolean r1 = r0 instanceof androidx.compose.compiler.plugins.kotlin.inference.Open
            if (r1 == 0) goto L16
            androidx.compose.compiler.plugins.kotlin.inference.Open r0 = (androidx.compose.compiler.plugins.kotlin.inference.Open) r0
            int r0 = r0.getIndex()
            r1 = -1
            r2 = 0
            if (r1 > r0) goto L14
            r1 = 1
            if (r0 >= r1) goto L14
            r2 = r1
        L14:
            if (r2 == 0) goto L1f
        L16:
            java.util.List<androidx.compose.compiler.plugins.kotlin.inference.Scheme> r0 = r3.parameters
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L1f
            return r3
        L1f:
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.Map r0 = (java.util.Map) r0
            kotlin.jvm.internal.Ref$IntRef r1 = new kotlin.jvm.internal.Ref$IntRef
            r1.<init>()
            alphaRename$scan(r0, r1, r3)
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L35
            return r3
        L35:
            androidx.compose.compiler.plugins.kotlin.inference.Scheme r0 = alphaRename$rename(r0, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.compiler.plugins.kotlin.inference.Scheme.alphaRename():androidx.compose.compiler.plugins.kotlin.inference.Scheme");
    }

    private static final void alphaRename$scan(Map<Integer, Integer> map, Ref.IntRef intRef, Scheme scheme) {
        Integer num;
        Item item = scheme.target;
        List<Scheme> list = scheme.parameters;
        Scheme scheme2 = scheme.result;
        if (item instanceof Open) {
            int index = ((Open) item).getIndex();
            if (!map.containsKey(Integer.valueOf(index))) {
                map.put(Integer.valueOf(index), -1);
            } else if (index >= 0 && (num = map.get(Integer.valueOf(index))) != null && num.intValue() == -1) {
                Integer valueOf = Integer.valueOf(index);
                int i = intRef.element;
                intRef.element = i + 1;
                map.put(valueOf, Integer.valueOf(i));
            }
        }
        for (Scheme scheme3 : list) {
            alphaRename$scan(map, intRef, scheme3);
        }
        if (scheme2 != null) {
            alphaRename$scan(map, intRef, scheme2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0063 A[LOOP:0: B:12:0x005d->B:14:0x0063, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final androidx.compose.compiler.plugins.kotlin.inference.Scheme alphaRename$rename(java.util.Map<java.lang.Integer, java.lang.Integer> r14, androidx.compose.compiler.plugins.kotlin.inference.Scheme r15) {
        /*
            androidx.compose.compiler.plugins.kotlin.inference.Item r0 = r15.target
            java.util.List<androidx.compose.compiler.plugins.kotlin.inference.Scheme> r1 = r15.parameters
            androidx.compose.compiler.plugins.kotlin.inference.Scheme r2 = r15.result
            boolean r3 = r0 instanceof androidx.compose.compiler.plugins.kotlin.inference.Open
            r4 = 0
            r5 = 0
            if (r3 == 0) goto L49
            r3 = r0
            androidx.compose.compiler.plugins.kotlin.inference.Open r3 = (androidx.compose.compiler.plugins.kotlin.inference.Open) r3
            int r6 = r3.getIndex()
            int r7 = r3.getIndex()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.Object r7 = r14.get(r7)
            java.lang.Integer r7 = (java.lang.Integer) r7
            if (r7 != 0) goto L24
            goto L2a
        L24:
            int r7 = r7.intValue()
            if (r6 == r7) goto L49
        L2a:
            androidx.compose.compiler.plugins.kotlin.inference.Open r6 = new androidx.compose.compiler.plugins.kotlin.inference.Open
            int r3 = r3.getIndex()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object r3 = r14.get(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            r7 = 2
            r6.<init>(r3, r5, r7, r4)
            androidx.compose.compiler.plugins.kotlin.inference.Item r6 = (androidx.compose.compiler.plugins.kotlin.inference.Item) r6
            r8 = r6
            goto L4a
        L49:
            r8 = r0
        L4a:
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r3 = new java.util.ArrayList
            r6 = 10
            int r6 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r6)
            r3.<init>(r6)
            java.util.Collection r3 = (java.util.Collection) r3
            java.util.Iterator r6 = r1.iterator()
        L5d:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L71
            java.lang.Object r7 = r6.next()
            androidx.compose.compiler.plugins.kotlin.inference.Scheme r7 = (androidx.compose.compiler.plugins.kotlin.inference.Scheme) r7
            androidx.compose.compiler.plugins.kotlin.inference.Scheme r7 = alphaRename$rename(r14, r7)
            r3.add(r7)
            goto L5d
        L71:
            r9 = r3
            java.util.List r9 = (java.util.List) r9
            if (r2 == 0) goto L7a
            androidx.compose.compiler.plugins.kotlin.inference.Scheme r4 = alphaRename$rename(r14, r2)
        L7a:
            r10 = r4
            if (r0 != r8) goto Lc1
            r14 = r9
            java.lang.Iterable r14 = (java.lang.Iterable) r14
            java.util.List r14 = kotlin.collections.CollectionsKt.zip(r14, r1)
            java.lang.Iterable r14 = (java.lang.Iterable) r14
            boolean r0 = r14 instanceof java.util.Collection
            if (r0 == 0) goto L94
            r0 = r14
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L94
            goto Lb9
        L94:
            java.util.Iterator r14 = r14.iterator()
        L98:
            boolean r0 = r14.hasNext()
            if (r0 == 0) goto Lb9
            java.lang.Object r0 = r14.next()
            kotlin.Pair r0 = (kotlin.Pair) r0
            java.lang.Object r1 = r0.component1()
            androidx.compose.compiler.plugins.kotlin.inference.Scheme r1 = (androidx.compose.compiler.plugins.kotlin.inference.Scheme) r1
            java.lang.Object r0 = r0.component2()
            androidx.compose.compiler.plugins.kotlin.inference.Scheme r0 = (androidx.compose.compiler.plugins.kotlin.inference.Scheme) r0
            r3 = 1
            if (r1 == r0) goto Lb5
            r0 = r3
            goto Lb6
        Lb5:
            r0 = r5
        Lb6:
            if (r0 == 0) goto L98
            r5 = r3
        Lb9:
            if (r5 != 0) goto Lc1
            boolean r14 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r2)
            if (r14 != 0) goto Lcb
        Lc1:
            androidx.compose.compiler.plugins.kotlin.inference.Scheme r15 = new androidx.compose.compiler.plugins.kotlin.inference.Scheme
            r11 = 0
            r12 = 8
            r13 = 0
            r7 = r15
            r7.<init>(r8, r9, r10, r11, r12, r13)
        Lcb:
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.compiler.plugins.kotlin.inference.Scheme.alphaRename$rename(java.util.Map, androidx.compose.compiler.plugins.kotlin.inference.Scheme):androidx.compose.compiler.plugins.kotlin.inference.Scheme");
    }
}
