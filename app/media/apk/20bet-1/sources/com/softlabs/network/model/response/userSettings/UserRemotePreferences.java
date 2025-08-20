package com.softlabs.network.model.response.userSettings;

import com.google.gson.annotations.SerializedName;
import com.softlabs.core.domain.enums.OddsFormatType;
import io.sentry.protocol.Device;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: UserRemotePreferences.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b'\b\u0086\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0007¢\u0006\u0002\u0010\u0012J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0007HÆ\u0003J\t\u0010*\u001a\u00020\tHÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\fHÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0007HÆ\u0003J\u0081\u0001\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u0007HÆ\u0001J\u0013\u00100\u001a\u00020\t2\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0006\u001a\u00020\u0003HÖ\u0001J\t\u00102\u001a\u00020\u0007HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0016\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0016\u0010\u000e\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0016\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014R\u0016\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014R\u0016\u0010\u0011\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0018¨\u00063"}, d2 = {"Lcom/softlabs/network/model/response/userSettings/UserRemotePreferences;", "", "changeLive", "", "displayBalance", "emailMarketingAllowed", "hashCode", "", "madeBet", "", "oddIndication", "oddsFormat", "Lcom/softlabs/core/domain/enums/OddsFormatType;", "phoneMarketingAllowed", "qrCodeUrl", "tfa", "timeFormat", Device.JsonKeys.TIMEZONE, "(IIILjava/lang/String;ZILcom/softlabs/core/domain/enums/OddsFormatType;ILjava/lang/String;IILjava/lang/String;)V", "getChangeLive", "()I", "getDisplayBalance", "getEmailMarketingAllowed", "getHashCode", "()Ljava/lang/String;", "getMadeBet", "()Z", "getOddIndication", "getOddsFormat", "()Lcom/softlabs/core/domain/enums/OddsFormatType;", "getPhoneMarketingAllowed", "getQrCodeUrl", "getTfa", "getTimeFormat", "getTimezone", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class UserRemotePreferences {
    @SerializedName("changeLive")
    private final int changeLive;
    @SerializedName("display_balance")
    private final int displayBalance;
    @SerializedName("email_marketing_allowed")
    private final int emailMarketingAllowed;
    @SerializedName("hashCode")
    private final String hashCode;
    @SerializedName("madeBet")
    private final boolean madeBet;
    @SerializedName("odd_indication")
    private final int oddIndication;
    @SerializedName("odds_format")
    private final OddsFormatType oddsFormat;
    @SerializedName("phone_marketing_allowed")
    private final int phoneMarketingAllowed;
    @SerializedName("qrCodeUrl")
    private final String qrCodeUrl;
    @SerializedName("tfa")
    private final int tfa;
    @SerializedName("time_format")
    private final int timeFormat;
    @SerializedName(Device.JsonKeys.TIMEZONE)
    private final String timezone;

    public final int component1() {
        return this.changeLive;
    }

    public final int component10() {
        return this.tfa;
    }

    public final int component11() {
        return this.timeFormat;
    }

    public final String component12() {
        return this.timezone;
    }

    public final int component2() {
        return this.displayBalance;
    }

    public final int component3() {
        return this.emailMarketingAllowed;
    }

    public final String component4() {
        return this.hashCode;
    }

    public final boolean component5() {
        return this.madeBet;
    }

    public final int component6() {
        return this.oddIndication;
    }

    public final OddsFormatType component7() {
        return this.oddsFormat;
    }

    public final int component8() {
        return this.phoneMarketingAllowed;
    }

    public final String component9() {
        return this.qrCodeUrl;
    }

    public final UserRemotePreferences copy(int i, int i2, int i3, String hashCode, boolean z, int i4, OddsFormatType oddsFormat, int i5, String qrCodeUrl, int i6, int i7, String timezone) {
        Intrinsics.checkNotNullParameter(hashCode, "hashCode");
        Intrinsics.checkNotNullParameter(oddsFormat, "oddsFormat");
        Intrinsics.checkNotNullParameter(qrCodeUrl, "qrCodeUrl");
        Intrinsics.checkNotNullParameter(timezone, "timezone");
        return new UserRemotePreferences(i, i2, i3, hashCode, z, i4, oddsFormat, i5, qrCodeUrl, i6, i7, timezone);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UserRemotePreferences) {
            UserRemotePreferences userRemotePreferences = (UserRemotePreferences) obj;
            return this.changeLive == userRemotePreferences.changeLive && this.displayBalance == userRemotePreferences.displayBalance && this.emailMarketingAllowed == userRemotePreferences.emailMarketingAllowed && Intrinsics.areEqual(this.hashCode, userRemotePreferences.hashCode) && this.madeBet == userRemotePreferences.madeBet && this.oddIndication == userRemotePreferences.oddIndication && this.oddsFormat == userRemotePreferences.oddsFormat && this.phoneMarketingAllowed == userRemotePreferences.phoneMarketingAllowed && Intrinsics.areEqual(this.qrCodeUrl, userRemotePreferences.qrCodeUrl) && this.tfa == userRemotePreferences.tfa && this.timeFormat == userRemotePreferences.timeFormat && Intrinsics.areEqual(this.timezone, userRemotePreferences.timezone);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = ((((((this.changeLive * 31) + this.displayBalance) * 31) + this.emailMarketingAllowed) * 31) + this.hashCode.hashCode()) * 31;
        boolean z = this.madeBet;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return ((((((((((((((hashCode + i) * 31) + this.oddIndication) * 31) + this.oddsFormat.hashCode()) * 31) + this.phoneMarketingAllowed) * 31) + this.qrCodeUrl.hashCode()) * 31) + this.tfa) * 31) + this.timeFormat) * 31) + this.timezone.hashCode();
    }

    public String toString() {
        int i = this.changeLive;
        int i2 = this.displayBalance;
        int i3 = this.emailMarketingAllowed;
        String str = this.hashCode;
        boolean z = this.madeBet;
        int i4 = this.oddIndication;
        OddsFormatType oddsFormatType = this.oddsFormat;
        int i5 = this.phoneMarketingAllowed;
        String str2 = this.qrCodeUrl;
        int i6 = this.tfa;
        int i7 = this.timeFormat;
        String str3 = this.timezone;
        return "UserRemotePreferences(changeLive=" + i + ", displayBalance=" + i2 + ", emailMarketingAllowed=" + i3 + ", hashCode=" + str + ", madeBet=" + z + ", oddIndication=" + i4 + ", oddsFormat=" + oddsFormatType + ", phoneMarketingAllowed=" + i5 + ", qrCodeUrl=" + str2 + ", tfa=" + i6 + ", timeFormat=" + i7 + ", timezone=" + str3 + ")";
    }

    public UserRemotePreferences(int i, int i2, int i3, String hashCode, boolean z, int i4, OddsFormatType oddsFormat, int i5, String qrCodeUrl, int i6, int i7, String timezone) {
        Intrinsics.checkNotNullParameter(hashCode, "hashCode");
        Intrinsics.checkNotNullParameter(oddsFormat, "oddsFormat");
        Intrinsics.checkNotNullParameter(qrCodeUrl, "qrCodeUrl");
        Intrinsics.checkNotNullParameter(timezone, "timezone");
        this.changeLive = i;
        this.displayBalance = i2;
        this.emailMarketingAllowed = i3;
        this.hashCode = hashCode;
        this.madeBet = z;
        this.oddIndication = i4;
        this.oddsFormat = oddsFormat;
        this.phoneMarketingAllowed = i5;
        this.qrCodeUrl = qrCodeUrl;
        this.tfa = i6;
        this.timeFormat = i7;
        this.timezone = timezone;
    }

    public final int getChangeLive() {
        return this.changeLive;
    }

    public final int getDisplayBalance() {
        return this.displayBalance;
    }

    public final int getEmailMarketingAllowed() {
        return this.emailMarketingAllowed;
    }

    public final String getHashCode() {
        return this.hashCode;
    }

    public final boolean getMadeBet() {
        return this.madeBet;
    }

    public final int getOddIndication() {
        return this.oddIndication;
    }

    public final OddsFormatType getOddsFormat() {
        return this.oddsFormat;
    }

    public final int getPhoneMarketingAllowed() {
        return this.phoneMarketingAllowed;
    }

    public final String getQrCodeUrl() {
        return this.qrCodeUrl;
    }

    public final int getTfa() {
        return this.tfa;
    }

    public final int getTimeFormat() {
        return this.timeFormat;
    }

    public final String getTimezone() {
        return this.timezone;
    }
}
