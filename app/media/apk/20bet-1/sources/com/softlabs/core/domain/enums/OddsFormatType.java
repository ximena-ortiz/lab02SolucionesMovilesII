package com.softlabs.core.domain.enums;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.Collection;
import java.util.LinkedHashMap;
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
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: OddsFormatType.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\u0011\u0012B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0013"}, d2 = {"Lcom/softlabs/core/domain/enums/OddsFormatType;", "", "id", "", "typeName", "", "(Ljava/lang/String;IILjava/lang/String;)V", "getId", "()I", "getTypeName", "()Ljava/lang/String;", "ODDS_FORMAT_DECIMAL", "ODDS_FORMAT_AMERICAN", "ODDS_FORMAT_FRACTIONAL", "ODDS_FORMAT_MALAYSIAN", "ODDS_FORMAT_INDONESIAN", "ODDS_FORMAT_HONG_KONG", "Companion", "IdMap", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class OddsFormatType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OddsFormatType[] $VALUES;
    public static final Companion Companion;
    private final int id;
    private final String typeName;
    public static final OddsFormatType ODDS_FORMAT_DECIMAL = new OddsFormatType("ODDS_FORMAT_DECIMAL", 0, 1, "decimal");
    public static final OddsFormatType ODDS_FORMAT_AMERICAN = new OddsFormatType("ODDS_FORMAT_AMERICAN", 1, 2, "american");
    public static final OddsFormatType ODDS_FORMAT_FRACTIONAL = new OddsFormatType("ODDS_FORMAT_FRACTIONAL", 2, 3, "fraction");
    public static final OddsFormatType ODDS_FORMAT_MALAYSIAN = new OddsFormatType("ODDS_FORMAT_MALAYSIAN", 3, 4, "malaysian");
    public static final OddsFormatType ODDS_FORMAT_INDONESIAN = new OddsFormatType("ODDS_FORMAT_INDONESIAN", 4, 5, "indo");
    public static final OddsFormatType ODDS_FORMAT_HONG_KONG = new OddsFormatType("ODDS_FORMAT_HONG_KONG", 5, 6, "hongkong");

    private static final /* synthetic */ OddsFormatType[] $values() {
        return new OddsFormatType[]{ODDS_FORMAT_DECIMAL, ODDS_FORMAT_AMERICAN, ODDS_FORMAT_FRACTIONAL, ODDS_FORMAT_MALAYSIAN, ODDS_FORMAT_INDONESIAN, ODDS_FORMAT_HONG_KONG};
    }

    public static EnumEntries<OddsFormatType> getEntries() {
        return $ENTRIES;
    }

    public static OddsFormatType valueOf(String str) {
        return (OddsFormatType) Enum.valueOf(OddsFormatType.class, str);
    }

    public static OddsFormatType[] values() {
        return (OddsFormatType[]) $VALUES.clone();
    }

    private OddsFormatType(String str, int i, int i2, String str2) {
        this.id = i2;
        this.typeName = str2;
    }

    public final int getId() {
        return this.id;
    }

    public final String getTypeName() {
        return this.typeName;
    }

    static {
        OddsFormatType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        Companion = new Companion(null);
    }

    /* compiled from: OddsFormatType.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010&\n\u0002\b\b\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0004J\u0011\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0002H\u0096\u0001J\u0011\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0003H\u0096\u0001J\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0015\u001a\u00020\u0002H\u0096\u0003J\t\u0010\u0019\u001a\u00020\u0014H\u0096\u0001R$\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00070\u0006X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0018\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0012\u0010\f\u001a\u00020\u0002X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001a"}, d2 = {"Lcom/softlabs/core/domain/enums/OddsFormatType$IdMap;", "", "", "Lcom/softlabs/core/domain/enums/OddsFormatType;", "()V", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "", "getEntries", "()Ljava/util/Set;", "keys", "getKeys", "size", "getSize", "()I", "values", "", "getValues", "()Ljava/util/Collection;", "containsKey", "", "key", "containsValue", "value", "get", "isEmpty", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class IdMap implements Map<Integer, OddsFormatType>, KMappedMarker {
        public static final IdMap INSTANCE = new IdMap();
        private final /* synthetic */ Map<Integer, OddsFormatType> $$delegate_0;

        @Override // java.util.Map
        public void clear() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: compute  reason: avoid collision after fix types in other method */
        public OddsFormatType compute2(Integer num, BiFunction<? super Integer, ? super OddsFormatType, ? extends OddsFormatType> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ OddsFormatType compute(Integer num, BiFunction<? super Integer, ? super OddsFormatType, ? extends OddsFormatType> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: computeIfAbsent  reason: avoid collision after fix types in other method */
        public OddsFormatType computeIfAbsent2(Integer num, Function<? super Integer, ? extends OddsFormatType> function) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ OddsFormatType computeIfAbsent(Integer num, Function<? super Integer, ? extends OddsFormatType> function) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: computeIfPresent  reason: avoid collision after fix types in other method */
        public OddsFormatType computeIfPresent2(Integer num, BiFunction<? super Integer, ? super OddsFormatType, ? extends OddsFormatType> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ OddsFormatType computeIfPresent(Integer num, BiFunction<? super Integer, ? super OddsFormatType, ? extends OddsFormatType> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public boolean containsKey(int i) {
            return this.$$delegate_0.containsKey(Integer.valueOf(i));
        }

        public boolean containsValue(OddsFormatType value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return this.$$delegate_0.containsValue(value);
        }

        public OddsFormatType get(int i) {
            return this.$$delegate_0.get(Integer.valueOf(i));
        }

        public Set<Map.Entry<Integer, OddsFormatType>> getEntries() {
            return this.$$delegate_0.entrySet();
        }

        public Set<Integer> getKeys() {
            return this.$$delegate_0.keySet();
        }

        public int getSize() {
            return this.$$delegate_0.size();
        }

        public Collection<OddsFormatType> getValues() {
            return this.$$delegate_0.values();
        }

        @Override // java.util.Map
        public boolean isEmpty() {
            return this.$$delegate_0.isEmpty();
        }

        /* renamed from: merge  reason: avoid collision after fix types in other method */
        public OddsFormatType merge2(Integer num, OddsFormatType oddsFormatType, BiFunction<? super OddsFormatType, ? super OddsFormatType, ? extends OddsFormatType> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ OddsFormatType merge(Integer num, OddsFormatType oddsFormatType, BiFunction<? super OddsFormatType, ? super OddsFormatType, ? extends OddsFormatType> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public OddsFormatType put(int i, OddsFormatType oddsFormatType) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ OddsFormatType put(Integer num, OddsFormatType oddsFormatType) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public void putAll(Map<? extends Integer, ? extends OddsFormatType> map) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: putIfAbsent  reason: avoid collision after fix types in other method */
        public OddsFormatType putIfAbsent2(Integer num, OddsFormatType oddsFormatType) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ OddsFormatType putIfAbsent(Integer num, OddsFormatType oddsFormatType) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Map
        public OddsFormatType remove(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public boolean remove(Object obj, Object obj2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: replace  reason: avoid collision after fix types in other method */
        public OddsFormatType replace2(Integer num, OddsFormatType oddsFormatType) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ OddsFormatType replace(Integer num, OddsFormatType oddsFormatType) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: replace  reason: avoid collision after fix types in other method */
        public boolean replace2(Integer num, OddsFormatType oddsFormatType, OddsFormatType oddsFormatType2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ boolean replace(Integer num, OddsFormatType oddsFormatType, OddsFormatType oddsFormatType2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public void replaceAll(BiFunction<? super Integer, ? super OddsFormatType, ? extends OddsFormatType> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        private IdMap() {
            OddsFormatType[] values = OddsFormatType.values();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(values.length), 16));
            for (OddsFormatType oddsFormatType : values) {
                linkedHashMap.put(Integer.valueOf(oddsFormatType.getId()), oddsFormatType);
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
            if (obj instanceof OddsFormatType) {
                return containsValue((OddsFormatType) obj);
            }
            return false;
        }

        @Override // java.util.Map
        public final /* bridge */ Set<Map.Entry<Integer, OddsFormatType>> entrySet() {
            return getEntries();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Map
        public final /* bridge */ OddsFormatType get(Object obj) {
            if (obj instanceof Integer) {
                return get(((Number) obj).intValue());
            }
            return null;
        }

        @Override // java.util.Map
        public final /* bridge */ /* synthetic */ OddsFormatType get(Object obj) {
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
        public final /* bridge */ Collection<OddsFormatType> values() {
            return getValues();
        }
    }

    /* compiled from: OddsFormatType.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0004¨\u0006\b"}, d2 = {"Lcom/softlabs/core/domain/enums/OddsFormatType$Companion;", "", "()V", "findById", "Lcom/softlabs/core/domain/enums/OddsFormatType;", "id", "", "default", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ OddsFormatType findById$default(Companion companion, int i, OddsFormatType oddsFormatType, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                oddsFormatType = OddsFormatType.ODDS_FORMAT_DECIMAL;
            }
            return companion.findById(i, oddsFormatType);
        }

        public final OddsFormatType findById(int i, OddsFormatType oddsFormatType) {
            OddsFormatType oddsFormatType2;
            Intrinsics.checkNotNullParameter(oddsFormatType, "default");
            OddsFormatType[] values = OddsFormatType.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    oddsFormatType2 = null;
                    break;
                }
                oddsFormatType2 = values[i2];
                if (oddsFormatType2.getId() == i) {
                    break;
                }
                i2++;
            }
            return oddsFormatType2 == null ? oddsFormatType : oddsFormatType2;
        }
    }
}
