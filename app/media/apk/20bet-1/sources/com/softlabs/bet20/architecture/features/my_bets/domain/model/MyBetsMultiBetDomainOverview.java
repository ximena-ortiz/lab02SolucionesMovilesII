package com.softlabs.bet20.architecture.features.my_bets.domain.model;

import com.softlabs.bet20.GlobalKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: MyBetsDomainModel.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J_\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0005HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015¨\u0006("}, d2 = {"Lcom/softlabs/bet20/architecture/features/my_bets/domain/model/MyBetsMultiBetDomainOverview;", "", GlobalKt.ARG_DATE, "", "size", "", "stake", "possible", "coefficient", "status", "page", "myBetsMultibetDomain", "", "Lcom/softlabs/bet20/architecture/features/my_bets/domain/model/MyBetsMultibetDomain;", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/util/List;)V", "getCoefficient", "()Ljava/lang/String;", "getDate", "getMyBetsMultibetDomain", "()Ljava/util/List;", "getPage", "()I", "getPossible", "getSize", "getStake", "getStatus", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class MyBetsMultiBetDomainOverview {
    public static final int $stable = 8;
    private final String coefficient;
    private final String date;
    private final List<MyBetsMultibetDomain> myBetsMultibetDomain;
    private final int page;
    private final String possible;
    private final int size;
    private final String stake;
    private final int status;

    public final String component1() {
        return this.date;
    }

    public final int component2() {
        return this.size;
    }

    public final String component3() {
        return this.stake;
    }

    public final String component4() {
        return this.possible;
    }

    public final String component5() {
        return this.coefficient;
    }

    public final int component6() {
        return this.status;
    }

    public final int component7() {
        return this.page;
    }

    public final List<MyBetsMultibetDomain> component8() {
        return this.myBetsMultibetDomain;
    }

    public final MyBetsMultiBetDomainOverview copy(String date, int i, String stake, String possible, String coefficient, int i2, int i3, List<MyBetsMultibetDomain> myBetsMultibetDomain) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(stake, "stake");
        Intrinsics.checkNotNullParameter(possible, "possible");
        Intrinsics.checkNotNullParameter(coefficient, "coefficient");
        Intrinsics.checkNotNullParameter(myBetsMultibetDomain, "myBetsMultibetDomain");
        return new MyBetsMultiBetDomainOverview(date, i, stake, possible, coefficient, i2, i3, myBetsMultibetDomain);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MyBetsMultiBetDomainOverview) {
            MyBetsMultiBetDomainOverview myBetsMultiBetDomainOverview = (MyBetsMultiBetDomainOverview) obj;
            return Intrinsics.areEqual(this.date, myBetsMultiBetDomainOverview.date) && this.size == myBetsMultiBetDomainOverview.size && Intrinsics.areEqual(this.stake, myBetsMultiBetDomainOverview.stake) && Intrinsics.areEqual(this.possible, myBetsMultiBetDomainOverview.possible) && Intrinsics.areEqual(this.coefficient, myBetsMultiBetDomainOverview.coefficient) && this.status == myBetsMultiBetDomainOverview.status && this.page == myBetsMultiBetDomainOverview.page && Intrinsics.areEqual(this.myBetsMultibetDomain, myBetsMultiBetDomainOverview.myBetsMultibetDomain);
        }
        return false;
    }

    public int hashCode() {
        return (((((((((((((this.date.hashCode() * 31) + this.size) * 31) + this.stake.hashCode()) * 31) + this.possible.hashCode()) * 31) + this.coefficient.hashCode()) * 31) + this.status) * 31) + this.page) * 31) + this.myBetsMultibetDomain.hashCode();
    }

    public String toString() {
        String str = this.date;
        int i = this.size;
        String str2 = this.stake;
        String str3 = this.possible;
        String str4 = this.coefficient;
        int i2 = this.status;
        int i3 = this.page;
        List<MyBetsMultibetDomain> list = this.myBetsMultibetDomain;
        return "MyBetsMultiBetDomainOverview(date=" + str + ", size=" + i + ", stake=" + str2 + ", possible=" + str3 + ", coefficient=" + str4 + ", status=" + i2 + ", page=" + i3 + ", myBetsMultibetDomain=" + list + ")";
    }

    public MyBetsMultiBetDomainOverview(String date, int i, String stake, String possible, String coefficient, int i2, int i3, List<MyBetsMultibetDomain> myBetsMultibetDomain) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(stake, "stake");
        Intrinsics.checkNotNullParameter(possible, "possible");
        Intrinsics.checkNotNullParameter(coefficient, "coefficient");
        Intrinsics.checkNotNullParameter(myBetsMultibetDomain, "myBetsMultibetDomain");
        this.date = date;
        this.size = i;
        this.stake = stake;
        this.possible = possible;
        this.coefficient = coefficient;
        this.status = i2;
        this.page = i3;
        this.myBetsMultibetDomain = myBetsMultibetDomain;
    }

    public final String getDate() {
        return this.date;
    }

    public final int getSize() {
        return this.size;
    }

    public final String getStake() {
        return this.stake;
    }

    public final String getPossible() {
        return this.possible;
    }

    public final String getCoefficient() {
        return this.coefficient;
    }

    public final int getStatus() {
        return this.status;
    }

    public final int getPage() {
        return this.page;
    }

    public final List<MyBetsMultibetDomain> getMyBetsMultibetDomain() {
        return this.myBetsMultibetDomain;
    }
}
