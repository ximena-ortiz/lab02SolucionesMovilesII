package com.softlabs.network.model.request.user;

import com.softlabs.preferences.data.UserInfoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: SaveRequestBody.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0095\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0002\u0010\u0014J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J·\u0001\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÆ\u0001J\u0013\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010:\u001a\u00020\u0005HÖ\u0001J\t\u0010;\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0016R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&¨\u0006<"}, d2 = {"Lcom/softlabs/network/model/request/user/SaveRequestBody;", "", "id", "", "type", "", "email", "firstName", "lastName", "prefix", "phone", "currency", "address", "street", "city", "postCode", UserInfoConstantsKt.ID_USER_BIRTHDAY_FIELD, "personalCode", "country", "Lcom/softlabs/network/model/request/user/CountryRequestBody;", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/softlabs/network/model/request/user/CountryRequestBody;)V", "getAddress", "()Ljava/lang/String;", "getBirthday", "getCity", "getCountry", "()Lcom/softlabs/network/model/request/user/CountryRequestBody;", "getCurrency", "getEmail", "getFirstName", "getId", "getLastName", "getPersonalCode", "getPhone", "getPostCode", "getPrefix", "getStreet", "getType", "()I", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SaveRequestBody {
    private final String address;
    private final String birthday;
    private final String city;
    private final CountryRequestBody country;
    private final String currency;
    private final String email;
    private final String firstName;
    private final String id;
    private final String lastName;
    private final String personalCode;
    private final String phone;
    private final String postCode;
    private final String prefix;
    private final String street;
    private final int type;

    public final String component1() {
        return this.id;
    }

    public final String component10() {
        return this.street;
    }

    public final String component11() {
        return this.city;
    }

    public final String component12() {
        return this.postCode;
    }

    public final String component13() {
        return this.birthday;
    }

    public final String component14() {
        return this.personalCode;
    }

    public final CountryRequestBody component15() {
        return this.country;
    }

    public final int component2() {
        return this.type;
    }

    public final String component3() {
        return this.email;
    }

    public final String component4() {
        return this.firstName;
    }

    public final String component5() {
        return this.lastName;
    }

    public final String component6() {
        return this.prefix;
    }

    public final String component7() {
        return this.phone;
    }

    public final String component8() {
        return this.currency;
    }

    public final String component9() {
        return this.address;
    }

    public final SaveRequestBody copy(String id, int i, String str, String str2, String str3, String str4, String str5, String currency, String str6, String str7, String str8, String str9, String str10, String str11, CountryRequestBody countryRequestBody) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(currency, "currency");
        return new SaveRequestBody(id, i, str, str2, str3, str4, str5, currency, str6, str7, str8, str9, str10, str11, countryRequestBody);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SaveRequestBody) {
            SaveRequestBody saveRequestBody = (SaveRequestBody) obj;
            return Intrinsics.areEqual(this.id, saveRequestBody.id) && this.type == saveRequestBody.type && Intrinsics.areEqual(this.email, saveRequestBody.email) && Intrinsics.areEqual(this.firstName, saveRequestBody.firstName) && Intrinsics.areEqual(this.lastName, saveRequestBody.lastName) && Intrinsics.areEqual(this.prefix, saveRequestBody.prefix) && Intrinsics.areEqual(this.phone, saveRequestBody.phone) && Intrinsics.areEqual(this.currency, saveRequestBody.currency) && Intrinsics.areEqual(this.address, saveRequestBody.address) && Intrinsics.areEqual(this.street, saveRequestBody.street) && Intrinsics.areEqual(this.city, saveRequestBody.city) && Intrinsics.areEqual(this.postCode, saveRequestBody.postCode) && Intrinsics.areEqual(this.birthday, saveRequestBody.birthday) && Intrinsics.areEqual(this.personalCode, saveRequestBody.personalCode) && Intrinsics.areEqual(this.country, saveRequestBody.country);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((this.id.hashCode() * 31) + this.type) * 31;
        String str = this.email;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.firstName;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.lastName;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.prefix;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.phone;
        int hashCode6 = (((hashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.currency.hashCode()) * 31;
        String str6 = this.address;
        int hashCode7 = (hashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.street;
        int hashCode8 = (hashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.city;
        int hashCode9 = (hashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.postCode;
        int hashCode10 = (hashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.birthday;
        int hashCode11 = (hashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.personalCode;
        int hashCode12 = (hashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        CountryRequestBody countryRequestBody = this.country;
        return hashCode12 + (countryRequestBody != null ? countryRequestBody.hashCode() : 0);
    }

    public String toString() {
        String str = this.id;
        int i = this.type;
        String str2 = this.email;
        String str3 = this.firstName;
        String str4 = this.lastName;
        String str5 = this.prefix;
        String str6 = this.phone;
        String str7 = this.currency;
        String str8 = this.address;
        String str9 = this.street;
        String str10 = this.city;
        String str11 = this.postCode;
        String str12 = this.birthday;
        String str13 = this.personalCode;
        CountryRequestBody countryRequestBody = this.country;
        return "SaveRequestBody(id=" + str + ", type=" + i + ", email=" + str2 + ", firstName=" + str3 + ", lastName=" + str4 + ", prefix=" + str5 + ", phone=" + str6 + ", currency=" + str7 + ", address=" + str8 + ", street=" + str9 + ", city=" + str10 + ", postCode=" + str11 + ", birthday=" + str12 + ", personalCode=" + str13 + ", country=" + countryRequestBody + ")";
    }

    public SaveRequestBody(String id, int i, String str, String str2, String str3, String str4, String str5, String currency, String str6, String str7, String str8, String str9, String str10, String str11, CountryRequestBody countryRequestBody) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(currency, "currency");
        this.id = id;
        this.type = i;
        this.email = str;
        this.firstName = str2;
        this.lastName = str3;
        this.prefix = str4;
        this.phone = str5;
        this.currency = currency;
        this.address = str6;
        this.street = str7;
        this.city = str8;
        this.postCode = str9;
        this.birthday = str10;
        this.personalCode = str11;
        this.country = countryRequestBody;
    }

    public final String getId() {
        return this.id;
    }

    public final int getType() {
        return this.type;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final String getPrefix() {
        return this.prefix;
    }

    public final String getPhone() {
        return this.phone;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final String getAddress() {
        return this.address;
    }

    public final String getStreet() {
        return this.street;
    }

    public final String getCity() {
        return this.city;
    }

    public final String getPostCode() {
        return this.postCode;
    }

    public final String getBirthday() {
        return this.birthday;
    }

    public final String getPersonalCode() {
        return this.personalCode;
    }

    public final CountryRequestBody getCountry() {
        return this.country;
    }
}
