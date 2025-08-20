package com.softlabs.network.model.error;

import com.google.gson.annotations.SerializedName;
import com.softlabs.core.domain.enums.ServerResponseStatus;
import io.sentry.Session;
import io.sentry.protocol.Message;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ApiError.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0095\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012&\u0010\u0006\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u0001`\t\u0012\u0006\u0010\n\u001a\u00020\b\u0012N\u0010\u000b\u001aJ\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007\u0018\u00010\u0007j,\u0012\u0004\u0012\u00020\b\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b`\t\u0018\u0001`\t¢\u0006\u0002\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J)\u0010\u0018\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u0001`\tHÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003JQ\u0010\u001a\u001aJ\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007\u0018\u00010\u0007j,\u0012\u0004\u0012\u00020\b\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b`\t\u0018\u0001`\tHÆ\u0003J£\u0001\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052(\b\u0002\u0010\u0006\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u0001`\t2\b\b\u0002\u0010\n\u001a\u00020\b2P\b\u0002\u0010\u000b\u001aJ\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007\u0018\u00010\u0007j,\u0012\u0004\u0012\u00020\b\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b`\t\u0018\u0001`\tHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001J\t\u0010 \u001a\u00020\bHÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR6\u0010\u0006\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u0001`\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\n\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R^\u0010\u000b\u001aJ\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007\u0018\u00010\u0007j,\u0012\u0004\u0012\u00020\b\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b`\t\u0018\u0001`\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/softlabs/network/model/error/ApiError;", "", "status", "Lcom/softlabs/core/domain/enums/ServerResponseStatus;", "code", "", Session.JsonKeys.ERRORS, "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "message", Message.JsonKeys.PARAMS, "(Lcom/softlabs/core/domain/enums/ServerResponseStatus;ILjava/util/HashMap;Ljava/lang/String;Ljava/util/HashMap;)V", "getCode", "()I", "getErrors", "()Ljava/util/HashMap;", "getMessage", "()Ljava/lang/String;", "getParams", "getStatus", "()Lcom/softlabs/core/domain/enums/ServerResponseStatus;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ApiError {
    @SerializedName("code")
    private final int code;
    @SerializedName("data")
    private final HashMap<String, String> errors;
    @SerializedName("message")
    private final String message;
    @SerializedName(Message.JsonKeys.PARAMS)
    private final HashMap<String, HashMap<String, String>> params;
    @SerializedName("status")
    private final ServerResponseStatus status;

    public static /* synthetic */ ApiError copy$default(ApiError apiError, ServerResponseStatus serverResponseStatus, int i, HashMap hashMap, String str, HashMap hashMap2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            serverResponseStatus = apiError.status;
        }
        if ((i2 & 2) != 0) {
            i = apiError.code;
        }
        int i3 = i;
        HashMap<String, String> hashMap3 = hashMap;
        if ((i2 & 4) != 0) {
            hashMap3 = apiError.errors;
        }
        HashMap hashMap4 = hashMap3;
        if ((i2 & 8) != 0) {
            str = apiError.message;
        }
        String str2 = str;
        HashMap<String, HashMap<String, String>> hashMap5 = hashMap2;
        if ((i2 & 16) != 0) {
            hashMap5 = apiError.params;
        }
        return apiError.copy(serverResponseStatus, i3, hashMap4, str2, hashMap5);
    }

    public final ServerResponseStatus component1() {
        return this.status;
    }

    public final int component2() {
        return this.code;
    }

    public final HashMap<String, String> component3() {
        return this.errors;
    }

    public final String component4() {
        return this.message;
    }

    public final HashMap<String, HashMap<String, String>> component5() {
        return this.params;
    }

    public final ApiError copy(ServerResponseStatus status, int i, HashMap<String, String> hashMap, String message, HashMap<String, HashMap<String, String>> hashMap2) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(message, "message");
        return new ApiError(status, i, hashMap, message, hashMap2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ApiError) {
            ApiError apiError = (ApiError) obj;
            return this.status == apiError.status && this.code == apiError.code && Intrinsics.areEqual(this.errors, apiError.errors) && Intrinsics.areEqual(this.message, apiError.message) && Intrinsics.areEqual(this.params, apiError.params);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((this.status.hashCode() * 31) + this.code) * 31;
        HashMap<String, String> hashMap = this.errors;
        int hashCode2 = (((hashCode + (hashMap == null ? 0 : hashMap.hashCode())) * 31) + this.message.hashCode()) * 31;
        HashMap<String, HashMap<String, String>> hashMap2 = this.params;
        return hashCode2 + (hashMap2 != null ? hashMap2.hashCode() : 0);
    }

    public String toString() {
        ServerResponseStatus serverResponseStatus = this.status;
        int i = this.code;
        HashMap<String, String> hashMap = this.errors;
        String str = this.message;
        HashMap<String, HashMap<String, String>> hashMap2 = this.params;
        return "ApiError(status=" + serverResponseStatus + ", code=" + i + ", errors=" + hashMap + ", message=" + str + ", params=" + hashMap2 + ")";
    }

    public ApiError(ServerResponseStatus status, int i, HashMap<String, String> hashMap, String message, HashMap<String, HashMap<String, String>> hashMap2) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(message, "message");
        this.status = status;
        this.code = i;
        this.errors = hashMap;
        this.message = message;
        this.params = hashMap2;
    }

    public final ServerResponseStatus getStatus() {
        return this.status;
    }

    public final int getCode() {
        return this.code;
    }

    public final HashMap<String, String> getErrors() {
        return this.errors;
    }

    public final String getMessage() {
        return this.message;
    }

    public final HashMap<String, HashMap<String, String>> getParams() {
        return this.params;
    }
}
