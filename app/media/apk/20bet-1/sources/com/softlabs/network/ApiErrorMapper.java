package com.softlabs.network;

import com.google.gson.Gson;
import com.softlabs.core.mapper.Mapper;
import com.softlabs.network.model.error.ApiError;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ApiErrorMapper.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/softlabs/network/ApiErrorMapper;", "Lcom/softlabs/core/mapper/Mapper;", "", "Lcom/softlabs/network/model/error/ApiError;", "gson", "Lcom/google/gson/Gson;", "(Lcom/google/gson/Gson;)V", "map", "from", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ApiErrorMapper implements Mapper<String, ApiError> {
    private final Gson gson;

    public ApiErrorMapper(Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.gson = gson;
    }

    @Override // com.softlabs.core.mapper.Mapper
    public ApiError map(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        try {
            return (ApiError) this.gson.fromJson(from, (Class<Object>) ApiError.class);
        } catch (Exception unused) {
            return null;
        }
    }
}
