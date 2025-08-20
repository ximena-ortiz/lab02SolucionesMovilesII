package com.softlabs.bet20.architecture.features.start.registration.data.models;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: RegistrationPresentationModel.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b-\b\u0087\b\u0018\u00002\u00020\u0001B\u0085\u0001\u0012$\b\u0002\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\b¢\u0006\u0002\u0010\u0012J%\u0010-\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006HÆ\u0003J\t\u0010.\u001a\u00020\bHÆ\u0003J\t\u0010/\u001a\u00020\bHÆ\u0003J\t\u00100\u001a\u00020\bHÆ\u0003J\t\u00101\u001a\u00020\bHÆ\u0003J\t\u00102\u001a\u00020\bHÆ\u0003J\t\u00103\u001a\u00020\bHÆ\u0003J\t\u00104\u001a\u00020\bHÆ\u0003J\t\u00105\u001a\u00020\u000fHÆ\u0003J\t\u00106\u001a\u00020\bHÆ\u0003J\u0089\u0001\u00107\u001a\u00020\u00002$\b\u0002\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\bHÆ\u0001J\u0013\u00108\u001a\u00020\b2\b\u00109\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010:\u001a\u00020\u000fHÖ\u0001J\t\u0010;\u001a\u00020\u0004HÖ\u0001R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0011\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\u001a\u0010\u0010\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R6\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\r\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0014\"\u0004\b \u0010\u0016R\u001a\u0010\f\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010\u0016R\u001a\u0010\u000b\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0014\"\u0004\b$\u0010\u0016R\u001a\u0010\t\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0014\"\u0004\b&\u0010\u0016R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u0010\n\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0014\"\u0004\b,\u0010\u0016¨\u0006<"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/registration/data/models/ConfigurationResult;", "", "fields", "Ljava/util/HashMap;", "", "Lcom/softlabs/bet20/architecture/features/start/registration/data/models/RegistrationFieldModel;", "Lkotlin/collections/HashMap;", "bonusesEnabled", "", "promotionsEnabled", "smsFieldEnabled", "phoneFieldEnabled", "passwordSectionEnabled", "nationalitySwitchEnabled", "requiredAge", "", "emailFieldEnabled", "emailCodeFieldEnabled", "(Ljava/util/HashMap;ZZZZZZIZZ)V", "getBonusesEnabled", "()Z", "setBonusesEnabled", "(Z)V", "getEmailCodeFieldEnabled", "setEmailCodeFieldEnabled", "getEmailFieldEnabled", "setEmailFieldEnabled", "getFields", "()Ljava/util/HashMap;", "setFields", "(Ljava/util/HashMap;)V", "getNationalitySwitchEnabled", "setNationalitySwitchEnabled", "getPasswordSectionEnabled", "setPasswordSectionEnabled", "getPhoneFieldEnabled", "setPhoneFieldEnabled", "getPromotionsEnabled", "setPromotionsEnabled", "getRequiredAge", "()I", "setRequiredAge", "(I)V", "getSmsFieldEnabled", "setSmsFieldEnabled", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ConfigurationResult {
    public static final int $stable = 8;
    private boolean bonusesEnabled;
    private boolean emailCodeFieldEnabled;
    private boolean emailFieldEnabled;
    private HashMap<String, RegistrationFieldModel> fields;
    private boolean nationalitySwitchEnabled;
    private boolean passwordSectionEnabled;
    private boolean phoneFieldEnabled;
    private boolean promotionsEnabled;
    private int requiredAge;
    private boolean smsFieldEnabled;

    public ConfigurationResult() {
        this(null, false, false, false, false, false, false, 0, false, false, AnalyticsListener.EVENT_DRM_KEYS_LOADED, null);
    }

    public final HashMap<String, RegistrationFieldModel> component1() {
        return this.fields;
    }

    public final boolean component10() {
        return this.emailCodeFieldEnabled;
    }

    public final boolean component2() {
        return this.bonusesEnabled;
    }

    public final boolean component3() {
        return this.promotionsEnabled;
    }

    public final boolean component4() {
        return this.smsFieldEnabled;
    }

    public final boolean component5() {
        return this.phoneFieldEnabled;
    }

    public final boolean component6() {
        return this.passwordSectionEnabled;
    }

    public final boolean component7() {
        return this.nationalitySwitchEnabled;
    }

    public final int component8() {
        return this.requiredAge;
    }

    public final boolean component9() {
        return this.emailFieldEnabled;
    }

    public final ConfigurationResult copy(HashMap<String, RegistrationFieldModel> fields, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i, boolean z7, boolean z8) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        return new ConfigurationResult(fields, z, z2, z3, z4, z5, z6, i, z7, z8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ConfigurationResult) {
            ConfigurationResult configurationResult = (ConfigurationResult) obj;
            return Intrinsics.areEqual(this.fields, configurationResult.fields) && this.bonusesEnabled == configurationResult.bonusesEnabled && this.promotionsEnabled == configurationResult.promotionsEnabled && this.smsFieldEnabled == configurationResult.smsFieldEnabled && this.phoneFieldEnabled == configurationResult.phoneFieldEnabled && this.passwordSectionEnabled == configurationResult.passwordSectionEnabled && this.nationalitySwitchEnabled == configurationResult.nationalitySwitchEnabled && this.requiredAge == configurationResult.requiredAge && this.emailFieldEnabled == configurationResult.emailFieldEnabled && this.emailCodeFieldEnabled == configurationResult.emailCodeFieldEnabled;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = this.fields.hashCode() * 31;
        boolean z = this.bonusesEnabled;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (hashCode + i) * 31;
        boolean z2 = this.promotionsEnabled;
        int i3 = z2;
        if (z2 != 0) {
            i3 = 1;
        }
        int i4 = (i2 + i3) * 31;
        boolean z3 = this.smsFieldEnabled;
        int i5 = z3;
        if (z3 != 0) {
            i5 = 1;
        }
        int i6 = (i4 + i5) * 31;
        boolean z4 = this.phoneFieldEnabled;
        int i7 = z4;
        if (z4 != 0) {
            i7 = 1;
        }
        int i8 = (i6 + i7) * 31;
        boolean z5 = this.passwordSectionEnabled;
        int i9 = z5;
        if (z5 != 0) {
            i9 = 1;
        }
        int i10 = (i8 + i9) * 31;
        boolean z6 = this.nationalitySwitchEnabled;
        int i11 = z6;
        if (z6 != 0) {
            i11 = 1;
        }
        int i12 = (((i10 + i11) * 31) + this.requiredAge) * 31;
        boolean z7 = this.emailFieldEnabled;
        int i13 = z7;
        if (z7 != 0) {
            i13 = 1;
        }
        int i14 = (i12 + i13) * 31;
        boolean z8 = this.emailCodeFieldEnabled;
        return i14 + (z8 ? 1 : z8 ? 1 : 0);
    }

    public String toString() {
        HashMap<String, RegistrationFieldModel> hashMap = this.fields;
        boolean z = this.bonusesEnabled;
        boolean z2 = this.promotionsEnabled;
        boolean z3 = this.smsFieldEnabled;
        boolean z4 = this.phoneFieldEnabled;
        boolean z5 = this.passwordSectionEnabled;
        boolean z6 = this.nationalitySwitchEnabled;
        int i = this.requiredAge;
        boolean z7 = this.emailFieldEnabled;
        boolean z8 = this.emailCodeFieldEnabled;
        return "ConfigurationResult(fields=" + hashMap + ", bonusesEnabled=" + z + ", promotionsEnabled=" + z2 + ", smsFieldEnabled=" + z3 + ", phoneFieldEnabled=" + z4 + ", passwordSectionEnabled=" + z5 + ", nationalitySwitchEnabled=" + z6 + ", requiredAge=" + i + ", emailFieldEnabled=" + z7 + ", emailCodeFieldEnabled=" + z8 + ")";
    }

    public ConfigurationResult(HashMap<String, RegistrationFieldModel> fields, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i, boolean z7, boolean z8) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        this.fields = fields;
        this.bonusesEnabled = z;
        this.promotionsEnabled = z2;
        this.smsFieldEnabled = z3;
        this.phoneFieldEnabled = z4;
        this.passwordSectionEnabled = z5;
        this.nationalitySwitchEnabled = z6;
        this.requiredAge = i;
        this.emailFieldEnabled = z7;
        this.emailCodeFieldEnabled = z8;
    }

    public /* synthetic */ ConfigurationResult(HashMap hashMap, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i, boolean z7, boolean z8, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? new HashMap() : hashMap, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? false : z2, (i2 & 8) != 0 ? false : z3, (i2 & 16) != 0 ? false : z4, (i2 & 32) != 0 ? false : z5, (i2 & 64) != 0 ? false : z6, (i2 & 128) != 0 ? 18 : i, (i2 & 256) != 0 ? false : z7, (i2 & 512) == 0 ? z8 : false);
    }

    public final HashMap<String, RegistrationFieldModel> getFields() {
        return this.fields;
    }

    public final void setFields(HashMap<String, RegistrationFieldModel> hashMap) {
        Intrinsics.checkNotNullParameter(hashMap, "<set-?>");
        this.fields = hashMap;
    }

    public final boolean getBonusesEnabled() {
        return this.bonusesEnabled;
    }

    public final void setBonusesEnabled(boolean z) {
        this.bonusesEnabled = z;
    }

    public final boolean getPromotionsEnabled() {
        return this.promotionsEnabled;
    }

    public final void setPromotionsEnabled(boolean z) {
        this.promotionsEnabled = z;
    }

    public final boolean getSmsFieldEnabled() {
        return this.smsFieldEnabled;
    }

    public final void setSmsFieldEnabled(boolean z) {
        this.smsFieldEnabled = z;
    }

    public final boolean getPhoneFieldEnabled() {
        return this.phoneFieldEnabled;
    }

    public final void setPhoneFieldEnabled(boolean z) {
        this.phoneFieldEnabled = z;
    }

    public final boolean getPasswordSectionEnabled() {
        return this.passwordSectionEnabled;
    }

    public final void setPasswordSectionEnabled(boolean z) {
        this.passwordSectionEnabled = z;
    }

    public final boolean getNationalitySwitchEnabled() {
        return this.nationalitySwitchEnabled;
    }

    public final void setNationalitySwitchEnabled(boolean z) {
        this.nationalitySwitchEnabled = z;
    }

    public final int getRequiredAge() {
        return this.requiredAge;
    }

    public final void setRequiredAge(int i) {
        this.requiredAge = i;
    }

    public final boolean getEmailFieldEnabled() {
        return this.emailFieldEnabled;
    }

    public final void setEmailFieldEnabled(boolean z) {
        this.emailFieldEnabled = z;
    }

    public final boolean getEmailCodeFieldEnabled() {
        return this.emailCodeFieldEnabled;
    }

    public final void setEmailCodeFieldEnabled(boolean z) {
        this.emailCodeFieldEnabled = z;
    }
}
