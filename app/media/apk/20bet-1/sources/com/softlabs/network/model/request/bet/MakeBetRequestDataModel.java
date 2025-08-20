package com.softlabs.network.model.request.bet;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: MakeBetRequestDataModel.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0010J>\u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000e¨\u0006\u001f"}, d2 = {"Lcom/softlabs/network/model/request/bet/MakeBetRequestDataModel;", "", "bets", "", "Lcom/softlabs/network/model/request/bet/BetRequestDataModel;", "lang", "", "source", "riskFreebetId", "", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "getBets", "()Ljava/util/List;", "getLang", "()Ljava/lang/String;", "getRiskFreebetId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getSource", "component1", "component2", "component3", "component4", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Lcom/softlabs/network/model/request/bet/MakeBetRequestDataModel;", "equals", "", "other", "hashCode", "", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class MakeBetRequestDataModel {
    private final List<BetRequestDataModel> bets;
    private final String lang;
    private final Long riskFreebetId;
    private final String source;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MakeBetRequestDataModel copy$default(MakeBetRequestDataModel makeBetRequestDataModel, List list, String str, String str2, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            list = makeBetRequestDataModel.bets;
        }
        if ((i & 2) != 0) {
            str = makeBetRequestDataModel.lang;
        }
        if ((i & 4) != 0) {
            str2 = makeBetRequestDataModel.source;
        }
        if ((i & 8) != 0) {
            l = makeBetRequestDataModel.riskFreebetId;
        }
        return makeBetRequestDataModel.copy(list, str, str2, l);
    }

    public final List<BetRequestDataModel> component1() {
        return this.bets;
    }

    public final String component2() {
        return this.lang;
    }

    public final String component3() {
        return this.source;
    }

    public final Long component4() {
        return this.riskFreebetId;
    }

    public final MakeBetRequestDataModel copy(List<BetRequestDataModel> bets, String lang, String source, Long l) {
        Intrinsics.checkNotNullParameter(bets, "bets");
        Intrinsics.checkNotNullParameter(lang, "lang");
        Intrinsics.checkNotNullParameter(source, "source");
        return new MakeBetRequestDataModel(bets, lang, source, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MakeBetRequestDataModel) {
            MakeBetRequestDataModel makeBetRequestDataModel = (MakeBetRequestDataModel) obj;
            return Intrinsics.areEqual(this.bets, makeBetRequestDataModel.bets) && Intrinsics.areEqual(this.lang, makeBetRequestDataModel.lang) && Intrinsics.areEqual(this.source, makeBetRequestDataModel.source) && Intrinsics.areEqual(this.riskFreebetId, makeBetRequestDataModel.riskFreebetId);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((((this.bets.hashCode() * 31) + this.lang.hashCode()) * 31) + this.source.hashCode()) * 31;
        Long l = this.riskFreebetId;
        return hashCode + (l == null ? 0 : l.hashCode());
    }

    public String toString() {
        List<BetRequestDataModel> list = this.bets;
        String str = this.lang;
        String str2 = this.source;
        Long l = this.riskFreebetId;
        return "MakeBetRequestDataModel(bets=" + list + ", lang=" + str + ", source=" + str2 + ", riskFreebetId=" + l + ")";
    }

    public MakeBetRequestDataModel(List<BetRequestDataModel> bets, String lang, String source, Long l) {
        Intrinsics.checkNotNullParameter(bets, "bets");
        Intrinsics.checkNotNullParameter(lang, "lang");
        Intrinsics.checkNotNullParameter(source, "source");
        this.bets = bets;
        this.lang = lang;
        this.source = source;
        this.riskFreebetId = l;
    }

    public final List<BetRequestDataModel> getBets() {
        return this.bets;
    }

    public final String getLang() {
        return this.lang;
    }

    public final String getSource() {
        return this.source;
    }

    public final Long getRiskFreebetId() {
        return this.riskFreebetId;
    }
}
