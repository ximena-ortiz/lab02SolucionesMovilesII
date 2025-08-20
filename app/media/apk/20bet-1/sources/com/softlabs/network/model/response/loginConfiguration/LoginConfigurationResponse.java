package com.softlabs.network.model.response.loginConfiguration;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: LoginConfigurationResponse.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0002\u0010\u0007J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J)\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/softlabs/network/model/response/loginConfiguration/LoginConfigurationResponse;", "", "loginType", "", "", "countries", "Lcom/softlabs/network/model/response/loginConfiguration/CountryConfiguration;", "(Ljava/util/List;Ljava/util/List;)V", "getCountries", "()Ljava/util/List;", "getLoginType", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class LoginConfigurationResponse {
    private final List<CountryConfiguration> countries;
    private final List<Integer> loginType;

    public LoginConfigurationResponse() {
        this(null, null, 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LoginConfigurationResponse copy$default(LoginConfigurationResponse loginConfigurationResponse, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = loginConfigurationResponse.loginType;
        }
        if ((i & 2) != 0) {
            list2 = loginConfigurationResponse.countries;
        }
        return loginConfigurationResponse.copy(list, list2);
    }

    public final List<Integer> component1() {
        return this.loginType;
    }

    public final List<CountryConfiguration> component2() {
        return this.countries;
    }

    public final LoginConfigurationResponse copy(List<Integer> loginType, List<CountryConfiguration> countries) {
        Intrinsics.checkNotNullParameter(loginType, "loginType");
        Intrinsics.checkNotNullParameter(countries, "countries");
        return new LoginConfigurationResponse(loginType, countries);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LoginConfigurationResponse) {
            LoginConfigurationResponse loginConfigurationResponse = (LoginConfigurationResponse) obj;
            return Intrinsics.areEqual(this.loginType, loginConfigurationResponse.loginType) && Intrinsics.areEqual(this.countries, loginConfigurationResponse.countries);
        }
        return false;
    }

    public int hashCode() {
        return (this.loginType.hashCode() * 31) + this.countries.hashCode();
    }

    public String toString() {
        List<Integer> list = this.loginType;
        List<CountryConfiguration> list2 = this.countries;
        return "LoginConfigurationResponse(loginType=" + list + ", countries=" + list2 + ")";
    }

    public LoginConfigurationResponse(List<Integer> loginType, List<CountryConfiguration> countries) {
        Intrinsics.checkNotNullParameter(loginType, "loginType");
        Intrinsics.checkNotNullParameter(countries, "countries");
        this.loginType = loginType;
        this.countries = countries;
    }

    public /* synthetic */ LoginConfigurationResponse(List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? CollectionsKt.emptyList() : list2);
    }

    public final List<Integer> getLoginType() {
        return this.loginType;
    }

    public final List<CountryConfiguration> getCountries() {
        return this.countries;
    }
}
