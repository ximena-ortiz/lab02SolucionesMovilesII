package com.softlabs.userinfo.domain.user.domain;

import com.softlabs.preferences.data.UserInfoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: UserPresentationModel.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b*\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bq\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003¢\u0006\u0002\u0010\u0010J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\u008d\u0001\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u000201HÖ\u0001J\t\u00102\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0012¨\u00063"}, d2 = {"Lcom/softlabs/userinfo/domain/user/domain/UserContactData;", "", "email", "", "phoneFlagPath", "phonePrefix", "phone", UserInfoConstantsKt.ID_USER_BIRTHDAY_FIELD, "countryName", "city", "street", "postCode", "fullName", "firstName", "lastName", "personalCode", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBirthday", "()Ljava/lang/String;", "getCity", "getCountryName", "getEmail", "getFirstName", "getFullName", "getLastName", "getPersonalCode", "getPhone", "getPhoneFlagPath", "getPhonePrefix", "getPostCode", "getStreet", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "userInfo_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class UserContactData {
    private final String birthday;
    private final String city;
    private final String countryName;
    private final String email;
    private final String firstName;
    private final String fullName;
    private final String lastName;
    private final String personalCode;
    private final String phone;
    private final String phoneFlagPath;
    private final String phonePrefix;
    private final String postCode;
    private final String street;

    public final String component1() {
        return this.email;
    }

    public final String component10() {
        return this.fullName;
    }

    public final String component11() {
        return this.firstName;
    }

    public final String component12() {
        return this.lastName;
    }

    public final String component13() {
        return this.personalCode;
    }

    public final String component2() {
        return this.phoneFlagPath;
    }

    public final String component3() {
        return this.phonePrefix;
    }

    public final String component4() {
        return this.phone;
    }

    public final String component5() {
        return this.birthday;
    }

    public final String component6() {
        return this.countryName;
    }

    public final String component7() {
        return this.city;
    }

    public final String component8() {
        return this.street;
    }

    public final String component9() {
        return this.postCode;
    }

    public final UserContactData copy(String email, String str, String phonePrefix, String phone, String birthday, String countryName, String city, String street, String postCode, String fullName, String firstName, String lastName, String personalCode) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(phonePrefix, "phonePrefix");
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(birthday, "birthday");
        Intrinsics.checkNotNullParameter(countryName, "countryName");
        Intrinsics.checkNotNullParameter(city, "city");
        Intrinsics.checkNotNullParameter(street, "street");
        Intrinsics.checkNotNullParameter(postCode, "postCode");
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        Intrinsics.checkNotNullParameter(firstName, "firstName");
        Intrinsics.checkNotNullParameter(lastName, "lastName");
        Intrinsics.checkNotNullParameter(personalCode, "personalCode");
        return new UserContactData(email, str, phonePrefix, phone, birthday, countryName, city, street, postCode, fullName, firstName, lastName, personalCode);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UserContactData) {
            UserContactData userContactData = (UserContactData) obj;
            return Intrinsics.areEqual(this.email, userContactData.email) && Intrinsics.areEqual(this.phoneFlagPath, userContactData.phoneFlagPath) && Intrinsics.areEqual(this.phonePrefix, userContactData.phonePrefix) && Intrinsics.areEqual(this.phone, userContactData.phone) && Intrinsics.areEqual(this.birthday, userContactData.birthday) && Intrinsics.areEqual(this.countryName, userContactData.countryName) && Intrinsics.areEqual(this.city, userContactData.city) && Intrinsics.areEqual(this.street, userContactData.street) && Intrinsics.areEqual(this.postCode, userContactData.postCode) && Intrinsics.areEqual(this.fullName, userContactData.fullName) && Intrinsics.areEqual(this.firstName, userContactData.firstName) && Intrinsics.areEqual(this.lastName, userContactData.lastName) && Intrinsics.areEqual(this.personalCode, userContactData.personalCode);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = this.email.hashCode() * 31;
        String str = this.phoneFlagPath;
        return ((((((((((((((((((((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.phonePrefix.hashCode()) * 31) + this.phone.hashCode()) * 31) + this.birthday.hashCode()) * 31) + this.countryName.hashCode()) * 31) + this.city.hashCode()) * 31) + this.street.hashCode()) * 31) + this.postCode.hashCode()) * 31) + this.fullName.hashCode()) * 31) + this.firstName.hashCode()) * 31) + this.lastName.hashCode()) * 31) + this.personalCode.hashCode();
    }

    public String toString() {
        String str = this.email;
        String str2 = this.phoneFlagPath;
        String str3 = this.phonePrefix;
        String str4 = this.phone;
        String str5 = this.birthday;
        String str6 = this.countryName;
        String str7 = this.city;
        String str8 = this.street;
        String str9 = this.postCode;
        String str10 = this.fullName;
        String str11 = this.firstName;
        String str12 = this.lastName;
        String str13 = this.personalCode;
        return "UserContactData(email=" + str + ", phoneFlagPath=" + str2 + ", phonePrefix=" + str3 + ", phone=" + str4 + ", birthday=" + str5 + ", countryName=" + str6 + ", city=" + str7 + ", street=" + str8 + ", postCode=" + str9 + ", fullName=" + str10 + ", firstName=" + str11 + ", lastName=" + str12 + ", personalCode=" + str13 + ")";
    }

    public UserContactData(String email, String str, String phonePrefix, String phone, String birthday, String countryName, String city, String street, String postCode, String fullName, String firstName, String lastName, String personalCode) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(phonePrefix, "phonePrefix");
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(birthday, "birthday");
        Intrinsics.checkNotNullParameter(countryName, "countryName");
        Intrinsics.checkNotNullParameter(city, "city");
        Intrinsics.checkNotNullParameter(street, "street");
        Intrinsics.checkNotNullParameter(postCode, "postCode");
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        Intrinsics.checkNotNullParameter(firstName, "firstName");
        Intrinsics.checkNotNullParameter(lastName, "lastName");
        Intrinsics.checkNotNullParameter(personalCode, "personalCode");
        this.email = email;
        this.phoneFlagPath = str;
        this.phonePrefix = phonePrefix;
        this.phone = phone;
        this.birthday = birthday;
        this.countryName = countryName;
        this.city = city;
        this.street = street;
        this.postCode = postCode;
        this.fullName = fullName;
        this.firstName = firstName;
        this.lastName = lastName;
        this.personalCode = personalCode;
    }

    public /* synthetic */ UserContactData(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13);
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getPhoneFlagPath() {
        return this.phoneFlagPath;
    }

    public final String getPhonePrefix() {
        return this.phonePrefix;
    }

    public final String getPhone() {
        return this.phone;
    }

    public final String getBirthday() {
        return this.birthday;
    }

    public final String getCountryName() {
        return this.countryName;
    }

    public final String getCity() {
        return this.city;
    }

    public final String getStreet() {
        return this.street;
    }

    public final String getPostCode() {
        return this.postCode;
    }

    public final String getFullName() {
        return this.fullName;
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final String getPersonalCode() {
        return this.personalCode;
    }
}
