package com.softlabs.preferences.domain;

import androidx.exifinterface.media.ExifInterface;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: Serializer.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J3\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\t0\b\"\u0006\b\u0000\u0010\t\u0018\u00012\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0086\bø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\u000e\u001a\u00020\u000b\"\u0006\b\u0000\u0010\t\u0018\u00012\u0006\u0010\u000f\u001a\u0002H\tH\u0086\b¢\u0006\u0002\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0011"}, d2 = {"Lcom/softlabs/preferences/domain/Serializer;", "", "gson", "Lcom/google/gson/Gson;", "(Lcom/google/gson/Gson;)V", "getGson", "()Lcom/google/gson/Gson;", "deserialize", "Lkotlin/Result;", ExifInterface.GPS_DIRECTION_TRUE, "serialized", "", "deserialize-IoAF18A", "(Ljava/lang/String;)Ljava/lang/Object;", "serialize", "value", "(Ljava/lang/Object;)Ljava/lang/String;", "preferences_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class Serializer {
    private final Gson gson;

    public Serializer(Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.gson = gson;
    }

    public final Gson getGson() {
        return this.gson;
    }

    public final /* synthetic */ <T> String serialize(T t) {
        String json = getGson().toJson(t);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    /* renamed from: deserialize-IoAF18A  reason: not valid java name */
    public final /* synthetic */ <T> Object m7206deserializeIoAF18A(String str) {
        try {
            Intrinsics.needClassReification();
            Object fromJson = getGson().fromJson(str, new TypeToken<T>() { // from class: com.softlabs.preferences.domain.Serializer$deserialize$type$1
            }.getType());
            Result.Companion companion = Result.Companion;
            return Result.m7703constructorimpl(fromJson);
        } catch (Exception e) {
            Result.Companion companion2 = Result.Companion;
            return Result.m7703constructorimpl(ResultKt.createFailure(e));
        }
    }
}
