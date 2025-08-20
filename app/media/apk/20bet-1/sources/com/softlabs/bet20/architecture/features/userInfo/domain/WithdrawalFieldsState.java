package com.softlabs.bet20.architecture.features.userInfo.domain;

import com.softlabs.network.model.response.userSettings.UserInfoModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: UserInfoUseCase.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, d2 = {"Lcom/softlabs/bet20/architecture/features/userInfo/domain/WithdrawalFieldsState;", "", "()V", "Error", "Loading", "Success", "Lcom/softlabs/bet20/architecture/features/userInfo/domain/WithdrawalFieldsState$Error;", "Lcom/softlabs/bet20/architecture/features/userInfo/domain/WithdrawalFieldsState$Loading;", "Lcom/softlabs/bet20/architecture/features/userInfo/domain/WithdrawalFieldsState$Success;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public abstract class WithdrawalFieldsState {
    public static final int $stable = 0;

    public /* synthetic */ WithdrawalFieldsState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* compiled from: UserInfoUseCase.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/softlabs/bet20/architecture/features/userInfo/domain/WithdrawalFieldsState$Success;", "Lcom/softlabs/bet20/architecture/features/userInfo/domain/WithdrawalFieldsState;", "fieldsList", "Lcom/softlabs/network/model/response/userSettings/UserInfoModel;", "(Lcom/softlabs/network/model/response/userSettings/UserInfoModel;)V", "getFieldsList", "()Lcom/softlabs/network/model/response/userSettings/UserInfoModel;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Success extends WithdrawalFieldsState {
        public static final int $stable = 8;
        private final UserInfoModel fieldsList;

        public static /* synthetic */ Success copy$default(Success success, UserInfoModel userInfoModel, int i, Object obj) {
            if ((i & 1) != 0) {
                userInfoModel = success.fieldsList;
            }
            return success.copy(userInfoModel);
        }

        public final UserInfoModel component1() {
            return this.fieldsList;
        }

        public final Success copy(UserInfoModel fieldsList) {
            Intrinsics.checkNotNullParameter(fieldsList, "fieldsList");
            return new Success(fieldsList);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Success) && Intrinsics.areEqual(this.fieldsList, ((Success) obj).fieldsList);
        }

        public int hashCode() {
            return this.fieldsList.hashCode();
        }

        public String toString() {
            UserInfoModel userInfoModel = this.fieldsList;
            return "Success(fieldsList=" + userInfoModel + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(UserInfoModel fieldsList) {
            super(null);
            Intrinsics.checkNotNullParameter(fieldsList, "fieldsList");
            this.fieldsList = fieldsList;
        }

        public final UserInfoModel getFieldsList() {
            return this.fieldsList;
        }
    }

    private WithdrawalFieldsState() {
    }

    /* compiled from: UserInfoUseCase.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/userInfo/domain/WithdrawalFieldsState$Error;", "Lcom/softlabs/bet20/architecture/features/userInfo/domain/WithdrawalFieldsState;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Error extends WithdrawalFieldsState {
        public static final int $stable = 0;
        public static final Error INSTANCE = new Error();

        private Error() {
            super(null);
        }
    }

    /* compiled from: UserInfoUseCase.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/userInfo/domain/WithdrawalFieldsState$Loading;", "Lcom/softlabs/bet20/architecture/features/userInfo/domain/WithdrawalFieldsState;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Loading extends WithdrawalFieldsState {
        public static final int $stable = 0;
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }
    }
}
