package com.fredporciuncula.flow.preferences;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
/* compiled from: Preference.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH&J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\rH&J\u0018\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H&J\b\u0010\u0011\u001a\u00020\u0012H&J\u0011\u0010\u0013\u001a\u00020\u0010H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0014J\r\u0010\u0015\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0005J\b\u0010\u0016\u001a\u00020\u0010H&J\b\u0010\u0017\u001a\u00020\u0010H&J\u0015\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u001aJ\u0019\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00028\u0000H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u001cR\u0012\u0010\u0003\u001a\u00028\u0000X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001d"}, d2 = {"Lcom/fredporciuncula/flow/preferences/Preference;", ExifInterface.GPS_DIRECTION_TRUE, "", "defaultValue", "getDefaultValue", "()Ljava/lang/Object;", "key", "", "getKey", "()Ljava/lang/String;", "asCollector", "Lkotlinx/coroutines/flow/FlowCollector;", "asFlow", "Lkotlinx/coroutines/flow/Flow;", "asSyncCollector", "throwOnFailure", "", "delete", "", "deleteAndCommit", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "get", "isNotSet", "isSet", "set", "value", "(Ljava/lang/Object;)V", "setAndCommit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "flow-preferences_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface Preference<T> {
    FlowCollector<T> asCollector();

    Flow<T> asFlow();

    FlowCollector<T> asSyncCollector(boolean z);

    void delete();

    Object deleteAndCommit(Continuation<? super Boolean> continuation);

    T get();

    T getDefaultValue();

    String getKey();

    boolean isNotSet();

    boolean isSet();

    void set(T t);

    Object setAndCommit(T t, Continuation<? super Boolean> continuation);

    /* compiled from: Preference.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ FlowCollector asSyncCollector$default(Preference preference, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    z = false;
                }
                return preference.asSyncCollector(z);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: asSyncCollector");
        }
    }
}
