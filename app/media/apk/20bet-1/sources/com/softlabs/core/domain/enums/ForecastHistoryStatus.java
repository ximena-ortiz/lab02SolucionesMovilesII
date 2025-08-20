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
/* compiled from: ForecastHistoryStatus.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\f\rB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\u000e"}, d2 = {"Lcom/softlabs/core/domain/enums/ForecastHistoryStatus;", "", "status", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getStatus", "()Ljava/lang/String;", "PENDING", "CALCULATING", "WON", "LOST", "UNKNOWN", "Companion", "statusMap", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ForecastHistoryStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ForecastHistoryStatus[] $VALUES;
    public static final Companion Companion;
    private final String status;
    public static final ForecastHistoryStatus PENDING = new ForecastHistoryStatus("PENDING", 0, "pending");
    public static final ForecastHistoryStatus CALCULATING = new ForecastHistoryStatus("CALCULATING", 1, "calculation");
    public static final ForecastHistoryStatus WON = new ForecastHistoryStatus("WON", 2, "win");
    public static final ForecastHistoryStatus LOST = new ForecastHistoryStatus("LOST", 3, "lost");
    public static final ForecastHistoryStatus UNKNOWN = new ForecastHistoryStatus("UNKNOWN", 4, "");

    private static final /* synthetic */ ForecastHistoryStatus[] $values() {
        return new ForecastHistoryStatus[]{PENDING, CALCULATING, WON, LOST, UNKNOWN};
    }

    public static EnumEntries<ForecastHistoryStatus> getEntries() {
        return $ENTRIES;
    }

    public static ForecastHistoryStatus valueOf(String str) {
        return (ForecastHistoryStatus) Enum.valueOf(ForecastHistoryStatus.class, str);
    }

    public static ForecastHistoryStatus[] values() {
        return (ForecastHistoryStatus[]) $VALUES.clone();
    }

    private ForecastHistoryStatus(String str, int i, String str2) {
        this.status = str2;
    }

    public final String getStatus() {
        return this.status;
    }

    /* compiled from: ForecastHistoryStatus.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010&\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0004J\u0011\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0002H\u0096\u0001J\u0011\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0003H\u0096\u0001J\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0016\u001a\u00020\u0002H\u0096\u0003J\t\u0010\u001a\u001a\u00020\u0015H\u0096\u0001R$\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00070\u0006X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0018\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0012\u0010\f\u001a\u00020\rX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001b"}, d2 = {"Lcom/softlabs/core/domain/enums/ForecastHistoryStatus$statusMap;", "", "", "Lcom/softlabs/core/domain/enums/ForecastHistoryStatus;", "()V", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "", "getEntries", "()Ljava/util/Set;", "keys", "getKeys", "size", "", "getSize", "()I", "values", "", "getValues", "()Ljava/util/Collection;", "containsKey", "", "key", "containsValue", "value", "get", "isEmpty", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class statusMap implements Map<String, ForecastHistoryStatus>, KMappedMarker {
        public static final statusMap INSTANCE = new statusMap();
        private final /* synthetic */ Map<String, ForecastHistoryStatus> $$delegate_0;

        @Override // java.util.Map
        public void clear() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: compute  reason: avoid collision after fix types in other method */
        public ForecastHistoryStatus compute2(String str, BiFunction<? super String, ? super ForecastHistoryStatus, ? extends ForecastHistoryStatus> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ ForecastHistoryStatus compute(String str, BiFunction<? super String, ? super ForecastHistoryStatus, ? extends ForecastHistoryStatus> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: computeIfAbsent  reason: avoid collision after fix types in other method */
        public ForecastHistoryStatus computeIfAbsent2(String str, Function<? super String, ? extends ForecastHistoryStatus> function) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ ForecastHistoryStatus computeIfAbsent(String str, Function<? super String, ? extends ForecastHistoryStatus> function) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: computeIfPresent  reason: avoid collision after fix types in other method */
        public ForecastHistoryStatus computeIfPresent2(String str, BiFunction<? super String, ? super ForecastHistoryStatus, ? extends ForecastHistoryStatus> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ ForecastHistoryStatus computeIfPresent(String str, BiFunction<? super String, ? super ForecastHistoryStatus, ? extends ForecastHistoryStatus> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public boolean containsKey(String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return this.$$delegate_0.containsKey(key);
        }

        public boolean containsValue(ForecastHistoryStatus value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return this.$$delegate_0.containsValue(value);
        }

        public ForecastHistoryStatus get(String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return this.$$delegate_0.get(key);
        }

        public Set<Map.Entry<String, ForecastHistoryStatus>> getEntries() {
            return this.$$delegate_0.entrySet();
        }

        public Set<String> getKeys() {
            return this.$$delegate_0.keySet();
        }

        public int getSize() {
            return this.$$delegate_0.size();
        }

        public Collection<ForecastHistoryStatus> getValues() {
            return this.$$delegate_0.values();
        }

        @Override // java.util.Map
        public boolean isEmpty() {
            return this.$$delegate_0.isEmpty();
        }

        /* renamed from: merge  reason: avoid collision after fix types in other method */
        public ForecastHistoryStatus merge2(String str, ForecastHistoryStatus forecastHistoryStatus, BiFunction<? super ForecastHistoryStatus, ? super ForecastHistoryStatus, ? extends ForecastHistoryStatus> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ ForecastHistoryStatus merge(String str, ForecastHistoryStatus forecastHistoryStatus, BiFunction<? super ForecastHistoryStatus, ? super ForecastHistoryStatus, ? extends ForecastHistoryStatus> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: put  reason: avoid collision after fix types in other method */
        public ForecastHistoryStatus put2(String str, ForecastHistoryStatus forecastHistoryStatus) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ ForecastHistoryStatus put(String str, ForecastHistoryStatus forecastHistoryStatus) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public void putAll(Map<? extends String, ? extends ForecastHistoryStatus> map) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: putIfAbsent  reason: avoid collision after fix types in other method */
        public ForecastHistoryStatus putIfAbsent2(String str, ForecastHistoryStatus forecastHistoryStatus) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ ForecastHistoryStatus putIfAbsent(String str, ForecastHistoryStatus forecastHistoryStatus) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Map
        public ForecastHistoryStatus remove(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public boolean remove(Object obj, Object obj2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: replace  reason: avoid collision after fix types in other method */
        public ForecastHistoryStatus replace2(String str, ForecastHistoryStatus forecastHistoryStatus) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ ForecastHistoryStatus replace(String str, ForecastHistoryStatus forecastHistoryStatus) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ boolean replace(String str, ForecastHistoryStatus forecastHistoryStatus, ForecastHistoryStatus forecastHistoryStatus2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: replace  reason: avoid collision after fix types in other method */
        public boolean replace2(String str, ForecastHistoryStatus forecastHistoryStatus, ForecastHistoryStatus forecastHistoryStatus2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public void replaceAll(BiFunction<? super String, ? super ForecastHistoryStatus, ? extends ForecastHistoryStatus> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        private statusMap() {
            ForecastHistoryStatus[] values = ForecastHistoryStatus.values();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(values.length), 16));
            for (ForecastHistoryStatus forecastHistoryStatus : values) {
                linkedHashMap.put(forecastHistoryStatus.getStatus(), forecastHistoryStatus);
            }
            this.$$delegate_0 = linkedHashMap;
        }

        @Override // java.util.Map
        public final /* bridge */ boolean containsKey(Object obj) {
            if (obj instanceof String) {
                return containsKey((String) obj);
            }
            return false;
        }

        @Override // java.util.Map
        public final /* bridge */ boolean containsValue(Object obj) {
            if (obj instanceof ForecastHistoryStatus) {
                return containsValue((ForecastHistoryStatus) obj);
            }
            return false;
        }

        @Override // java.util.Map
        public final /* bridge */ Set<Map.Entry<String, ForecastHistoryStatus>> entrySet() {
            return getEntries();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Map
        public final /* bridge */ ForecastHistoryStatus get(Object obj) {
            if (obj instanceof String) {
                return get((String) obj);
            }
            return null;
        }

        @Override // java.util.Map
        public final /* bridge */ /* synthetic */ ForecastHistoryStatus get(Object obj) {
            if (obj instanceof String) {
                return get((String) obj);
            }
            return null;
        }

        @Override // java.util.Map
        public final /* bridge */ Set<String> keySet() {
            return getKeys();
        }

        @Override // java.util.Map
        public final /* bridge */ int size() {
            return getSize();
        }

        @Override // java.util.Map
        public final /* bridge */ Collection<ForecastHistoryStatus> values() {
            return getValues();
        }
    }

    static {
        ForecastHistoryStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        Companion = new Companion(null);
    }

    /* compiled from: ForecastHistoryStatus.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/softlabs/core/domain/enums/ForecastHistoryStatus$Companion;", "", "()V", "fromValue", "Lcom/softlabs/core/domain/enums/ForecastHistoryStatus;", "status", "", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ForecastHistoryStatus fromValue(String status) {
            Intrinsics.checkNotNullParameter(status, "status");
            return Intrinsics.areEqual(status, ForecastHistoryStatus.PENDING.getStatus()) ? ForecastHistoryStatus.PENDING : Intrinsics.areEqual(status, ForecastHistoryStatus.CALCULATING.getStatus()) ? ForecastHistoryStatus.CALCULATING : Intrinsics.areEqual(status, ForecastHistoryStatus.WON.getStatus()) ? ForecastHistoryStatus.WON : Intrinsics.areEqual(status, ForecastHistoryStatus.LOST.getStatus()) ? ForecastHistoryStatus.LOST : ForecastHistoryStatus.UNKNOWN;
        }
    }
}
