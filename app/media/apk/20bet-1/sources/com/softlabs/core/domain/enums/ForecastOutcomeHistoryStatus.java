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
/* compiled from: ForecastOutcomeHistoryStatus.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\u000b\fB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\r"}, d2 = {"Lcom/softlabs/core/domain/enums/ForecastOutcomeHistoryStatus;", "", "status", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getStatus", "()Ljava/lang/String;", "PENDING", "WON", "LOST", "UNKNOWN", "Companion", "statusMap", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ForecastOutcomeHistoryStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ForecastOutcomeHistoryStatus[] $VALUES;
    public static final Companion Companion;
    private final String status;
    public static final ForecastOutcomeHistoryStatus PENDING = new ForecastOutcomeHistoryStatus("PENDING", 0, "pending");
    public static final ForecastOutcomeHistoryStatus WON = new ForecastOutcomeHistoryStatus("WON", 1, "win");
    public static final ForecastOutcomeHistoryStatus LOST = new ForecastOutcomeHistoryStatus("LOST", 2, "lose");
    public static final ForecastOutcomeHistoryStatus UNKNOWN = new ForecastOutcomeHistoryStatus("UNKNOWN", 3, "");

    private static final /* synthetic */ ForecastOutcomeHistoryStatus[] $values() {
        return new ForecastOutcomeHistoryStatus[]{PENDING, WON, LOST, UNKNOWN};
    }

    public static EnumEntries<ForecastOutcomeHistoryStatus> getEntries() {
        return $ENTRIES;
    }

    public static ForecastOutcomeHistoryStatus valueOf(String str) {
        return (ForecastOutcomeHistoryStatus) Enum.valueOf(ForecastOutcomeHistoryStatus.class, str);
    }

    public static ForecastOutcomeHistoryStatus[] values() {
        return (ForecastOutcomeHistoryStatus[]) $VALUES.clone();
    }

    private ForecastOutcomeHistoryStatus(String str, int i, String str2) {
        this.status = str2;
    }

    public final String getStatus() {
        return this.status;
    }

    /* compiled from: ForecastOutcomeHistoryStatus.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010&\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0004J\u0011\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0002H\u0096\u0001J\u0011\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0003H\u0096\u0001J\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0016\u001a\u00020\u0002H\u0096\u0003J\t\u0010\u001a\u001a\u00020\u0015H\u0096\u0001R$\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00070\u0006X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0018\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0012\u0010\f\u001a\u00020\rX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001b"}, d2 = {"Lcom/softlabs/core/domain/enums/ForecastOutcomeHistoryStatus$statusMap;", "", "", "Lcom/softlabs/core/domain/enums/ForecastOutcomeHistoryStatus;", "()V", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "", "getEntries", "()Ljava/util/Set;", "keys", "getKeys", "size", "", "getSize", "()I", "values", "", "getValues", "()Ljava/util/Collection;", "containsKey", "", "key", "containsValue", "value", "get", "isEmpty", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class statusMap implements Map<String, ForecastOutcomeHistoryStatus>, KMappedMarker {
        public static final statusMap INSTANCE = new statusMap();
        private final /* synthetic */ Map<String, ForecastOutcomeHistoryStatus> $$delegate_0;

        @Override // java.util.Map
        public void clear() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: compute  reason: avoid collision after fix types in other method */
        public ForecastOutcomeHistoryStatus compute2(String str, BiFunction<? super String, ? super ForecastOutcomeHistoryStatus, ? extends ForecastOutcomeHistoryStatus> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ ForecastOutcomeHistoryStatus compute(String str, BiFunction<? super String, ? super ForecastOutcomeHistoryStatus, ? extends ForecastOutcomeHistoryStatus> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: computeIfAbsent  reason: avoid collision after fix types in other method */
        public ForecastOutcomeHistoryStatus computeIfAbsent2(String str, Function<? super String, ? extends ForecastOutcomeHistoryStatus> function) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ ForecastOutcomeHistoryStatus computeIfAbsent(String str, Function<? super String, ? extends ForecastOutcomeHistoryStatus> function) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: computeIfPresent  reason: avoid collision after fix types in other method */
        public ForecastOutcomeHistoryStatus computeIfPresent2(String str, BiFunction<? super String, ? super ForecastOutcomeHistoryStatus, ? extends ForecastOutcomeHistoryStatus> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ ForecastOutcomeHistoryStatus computeIfPresent(String str, BiFunction<? super String, ? super ForecastOutcomeHistoryStatus, ? extends ForecastOutcomeHistoryStatus> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public boolean containsKey(String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return this.$$delegate_0.containsKey(key);
        }

        public boolean containsValue(ForecastOutcomeHistoryStatus value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return this.$$delegate_0.containsValue(value);
        }

        public ForecastOutcomeHistoryStatus get(String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return this.$$delegate_0.get(key);
        }

        public Set<Map.Entry<String, ForecastOutcomeHistoryStatus>> getEntries() {
            return this.$$delegate_0.entrySet();
        }

        public Set<String> getKeys() {
            return this.$$delegate_0.keySet();
        }

        public int getSize() {
            return this.$$delegate_0.size();
        }

        public Collection<ForecastOutcomeHistoryStatus> getValues() {
            return this.$$delegate_0.values();
        }

        @Override // java.util.Map
        public boolean isEmpty() {
            return this.$$delegate_0.isEmpty();
        }

        /* renamed from: merge  reason: avoid collision after fix types in other method */
        public ForecastOutcomeHistoryStatus merge2(String str, ForecastOutcomeHistoryStatus forecastOutcomeHistoryStatus, BiFunction<? super ForecastOutcomeHistoryStatus, ? super ForecastOutcomeHistoryStatus, ? extends ForecastOutcomeHistoryStatus> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ ForecastOutcomeHistoryStatus merge(String str, ForecastOutcomeHistoryStatus forecastOutcomeHistoryStatus, BiFunction<? super ForecastOutcomeHistoryStatus, ? super ForecastOutcomeHistoryStatus, ? extends ForecastOutcomeHistoryStatus> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: put  reason: avoid collision after fix types in other method */
        public ForecastOutcomeHistoryStatus put2(String str, ForecastOutcomeHistoryStatus forecastOutcomeHistoryStatus) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ ForecastOutcomeHistoryStatus put(String str, ForecastOutcomeHistoryStatus forecastOutcomeHistoryStatus) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public void putAll(Map<? extends String, ? extends ForecastOutcomeHistoryStatus> map) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: putIfAbsent  reason: avoid collision after fix types in other method */
        public ForecastOutcomeHistoryStatus putIfAbsent2(String str, ForecastOutcomeHistoryStatus forecastOutcomeHistoryStatus) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ ForecastOutcomeHistoryStatus putIfAbsent(String str, ForecastOutcomeHistoryStatus forecastOutcomeHistoryStatus) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Map
        public ForecastOutcomeHistoryStatus remove(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public boolean remove(Object obj, Object obj2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: replace  reason: avoid collision after fix types in other method */
        public ForecastOutcomeHistoryStatus replace2(String str, ForecastOutcomeHistoryStatus forecastOutcomeHistoryStatus) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ ForecastOutcomeHistoryStatus replace(String str, ForecastOutcomeHistoryStatus forecastOutcomeHistoryStatus) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ boolean replace(String str, ForecastOutcomeHistoryStatus forecastOutcomeHistoryStatus, ForecastOutcomeHistoryStatus forecastOutcomeHistoryStatus2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: replace  reason: avoid collision after fix types in other method */
        public boolean replace2(String str, ForecastOutcomeHistoryStatus forecastOutcomeHistoryStatus, ForecastOutcomeHistoryStatus forecastOutcomeHistoryStatus2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public void replaceAll(BiFunction<? super String, ? super ForecastOutcomeHistoryStatus, ? extends ForecastOutcomeHistoryStatus> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        private statusMap() {
            ForecastOutcomeHistoryStatus[] values = ForecastOutcomeHistoryStatus.values();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(values.length), 16));
            for (ForecastOutcomeHistoryStatus forecastOutcomeHistoryStatus : values) {
                linkedHashMap.put(forecastOutcomeHistoryStatus.getStatus(), forecastOutcomeHistoryStatus);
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
            if (obj instanceof ForecastOutcomeHistoryStatus) {
                return containsValue((ForecastOutcomeHistoryStatus) obj);
            }
            return false;
        }

        @Override // java.util.Map
        public final /* bridge */ Set<Map.Entry<String, ForecastOutcomeHistoryStatus>> entrySet() {
            return getEntries();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Map
        public final /* bridge */ ForecastOutcomeHistoryStatus get(Object obj) {
            if (obj instanceof String) {
                return get((String) obj);
            }
            return null;
        }

        @Override // java.util.Map
        public final /* bridge */ /* synthetic */ ForecastOutcomeHistoryStatus get(Object obj) {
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
        public final /* bridge */ Collection<ForecastOutcomeHistoryStatus> values() {
            return getValues();
        }
    }

    static {
        ForecastOutcomeHistoryStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        Companion = new Companion(null);
    }

    /* compiled from: ForecastOutcomeHistoryStatus.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/softlabs/core/domain/enums/ForecastOutcomeHistoryStatus$Companion;", "", "()V", "fromValue", "", "status", "", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Enum<?> fromValue(String status) {
            Intrinsics.checkNotNullParameter(status, "status");
            return Intrinsics.areEqual(status, ForecastOutcomeHistoryStatus.PENDING.getStatus()) ? ForecastOutcomeHistoryStatus.PENDING : Intrinsics.areEqual(status, ForecastOutcomeHistoryStatus.WON.getStatus()) ? ForecastOutcomeHistoryStatus.WON : Intrinsics.areEqual(status, ForecastOutcomeHistoryStatus.LOST.getStatus()) ? ForecastOutcomeHistoryStatus.LOST : ForecastHistoryStatus.UNKNOWN;
        }
    }
}
