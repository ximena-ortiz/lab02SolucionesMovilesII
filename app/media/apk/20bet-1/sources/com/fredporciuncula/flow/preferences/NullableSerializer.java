package com.fredporciuncula.flow.preferences;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
/* compiled from: Serializers.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0019\u0010\u0003\u001a\u0004\u0018\u00018\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0002\u0010\u0006J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"Lcom/fredporciuncula/flow/preferences/NullableSerializer;", ExifInterface.GPS_DIRECTION_TRUE, "", "deserialize", "serialized", "", "(Ljava/lang/String;)Ljava/lang/Object;", "serialize", "value", "(Ljava/lang/Object;)Ljava/lang/String;", "flow-preferences_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface NullableSerializer<T> {
    T deserialize(String str);

    String serialize(T t);
}
