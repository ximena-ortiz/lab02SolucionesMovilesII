package com.softlabs.bet20.architecture.features.configuration.data.model;

import com.softlabs.bet20.architecture.features.start.registration.data.models.PhoneData;
import com.softlabs.network.model.response.loginConfiguration.CountryConfiguration;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: LoginConfigurationModel.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000eJH\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/softlabs/bet20/architecture/features/configuration/data/model/LoginConfigurationModel;", "", "phoneData", "Lcom/softlabs/bet20/architecture/features/start/registration/data/models/PhoneData;", "loginTypes", "", "", "countries", "Lcom/softlabs/network/model/response/loginConfiguration/CountryConfiguration;", "countryId", "(Lcom/softlabs/bet20/architecture/features/start/registration/data/models/PhoneData;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;)V", "getCountries", "()Ljava/util/List;", "getCountryId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLoginTypes", "getPhoneData", "()Lcom/softlabs/bet20/architecture/features/start/registration/data/models/PhoneData;", "component1", "component2", "component3", "component4", "copy", "(Lcom/softlabs/bet20/architecture/features/start/registration/data/models/PhoneData;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;)Lcom/softlabs/bet20/architecture/features/configuration/data/model/LoginConfigurationModel;", "equals", "", "other", "hashCode", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LoginConfigurationModel {
    public static final int $stable = 8;
    private final List<CountryConfiguration> countries;
    private final Integer countryId;
    private final List<Integer> loginTypes;
    private final PhoneData phoneData;

    public LoginConfigurationModel() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LoginConfigurationModel copy$default(LoginConfigurationModel loginConfigurationModel, PhoneData phoneData, List list, List list2, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            phoneData = loginConfigurationModel.phoneData;
        }
        if ((i & 2) != 0) {
            list = loginConfigurationModel.loginTypes;
        }
        if ((i & 4) != 0) {
            list2 = loginConfigurationModel.countries;
        }
        if ((i & 8) != 0) {
            num = loginConfigurationModel.countryId;
        }
        return loginConfigurationModel.copy(phoneData, list, list2, num);
    }

    public final PhoneData component1() {
        return this.phoneData;
    }

    public final List<Integer> component2() {
        return this.loginTypes;
    }

    public final List<CountryConfiguration> component3() {
        return this.countries;
    }

    public final Integer component4() {
        return this.countryId;
    }

    public final LoginConfigurationModel copy(PhoneData phoneData, List<Integer> list, List<CountryConfiguration> countries, Integer num) {
        Intrinsics.checkNotNullParameter(countries, "countries");
        return new LoginConfigurationModel(phoneData, list, countries, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LoginConfigurationModel) {
            LoginConfigurationModel loginConfigurationModel = (LoginConfigurationModel) obj;
            return Intrinsics.areEqual(this.phoneData, loginConfigurationModel.phoneData) && Intrinsics.areEqual(this.loginTypes, loginConfigurationModel.loginTypes) && Intrinsics.areEqual(this.countries, loginConfigurationModel.countries) && Intrinsics.areEqual(this.countryId, loginConfigurationModel.countryId);
        }
        return false;
    }

    public int hashCode() {
        PhoneData phoneData = this.phoneData;
        int hashCode = (phoneData == null ? 0 : phoneData.hashCode()) * 31;
        List<Integer> list = this.loginTypes;
        int hashCode2 = (((hashCode + (list == null ? 0 : list.hashCode())) * 31) + this.countries.hashCode()) * 31;
        Integer num = this.countryId;
        return hashCode2 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        PhoneData phoneData = this.phoneData;
        List<Integer> list = this.loginTypes;
        List<CountryConfiguration> list2 = this.countries;
        Integer num = this.countryId;
        return "LoginConfigurationModel(phoneData=" + phoneData + ", loginTypes=" + list + ", countries=" + list2 + ", countryId=" + num + ")";
    }

    public LoginConfigurationModel(PhoneData phoneData, List<Integer> list, List<CountryConfiguration> countries, Integer num) {
        Intrinsics.checkNotNullParameter(countries, "countries");
        this.phoneData = phoneData;
        this.loginTypes = list;
        this.countries = countries;
        this.countryId = num;
    }

    public final PhoneData getPhoneData() {
        return this.phoneData;
    }

    public /* synthetic */ LoginConfigurationModel(PhoneData phoneData, List list, List list2, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : phoneData, (i & 2) != 0 ? CollectionsKt.emptyList() : list, (i & 4) != 0 ? CollectionsKt.emptyList() : list2, (i & 8) != 0 ? null : num);
    }

    public final List<Integer> getLoginTypes() {
        return this.loginTypes;
    }

    public final List<CountryConfiguration> getCountries() {
        return this.countries;
    }

    public final Integer getCountryId() {
        return this.countryId;
    }
}
