package org.koin.core.parameter;

import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.koin.core.error.DefinitionParameterException;
import org.koin.core.error.NoParameterFoundException;
import org.koin.core.module.KoinDslMarker;
import org.koin.ext.KClassExtKt;
/* compiled from: ParametersHolder.kt */
@KoinDslMarker
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0017\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0001J\u0016\u0010\u0015\u001a\u0002H\u0016\"\u0006\b\u0000\u0010\u0016\u0018\u0001H\u0086\n¢\u0006\u0002\u0010\u0017J\u0016\u0010\u0018\u001a\u0002H\u0016\"\u0006\b\u0000\u0010\u0016\u0018\u0001H\u0086\n¢\u0006\u0002\u0010\u0017J\u0016\u0010\u0019\u001a\u0002H\u0016\"\u0006\b\u0000\u0010\u0016\u0018\u0001H\u0086\n¢\u0006\u0002\u0010\u0017J\u0016\u0010\u001a\u001a\u0002H\u0016\"\u0006\b\u0000\u0010\u0016\u0018\u0001H\u0086\n¢\u0006\u0002\u0010\u0017J\u0016\u0010\u001b\u001a\u0002H\u0016\"\u0006\b\u0000\u0010\u0016\u0018\u0001H\u0086\n¢\u0006\u0002\u0010\u0017J'\u0010\u001c\u001a\u0002H\u0016\"\u0004\b\u0000\u0010\u00162\u0006\u0010\u001d\u001a\u00020\n2\n\u0010\u001e\u001a\u0006\u0012\u0002\b\u00030\u001fH\u0016¢\u0006\u0002\u0010 J\u001a\u0010!\u001a\u0002H\u0016\"\n\b\u0000\u0010\u0016\u0018\u0001*\u00020\u0001H\u0086\b¢\u0006\u0002\u0010\u0017J\u001c\u0010!\u001a\u0002H\u0016\"\u0004\b\u0000\u0010\u00162\u0006\u0010\u001d\u001a\u00020\nH\u0086\u0002¢\u0006\u0002\u0010\"J\u0018\u0010#\u001a\u0004\u0018\u0001H\u0016\"\u0006\b\u0000\u0010\u0016\u0018\u0001H\u0086\b¢\u0006\u0002\u0010\u0017J!\u0010#\u001a\u0004\u0018\u0001H\u0016\"\u0004\b\u0000\u0010\u00162\n\u0010\u001e\u001a\u0006\u0012\u0002\b\u00030\u001fH\u0016¢\u0006\u0002\u0010$J\b\u0010%\u001a\u00020&H\u0001J\u0016\u0010'\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0001J\u0006\u0010(\u001a\u00020)J\u0006\u0010*\u001a\u00020)J\b\u0010+\u001a\u00020&H\u0001J!\u0010,\u001a\u00020&\"\u0004\b\u0000\u0010\u00162\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010-\u001a\u0002H\u0016¢\u0006\u0002\u0010.J\u0006\u0010/\u001a\u00020\nJ\b\u00100\u001a\u000201H\u0016R$\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00038\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0019\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\b¨\u00062"}, d2 = {"Lorg/koin/core/parameter/ParametersHolder;", "", "_values", "", "(Ljava/util/List;)V", "get_values$annotations", "()V", "get_values", "()Ljava/util/List;", FirebaseAnalytics.Param.INDEX, "", "getIndex", "()Ljava/lang/Integer;", "setIndex", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "values", "", "getValues", "add", "value", "component1", ExifInterface.GPS_DIRECTION_TRUE, "()Ljava/lang/Object;", "component2", "component3", "component4", "component5", "elementAt", "i", "clazz", "Lkotlin/reflect/KClass;", "(ILkotlin/reflect/KClass;)Ljava/lang/Object;", "get", "(I)Ljava/lang/Object;", "getOrNull", "(Lkotlin/reflect/KClass;)Ljava/lang/Object;", "increaseIndex", "", "insert", "isEmpty", "", "isNotEmpty", "restoreIndex", "set", "t", "(ILjava/lang/Object;)V", "size", "toString", "", "koin-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public class ParametersHolder {
    private final List<Object> _values;
    private Integer index;

    public ParametersHolder() {
        this(null, 1, null);
    }

    public static /* synthetic */ void get_values$annotations() {
    }

    public ParametersHolder(List<Object> _values) {
        Intrinsics.checkNotNullParameter(_values, "_values");
        this._values = _values;
    }

    public /* synthetic */ ParametersHolder(ArrayList arrayList, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new ArrayList() : arrayList);
    }

    public final List<Object> get_values() {
        return this._values;
    }

    public final List<Object> getValues() {
        return this._values;
    }

    public <T> T elementAt(int i, KClass<?> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (this._values.size() > i) {
            return (T) this._values.get(i);
        }
        throw new NoParameterFoundException("Can't get injected parameter #" + i + " from " + this + " for type '" + KClassExtKt.getFullName(clazz) + '\'');
    }

    public final /* synthetic */ <T> T component1() {
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        return (T) elementAt(0, Reflection.getOrCreateKotlinClass(Object.class));
    }

    public final /* synthetic */ <T> T component2() {
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        return (T) elementAt(1, Reflection.getOrCreateKotlinClass(Object.class));
    }

    public final /* synthetic */ <T> T component3() {
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        return (T) elementAt(2, Reflection.getOrCreateKotlinClass(Object.class));
    }

    public final /* synthetic */ <T> T component4() {
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        return (T) elementAt(3, Reflection.getOrCreateKotlinClass(Object.class));
    }

    public final /* synthetic */ <T> T component5() {
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        return (T) elementAt(4, Reflection.getOrCreateKotlinClass(Object.class));
    }

    public final Integer getIndex() {
        return this.index;
    }

    public final void setIndex(Integer num) {
        this.index = num;
    }

    public final <T> T get(int i) {
        return (T) this._values.get(i);
    }

    public final <T> void set(int i, T t) {
        List<Object> list = this._values;
        Intrinsics.checkNotNull(t, "null cannot be cast to non-null type kotlin.Any");
        list.set(i, t);
    }

    public final int size() {
        return this._values.size();
    }

    public final boolean isEmpty() {
        return size() == 0;
    }

    public final boolean isNotEmpty() {
        return !isEmpty();
    }

    public final ParametersHolder insert(int i, Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._values.add(i, value);
        return this;
    }

    public final ParametersHolder add(Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._values.add(value);
        return this;
    }

    public final /* synthetic */ <T> T get() {
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        T t = (T) getOrNull(Reflection.getOrCreateKotlinClass(Object.class));
        if (t != null) {
            return t;
        }
        StringBuilder sb = new StringBuilder("No value found for type '");
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        sb.append(KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(Object.class)));
        sb.append('\'');
        throw new DefinitionParameterException(sb.toString());
    }

    public <T> T getOrNull(KClass<?> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        T t = null;
        if (!this._values.isEmpty()) {
            increaseIndex();
            List<Object> list = this._values;
            Integer num = this.index;
            Intrinsics.checkNotNull(num);
            Object obj = list.get(num.intValue());
            if (obj != null && clazz.isInstance(obj)) {
                t = obj;
            }
            if (t == null) {
                restoreIndex();
            }
        }
        return t;
    }

    public final void increaseIndex() {
        int intValue;
        Integer num = this.index;
        if (num == null) {
            intValue = 0;
        } else {
            intValue = num.intValue() < CollectionsKt.getLastIndex(this._values) ? num.intValue() + 1 : CollectionsKt.getLastIndex(this._values);
        }
        this.index = Integer.valueOf(intValue);
    }

    public final void restoreIndex() {
        int intValue;
        int i;
        Integer num = this.index;
        Integer num2 = null;
        if (num != null && (intValue = num.intValue()) != 0) {
            if (intValue > 0) {
                i = Integer.valueOf(intValue - 1);
            } else {
                i = 0;
            }
            num2 = i;
        }
        this.index = num2;
    }

    public final /* synthetic */ <T> T getOrNull() {
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        return (T) getOrNull(Reflection.getOrCreateKotlinClass(Object.class));
    }

    public String toString() {
        return "DefinitionParameters" + CollectionsKt.toList(this._values);
    }
}
