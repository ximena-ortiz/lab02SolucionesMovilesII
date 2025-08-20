package com.softlabs.core.domain.enums;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PromotionsType.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\f\rB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\u000e"}, d2 = {"Lcom/softlabs/core/domain/enums/PromotionsType;", "", "id", "", "(Ljava/lang/String;II)V", "getId", "()I", "ALL", "SPORT", "CASINO", "VIP", "OTHER", "Companion", "IdMap", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class PromotionsType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PromotionsType[] $VALUES;
    public static final Companion Companion;
    private final int id;
    public static final PromotionsType ALL = new PromotionsType("ALL", 0, 4);
    public static final PromotionsType SPORT = new PromotionsType("SPORT", 1, 1);
    public static final PromotionsType CASINO = new PromotionsType("CASINO", 2, 2);
    public static final PromotionsType VIP = new PromotionsType("VIP", 3, 3);
    public static final PromotionsType OTHER = new PromotionsType("OTHER", 4, 0);

    private static final /* synthetic */ PromotionsType[] $values() {
        return new PromotionsType[]{ALL, SPORT, CASINO, VIP, OTHER};
    }

    public static EnumEntries<PromotionsType> getEntries() {
        return $ENTRIES;
    }

    public static PromotionsType valueOf(String str) {
        return (PromotionsType) Enum.valueOf(PromotionsType.class, str);
    }

    public static PromotionsType[] values() {
        return (PromotionsType[]) $VALUES.clone();
    }

    private PromotionsType(String str, int i, int i2) {
        this.id = i2;
    }

    public final int getId() {
        return this.id;
    }

    static {
        PromotionsType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        Companion = new Companion(null);
    }

    /* compiled from: PromotionsType.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010&\n\u0002\b\b\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0004J\u0011\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0002H\u0096\u0001J\u0011\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0003H\u0096\u0001J\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0015\u001a\u00020\u0002H\u0096\u0003J\t\u0010\u0019\u001a\u00020\u0014H\u0096\u0001R$\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00070\u0006X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0018\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0012\u0010\f\u001a\u00020\u0002X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001a"}, d2 = {"Lcom/softlabs/core/domain/enums/PromotionsType$IdMap;", "", "", "Lcom/softlabs/core/domain/enums/PromotionsType;", "()V", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "", "getEntries", "()Ljava/util/Set;", "keys", "getKeys", "size", "getSize", "()I", "values", "", "getValues", "()Ljava/util/Collection;", "containsKey", "", "key", "containsValue", "value", "get", "isEmpty", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class IdMap implements Map<Integer, PromotionsType>, KMappedMarker {
        public static final IdMap INSTANCE = new IdMap();
        private final /* synthetic */ Map<Integer, PromotionsType> $$delegate_0;

        @Override // java.util.Map
        public void clear() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: compute  reason: avoid collision after fix types in other method */
        public PromotionsType compute2(Integer num, BiFunction<? super Integer, ? super PromotionsType, ? extends PromotionsType> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ PromotionsType compute(Integer num, BiFunction<? super Integer, ? super PromotionsType, ? extends PromotionsType> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: computeIfAbsent  reason: avoid collision after fix types in other method */
        public PromotionsType computeIfAbsent2(Integer num, Function<? super Integer, ? extends PromotionsType> function) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ PromotionsType computeIfAbsent(Integer num, Function<? super Integer, ? extends PromotionsType> function) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: computeIfPresent  reason: avoid collision after fix types in other method */
        public PromotionsType computeIfPresent2(Integer num, BiFunction<? super Integer, ? super PromotionsType, ? extends PromotionsType> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ PromotionsType computeIfPresent(Integer num, BiFunction<? super Integer, ? super PromotionsType, ? extends PromotionsType> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public boolean containsKey(int i) {
            return this.$$delegate_0.containsKey(Integer.valueOf(i));
        }

        public boolean containsValue(PromotionsType value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return this.$$delegate_0.containsValue(value);
        }

        public PromotionsType get(int i) {
            return this.$$delegate_0.get(Integer.valueOf(i));
        }

        public Set<Map.Entry<Integer, PromotionsType>> getEntries() {
            return this.$$delegate_0.entrySet();
        }

        public Set<Integer> getKeys() {
            return this.$$delegate_0.keySet();
        }

        public int getSize() {
            return this.$$delegate_0.size();
        }

        public Collection<PromotionsType> getValues() {
            return this.$$delegate_0.values();
        }

        @Override // java.util.Map
        public boolean isEmpty() {
            return this.$$delegate_0.isEmpty();
        }

        /* renamed from: merge  reason: avoid collision after fix types in other method */
        public PromotionsType merge2(Integer num, PromotionsType promotionsType, BiFunction<? super PromotionsType, ? super PromotionsType, ? extends PromotionsType> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ PromotionsType merge(Integer num, PromotionsType promotionsType, BiFunction<? super PromotionsType, ? super PromotionsType, ? extends PromotionsType> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public PromotionsType put(int i, PromotionsType promotionsType) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ PromotionsType put(Integer num, PromotionsType promotionsType) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public void putAll(Map<? extends Integer, ? extends PromotionsType> map) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: putIfAbsent  reason: avoid collision after fix types in other method */
        public PromotionsType putIfAbsent2(Integer num, PromotionsType promotionsType) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ PromotionsType putIfAbsent(Integer num, PromotionsType promotionsType) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Map
        public PromotionsType remove(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public boolean remove(Object obj, Object obj2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: replace  reason: avoid collision after fix types in other method */
        public PromotionsType replace2(Integer num, PromotionsType promotionsType) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ PromotionsType replace(Integer num, PromotionsType promotionsType) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: replace  reason: avoid collision after fix types in other method */
        public boolean replace2(Integer num, PromotionsType promotionsType, PromotionsType promotionsType2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ boolean replace(Integer num, PromotionsType promotionsType, PromotionsType promotionsType2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public void replaceAll(BiFunction<? super Integer, ? super PromotionsType, ? extends PromotionsType> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        private IdMap() {
            PromotionsType[] values = PromotionsType.values();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(values.length), 16));
            for (PromotionsType promotionsType : values) {
                linkedHashMap.put(Integer.valueOf(promotionsType.getId()), promotionsType);
            }
            this.$$delegate_0 = linkedHashMap;
        }

        @Override // java.util.Map
        public final /* bridge */ boolean containsKey(Object obj) {
            if (obj instanceof Integer) {
                return containsKey(((Number) obj).intValue());
            }
            return false;
        }

        @Override // java.util.Map
        public final /* bridge */ boolean containsValue(Object obj) {
            if (obj instanceof PromotionsType) {
                return containsValue((PromotionsType) obj);
            }
            return false;
        }

        @Override // java.util.Map
        public final /* bridge */ Set<Map.Entry<Integer, PromotionsType>> entrySet() {
            return getEntries();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Map
        public final /* bridge */ PromotionsType get(Object obj) {
            if (obj instanceof Integer) {
                return get(((Number) obj).intValue());
            }
            return null;
        }

        @Override // java.util.Map
        public final /* bridge */ /* synthetic */ PromotionsType get(Object obj) {
            if (obj instanceof Integer) {
                return get(((Number) obj).intValue());
            }
            return null;
        }

        @Override // java.util.Map
        public final /* bridge */ Set<Integer> keySet() {
            return getKeys();
        }

        @Override // java.util.Map
        public final /* bridge */ int size() {
            return getSize();
        }

        @Override // java.util.Map
        public final /* bridge */ Collection<PromotionsType> values() {
            return getValues();
        }
    }

    /* compiled from: PromotionsType.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¨\u0006\u0007"}, d2 = {"Lcom/softlabs/core/domain/enums/PromotionsType$Companion;", "", "()V", "getNameFromType", "", "type", "Lcom/softlabs/core/domain/enums/PromotionsType;", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Companion {

        /* compiled from: PromotionsType.kt */
        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes6.dex */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[PromotionsType.values().length];
                try {
                    iArr[PromotionsType.SPORT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PromotionsType.CASINO.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[PromotionsType.VIP.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[PromotionsType.OTHER.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String getNameFromType(PromotionsType promotionsType) {
            String valueOf;
            int i = promotionsType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[promotionsType.ordinal()];
            String lowerCase = (i != 1 ? i != 2 ? i != 3 ? "" : "VIP" : "CASINO" : "SPORT").toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            if (lowerCase.length() > 0) {
                StringBuilder sb = new StringBuilder();
                char charAt = lowerCase.charAt(0);
                if (Character.isLowerCase(charAt)) {
                    Locale locale = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                    valueOf = CharsKt.titlecase(charAt, locale);
                } else {
                    valueOf = String.valueOf(charAt);
                }
                sb.append((Object) valueOf);
                String substring = lowerCase.substring(1);
                Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String).substring(startIndex)");
                sb.append(substring);
                return sb.toString();
            }
            return lowerCase;
        }
    }
}
