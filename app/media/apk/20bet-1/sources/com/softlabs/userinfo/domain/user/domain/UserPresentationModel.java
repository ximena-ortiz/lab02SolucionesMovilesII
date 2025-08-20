package com.softlabs.userinfo.domain.user.domain;

import com.softlabs.network.model.response.common.Country;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: UserPresentationModel.kt */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b&\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0002\u0010\u0018J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\t\u00101\u001a\u00020\u0017HÆ\u0003J\t\u00102\u001a\u00020\u0005HÆ\u0003J\t\u00103\u001a\u00020\u0007HÆ\u0003J\t\u00104\u001a\u00020\tHÆ\u0003J\t\u00105\u001a\u00020\u000bHÆ\u0003J\t\u00106\u001a\u00020\rHÆ\u0003J\t\u00107\u001a\u00020\u000fHÆ\u0003J\t\u00108\u001a\u00020\u0011HÆ\u0003J\t\u00109\u001a\u00020\u0013HÆ\u0003Jy\u0010:\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u0017HÆ\u0001J\u0013\u0010;\u001a\u00020\u00172\b\u0010<\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010=\u001a\u00020>HÖ\u0001J\t\u0010?\u001a\u00020@HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.¨\u0006A"}, d2 = {"Lcom/softlabs/userinfo/domain/user/domain/UserPresentationModel;", "", "userAvailableForWithdrawalAmount", "Lcom/softlabs/userinfo/domain/user/domain/UserAvailableForWithdrawalAmount;", "userBonusAmounts", "Lcom/softlabs/userinfo/domain/user/domain/UserBonusAmounts;", "userContactData", "Lcom/softlabs/userinfo/domain/user/domain/UserContactData;", "userComPointsData", "Lcom/softlabs/userinfo/domain/user/domain/UserComPointsData;", "userId", "Lcom/softlabs/userinfo/domain/user/domain/UserId;", "userDisableStatusCode", "Lcom/softlabs/userinfo/domain/user/domain/UserDisableStatusCode;", "userBalanceAmount", "Lcom/softlabs/userinfo/domain/user/domain/UserBalanceAmount;", "userBalanceWithBonusBalance", "Lcom/softlabs/userinfo/domain/user/domain/UserBalanceWithBonusBalance;", "userCurrencyCode", "Lcom/softlabs/userinfo/domain/user/domain/UserCurrencyCode;", "userCountryData", "Lcom/softlabs/network/model/response/common/Country;", "userHasPassword", "", "(Lcom/softlabs/userinfo/domain/user/domain/UserAvailableForWithdrawalAmount;Lcom/softlabs/userinfo/domain/user/domain/UserBonusAmounts;Lcom/softlabs/userinfo/domain/user/domain/UserContactData;Lcom/softlabs/userinfo/domain/user/domain/UserComPointsData;Lcom/softlabs/userinfo/domain/user/domain/UserId;Lcom/softlabs/userinfo/domain/user/domain/UserDisableStatusCode;Lcom/softlabs/userinfo/domain/user/domain/UserBalanceAmount;Lcom/softlabs/userinfo/domain/user/domain/UserBalanceWithBonusBalance;Lcom/softlabs/userinfo/domain/user/domain/UserCurrencyCode;Lcom/softlabs/network/model/response/common/Country;Z)V", "getUserAvailableForWithdrawalAmount", "()Lcom/softlabs/userinfo/domain/user/domain/UserAvailableForWithdrawalAmount;", "getUserBalanceAmount", "()Lcom/softlabs/userinfo/domain/user/domain/UserBalanceAmount;", "getUserBalanceWithBonusBalance", "()Lcom/softlabs/userinfo/domain/user/domain/UserBalanceWithBonusBalance;", "getUserBonusAmounts", "()Lcom/softlabs/userinfo/domain/user/domain/UserBonusAmounts;", "getUserComPointsData", "()Lcom/softlabs/userinfo/domain/user/domain/UserComPointsData;", "getUserContactData", "()Lcom/softlabs/userinfo/domain/user/domain/UserContactData;", "getUserCountryData", "()Lcom/softlabs/network/model/response/common/Country;", "getUserCurrencyCode", "()Lcom/softlabs/userinfo/domain/user/domain/UserCurrencyCode;", "getUserDisableStatusCode", "()Lcom/softlabs/userinfo/domain/user/domain/UserDisableStatusCode;", "getUserHasPassword", "()Z", "getUserId", "()Lcom/softlabs/userinfo/domain/user/domain/UserId;", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "", "userInfo_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class UserPresentationModel {
    private final UserAvailableForWithdrawalAmount userAvailableForWithdrawalAmount;
    private final UserBalanceAmount userBalanceAmount;
    private final UserBalanceWithBonusBalance userBalanceWithBonusBalance;
    private final UserBonusAmounts userBonusAmounts;
    private final UserComPointsData userComPointsData;
    private final UserContactData userContactData;
    private final Country userCountryData;
    private final UserCurrencyCode userCurrencyCode;
    private final UserDisableStatusCode userDisableStatusCode;
    private final boolean userHasPassword;
    private final UserId userId;

    public final UserAvailableForWithdrawalAmount component1() {
        return this.userAvailableForWithdrawalAmount;
    }

    public final Country component10() {
        return this.userCountryData;
    }

    public final boolean component11() {
        return this.userHasPassword;
    }

    public final UserBonusAmounts component2() {
        return this.userBonusAmounts;
    }

    public final UserContactData component3() {
        return this.userContactData;
    }

    public final UserComPointsData component4() {
        return this.userComPointsData;
    }

    public final UserId component5() {
        return this.userId;
    }

    public final UserDisableStatusCode component6() {
        return this.userDisableStatusCode;
    }

    public final UserBalanceAmount component7() {
        return this.userBalanceAmount;
    }

    public final UserBalanceWithBonusBalance component8() {
        return this.userBalanceWithBonusBalance;
    }

    public final UserCurrencyCode component9() {
        return this.userCurrencyCode;
    }

    public final UserPresentationModel copy(UserAvailableForWithdrawalAmount userAvailableForWithdrawalAmount, UserBonusAmounts userBonusAmounts, UserContactData userContactData, UserComPointsData userComPointsData, UserId userId, UserDisableStatusCode userDisableStatusCode, UserBalanceAmount userBalanceAmount, UserBalanceWithBonusBalance userBalanceWithBonusBalance, UserCurrencyCode userCurrencyCode, Country country, boolean z) {
        Intrinsics.checkNotNullParameter(userAvailableForWithdrawalAmount, "userAvailableForWithdrawalAmount");
        Intrinsics.checkNotNullParameter(userBonusAmounts, "userBonusAmounts");
        Intrinsics.checkNotNullParameter(userContactData, "userContactData");
        Intrinsics.checkNotNullParameter(userComPointsData, "userComPointsData");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(userDisableStatusCode, "userDisableStatusCode");
        Intrinsics.checkNotNullParameter(userBalanceAmount, "userBalanceAmount");
        Intrinsics.checkNotNullParameter(userBalanceWithBonusBalance, "userBalanceWithBonusBalance");
        Intrinsics.checkNotNullParameter(userCurrencyCode, "userCurrencyCode");
        return new UserPresentationModel(userAvailableForWithdrawalAmount, userBonusAmounts, userContactData, userComPointsData, userId, userDisableStatusCode, userBalanceAmount, userBalanceWithBonusBalance, userCurrencyCode, country, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UserPresentationModel) {
            UserPresentationModel userPresentationModel = (UserPresentationModel) obj;
            return Intrinsics.areEqual(this.userAvailableForWithdrawalAmount, userPresentationModel.userAvailableForWithdrawalAmount) && Intrinsics.areEqual(this.userBonusAmounts, userPresentationModel.userBonusAmounts) && Intrinsics.areEqual(this.userContactData, userPresentationModel.userContactData) && Intrinsics.areEqual(this.userComPointsData, userPresentationModel.userComPointsData) && Intrinsics.areEqual(this.userId, userPresentationModel.userId) && Intrinsics.areEqual(this.userDisableStatusCode, userPresentationModel.userDisableStatusCode) && Intrinsics.areEqual(this.userBalanceAmount, userPresentationModel.userBalanceAmount) && Intrinsics.areEqual(this.userBalanceWithBonusBalance, userPresentationModel.userBalanceWithBonusBalance) && Intrinsics.areEqual(this.userCurrencyCode, userPresentationModel.userCurrencyCode) && Intrinsics.areEqual(this.userCountryData, userPresentationModel.userCountryData) && this.userHasPassword == userPresentationModel.userHasPassword;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = ((((((((((((((((this.userAvailableForWithdrawalAmount.hashCode() * 31) + this.userBonusAmounts.hashCode()) * 31) + this.userContactData.hashCode()) * 31) + this.userComPointsData.hashCode()) * 31) + this.userId.hashCode()) * 31) + this.userDisableStatusCode.hashCode()) * 31) + this.userBalanceAmount.hashCode()) * 31) + this.userBalanceWithBonusBalance.hashCode()) * 31) + this.userCurrencyCode.hashCode()) * 31;
        Country country = this.userCountryData;
        int hashCode2 = (hashCode + (country == null ? 0 : country.hashCode())) * 31;
        boolean z = this.userHasPassword;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return hashCode2 + i;
    }

    public String toString() {
        UserAvailableForWithdrawalAmount userAvailableForWithdrawalAmount = this.userAvailableForWithdrawalAmount;
        UserBonusAmounts userBonusAmounts = this.userBonusAmounts;
        UserContactData userContactData = this.userContactData;
        UserComPointsData userComPointsData = this.userComPointsData;
        UserId userId = this.userId;
        UserDisableStatusCode userDisableStatusCode = this.userDisableStatusCode;
        UserBalanceAmount userBalanceAmount = this.userBalanceAmount;
        UserBalanceWithBonusBalance userBalanceWithBonusBalance = this.userBalanceWithBonusBalance;
        UserCurrencyCode userCurrencyCode = this.userCurrencyCode;
        Country country = this.userCountryData;
        boolean z = this.userHasPassword;
        return "UserPresentationModel(userAvailableForWithdrawalAmount=" + userAvailableForWithdrawalAmount + ", userBonusAmounts=" + userBonusAmounts + ", userContactData=" + userContactData + ", userComPointsData=" + userComPointsData + ", userId=" + userId + ", userDisableStatusCode=" + userDisableStatusCode + ", userBalanceAmount=" + userBalanceAmount + ", userBalanceWithBonusBalance=" + userBalanceWithBonusBalance + ", userCurrencyCode=" + userCurrencyCode + ", userCountryData=" + country + ", userHasPassword=" + z + ")";
    }

    public UserPresentationModel(UserAvailableForWithdrawalAmount userAvailableForWithdrawalAmount, UserBonusAmounts userBonusAmounts, UserContactData userContactData, UserComPointsData userComPointsData, UserId userId, UserDisableStatusCode userDisableStatusCode, UserBalanceAmount userBalanceAmount, UserBalanceWithBonusBalance userBalanceWithBonusBalance, UserCurrencyCode userCurrencyCode, Country country, boolean z) {
        Intrinsics.checkNotNullParameter(userAvailableForWithdrawalAmount, "userAvailableForWithdrawalAmount");
        Intrinsics.checkNotNullParameter(userBonusAmounts, "userBonusAmounts");
        Intrinsics.checkNotNullParameter(userContactData, "userContactData");
        Intrinsics.checkNotNullParameter(userComPointsData, "userComPointsData");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(userDisableStatusCode, "userDisableStatusCode");
        Intrinsics.checkNotNullParameter(userBalanceAmount, "userBalanceAmount");
        Intrinsics.checkNotNullParameter(userBalanceWithBonusBalance, "userBalanceWithBonusBalance");
        Intrinsics.checkNotNullParameter(userCurrencyCode, "userCurrencyCode");
        this.userAvailableForWithdrawalAmount = userAvailableForWithdrawalAmount;
        this.userBonusAmounts = userBonusAmounts;
        this.userContactData = userContactData;
        this.userComPointsData = userComPointsData;
        this.userId = userId;
        this.userDisableStatusCode = userDisableStatusCode;
        this.userBalanceAmount = userBalanceAmount;
        this.userBalanceWithBonusBalance = userBalanceWithBonusBalance;
        this.userCurrencyCode = userCurrencyCode;
        this.userCountryData = country;
        this.userHasPassword = z;
    }

    public final UserAvailableForWithdrawalAmount getUserAvailableForWithdrawalAmount() {
        return this.userAvailableForWithdrawalAmount;
    }

    public final UserBonusAmounts getUserBonusAmounts() {
        return this.userBonusAmounts;
    }

    public final UserContactData getUserContactData() {
        return this.userContactData;
    }

    public final UserComPointsData getUserComPointsData() {
        return this.userComPointsData;
    }

    public final UserId getUserId() {
        return this.userId;
    }

    public final UserDisableStatusCode getUserDisableStatusCode() {
        return this.userDisableStatusCode;
    }

    public final UserBalanceAmount getUserBalanceAmount() {
        return this.userBalanceAmount;
    }

    public final UserBalanceWithBonusBalance getUserBalanceWithBonusBalance() {
        return this.userBalanceWithBonusBalance;
    }

    public final UserCurrencyCode getUserCurrencyCode() {
        return this.userCurrencyCode;
    }

    public final Country getUserCountryData() {
        return this.userCountryData;
    }

    public final boolean getUserHasPassword() {
        return this.userHasPassword;
    }
}
