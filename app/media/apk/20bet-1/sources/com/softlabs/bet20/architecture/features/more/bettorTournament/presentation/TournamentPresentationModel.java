package com.softlabs.bet20.architecture.features.more.bettorTournament.presentation;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: TournamentsPresentationModel.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/TournamentPresentationModel;", "Ljava/io/Serializable;", "id", "", "webViewUrl", "", "prizeFund", "isNeedJoinBtn", "", "(ILjava/lang/String;Ljava/lang/String;Z)V", "getId", "()I", "()Z", "getPrizeFund", "()Ljava/lang/String;", "getWebViewUrl", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class TournamentPresentationModel implements Serializable {
    public static final int $stable = 0;
    private final int id;
    private final boolean isNeedJoinBtn;
    private final String prizeFund;
    private final String webViewUrl;

    public TournamentPresentationModel() {
        this(0, null, null, false, 15, null);
    }

    public static /* synthetic */ TournamentPresentationModel copy$default(TournamentPresentationModel tournamentPresentationModel, int i, String str, String str2, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = tournamentPresentationModel.id;
        }
        if ((i2 & 2) != 0) {
            str = tournamentPresentationModel.webViewUrl;
        }
        if ((i2 & 4) != 0) {
            str2 = tournamentPresentationModel.prizeFund;
        }
        if ((i2 & 8) != 0) {
            z = tournamentPresentationModel.isNeedJoinBtn;
        }
        return tournamentPresentationModel.copy(i, str, str2, z);
    }

    public final int component1() {
        return this.id;
    }

    public final String component2() {
        return this.webViewUrl;
    }

    public final String component3() {
        return this.prizeFund;
    }

    public final boolean component4() {
        return this.isNeedJoinBtn;
    }

    public final TournamentPresentationModel copy(int i, String webViewUrl, String prizeFund, boolean z) {
        Intrinsics.checkNotNullParameter(webViewUrl, "webViewUrl");
        Intrinsics.checkNotNullParameter(prizeFund, "prizeFund");
        return new TournamentPresentationModel(i, webViewUrl, prizeFund, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TournamentPresentationModel) {
            TournamentPresentationModel tournamentPresentationModel = (TournamentPresentationModel) obj;
            return this.id == tournamentPresentationModel.id && Intrinsics.areEqual(this.webViewUrl, tournamentPresentationModel.webViewUrl) && Intrinsics.areEqual(this.prizeFund, tournamentPresentationModel.prizeFund) && this.isNeedJoinBtn == tournamentPresentationModel.isNeedJoinBtn;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = ((((this.id * 31) + this.webViewUrl.hashCode()) * 31) + this.prizeFund.hashCode()) * 31;
        boolean z = this.isNeedJoinBtn;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return hashCode + i;
    }

    public String toString() {
        int i = this.id;
        String str = this.webViewUrl;
        String str2 = this.prizeFund;
        boolean z = this.isNeedJoinBtn;
        return "TournamentPresentationModel(id=" + i + ", webViewUrl=" + str + ", prizeFund=" + str2 + ", isNeedJoinBtn=" + z + ")";
    }

    public TournamentPresentationModel(int i, String webViewUrl, String prizeFund, boolean z) {
        Intrinsics.checkNotNullParameter(webViewUrl, "webViewUrl");
        Intrinsics.checkNotNullParameter(prizeFund, "prizeFund");
        this.id = i;
        this.webViewUrl = webViewUrl;
        this.prizeFund = prizeFund;
        this.isNeedJoinBtn = z;
    }

    public /* synthetic */ TournamentPresentationModel(int i, String str, String str2, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? true : z);
    }

    public final int getId() {
        return this.id;
    }

    public final String getWebViewUrl() {
        return this.webViewUrl;
    }

    public final String getPrizeFund() {
        return this.prizeFund;
    }

    public final boolean isNeedJoinBtn() {
        return this.isNeedJoinBtn;
    }
}
