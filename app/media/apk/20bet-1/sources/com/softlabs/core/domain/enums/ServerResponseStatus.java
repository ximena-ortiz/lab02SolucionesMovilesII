package com.softlabs.core.domain.enums;

import com.google.firebase.messaging.Constants;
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
/* compiled from: ServerResponseStatus.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\n\u000bB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\f"}, d2 = {"Lcom/softlabs/core/domain/enums/ServerResponseStatus;", "", "key", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "OK", "ERROR", "UNKNOWN", "Companion", "IdMap", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ServerResponseStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ServerResponseStatus[] $VALUES;
    public static final Companion Companion;
    private final String key;
    public static final ServerResponseStatus OK = new ServerResponseStatus("OK", 0, "ok");
    public static final ServerResponseStatus ERROR = new ServerResponseStatus("ERROR", 1, Constants.IPC_BUNDLE_KEY_SEND_ERROR);
    public static final ServerResponseStatus UNKNOWN = new ServerResponseStatus("UNKNOWN", 2, "");

    private static final /* synthetic */ ServerResponseStatus[] $values() {
        return new ServerResponseStatus[]{OK, ERROR, UNKNOWN};
    }

    public static EnumEntries<ServerResponseStatus> getEntries() {
        return $ENTRIES;
    }

    public static ServerResponseStatus valueOf(String str) {
        return (ServerResponseStatus) Enum.valueOf(ServerResponseStatus.class, str);
    }

    public static ServerResponseStatus[] values() {
        return (ServerResponseStatus[]) $VALUES.clone();
    }

    private ServerResponseStatus(String str, int i, String str2) {
        this.key = str2;
    }

    public final String getKey() {
        return this.key;
    }

    static {
        ServerResponseStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        Companion = new Companion(null);
    }

    /* compiled from: ServerResponseStatus.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010&\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0004J\u0011\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0002H\u0096\u0001J\u0011\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0003H\u0096\u0001J\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0016\u001a\u00020\u0002H\u0096\u0003J\t\u0010\u001a\u001a\u00020\u0015H\u0096\u0001R$\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00070\u0006X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0018\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0012\u0010\f\u001a\u00020\rX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001b"}, d2 = {"Lcom/softlabs/core/domain/enums/ServerResponseStatus$IdMap;", "", "", "Lcom/softlabs/core/domain/enums/ServerResponseStatus;", "()V", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "", "getEntries", "()Ljava/util/Set;", "keys", "getKeys", "size", "", "getSize", "()I", "values", "", "getValues", "()Ljava/util/Collection;", "containsKey", "", "key", "containsValue", "value", "get", "isEmpty", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class IdMap implements Map<String, ServerResponseStatus>, KMappedMarker {
        public static final IdMap INSTANCE = new IdMap();
        private final /* synthetic */ Map<String, ServerResponseStatus> $$delegate_0;

        @Override // java.util.Map
        public void clear() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: compute  reason: avoid collision after fix types in other method */
        public ServerResponseStatus compute2(String str, BiFunction<? super String, ? super ServerResponseStatus, ? extends ServerResponseStatus> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ ServerResponseStatus compute(String str, BiFunction<? super String, ? super ServerResponseStatus, ? extends ServerResponseStatus> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: computeIfAbsent  reason: avoid collision after fix types in other method */
        public ServerResponseStatus computeIfAbsent2(String str, Function<? super String, ? extends ServerResponseStatus> function) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ ServerResponseStatus computeIfAbsent(String str, Function<? super String, ? extends ServerResponseStatus> function) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: computeIfPresent  reason: avoid collision after fix types in other method */
        public ServerResponseStatus computeIfPresent2(String str, BiFunction<? super String, ? super ServerResponseStatus, ? extends ServerResponseStatus> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ ServerResponseStatus computeIfPresent(String str, BiFunction<? super String, ? super ServerResponseStatus, ? extends ServerResponseStatus> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public boolean containsKey(String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return this.$$delegate_0.containsKey(key);
        }

        public boolean containsValue(ServerResponseStatus value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return this.$$delegate_0.containsValue(value);
        }

        public ServerResponseStatus get(String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return this.$$delegate_0.get(key);
        }

        public Set<Map.Entry<String, ServerResponseStatus>> getEntries() {
            return this.$$delegate_0.entrySet();
        }

        public Set<String> getKeys() {
            return this.$$delegate_0.keySet();
        }

        public int getSize() {
            return this.$$delegate_0.size();
        }

        public Collection<ServerResponseStatus> getValues() {
            return this.$$delegate_0.values();
        }

        @Override // java.util.Map
        public boolean isEmpty() {
            return this.$$delegate_0.isEmpty();
        }

        /* renamed from: merge  reason: avoid collision after fix types in other method */
        public ServerResponseStatus merge2(String str, ServerResponseStatus serverResponseStatus, BiFunction<? super ServerResponseStatus, ? super ServerResponseStatus, ? extends ServerResponseStatus> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ ServerResponseStatus merge(String str, ServerResponseStatus serverResponseStatus, BiFunction<? super ServerResponseStatus, ? super ServerResponseStatus, ? extends ServerResponseStatus> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: put  reason: avoid collision after fix types in other method */
        public ServerResponseStatus put2(String str, ServerResponseStatus serverResponseStatus) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ ServerResponseStatus put(String str, ServerResponseStatus serverResponseStatus) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public void putAll(Map<? extends String, ? extends ServerResponseStatus> map) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: putIfAbsent  reason: avoid collision after fix types in other method */
        public ServerResponseStatus putIfAbsent2(String str, ServerResponseStatus serverResponseStatus) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ ServerResponseStatus putIfAbsent(String str, ServerResponseStatus serverResponseStatus) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Map
        public ServerResponseStatus remove(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public boolean remove(Object obj, Object obj2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: replace  reason: avoid collision after fix types in other method */
        public ServerResponseStatus replace2(String str, ServerResponseStatus serverResponseStatus) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ ServerResponseStatus replace(String str, ServerResponseStatus serverResponseStatus) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ boolean replace(String str, ServerResponseStatus serverResponseStatus, ServerResponseStatus serverResponseStatus2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: replace  reason: avoid collision after fix types in other method */
        public boolean replace2(String str, ServerResponseStatus serverResponseStatus, ServerResponseStatus serverResponseStatus2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public void replaceAll(BiFunction<? super String, ? super ServerResponseStatus, ? extends ServerResponseStatus> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        private IdMap() {
            ServerResponseStatus[] values = ServerResponseStatus.values();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(values.length), 16));
            for (ServerResponseStatus serverResponseStatus : values) {
                linkedHashMap.put(serverResponseStatus.getKey(), serverResponseStatus);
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
            if (obj instanceof ServerResponseStatus) {
                return containsValue((ServerResponseStatus) obj);
            }
            return false;
        }

        @Override // java.util.Map
        public final /* bridge */ Set<Map.Entry<String, ServerResponseStatus>> entrySet() {
            return getEntries();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Map
        public final /* bridge */ ServerResponseStatus get(Object obj) {
            if (obj instanceof String) {
                return get((String) obj);
            }
            return null;
        }

        @Override // java.util.Map
        public final /* bridge */ /* synthetic */ ServerResponseStatus get(Object obj) {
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
        public final /* bridge */ Collection<ServerResponseStatus> values() {
            return getValues();
        }
    }

    /* compiled from: ServerResponseStatus.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0004¨\u0006\b"}, d2 = {"Lcom/softlabs/core/domain/enums/ServerResponseStatus$Companion;", "", "()V", "findById", "Lcom/softlabs/core/domain/enums/ServerResponseStatus;", "key", "", "default", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ ServerResponseStatus findById$default(Companion companion, String str, ServerResponseStatus serverResponseStatus, int i, Object obj) {
            if ((i & 2) != 0) {
                serverResponseStatus = ServerResponseStatus.UNKNOWN;
            }
            return companion.findById(str, serverResponseStatus);
        }

        public final ServerResponseStatus findById(String key, ServerResponseStatus serverResponseStatus) {
            ServerResponseStatus serverResponseStatus2;
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(serverResponseStatus, "default");
            ServerResponseStatus[] values = ServerResponseStatus.values();
            int length = values.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    serverResponseStatus2 = null;
                    break;
                }
                serverResponseStatus2 = values[i];
                if (Intrinsics.areEqual(serverResponseStatus2.getKey(), key)) {
                    break;
                }
                i++;
            }
            return serverResponseStatus2 == null ? serverResponseStatus : serverResponseStatus2;
        }
    }
}
