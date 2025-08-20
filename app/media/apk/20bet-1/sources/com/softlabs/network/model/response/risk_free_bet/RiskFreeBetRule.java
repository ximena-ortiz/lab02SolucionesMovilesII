package com.softlabs.network.model.response.risk_free_bet;

import androidx.exifinterface.media.ExifInterface;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.core.domain.enums.RiskFreeBetReturnType;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: RiskFreeBetItem.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B!\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00018\u0000\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0004HÆ\u0003J\u0010\u0010\u000f\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0004HÆ\u0003J6\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00018\u00002\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\b\u0010\u0016\u001a\u0004\u0018\u00010\u0004J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\t\u0010\u001c\u001a\u00020\u0004HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0015\u0010\u0005\u001a\u0004\u0018\u00018\u0000¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/softlabs/network/model/response/risk_free_bet/RiskFreeBetRule;", ExifInterface.GPS_DIRECTION_TRUE, "", GlobalKt.ARG_TITLE, "", "value", "type", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getType", "getValue", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;)Lcom/softlabs/network/model/response/risk_free_bet/RiskFreeBetRule;", "equals", "", "other", "getValueString", "hashCode", "", "timeStampToDate", "timestamp", "", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class RiskFreeBetRule<T> {
    private final String title;
    private final String type;
    private final T value;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RiskFreeBetRule copy$default(RiskFreeBetRule riskFreeBetRule, String str, Object obj, String str2, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = riskFreeBetRule.title;
        }
        if ((i & 2) != 0) {
            obj = riskFreeBetRule.value;
        }
        if ((i & 4) != 0) {
            str2 = riskFreeBetRule.type;
        }
        return riskFreeBetRule.copy(str, obj, str2);
    }

    public final String component1() {
        return this.title;
    }

    public final T component2() {
        return this.value;
    }

    public final String component3() {
        return this.type;
    }

    public final RiskFreeBetRule<T> copy(String title, T t, String str) {
        Intrinsics.checkNotNullParameter(title, "title");
        return new RiskFreeBetRule<>(title, t, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RiskFreeBetRule) {
            RiskFreeBetRule riskFreeBetRule = (RiskFreeBetRule) obj;
            return Intrinsics.areEqual(this.title, riskFreeBetRule.title) && Intrinsics.areEqual(this.value, riskFreeBetRule.value) && Intrinsics.areEqual(this.type, riskFreeBetRule.type);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = this.title.hashCode() * 31;
        T t = this.value;
        int hashCode2 = (hashCode + (t == null ? 0 : t.hashCode())) * 31;
        String str = this.type;
        return hashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        String str = this.title;
        T t = this.value;
        String str2 = this.type;
        return "RiskFreeBetRule(title=" + str + ", value=" + t + ", type=" + str2 + ")";
    }

    public RiskFreeBetRule(String title, T t, String str) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.title = title;
        this.value = t;
        this.type = str;
    }

    public final String getTitle() {
        return this.title;
    }

    public final T getValue() {
        return this.value;
    }

    public final String getType() {
        return this.type;
    }

    public final String getValueString() {
        T t = this.value;
        if (t instanceof String) {
            return (String) t;
        }
        if (t instanceof Boolean) {
            return String.valueOf(((Boolean) t).booleanValue());
        }
        if (t instanceof List) {
            return CollectionsKt.joinToString$default((Iterable) t, null, null, null, 0, null, null, 63, null);
        }
        if (t instanceof HashMap) {
            return ((HashMap) t).toString();
        }
        if (t instanceof RiskFreeBetReturnType) {
            return ((RiskFreeBetReturnType) t).toString();
        }
        if (t instanceof Long) {
            if (Intrinsics.areEqual(this.type, "timestamp")) {
                return timeStampToDate(((Number) this.value).longValue());
            }
            return String.valueOf(((Number) this.value).longValue());
        }
        return null;
    }

    private final String timeStampToDate(long j) {
        Date date = new Date(j * 1000);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd.MM.yy HH:mm", Locale.getDefault());
        simpleDateFormat.setTimeZone(TimeZone.getDefault());
        return simpleDateFormat.format(date);
    }
}
