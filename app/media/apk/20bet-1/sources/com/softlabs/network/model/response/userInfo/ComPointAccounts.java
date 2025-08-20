package com.softlabs.network.model.response.userInfo;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ComPointAccounts.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/softlabs/network/model/response/userInfo/ComPointAccounts;", "", "sport", "Lcom/softlabs/network/model/response/userInfo/Sport;", "casino", "Lcom/softlabs/network/model/response/userInfo/Casino;", "(Lcom/softlabs/network/model/response/userInfo/Sport;Lcom/softlabs/network/model/response/userInfo/Casino;)V", "getCasino", "()Lcom/softlabs/network/model/response/userInfo/Casino;", "getSport", "()Lcom/softlabs/network/model/response/userInfo/Sport;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ComPointAccounts {
    private final Casino casino;
    private final Sport sport;

    public ComPointAccounts() {
        this(null, null, 3, null);
    }

    public static /* synthetic */ ComPointAccounts copy$default(ComPointAccounts comPointAccounts, Sport sport, Casino casino, int i, Object obj) {
        if ((i & 1) != 0) {
            sport = comPointAccounts.sport;
        }
        if ((i & 2) != 0) {
            casino = comPointAccounts.casino;
        }
        return comPointAccounts.copy(sport, casino);
    }

    public final Sport component1() {
        return this.sport;
    }

    public final Casino component2() {
        return this.casino;
    }

    public final ComPointAccounts copy(Sport sport, Casino casino) {
        return new ComPointAccounts(sport, casino);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ComPointAccounts) {
            ComPointAccounts comPointAccounts = (ComPointAccounts) obj;
            return Intrinsics.areEqual(this.sport, comPointAccounts.sport) && Intrinsics.areEqual(this.casino, comPointAccounts.casino);
        }
        return false;
    }

    public int hashCode() {
        Sport sport = this.sport;
        int hashCode = (sport == null ? 0 : sport.hashCode()) * 31;
        Casino casino = this.casino;
        return hashCode + (casino != null ? casino.hashCode() : 0);
    }

    public String toString() {
        Sport sport = this.sport;
        Casino casino = this.casino;
        return "ComPointAccounts(sport=" + sport + ", casino=" + casino + ")";
    }

    public ComPointAccounts(Sport sport, Casino casino) {
        this.sport = sport;
        this.casino = casino;
    }

    public /* synthetic */ ComPointAccounts(Sport sport, Casino casino, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : sport, (i & 2) != 0 ? null : casino);
    }

    public final Sport getSport() {
        return this.sport;
    }

    public final Casino getCasino() {
        return this.casino;
    }
}
