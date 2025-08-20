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
/* compiled from: CheckPinCodeState.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\f\rB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\u000e"}, d2 = {"Lcom/softlabs/core/domain/enums/CheckPinCodeState;", "", "id", "", "(Ljava/lang/String;II)V", "getId", "()I", "SUCCESS", "ERROR", "PIN_CODE_INCORRECT", "PIN_CODE_DELETED", "UNKNOWN", "Companion", "IdMap", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class CheckPinCodeState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CheckPinCodeState[] $VALUES;
    public static final Companion Companion;
    private final int id;
    public static final CheckPinCodeState SUCCESS = new CheckPinCodeState("SUCCESS", 0, 0);
    public static final CheckPinCodeState ERROR = new CheckPinCodeState("ERROR", 1, 1);
    public static final CheckPinCodeState PIN_CODE_INCORRECT = new CheckPinCodeState("PIN_CODE_INCORRECT", 2, 2);
    public static final CheckPinCodeState PIN_CODE_DELETED = new CheckPinCodeState("PIN_CODE_DELETED", 3, 3);
    public static final CheckPinCodeState UNKNOWN = new CheckPinCodeState("UNKNOWN", 4, -1);

    private static final /* synthetic */ CheckPinCodeState[] $values() {
        return new CheckPinCodeState[]{SUCCESS, ERROR, PIN_CODE_INCORRECT, PIN_CODE_DELETED, UNKNOWN};
    }

    public static EnumEntries<CheckPinCodeState> getEntries() {
        return $ENTRIES;
    }

    public static CheckPinCodeState valueOf(String str) {
        return (CheckPinCodeState) Enum.valueOf(CheckPinCodeState.class, str);
    }

    public static CheckPinCodeState[] values() {
        return (CheckPinCodeState[]) $VALUES.clone();
    }

    private CheckPinCodeState(String str, int i, int i2) {
        this.id = i2;
    }

    public final int getId() {
        return this.id;
    }

    static {
        CheckPinCodeState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        Companion = new Companion(null);
    }

    /* compiled from: CheckPinCodeState.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010&\n\u0002\b\b\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0004J\u0011\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0002H\u0096\u0001J\u0011\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0003H\u0096\u0001J\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0015\u001a\u00020\u0002H\u0096\u0003J\t\u0010\u0019\u001a\u00020\u0014H\u0096\u0001R$\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00070\u0006X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0018\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0012\u0010\f\u001a\u00020\u0002X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001a"}, d2 = {"Lcom/softlabs/core/domain/enums/CheckPinCodeState$IdMap;", "", "", "Lcom/softlabs/core/domain/enums/CheckPinCodeState;", "()V", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "", "getEntries", "()Ljava/util/Set;", "keys", "getKeys", "size", "getSize", "()I", "values", "", "getValues", "()Ljava/util/Collection;", "containsKey", "", "key", "containsValue", "value", "get", "isEmpty", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class IdMap implements Map<Integer, CheckPinCodeState>, KMappedMarker {
        public static final IdMap INSTANCE = new IdMap();
        private final /* synthetic */ Map<Integer, CheckPinCodeState> $$delegate_0;

        @Override // java.util.Map
        public void clear() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: compute  reason: avoid collision after fix types in other method */
        public CheckPinCodeState compute2(Integer num, BiFunction<? super Integer, ? super CheckPinCodeState, ? extends CheckPinCodeState> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ CheckPinCodeState compute(Integer num, BiFunction<? super Integer, ? super CheckPinCodeState, ? extends CheckPinCodeState> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: computeIfAbsent  reason: avoid collision after fix types in other method */
        public CheckPinCodeState computeIfAbsent2(Integer num, Function<? super Integer, ? extends CheckPinCodeState> function) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ CheckPinCodeState computeIfAbsent(Integer num, Function<? super Integer, ? extends CheckPinCodeState> function) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: computeIfPresent  reason: avoid collision after fix types in other method */
        public CheckPinCodeState computeIfPresent2(Integer num, BiFunction<? super Integer, ? super CheckPinCodeState, ? extends CheckPinCodeState> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ CheckPinCodeState computeIfPresent(Integer num, BiFunction<? super Integer, ? super CheckPinCodeState, ? extends CheckPinCodeState> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public boolean containsKey(int i) {
            return this.$$delegate_0.containsKey(Integer.valueOf(i));
        }

        public boolean containsValue(CheckPinCodeState value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return this.$$delegate_0.containsValue(value);
        }

        public CheckPinCodeState get(int i) {
            return this.$$delegate_0.get(Integer.valueOf(i));
        }

        public Set<Map.Entry<Integer, CheckPinCodeState>> getEntries() {
            return this.$$delegate_0.entrySet();
        }

        public Set<Integer> getKeys() {
            return this.$$delegate_0.keySet();
        }

        public int getSize() {
            return this.$$delegate_0.size();
        }

        public Collection<CheckPinCodeState> getValues() {
            return this.$$delegate_0.values();
        }

        @Override // java.util.Map
        public boolean isEmpty() {
            return this.$$delegate_0.isEmpty();
        }

        /* renamed from: merge  reason: avoid collision after fix types in other method */
        public CheckPinCodeState merge2(Integer num, CheckPinCodeState checkPinCodeState, BiFunction<? super CheckPinCodeState, ? super CheckPinCodeState, ? extends CheckPinCodeState> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ CheckPinCodeState merge(Integer num, CheckPinCodeState checkPinCodeState, BiFunction<? super CheckPinCodeState, ? super CheckPinCodeState, ? extends CheckPinCodeState> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public CheckPinCodeState put(int i, CheckPinCodeState checkPinCodeState) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ CheckPinCodeState put(Integer num, CheckPinCodeState checkPinCodeState) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public void putAll(Map<? extends Integer, ? extends CheckPinCodeState> map) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: putIfAbsent  reason: avoid collision after fix types in other method */
        public CheckPinCodeState putIfAbsent2(Integer num, CheckPinCodeState checkPinCodeState) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ CheckPinCodeState putIfAbsent(Integer num, CheckPinCodeState checkPinCodeState) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Map
        public CheckPinCodeState remove(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public boolean remove(Object obj, Object obj2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: replace  reason: avoid collision after fix types in other method */
        public CheckPinCodeState replace2(Integer num, CheckPinCodeState checkPinCodeState) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ CheckPinCodeState replace(Integer num, CheckPinCodeState checkPinCodeState) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* renamed from: replace  reason: avoid collision after fix types in other method */
        public boolean replace2(Integer num, CheckPinCodeState checkPinCodeState, CheckPinCodeState checkPinCodeState2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public /* bridge */ /* synthetic */ boolean replace(Integer num, CheckPinCodeState checkPinCodeState, CheckPinCodeState checkPinCodeState2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Map
        public void replaceAll(BiFunction<? super Integer, ? super CheckPinCodeState, ? extends CheckPinCodeState> biFunction) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        private IdMap() {
            CheckPinCodeState[] values = CheckPinCodeState.values();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(values.length), 16));
            for (CheckPinCodeState checkPinCodeState : values) {
                linkedHashMap.put(Integer.valueOf(checkPinCodeState.getId()), checkPinCodeState);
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
            if (obj instanceof CheckPinCodeState) {
                return containsValue((CheckPinCodeState) obj);
            }
            return false;
        }

        @Override // java.util.Map
        public final /* bridge */ Set<Map.Entry<Integer, CheckPinCodeState>> entrySet() {
            return getEntries();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Map
        public final /* bridge */ CheckPinCodeState get(Object obj) {
            if (obj instanceof Integer) {
                return get(((Number) obj).intValue());
            }
            return null;
        }

        @Override // java.util.Map
        public final /* bridge */ /* synthetic */ CheckPinCodeState get(Object obj) {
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
        public final /* bridge */ Collection<CheckPinCodeState> values() {
            return getValues();
        }
    }

    /* compiled from: CheckPinCodeState.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0004¨\u0006\b"}, d2 = {"Lcom/softlabs/core/domain/enums/CheckPinCodeState$Companion;", "", "()V", "findById", "Lcom/softlabs/core/domain/enums/CheckPinCodeState;", "id", "", "default", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ CheckPinCodeState findById$default(Companion companion, int i, CheckPinCodeState checkPinCodeState, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                checkPinCodeState = CheckPinCodeState.UNKNOWN;
            }
            return companion.findById(i, checkPinCodeState);
        }

        public final CheckPinCodeState findById(int i, CheckPinCodeState checkPinCodeState) {
            CheckPinCodeState checkPinCodeState2;
            Intrinsics.checkNotNullParameter(checkPinCodeState, "default");
            CheckPinCodeState[] values = CheckPinCodeState.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    checkPinCodeState2 = null;
                    break;
                }
                checkPinCodeState2 = values[i2];
                if (checkPinCodeState2.getId() == i) {
                    break;
                }
                i2++;
            }
            return checkPinCodeState2 == null ? checkPinCodeState : checkPinCodeState2;
        }
    }
}
