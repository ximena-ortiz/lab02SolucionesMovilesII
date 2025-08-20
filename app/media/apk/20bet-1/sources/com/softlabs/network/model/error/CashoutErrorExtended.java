package com.softlabs.network.model.error;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CashoutErrorExtended.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J>\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/softlabs/network/model/error/CashoutErrorExtended;", "", "status", "", "code", "", "message", "data", "Lcom/softlabs/network/model/error/CashoutErrorExtendedData;", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lcom/softlabs/network/model/error/CashoutErrorExtendedData;)V", "getCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getData", "()Lcom/softlabs/network/model/error/CashoutErrorExtendedData;", "getMessage", "()Ljava/lang/String;", "getStatus", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lcom/softlabs/network/model/error/CashoutErrorExtendedData;)Lcom/softlabs/network/model/error/CashoutErrorExtended;", "equals", "", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class CashoutErrorExtended {
    private final Integer code;
    private final CashoutErrorExtendedData data;
    private final String message;
    private final String status;

    public static /* synthetic */ CashoutErrorExtended copy$default(CashoutErrorExtended cashoutErrorExtended, String str, Integer num, String str2, CashoutErrorExtendedData cashoutErrorExtendedData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cashoutErrorExtended.status;
        }
        if ((i & 2) != 0) {
            num = cashoutErrorExtended.code;
        }
        if ((i & 4) != 0) {
            str2 = cashoutErrorExtended.message;
        }
        if ((i & 8) != 0) {
            cashoutErrorExtendedData = cashoutErrorExtended.data;
        }
        return cashoutErrorExtended.copy(str, num, str2, cashoutErrorExtendedData);
    }

    public final String component1() {
        return this.status;
    }

    public final Integer component2() {
        return this.code;
    }

    public final String component3() {
        return this.message;
    }

    public final CashoutErrorExtendedData component4() {
        return this.data;
    }

    public final CashoutErrorExtended copy(String str, Integer num, String str2, CashoutErrorExtendedData cashoutErrorExtendedData) {
        return new CashoutErrorExtended(str, num, str2, cashoutErrorExtendedData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CashoutErrorExtended) {
            CashoutErrorExtended cashoutErrorExtended = (CashoutErrorExtended) obj;
            return Intrinsics.areEqual(this.status, cashoutErrorExtended.status) && Intrinsics.areEqual(this.code, cashoutErrorExtended.code) && Intrinsics.areEqual(this.message, cashoutErrorExtended.message) && Intrinsics.areEqual(this.data, cashoutErrorExtended.data);
        }
        return false;
    }

    public int hashCode() {
        String str = this.status;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.code;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.message;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        CashoutErrorExtendedData cashoutErrorExtendedData = this.data;
        return hashCode3 + (cashoutErrorExtendedData != null ? cashoutErrorExtendedData.hashCode() : 0);
    }

    public String toString() {
        String str = this.status;
        Integer num = this.code;
        String str2 = this.message;
        CashoutErrorExtendedData cashoutErrorExtendedData = this.data;
        return "CashoutErrorExtended(status=" + str + ", code=" + num + ", message=" + str2 + ", data=" + cashoutErrorExtendedData + ")";
    }

    public CashoutErrorExtended(String str, Integer num, String str2, CashoutErrorExtendedData cashoutErrorExtendedData) {
        this.status = str;
        this.code = num;
        this.message = str2;
        this.data = cashoutErrorExtendedData;
    }

    public final String getStatus() {
        return this.status;
    }

    public final Integer getCode() {
        return this.code;
    }

    public final String getMessage() {
        return this.message;
    }

    public final CashoutErrorExtendedData getData() {
        return this.data;
    }
}
