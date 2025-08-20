package com.softlabs.network.model.response.smartId;

import com.softlabs.preferences.data.RegistrationConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: SmartIdDataResponse.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/softlabs/network/model/response/smartId/SmartIdDataResponse;", "", RegistrationConstantsKt.ID_SURNAME_FIELD, "", "name", "country", "personalCode", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCountry", "()Ljava/lang/String;", "getName", "getPersonalCode", "getSurname", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SmartIdDataResponse {
    private final String country;
    private final String name;
    private final String personalCode;
    private final String surname;

    public static /* synthetic */ SmartIdDataResponse copy$default(SmartIdDataResponse smartIdDataResponse, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = smartIdDataResponse.surname;
        }
        if ((i & 2) != 0) {
            str2 = smartIdDataResponse.name;
        }
        if ((i & 4) != 0) {
            str3 = smartIdDataResponse.country;
        }
        if ((i & 8) != 0) {
            str4 = smartIdDataResponse.personalCode;
        }
        return smartIdDataResponse.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.surname;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.country;
    }

    public final String component4() {
        return this.personalCode;
    }

    public final SmartIdDataResponse copy(String surname, String name, String country, String personalCode) {
        Intrinsics.checkNotNullParameter(surname, "surname");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(country, "country");
        Intrinsics.checkNotNullParameter(personalCode, "personalCode");
        return new SmartIdDataResponse(surname, name, country, personalCode);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SmartIdDataResponse) {
            SmartIdDataResponse smartIdDataResponse = (SmartIdDataResponse) obj;
            return Intrinsics.areEqual(this.surname, smartIdDataResponse.surname) && Intrinsics.areEqual(this.name, smartIdDataResponse.name) && Intrinsics.areEqual(this.country, smartIdDataResponse.country) && Intrinsics.areEqual(this.personalCode, smartIdDataResponse.personalCode);
        }
        return false;
    }

    public int hashCode() {
        return (((((this.surname.hashCode() * 31) + this.name.hashCode()) * 31) + this.country.hashCode()) * 31) + this.personalCode.hashCode();
    }

    public String toString() {
        String str = this.surname;
        String str2 = this.name;
        String str3 = this.country;
        String str4 = this.personalCode;
        return "SmartIdDataResponse(surname=" + str + ", name=" + str2 + ", country=" + str3 + ", personalCode=" + str4 + ")";
    }

    public SmartIdDataResponse(String surname, String name, String country, String personalCode) {
        Intrinsics.checkNotNullParameter(surname, "surname");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(country, "country");
        Intrinsics.checkNotNullParameter(personalCode, "personalCode");
        this.surname = surname;
        this.name = name;
        this.country = country;
        this.personalCode = personalCode;
    }

    public final String getSurname() {
        return this.surname;
    }

    public final String getName() {
        return this.name;
    }

    public final String getCountry() {
        return this.country;
    }

    public final String getPersonalCode() {
        return this.personalCode;
    }
}
