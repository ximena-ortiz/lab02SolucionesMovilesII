package com.softlabs.network.model.response.configurations;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ConfigRegistration.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/softlabs/network/model/response/configurations/Default;", "", "type", "", FirebaseAnalytics.Param.INDEX, "", "(Ljava/lang/String;I)V", "getIndex", "()I", "getType", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class Default {
    private final int index;
    private final String type;

    public static /* synthetic */ Default copy$default(Default r0, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = r0.type;
        }
        if ((i2 & 2) != 0) {
            i = r0.index;
        }
        return r0.copy(str, i);
    }

    public final String component1() {
        return this.type;
    }

    public final int component2() {
        return this.index;
    }

    public final Default copy(String type, int i) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new Default(type, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Default) {
            Default r5 = (Default) obj;
            return Intrinsics.areEqual(this.type, r5.type) && this.index == r5.index;
        }
        return false;
    }

    public int hashCode() {
        return (this.type.hashCode() * 31) + this.index;
    }

    public String toString() {
        String str = this.type;
        int i = this.index;
        return "Default(type=" + str + ", index=" + i + ")";
    }

    public Default(String type, int i) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.index = i;
    }

    public final String getType() {
        return this.type;
    }

    public final int getIndex() {
        return this.index;
    }
}
