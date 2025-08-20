package com.softlabs.network.model.request.user;

import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: SaveRequestBody.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/softlabs/network/model/request/user/CountryRequestBody;", "", "id", "", "code", "", "name", "(JLjava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getId", "()J", "getName", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class CountryRequestBody {
    private final String code;
    private final long id;
    private final String name;

    public static /* synthetic */ CountryRequestBody copy$default(CountryRequestBody countryRequestBody, long j, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = countryRequestBody.id;
        }
        if ((i & 2) != 0) {
            str = countryRequestBody.code;
        }
        if ((i & 4) != 0) {
            str2 = countryRequestBody.name;
        }
        return countryRequestBody.copy(j, str, str2);
    }

    public final long component1() {
        return this.id;
    }

    public final String component2() {
        return this.code;
    }

    public final String component3() {
        return this.name;
    }

    public final CountryRequestBody copy(long j, String code, String name) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(name, "name");
        return new CountryRequestBody(j, code, name);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CountryRequestBody) {
            CountryRequestBody countryRequestBody = (CountryRequestBody) obj;
            return this.id == countryRequestBody.id && Intrinsics.areEqual(this.code, countryRequestBody.code) && Intrinsics.areEqual(this.name, countryRequestBody.name);
        }
        return false;
    }

    public int hashCode() {
        return (((EventListDomainData$$ExternalSyntheticBackport0.m(this.id) * 31) + this.code.hashCode()) * 31) + this.name.hashCode();
    }

    public String toString() {
        long j = this.id;
        String str = this.code;
        String str2 = this.name;
        return "CountryRequestBody(id=" + j + ", code=" + str + ", name=" + str2 + ")";
    }

    public CountryRequestBody(long j, String code, String name) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(name, "name");
        this.id = j;
        this.code = code;
        this.name = name;
    }

    public final long getId() {
        return this.id;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getName() {
        return this.name;
    }
}
