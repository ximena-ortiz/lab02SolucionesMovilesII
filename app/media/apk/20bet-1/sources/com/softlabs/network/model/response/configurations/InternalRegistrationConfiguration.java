package com.softlabs.network.model.response.configurations;

import com.softlabs.bet20.GlobalKt;
import com.softlabs.network.model.response.common.Country;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ConfigRegistration.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0083\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00120\b\u0002\u0010\b\u001a*\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00060\tj\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0006`\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0014J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J1\u0010 \u001a*\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00060\tj\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0006`\u000bHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0014J\u008c\u0001\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u000620\b\u0002\u0010\b\u001a*\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00060\tj\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0006`\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010%J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\u0003HÖ\u0001J\t\u0010*\u001a\u00020\nHÖ\u0001R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R9\u0010\b\u001a*\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00060\tj\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0006`\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u001a\u0010\u0014R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u001b\u0010\u0014R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u001c\u0010\u0014¨\u0006+"}, d2 = {"Lcom/softlabs/network/model/response/configurations/InternalRegistrationConfiguration;", "", "providerTypeId", "", GlobalKt.ARG_REGISTRATION_TYPE, "allowedCountries", "", "Lcom/softlabs/network/model/response/common/Country;", "fieldsConfiguration", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "limitsItem", "Lcom/softlabs/network/model/response/configurations/ConfigForm;", "emailCodeTimer", "phoneCodeTimer", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/util/HashMap;Lcom/softlabs/network/model/response/configurations/ConfigForm;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getAllowedCountries", "()Ljava/util/List;", "getEmailCodeTimer", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getFieldsConfiguration", "()Ljava/util/HashMap;", "getLimitsItem", "()Lcom/softlabs/network/model/response/configurations/ConfigForm;", "getPhoneCodeTimer", "getProviderTypeId", "getRegistrationType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/util/HashMap;Lcom/softlabs/network/model/response/configurations/ConfigForm;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/softlabs/network/model/response/configurations/InternalRegistrationConfiguration;", "equals", "", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class InternalRegistrationConfiguration {
    private final List<Country> allowedCountries;
    private final Integer emailCodeTimer;
    private final HashMap<String, List<String>> fieldsConfiguration;
    private final ConfigForm limitsItem;
    private final Integer phoneCodeTimer;
    private final Integer providerTypeId;
    private final Integer registrationType;

    public InternalRegistrationConfiguration() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ InternalRegistrationConfiguration copy$default(InternalRegistrationConfiguration internalRegistrationConfiguration, Integer num, Integer num2, List list, HashMap hashMap, ConfigForm configForm, Integer num3, Integer num4, int i, Object obj) {
        if ((i & 1) != 0) {
            num = internalRegistrationConfiguration.providerTypeId;
        }
        if ((i & 2) != 0) {
            num2 = internalRegistrationConfiguration.registrationType;
        }
        Integer num5 = num2;
        List<Country> list2 = list;
        if ((i & 4) != 0) {
            list2 = internalRegistrationConfiguration.allowedCountries;
        }
        List list3 = list2;
        HashMap<String, List<String>> hashMap2 = hashMap;
        if ((i & 8) != 0) {
            hashMap2 = internalRegistrationConfiguration.fieldsConfiguration;
        }
        HashMap hashMap3 = hashMap2;
        if ((i & 16) != 0) {
            configForm = internalRegistrationConfiguration.limitsItem;
        }
        ConfigForm configForm2 = configForm;
        if ((i & 32) != 0) {
            num3 = internalRegistrationConfiguration.emailCodeTimer;
        }
        Integer num6 = num3;
        if ((i & 64) != 0) {
            num4 = internalRegistrationConfiguration.phoneCodeTimer;
        }
        return internalRegistrationConfiguration.copy(num, num5, list3, hashMap3, configForm2, num6, num4);
    }

    public final Integer component1() {
        return this.providerTypeId;
    }

    public final Integer component2() {
        return this.registrationType;
    }

    public final List<Country> component3() {
        return this.allowedCountries;
    }

    public final HashMap<String, List<String>> component4() {
        return this.fieldsConfiguration;
    }

    public final ConfigForm component5() {
        return this.limitsItem;
    }

    public final Integer component6() {
        return this.emailCodeTimer;
    }

    public final Integer component7() {
        return this.phoneCodeTimer;
    }

    public final InternalRegistrationConfiguration copy(Integer num, Integer num2, List<Country> allowedCountries, HashMap<String, List<String>> fieldsConfiguration, ConfigForm configForm, Integer num3, Integer num4) {
        Intrinsics.checkNotNullParameter(allowedCountries, "allowedCountries");
        Intrinsics.checkNotNullParameter(fieldsConfiguration, "fieldsConfiguration");
        return new InternalRegistrationConfiguration(num, num2, allowedCountries, fieldsConfiguration, configForm, num3, num4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof InternalRegistrationConfiguration) {
            InternalRegistrationConfiguration internalRegistrationConfiguration = (InternalRegistrationConfiguration) obj;
            return Intrinsics.areEqual(this.providerTypeId, internalRegistrationConfiguration.providerTypeId) && Intrinsics.areEqual(this.registrationType, internalRegistrationConfiguration.registrationType) && Intrinsics.areEqual(this.allowedCountries, internalRegistrationConfiguration.allowedCountries) && Intrinsics.areEqual(this.fieldsConfiguration, internalRegistrationConfiguration.fieldsConfiguration) && Intrinsics.areEqual(this.limitsItem, internalRegistrationConfiguration.limitsItem) && Intrinsics.areEqual(this.emailCodeTimer, internalRegistrationConfiguration.emailCodeTimer) && Intrinsics.areEqual(this.phoneCodeTimer, internalRegistrationConfiguration.phoneCodeTimer);
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.providerTypeId;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.registrationType;
        int hashCode2 = (((((hashCode + (num2 == null ? 0 : num2.hashCode())) * 31) + this.allowedCountries.hashCode()) * 31) + this.fieldsConfiguration.hashCode()) * 31;
        ConfigForm configForm = this.limitsItem;
        int hashCode3 = (hashCode2 + (configForm == null ? 0 : configForm.hashCode())) * 31;
        Integer num3 = this.emailCodeTimer;
        int hashCode4 = (hashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.phoneCodeTimer;
        return hashCode4 + (num4 != null ? num4.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.providerTypeId;
        Integer num2 = this.registrationType;
        List<Country> list = this.allowedCountries;
        HashMap<String, List<String>> hashMap = this.fieldsConfiguration;
        ConfigForm configForm = this.limitsItem;
        Integer num3 = this.emailCodeTimer;
        Integer num4 = this.phoneCodeTimer;
        return "InternalRegistrationConfiguration(providerTypeId=" + num + ", registrationType=" + num2 + ", allowedCountries=" + list + ", fieldsConfiguration=" + hashMap + ", limitsItem=" + configForm + ", emailCodeTimer=" + num3 + ", phoneCodeTimer=" + num4 + ")";
    }

    public InternalRegistrationConfiguration(Integer num, Integer num2, List<Country> allowedCountries, HashMap<String, List<String>> fieldsConfiguration, ConfigForm configForm, Integer num3, Integer num4) {
        Intrinsics.checkNotNullParameter(allowedCountries, "allowedCountries");
        Intrinsics.checkNotNullParameter(fieldsConfiguration, "fieldsConfiguration");
        this.providerTypeId = num;
        this.registrationType = num2;
        this.allowedCountries = allowedCountries;
        this.fieldsConfiguration = fieldsConfiguration;
        this.limitsItem = configForm;
        this.emailCodeTimer = num3;
        this.phoneCodeTimer = num4;
    }

    public final Integer getProviderTypeId() {
        return this.providerTypeId;
    }

    public final Integer getRegistrationType() {
        return this.registrationType;
    }

    public /* synthetic */ InternalRegistrationConfiguration(Integer num, Integer num2, ArrayList arrayList, HashMap hashMap, ConfigForm configForm, Integer num3, Integer num4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? new ArrayList() : arrayList, (i & 8) != 0 ? new HashMap() : hashMap, (i & 16) != 0 ? null : configForm, (i & 32) != 0 ? null : num3, (i & 64) != 0 ? null : num4);
    }

    public final List<Country> getAllowedCountries() {
        return this.allowedCountries;
    }

    public final HashMap<String, List<String>> getFieldsConfiguration() {
        return this.fieldsConfiguration;
    }

    public final ConfigForm getLimitsItem() {
        return this.limitsItem;
    }

    public final Integer getEmailCodeTimer() {
        return this.emailCodeTimer;
    }

    public final Integer getPhoneCodeTimer() {
        return this.phoneCodeTimer;
    }
}
