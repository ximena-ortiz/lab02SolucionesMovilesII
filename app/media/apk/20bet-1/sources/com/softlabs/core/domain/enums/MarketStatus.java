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
import kotlinx.coroutines.debug.internal.DebugCoroutineInfoImplKt;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: MarketStatus.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\n\u000bB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\f"}, d2 = {"Lcom/softlabs/core/domain/enums/MarketStatus;", "", "id", "", "(Ljava/lang/String;II)V", "getId", "()I", "ACTIVE", DebugCoroutineInfoImplKt.SUSPENDED, "DEACTIVATED", "Companion", "IdMap", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class MarketStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MarketStatus[] $VALUES;
    public static final Companion Companion;
    private final int id;
    public static final MarketStatus ACTIVE = new MarketStatus("ACTIVE", 0, 1);
    public static final MarketStatus SUSPENDED = new MarketStatus(DebugCoroutineInfoImplKt.SUSPENDED, 1, -1);
    public static final MarketStatus DEACTIVATED = new MarketStatus("DEACTIVATED", 2, 0);

    private static final /* synthetic */ MarketStatus[] $values() {
        return new MarketStatus[]{ACTIVE, SUSPENDED, DEACTIVATED};
    }

    public static EnumEntries<MarketStatus> getEntries() {
        return $ENTRIES;
    }

    public static MarketStatus valueOf(String str) {
        return (MarketStatus) Enum.valueOf(MarketStatus.class, str);
    }

    public static MarketStatus[] values() {
        return (MarketStatus[]) $VALUES.clone();
    }

    private MarketStatus(String str, int i, int i2) {
        this.id = i2;
    }

    public final int getId() {
        return this.id;
    }

    static {
        MarketStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        Companion = new Companion(null);
    }

    /* compiled from: MarketStatus.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010&\n\u0002\b\b\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0004J\u0011\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0002H\u0096\u0001J\u0011\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0003H\u0096\u0001J\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0015\u001a\u00020\u0002H\u0096\u0003J\t\u0010\u0019\u001a\u00020\u0014H\u0096\u0001R$\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00070\u0006X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0018\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0012\u0010\f\u001a\u00020\u0002X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001a"}, d2 = {"Lcom/softlabs/core/domain/enums/MarketStatus$IdMap;", "", "", "Lcom/softlabs/core/domain/enums/MarketStatus;", "()V", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "", "getEntries", "()Ljava/util/Set;", "keys", "getKeys", "size", "getSize", "()I", "values", "", "getValues", "()Ljava/util/Collection;", "containsKey", "", "key", "containsValue", "value", "get", "isEmpty", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class IdMap implements Map<Integer, MarketStatus>, KMappedMarker {
        public static final IdMap INSTANCE = new IdMap();
        private final /* synthetic */ Map<Integer, MarketStatus> $$delegate_0;

        @Override // java.util.Map
        public void clear() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: compute  reason: avoid collision after fix types in other method */
        public MarketStatus compute2(Integer num, BiFunction<? super Integer, ? super MarketStatus, ? extends MarketStatus> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ MarketStatus compute(Integer num, BiFunction<? super Integer, ? super MarketStatus, ? extends MarketStatus> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: computeIfAbsent  reason: avoid collision after fix types in other method */
        public MarketStatus computeIfAbsent2(Integer num, Function<? super Integer, ? extends MarketStatus> function) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ MarketStatus computeIfAbsent(Integer num, Function<? super Integer, ? extends MarketStatus> function) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: computeIfPresent  reason: avoid collision after fix types in other method */
        public MarketStatus computeIfPresent2(Integer num, BiFunction<? super Integer, ? super MarketStatus, ? extends MarketStatus> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ MarketStatus computeIfPresent(Integer num, BiFunction<? super Integer, ? super MarketStatus, ? extends MarketStatus> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public boolean containsKey(int i) {
            return this.$$delegate_0.containsKey(Integer.valueOf(i));
        }

        public boolean containsValue(MarketStatus value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return this.$$delegate_0.containsValue(value);
        }

        public MarketStatus get(int i) {
            return this.$$delegate_0.get(Integer.valueOf(i));
        }

        public Set<Map.Entry<Integer, MarketStatus>> getEntries() {
            return this.$$delegate_0.entrySet();
        }

        public Set<Integer> getKeys() {
            return this.$$delegate_0.keySet();
        }

        public int getSize() {
            return this.$$delegate_0.size();
        }

        public Collection<MarketStatus> getValues() {
            return this.$$delegate_0.values();
        }

        @Override // java.util.Map
        public boolean isEmpty() {
            return this.$$delegate_0.isEmpty();
        }

        /* renamed from: merge  reason: avoid collision after fix types in other method */
        public MarketStatus merge2(Integer num, MarketStatus marketStatus, BiFunction<? super MarketStatus, ? super MarketStatus, ? extends MarketStatus> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ MarketStatus merge(Integer num, MarketStatus marketStatus, BiFunction<? super MarketStatus, ? super MarketStatus, ? extends MarketStatus> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public MarketStatus put(int i, MarketStatus marketStatus) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ MarketStatus put(Integer num, MarketStatus marketStatus) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public void putAll(Map<? extends Integer, ? extends MarketStatus> map) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: putIfAbsent  reason: avoid collision after fix types in other method */
        public MarketStatus putIfAbsent2(Integer num, MarketStatus marketStatus) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ MarketStatus putIfAbsent(Integer num, MarketStatus marketStatus) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Map
        public MarketStatus remove(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public boolean remove(Object obj, Object obj2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: replace  reason: avoid collision after fix types in other method */
        public MarketStatus replace2(Integer num, MarketStatus marketStatus) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ MarketStatus replace(Integer num, MarketStatus marketStatus) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: replace  reason: avoid collision after fix types in other method */
        public boolean replace2(Integer num, MarketStatus marketStatus, MarketStatus marketStatus2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ boolean replace(Integer num, MarketStatus marketStatus, MarketStatus marketStatus2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public void replaceAll(BiFunction<? super Integer, ? super MarketStatus, ? extends MarketStatus> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        private IdMap() {
            MarketStatus[] values = MarketStatus.values();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(values.length), 16));
            for (MarketStatus marketStatus : values) {
                linkedHashMap.put(Integer.valueOf(marketStatus.getId()), marketStatus);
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
            if (obj instanceof MarketStatus) {
                return containsValue((MarketStatus) obj);
            }
            return false;
        }

        @Override // java.util.Map
        public final /* bridge */ Set<Map.Entry<Integer, MarketStatus>> entrySet() {
            return getEntries();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Map
        public final /* bridge */ MarketStatus get(Object obj) {
            if (obj instanceof Integer) {
                return get(((Number) obj).intValue());
            }
            return null;
        }

        @Override // java.util.Map
        public final /* bridge */ /* synthetic */ MarketStatus get(Object obj) {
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
        public final /* bridge */ Collection<MarketStatus> values() {
            return getValues();
        }
    }

    /* compiled from: MarketStatus.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/softlabs/core/domain/enums/MarketStatus$Companion;", "", "()V", "fromValue", "Lcom/softlabs/core/domain/enums/MarketStatus;", "id", "", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final MarketStatus fromValue(int i) {
            return i == MarketStatus.ACTIVE.getId() ? MarketStatus.ACTIVE : i == MarketStatus.SUSPENDED.getId() ? MarketStatus.SUSPENDED : i == MarketStatus.DEACTIVATED.getId() ? MarketStatus.DEACTIVATED : MarketStatus.SUSPENDED;
        }
    }
}
