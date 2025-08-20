package com.fredporciuncula.flow.preferences;

import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
/* compiled from: MappedPreferences.kt */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\u001aJ\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0003\"\u0004\b\u0001\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00030\u00012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u0002H\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0005\u001aS\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0003\"\u0004\b\u0001\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00030\u00012*\u0010\b\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u0002H\u00020\n0\t\"\u000e\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u0002H\u00020\n¢\u0006\u0002\u0010\u000b\u001a6\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0003\"\u0004\b\u0001\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00030\u00012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u0002H\u00020\f¨\u0006\r"}, d2 = {"map", "Lcom/fredporciuncula/flow/preferences/Preference;", "R", ExifInterface.GPS_DIRECTION_TRUE, "mapper", "Lkotlin/Function1;", "reverse", "mapToEntries", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "Lkotlin/Pair;", "(Lcom/fredporciuncula/flow/preferences/Preference;[Lkotlin/Pair;)Lcom/fredporciuncula/flow/preferences/Preference;", "", "flow-preferences_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class MappedPreferencesKt {
    public static final <T, R> Preference<R> map(Preference<T> preference, Function1<? super T, ? extends R> mapper, Function1<? super R, ? extends T> reverse) {
        Intrinsics.checkNotNullParameter(preference, "<this>");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        Intrinsics.checkNotNullParameter(reverse, "reverse");
        return new MappedPreference(preference, mapper, reverse);
    }

    public static final <T, R> Preference<R> mapToEntries(final Preference<T> preference, final Map<T, ? extends R> entries) {
        Intrinsics.checkNotNullParameter(preference, "<this>");
        Intrinsics.checkNotNullParameter(entries, "entries");
        return map(preference, new Function1<T, R>() { // from class: com.fredporciuncula.flow.preferences.MappedPreferencesKt$mapToEntries$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final R invoke(T t) {
                R r = entries.get(t);
                if (r == null && (r = entries.get(preference.getDefaultValue())) == null) {
                    throw new IllegalArgumentException("No such value '" + t + "' in entries");
                }
                return r;
            }
        }, new Function1<R, T>() { // from class: com.fredporciuncula.flow.preferences.MappedPreferencesKt$mapToEntries$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final T invoke(R r) {
                Set<Map.Entry<T, R>> entrySet = entries.entrySet();
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(entrySet, 10)), 16));
                Iterator<T> it = entrySet.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Pair pair = TuplesKt.to(entry.getValue(), entry.getKey());
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                }
                T t = (T) linkedHashMap.get(r);
                if (t != null) {
                    return t;
                }
                throw new IllegalArgumentException("No such key '" + r + "' in entries");
            }
        });
    }

    public static final <T, R> Preference<R> mapToEntries(Preference<T> preference, Pair<? extends T, ? extends R>... entries) {
        Intrinsics.checkNotNullParameter(preference, "<this>");
        Intrinsics.checkNotNullParameter(entries, "entries");
        if (!(!(entries.length == 0))) {
            throw new IllegalArgumentException("Should be passed at least 1 argument!".toString());
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(entries.length), 16));
        for (Pair<? extends T, ? extends R> pair : entries) {
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return mapToEntries(preference, linkedHashMap);
    }
}
