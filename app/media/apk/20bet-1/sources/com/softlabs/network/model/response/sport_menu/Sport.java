package com.softlabs.network.model.response.sport_menu;

import com.google.gson.annotations.SerializedName;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: Sports.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J;\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0016\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/softlabs/network/model/response/sport_menu/Sport;", "", "id", "", "alias", "", "name", "providerName", "type", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAlias", "()Ljava/lang/String;", "getId", "()J", "getName", "getProviderName", "getType", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class Sport {
    @SerializedName("alias")
    private final String alias;
    @SerializedName("id")
    private final long id;
    @SerializedName("name")
    private final String name;
    @SerializedName("providerName")
    private final String providerName;
    @SerializedName("type")
    private final String type;

    public static /* synthetic */ Sport copy$default(Sport sport, long j, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            j = sport.id;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            str = sport.alias;
        }
        String str5 = str;
        if ((i & 4) != 0) {
            str2 = sport.name;
        }
        String str6 = str2;
        if ((i & 8) != 0) {
            str3 = sport.providerName;
        }
        String str7 = str3;
        if ((i & 16) != 0) {
            str4 = sport.type;
        }
        return sport.copy(j2, str5, str6, str7, str4);
    }

    public final long component1() {
        return this.id;
    }

    public final String component2() {
        return this.alias;
    }

    public final String component3() {
        return this.name;
    }

    public final String component4() {
        return this.providerName;
    }

    public final String component5() {
        return this.type;
    }

    public final Sport copy(long j, String alias, String name, String providerName, String type) {
        Intrinsics.checkNotNullParameter(alias, "alias");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(providerName, "providerName");
        Intrinsics.checkNotNullParameter(type, "type");
        return new Sport(j, alias, name, providerName, type);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Sport) {
            Sport sport = (Sport) obj;
            return this.id == sport.id && Intrinsics.areEqual(this.alias, sport.alias) && Intrinsics.areEqual(this.name, sport.name) && Intrinsics.areEqual(this.providerName, sport.providerName) && Intrinsics.areEqual(this.type, sport.type);
        }
        return false;
    }

    public int hashCode() {
        return (((((((EventListDomainData$$ExternalSyntheticBackport0.m(this.id) * 31) + this.alias.hashCode()) * 31) + this.name.hashCode()) * 31) + this.providerName.hashCode()) * 31) + this.type.hashCode();
    }

    public String toString() {
        long j = this.id;
        String str = this.alias;
        String str2 = this.name;
        String str3 = this.providerName;
        String str4 = this.type;
        return "Sport(id=" + j + ", alias=" + str + ", name=" + str2 + ", providerName=" + str3 + ", type=" + str4 + ")";
    }

    public Sport(long j, String alias, String name, String providerName, String type) {
        Intrinsics.checkNotNullParameter(alias, "alias");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(providerName, "providerName");
        Intrinsics.checkNotNullParameter(type, "type");
        this.id = j;
        this.alias = alias;
        this.name = name;
        this.providerName = providerName;
        this.type = type;
    }

    public final long getId() {
        return this.id;
    }

    public final String getAlias() {
        return this.alias;
    }

    public final String getName() {
        return this.name;
    }

    public final String getProviderName() {
        return this.providerName;
    }

    public final String getType() {
        return this.type;
    }
}
