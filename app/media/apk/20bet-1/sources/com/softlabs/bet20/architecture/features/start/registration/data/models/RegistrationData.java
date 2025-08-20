package com.softlabs.bet20.architecture.features.start.registration.data.models;

import com.softlabs.network.model.response.common.Country;
import com.softlabs.network.model.response.registration.Province;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: RegistrationData.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R\u001a\u0010\u0018\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000eR\u001a\u0010\u001b\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\u00020\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/registration/data/models/RegistrationData;", "", "()V", "country", "Lcom/softlabs/network/model/response/common/Country;", "getCountry", "()Lcom/softlabs/network/model/response/common/Country;", "setCountry", "(Lcom/softlabs/network/model/response/common/Country;)V", "currency", "", "getCurrency", "()Ljava/lang/String;", "setCurrency", "(Ljava/lang/String;)V", "disableCountryField", "", "getDisableCountryField", "()Z", "setDisableCountryField", "(Z)V", "disableCurrencyField", "getDisableCurrencyField", "setDisableCurrencyField", "prefix", "getPrefix", "setPrefix", "province", "Lcom/softlabs/network/model/response/registration/Province;", "getProvince", "()Lcom/softlabs/network/model/response/registration/Province;", "setProvince", "(Lcom/softlabs/network/model/response/registration/Province;)V", "registrationStatus", "", "getRegistrationStatus", "()I", "setRegistrationStatus", "(I)V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class RegistrationData {
    public static final int $stable = 8;
    private boolean disableCountryField;
    private boolean disableCurrencyField;
    private int registrationStatus;
    private Country country = new Country();
    private Province province = new Province();
    private String prefix = "";
    private String currency = "";

    public final Country getCountry() {
        return this.country;
    }

    public final void setCountry(Country country) {
        Intrinsics.checkNotNullParameter(country, "<set-?>");
        this.country = country;
    }

    public final Province getProvince() {
        return this.province;
    }

    public final void setProvince(Province province) {
        Intrinsics.checkNotNullParameter(province, "<set-?>");
        this.province = province;
    }

    public final String getPrefix() {
        return this.prefix;
    }

    public final void setPrefix(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.prefix = str;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final void setCurrency(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.currency = str;
    }

    public final int getRegistrationStatus() {
        return this.registrationStatus;
    }

    public final void setRegistrationStatus(int i) {
        this.registrationStatus = i;
    }

    public final boolean getDisableCountryField() {
        return this.disableCountryField;
    }

    public final void setDisableCountryField(boolean z) {
        this.disableCountryField = z;
    }

    public final boolean getDisableCurrencyField() {
        return this.disableCurrencyField;
    }

    public final void setDisableCurrencyField(boolean z) {
        this.disableCurrencyField = z;
    }
}
