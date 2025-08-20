package com.softlabs.bet20.architecture.core.network;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: DefaultResponse.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/softlabs/bet20/architecture/core/network/DefaultResponse;", "", "status", "", "code", "", "messages", "", "message", "(Ljava/lang/String;ILjava/util/List;Ljava/lang/String;)V", "getCode", "()I", "getMessage", "()Ljava/lang/String;", "getMessages", "()Ljava/util/List;", "getStatus", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class DefaultResponse {
    public static final int $stable = 8;
    private final int code;
    private final String message;
    private final List<String> messages;
    private final String status;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DefaultResponse copy$default(DefaultResponse defaultResponse, String str, int i, List list, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = defaultResponse.status;
        }
        if ((i2 & 2) != 0) {
            i = defaultResponse.code;
        }
        if ((i2 & 4) != 0) {
            list = defaultResponse.messages;
        }
        if ((i2 & 8) != 0) {
            str2 = defaultResponse.message;
        }
        return defaultResponse.copy(str, i, list, str2);
    }

    public final String component1() {
        return this.status;
    }

    public final int component2() {
        return this.code;
    }

    public final List<String> component3() {
        return this.messages;
    }

    public final String component4() {
        return this.message;
    }

    public final DefaultResponse copy(String status, int i, List<String> list, String str) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new DefaultResponse(status, i, list, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DefaultResponse) {
            DefaultResponse defaultResponse = (DefaultResponse) obj;
            return Intrinsics.areEqual(this.status, defaultResponse.status) && this.code == defaultResponse.code && Intrinsics.areEqual(this.messages, defaultResponse.messages) && Intrinsics.areEqual(this.message, defaultResponse.message);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((this.status.hashCode() * 31) + this.code) * 31;
        List<String> list = this.messages;
        int hashCode2 = (hashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.message;
        return hashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        String str = this.status;
        int i = this.code;
        List<String> list = this.messages;
        String str2 = this.message;
        return "DefaultResponse(status=" + str + ", code=" + i + ", messages=" + list + ", message=" + str2 + ")";
    }

    public DefaultResponse(String status, int i, List<String> list, String str) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.status = status;
        this.code = i;
        this.messages = list;
        this.message = str;
    }

    public /* synthetic */ DefaultResponse(String str, int i, List list, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, list, (i2 & 8) != 0 ? null : str2);
    }

    public final String getStatus() {
        return this.status;
    }

    public final int getCode() {
        return this.code;
    }

    public final List<String> getMessages() {
        return this.messages;
    }

    public final String getMessage() {
        return this.message;
    }
}
