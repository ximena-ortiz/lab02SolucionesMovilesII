package com.softlabs.network.model.request.registration;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.google.gson.annotations.SerializedName;
import io.sentry.protocol.Device;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ConfirmationVerificationData.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J?\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0016\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/softlabs/network/model/request/registration/ConfirmationVerificationData;", "", "type", "", "phone", "", "email", RemoteConfigConstants.RequestFieldKey.COUNTRY_CODE, Device.JsonKeys.LOCALE, "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCountryCode", "()Ljava/lang/String;", "getEmail", "getLocale", "getPhone", "getType", "()I", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ConfirmationVerificationData {
    @SerializedName("country")
    private final String countryCode;
    @SerializedName("email")
    private final String email;
    @SerializedName(Device.JsonKeys.LOCALE)
    private final String locale;
    @SerializedName("phone")
    private final String phone;
    @SerializedName("type")
    private final int type;

    public static /* synthetic */ ConfirmationVerificationData copy$default(ConfirmationVerificationData confirmationVerificationData, int i, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = confirmationVerificationData.type;
        }
        if ((i2 & 2) != 0) {
            str = confirmationVerificationData.phone;
        }
        String str5 = str;
        if ((i2 & 4) != 0) {
            str2 = confirmationVerificationData.email;
        }
        String str6 = str2;
        if ((i2 & 8) != 0) {
            str3 = confirmationVerificationData.countryCode;
        }
        String str7 = str3;
        if ((i2 & 16) != 0) {
            str4 = confirmationVerificationData.locale;
        }
        return confirmationVerificationData.copy(i, str5, str6, str7, str4);
    }

    public final int component1() {
        return this.type;
    }

    public final String component2() {
        return this.phone;
    }

    public final String component3() {
        return this.email;
    }

    public final String component4() {
        return this.countryCode;
    }

    public final String component5() {
        return this.locale;
    }

    public final ConfirmationVerificationData copy(int i, String str, String str2, String countryCode, String locale) {
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(locale, "locale");
        return new ConfirmationVerificationData(i, str, str2, countryCode, locale);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ConfirmationVerificationData) {
            ConfirmationVerificationData confirmationVerificationData = (ConfirmationVerificationData) obj;
            return this.type == confirmationVerificationData.type && Intrinsics.areEqual(this.phone, confirmationVerificationData.phone) && Intrinsics.areEqual(this.email, confirmationVerificationData.email) && Intrinsics.areEqual(this.countryCode, confirmationVerificationData.countryCode) && Intrinsics.areEqual(this.locale, confirmationVerificationData.locale);
        }
        return false;
    }

    public int hashCode() {
        int i = this.type * 31;
        String str = this.phone;
        int hashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.email;
        return ((((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.countryCode.hashCode()) * 31) + this.locale.hashCode();
    }

    public String toString() {
        int i = this.type;
        String str = this.phone;
        String str2 = this.email;
        String str3 = this.countryCode;
        String str4 = this.locale;
        return "ConfirmationVerificationData(type=" + i + ", phone=" + str + ", email=" + str2 + ", countryCode=" + str3 + ", locale=" + str4 + ")";
    }

    public ConfirmationVerificationData(int i, String str, String str2, String countryCode, String locale) {
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(locale, "locale");
        this.type = i;
        this.phone = str;
        this.email = str2;
        this.countryCode = countryCode;
        this.locale = locale;
    }

    public final int getType() {
        return this.type;
    }

    public final String getPhone() {
        return this.phone;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getLocale() {
        return this.locale;
    }
}
