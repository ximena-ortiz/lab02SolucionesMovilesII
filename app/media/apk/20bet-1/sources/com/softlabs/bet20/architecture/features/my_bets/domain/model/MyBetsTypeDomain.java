package com.softlabs.bet20.architecture.features.my_bets.domain.model;

import com.softlabs.bet20.architecture.features.my_bets.domain.map.TeamsScores;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: MyBetsDomainModel.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b&\b\u0087\b\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\b\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0002\u0010\u0013J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010)\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\bHÆ\u0003J\t\u0010-\u001a\u00020\bHÆ\u0003J\t\u0010.\u001a\u00020\bHÆ\u0003J\t\u0010/\u001a\u00020\fHÆ\u0003J\t\u00100\u001a\u00020\bHÆ\u0003J\u0011\u00101\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000fHÆ\u0003J\u0088\u0001\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\b2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001¢\u0006\u0002\u00103J\u0013\u00104\u001a\u00020\u00052\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u00020\u0003HÖ\u0001J\t\u00107\u001a\u00020\bHÖ\u0001R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\r\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0018R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&¨\u00068"}, d2 = {"Lcom/softlabs/bet20/architecture/features/my_bets/domain/model/MyBetsTypeDomain;", "", "typeText", "", "marketTextVisibility", "", "statusesHolderVisibility", "textCoefficient", "", "possibleWinText", "teamsText", "teamsTextAlpha", "", "marketText", "statusesHolder", "", "hasPending", "teamsScores", "Lcom/softlabs/bet20/architecture/features/my_bets/domain/map/TeamsScores;", "(IZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;Ljava/util/List;Ljava/lang/Boolean;Lcom/softlabs/bet20/architecture/features/my_bets/domain/map/TeamsScores;)V", "getHasPending", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getMarketText", "()Ljava/lang/String;", "getMarketTextVisibility", "()Z", "getPossibleWinText", "getStatusesHolder", "()Ljava/util/List;", "getStatusesHolderVisibility", "getTeamsScores", "()Lcom/softlabs/bet20/architecture/features/my_bets/domain/map/TeamsScores;", "getTeamsText", "getTeamsTextAlpha", "()F", "getTextCoefficient", "getTypeText", "()I", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(IZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;Ljava/util/List;Ljava/lang/Boolean;Lcom/softlabs/bet20/architecture/features/my_bets/domain/map/TeamsScores;)Lcom/softlabs/bet20/architecture/features/my_bets/domain/model/MyBetsTypeDomain;", "equals", "other", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class MyBetsTypeDomain {
    public static final int $stable = 8;
    private final Boolean hasPending;
    private final String marketText;
    private final boolean marketTextVisibility;
    private final String possibleWinText;
    private final List<Integer> statusesHolder;
    private final boolean statusesHolderVisibility;
    private final TeamsScores teamsScores;
    private final String teamsText;
    private final float teamsTextAlpha;
    private final String textCoefficient;
    private final int typeText;

    public final int component1() {
        return this.typeText;
    }

    public final Boolean component10() {
        return this.hasPending;
    }

    public final TeamsScores component11() {
        return this.teamsScores;
    }

    public final boolean component2() {
        return this.marketTextVisibility;
    }

    public final boolean component3() {
        return this.statusesHolderVisibility;
    }

    public final String component4() {
        return this.textCoefficient;
    }

    public final String component5() {
        return this.possibleWinText;
    }

    public final String component6() {
        return this.teamsText;
    }

    public final float component7() {
        return this.teamsTextAlpha;
    }

    public final String component8() {
        return this.marketText;
    }

    public final List<Integer> component9() {
        return this.statusesHolder;
    }

    public final MyBetsTypeDomain copy(int i, boolean z, boolean z2, String textCoefficient, String possibleWinText, String teamsText, float f, String marketText, List<Integer> list, Boolean bool, TeamsScores teamsScores) {
        Intrinsics.checkNotNullParameter(textCoefficient, "textCoefficient");
        Intrinsics.checkNotNullParameter(possibleWinText, "possibleWinText");
        Intrinsics.checkNotNullParameter(teamsText, "teamsText");
        Intrinsics.checkNotNullParameter(marketText, "marketText");
        return new MyBetsTypeDomain(i, z, z2, textCoefficient, possibleWinText, teamsText, f, marketText, list, bool, teamsScores);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MyBetsTypeDomain) {
            MyBetsTypeDomain myBetsTypeDomain = (MyBetsTypeDomain) obj;
            return this.typeText == myBetsTypeDomain.typeText && this.marketTextVisibility == myBetsTypeDomain.marketTextVisibility && this.statusesHolderVisibility == myBetsTypeDomain.statusesHolderVisibility && Intrinsics.areEqual(this.textCoefficient, myBetsTypeDomain.textCoefficient) && Intrinsics.areEqual(this.possibleWinText, myBetsTypeDomain.possibleWinText) && Intrinsics.areEqual(this.teamsText, myBetsTypeDomain.teamsText) && Float.compare(this.teamsTextAlpha, myBetsTypeDomain.teamsTextAlpha) == 0 && Intrinsics.areEqual(this.marketText, myBetsTypeDomain.marketText) && Intrinsics.areEqual(this.statusesHolder, myBetsTypeDomain.statusesHolder) && Intrinsics.areEqual(this.hasPending, myBetsTypeDomain.hasPending) && Intrinsics.areEqual(this.teamsScores, myBetsTypeDomain.teamsScores);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int i = this.typeText * 31;
        boolean z = this.marketTextVisibility;
        int i2 = z;
        if (z != 0) {
            i2 = 1;
        }
        int i3 = (i + i2) * 31;
        boolean z2 = this.statusesHolderVisibility;
        int hashCode = (((((((((((i3 + (z2 ? 1 : z2 ? 1 : 0)) * 31) + this.textCoefficient.hashCode()) * 31) + this.possibleWinText.hashCode()) * 31) + this.teamsText.hashCode()) * 31) + Float.floatToIntBits(this.teamsTextAlpha)) * 31) + this.marketText.hashCode()) * 31;
        List<Integer> list = this.statusesHolder;
        int hashCode2 = (hashCode + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.hasPending;
        int hashCode3 = (hashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        TeamsScores teamsScores = this.teamsScores;
        return hashCode3 + (teamsScores != null ? teamsScores.hashCode() : 0);
    }

    public String toString() {
        int i = this.typeText;
        boolean z = this.marketTextVisibility;
        boolean z2 = this.statusesHolderVisibility;
        String str = this.textCoefficient;
        String str2 = this.possibleWinText;
        String str3 = this.teamsText;
        float f = this.teamsTextAlpha;
        String str4 = this.marketText;
        List<Integer> list = this.statusesHolder;
        Boolean bool = this.hasPending;
        TeamsScores teamsScores = this.teamsScores;
        return "MyBetsTypeDomain(typeText=" + i + ", marketTextVisibility=" + z + ", statusesHolderVisibility=" + z2 + ", textCoefficient=" + str + ", possibleWinText=" + str2 + ", teamsText=" + str3 + ", teamsTextAlpha=" + f + ", marketText=" + str4 + ", statusesHolder=" + list + ", hasPending=" + bool + ", teamsScores=" + teamsScores + ")";
    }

    public MyBetsTypeDomain(int i, boolean z, boolean z2, String textCoefficient, String possibleWinText, String teamsText, float f, String marketText, List<Integer> list, Boolean bool, TeamsScores teamsScores) {
        Intrinsics.checkNotNullParameter(textCoefficient, "textCoefficient");
        Intrinsics.checkNotNullParameter(possibleWinText, "possibleWinText");
        Intrinsics.checkNotNullParameter(teamsText, "teamsText");
        Intrinsics.checkNotNullParameter(marketText, "marketText");
        this.typeText = i;
        this.marketTextVisibility = z;
        this.statusesHolderVisibility = z2;
        this.textCoefficient = textCoefficient;
        this.possibleWinText = possibleWinText;
        this.teamsText = teamsText;
        this.teamsTextAlpha = f;
        this.marketText = marketText;
        this.statusesHolder = list;
        this.hasPending = bool;
        this.teamsScores = teamsScores;
    }

    public final int getTypeText() {
        return this.typeText;
    }

    public final boolean getMarketTextVisibility() {
        return this.marketTextVisibility;
    }

    public final boolean getStatusesHolderVisibility() {
        return this.statusesHolderVisibility;
    }

    public final String getTextCoefficient() {
        return this.textCoefficient;
    }

    public final String getPossibleWinText() {
        return this.possibleWinText;
    }

    public final String getTeamsText() {
        return this.teamsText;
    }

    public final float getTeamsTextAlpha() {
        return this.teamsTextAlpha;
    }

    public final String getMarketText() {
        return this.marketText;
    }

    public final List<Integer> getStatusesHolder() {
        return this.statusesHolder;
    }

    public final Boolean getHasPending() {
        return this.hasPending;
    }

    public final TeamsScores getTeamsScores() {
        return this.teamsScores;
    }
}
