package com.softlabs.network.model.response.events;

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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.ranges.RangesKt;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EventStatus.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0012B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0013"}, d2 = {"Lcom/softlabs/network/model/response/events/EventStatus;", "", "id", "", "(Ljava/lang/String;II)V", "getId", "()I", "UNDEFINED", "LINE", "STOPPED", "ONLINE", "DEAD", "ENDED", "CLOSED", "CANCELLED", "LINE_ONLINE", "PRE_MATCH_AZ", "FOR_SPORT_LEAGUE", "IdMap", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class EventStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EventStatus[] $VALUES;
    private final int id;
    public static final EventStatus UNDEFINED = new EventStatus("UNDEFINED", 0, -1);
    public static final EventStatus LINE = new EventStatus("LINE", 1, 0);
    public static final EventStatus STOPPED = new EventStatus("STOPPED", 2, 1);
    public static final EventStatus ONLINE = new EventStatus("ONLINE", 3, 2);
    public static final EventStatus DEAD = new EventStatus("DEAD", 4, 3);
    public static final EventStatus ENDED = new EventStatus("ENDED", 5, 4);
    public static final EventStatus CLOSED = new EventStatus("CLOSED", 6, 5);
    public static final EventStatus CANCELLED = new EventStatus("CANCELLED", 7, 6);
    public static final EventStatus LINE_ONLINE = new EventStatus("LINE_ONLINE", 8, 100);
    public static final EventStatus PRE_MATCH_AZ = new EventStatus("PRE_MATCH_AZ", 9, 8);
    public static final EventStatus FOR_SPORT_LEAGUE = new EventStatus("FOR_SPORT_LEAGUE", 10, 101);

    private static final /* synthetic */ EventStatus[] $values() {
        return new EventStatus[]{UNDEFINED, LINE, STOPPED, ONLINE, DEAD, ENDED, CLOSED, CANCELLED, LINE_ONLINE, PRE_MATCH_AZ, FOR_SPORT_LEAGUE};
    }

    public static EnumEntries<EventStatus> getEntries() {
        return $ENTRIES;
    }

    public static EventStatus valueOf(String str) {
        return (EventStatus) Enum.valueOf(EventStatus.class, str);
    }

    public static EventStatus[] values() {
        return (EventStatus[]) $VALUES.clone();
    }

    private EventStatus(String str, int i, int i2) {
        this.id = i2;
    }

    public final int getId() {
        return this.id;
    }

    static {
        EventStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    /* compiled from: EventStatus.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010&\n\u0002\b\b\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0004J\u0011\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0002H\u0096\u0001J\u0011\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0003H\u0096\u0001J\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0015\u001a\u00020\u0002H\u0096\u0003J\t\u0010\u0019\u001a\u00020\u0014H\u0096\u0001R$\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00070\u0006X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0018\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0012\u0010\f\u001a\u00020\u0002X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001a"}, d2 = {"Lcom/softlabs/network/model/response/events/EventStatus$IdMap;", "", "", "Lcom/softlabs/network/model/response/events/EventStatus;", "()V", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "", "getEntries", "()Ljava/util/Set;", "keys", "getKeys", "size", "getSize", "()I", "values", "", "getValues", "()Ljava/util/Collection;", "containsKey", "", "key", "containsValue", "value", "get", "isEmpty", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class IdMap implements Map<Integer, EventStatus>, KMappedMarker {
        public static final IdMap INSTANCE = new IdMap();
        private final /* synthetic */ Map<Integer, EventStatus> $$delegate_0;

        @Override // java.util.Map
        public void clear() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: compute  reason: avoid collision after fix types in other method */
        public EventStatus compute2(Integer num, BiFunction<? super Integer, ? super EventStatus, ? extends EventStatus> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ EventStatus compute(Integer num, BiFunction<? super Integer, ? super EventStatus, ? extends EventStatus> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: computeIfAbsent  reason: avoid collision after fix types in other method */
        public EventStatus computeIfAbsent2(Integer num, Function<? super Integer, ? extends EventStatus> function) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ EventStatus computeIfAbsent(Integer num, Function<? super Integer, ? extends EventStatus> function) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: computeIfPresent  reason: avoid collision after fix types in other method */
        public EventStatus computeIfPresent2(Integer num, BiFunction<? super Integer, ? super EventStatus, ? extends EventStatus> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ EventStatus computeIfPresent(Integer num, BiFunction<? super Integer, ? super EventStatus, ? extends EventStatus> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public boolean containsKey(int i) {
            return this.$$delegate_0.containsKey(Integer.valueOf(i));
        }

        public boolean containsValue(EventStatus value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return this.$$delegate_0.containsValue(value);
        }

        public EventStatus get(int i) {
            return this.$$delegate_0.get(Integer.valueOf(i));
        }

        public Set<Map.Entry<Integer, EventStatus>> getEntries() {
            return this.$$delegate_0.entrySet();
        }

        public Set<Integer> getKeys() {
            return this.$$delegate_0.keySet();
        }

        public int getSize() {
            return this.$$delegate_0.size();
        }

        public Collection<EventStatus> getValues() {
            return this.$$delegate_0.values();
        }

        @Override // java.util.Map
        public boolean isEmpty() {
            return this.$$delegate_0.isEmpty();
        }

        /* renamed from: merge  reason: avoid collision after fix types in other method */
        public EventStatus merge2(Integer num, EventStatus eventStatus, BiFunction<? super EventStatus, ? super EventStatus, ? extends EventStatus> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ EventStatus merge(Integer num, EventStatus eventStatus, BiFunction<? super EventStatus, ? super EventStatus, ? extends EventStatus> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public EventStatus put(int i, EventStatus eventStatus) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ EventStatus put(Integer num, EventStatus eventStatus) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public void putAll(Map<? extends Integer, ? extends EventStatus> map) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: putIfAbsent  reason: avoid collision after fix types in other method */
        public EventStatus putIfAbsent2(Integer num, EventStatus eventStatus) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ EventStatus putIfAbsent(Integer num, EventStatus eventStatus) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Map
        public EventStatus remove(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public boolean remove(Object obj, Object obj2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: replace  reason: avoid collision after fix types in other method */
        public EventStatus replace2(Integer num, EventStatus eventStatus) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ EventStatus replace(Integer num, EventStatus eventStatus) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: replace  reason: avoid collision after fix types in other method */
        public boolean replace2(Integer num, EventStatus eventStatus, EventStatus eventStatus2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ boolean replace(Integer num, EventStatus eventStatus, EventStatus eventStatus2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public void replaceAll(BiFunction<? super Integer, ? super EventStatus, ? extends EventStatus> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        private IdMap() {
            EventStatus[] values = EventStatus.values();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(values.length), 16));
            for (EventStatus eventStatus : values) {
                linkedHashMap.put(Integer.valueOf(eventStatus.getId()), eventStatus);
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
            if (obj instanceof EventStatus) {
                return containsValue((EventStatus) obj);
            }
            return false;
        }

        @Override // java.util.Map
        public final /* bridge */ Set<Map.Entry<Integer, EventStatus>> entrySet() {
            return getEntries();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Map
        public final /* bridge */ EventStatus get(Object obj) {
            if (obj instanceof Integer) {
                return get(((Number) obj).intValue());
            }
            return null;
        }

        @Override // java.util.Map
        public final /* bridge */ /* synthetic */ EventStatus get(Object obj) {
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
        public final /* bridge */ Collection<EventStatus> values() {
            return getValues();
        }
    }
}
