package com.softlabs.bet20.architecture.features.more.bettorTournament.presentation;

import android.text.SpannableString;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: TournamentsPresentationModel.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/WinTournamentPresentationModel;", "Ljava/io/Serializable;", "prizeFund", "Landroid/text/SpannableString;", "(Landroid/text/SpannableString;)V", "getPrizeFund", "()Landroid/text/SpannableString;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class WinTournamentPresentationModel implements Serializable {
    public static final int $stable = 8;
    private final SpannableString prizeFund;

    public static /* synthetic */ WinTournamentPresentationModel copy$default(WinTournamentPresentationModel winTournamentPresentationModel, SpannableString spannableString, int i, Object obj) {
        if ((i & 1) != 0) {
            spannableString = winTournamentPresentationModel.prizeFund;
        }
        return winTournamentPresentationModel.copy(spannableString);
    }

    public final SpannableString component1() {
        return this.prizeFund;
    }

    public final WinTournamentPresentationModel copy(SpannableString prizeFund) {
        Intrinsics.checkNotNullParameter(prizeFund, "prizeFund");
        return new WinTournamentPresentationModel(prizeFund);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof WinTournamentPresentationModel) && Intrinsics.areEqual(this.prizeFund, ((WinTournamentPresentationModel) obj).prizeFund);
    }

    public int hashCode() {
        return this.prizeFund.hashCode();
    }

    public String toString() {
        SpannableString spannableString = this.prizeFund;
        return "WinTournamentPresentationModel(prizeFund=" + ((Object) spannableString) + ")";
    }

    public WinTournamentPresentationModel(SpannableString prizeFund) {
        Intrinsics.checkNotNullParameter(prizeFund, "prizeFund");
        this.prizeFund = prizeFund;
    }

    public final SpannableString getPrizeFund() {
        return this.prizeFund;
    }
}
