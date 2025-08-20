package com.softlabs.network.model.request.bet;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: MakeBetRequestDataModel.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0013JT\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016¨\u0006'"}, d2 = {"Lcom/softlabs/network/model/request/bet/MakeMultiBetRequestDataModel;", "", "amount", "", "bets", "", "Lcom/softlabs/network/model/request/bet/BetRequestDataModel;", "source", "", "lang", "freebetId", "", "riskFreebetId", "(FLjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;)V", "getAmount", "()F", "getBets", "()Ljava/util/List;", "getFreebetId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getLang", "()Ljava/lang/String;", "getRiskFreebetId", "getSource", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(FLjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;)Lcom/softlabs/network/model/request/bet/MakeMultiBetRequestDataModel;", "equals", "", "other", "hashCode", "", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class MakeMultiBetRequestDataModel {
    private final float amount;
    private final List<BetRequestDataModel> bets;
    private final Long freebetId;
    private final String lang;
    private final Long riskFreebetId;
    private final String source;

    public static /* synthetic */ MakeMultiBetRequestDataModel copy$default(MakeMultiBetRequestDataModel makeMultiBetRequestDataModel, float f, List list, String str, String str2, Long l, Long l2, int i, Object obj) {
        if ((i & 1) != 0) {
            f = makeMultiBetRequestDataModel.amount;
        }
        List<BetRequestDataModel> list2 = list;
        if ((i & 2) != 0) {
            list2 = makeMultiBetRequestDataModel.bets;
        }
        List list3 = list2;
        if ((i & 4) != 0) {
            str = makeMultiBetRequestDataModel.source;
        }
        String str3 = str;
        if ((i & 8) != 0) {
            str2 = makeMultiBetRequestDataModel.lang;
        }
        String str4 = str2;
        if ((i & 16) != 0) {
            l = makeMultiBetRequestDataModel.freebetId;
        }
        Long l3 = l;
        if ((i & 32) != 0) {
            l2 = makeMultiBetRequestDataModel.riskFreebetId;
        }
        return makeMultiBetRequestDataModel.copy(f, list3, str3, str4, l3, l2);
    }

    public final float component1() {
        return this.amount;
    }

    public final List<BetRequestDataModel> component2() {
        return this.bets;
    }

    public final String component3() {
        return this.source;
    }

    public final String component4() {
        return this.lang;
    }

    public final Long component5() {
        return this.freebetId;
    }

    public final Long component6() {
        return this.riskFreebetId;
    }

    public final MakeMultiBetRequestDataModel copy(float f, List<BetRequestDataModel> bets, String source, String lang, Long l, Long l2) {
        Intrinsics.checkNotNullParameter(bets, "bets");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(lang, "lang");
        return new MakeMultiBetRequestDataModel(f, bets, source, lang, l, l2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MakeMultiBetRequestDataModel) {
            MakeMultiBetRequestDataModel makeMultiBetRequestDataModel = (MakeMultiBetRequestDataModel) obj;
            return Float.compare(this.amount, makeMultiBetRequestDataModel.amount) == 0 && Intrinsics.areEqual(this.bets, makeMultiBetRequestDataModel.bets) && Intrinsics.areEqual(this.source, makeMultiBetRequestDataModel.source) && Intrinsics.areEqual(this.lang, makeMultiBetRequestDataModel.lang) && Intrinsics.areEqual(this.freebetId, makeMultiBetRequestDataModel.freebetId) && Intrinsics.areEqual(this.riskFreebetId, makeMultiBetRequestDataModel.riskFreebetId);
        }
        return false;
    }

    public int hashCode() {
        int floatToIntBits = ((((((Float.floatToIntBits(this.amount) * 31) + this.bets.hashCode()) * 31) + this.source.hashCode()) * 31) + this.lang.hashCode()) * 31;
        Long l = this.freebetId;
        int hashCode = (floatToIntBits + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.riskFreebetId;
        return hashCode + (l2 != null ? l2.hashCode() : 0);
    }

    public String toString() {
        float f = this.amount;
        List<BetRequestDataModel> list = this.bets;
        String str = this.source;
        String str2 = this.lang;
        Long l = this.freebetId;
        Long l2 = this.riskFreebetId;
        return "MakeMultiBetRequestDataModel(amount=" + f + ", bets=" + list + ", source=" + str + ", lang=" + str2 + ", freebetId=" + l + ", riskFreebetId=" + l2 + ")";
    }

    public MakeMultiBetRequestDataModel(float f, List<BetRequestDataModel> bets, String source, String lang, Long l, Long l2) {
        Intrinsics.checkNotNullParameter(bets, "bets");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(lang, "lang");
        this.amount = f;
        this.bets = bets;
        this.source = source;
        this.lang = lang;
        this.freebetId = l;
        this.riskFreebetId = l2;
    }

    public final float getAmount() {
        return this.amount;
    }

    public final List<BetRequestDataModel> getBets() {
        return this.bets;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getLang() {
        return this.lang;
    }

    public final Long getFreebetId() {
        return this.freebetId;
    }

    public final Long getRiskFreebetId() {
        return this.riskFreebetId;
    }
}
