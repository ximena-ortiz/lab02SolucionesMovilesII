package com.softlabs.network.model.response.userInfo;

import com.google.gson.annotations.SerializedName;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import com.softlabs.network.model.response.common.Country;
import com.softlabs.preferences.data.UserInfoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: User.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b3\b\u0086\b\u0018\u00002\u00020\u0001BÉ\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u001a\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u001cJ\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0005HÆ\u0003J\t\u00108\u001a\u00020\u0005HÆ\u0003J\t\u00109\u001a\u00020\u0005HÆ\u0003J\t\u0010:\u001a\u00020\u0005HÆ\u0003J\u000f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\t\u0010=\u001a\u00020\u0018HÆ\u0003J\t\u0010>\u001a\u00020\u001aHÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010@\u001a\u00020\u0005HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010D\u001a\u00020\u0005HÆ\u0003J\t\u0010E\u001a\u00020\u0005HÆ\u0003J\t\u0010F\u001a\u00020\u0005HÆ\u0003J\t\u0010G\u001a\u00020\u0005HÆ\u0003JÍ\u0001\u0010H\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00052\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010I\u001a\u00020\u001a2\b\u0010J\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010K\u001a\u00020\u0018HÖ\u0001J\t\u0010L\u001a\u00020\u0005HÖ\u0001R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010 R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010 R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010 R\u0016\u0010\u0019\u001a\u00020\u001a8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010 R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010 R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b1\u0010 R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b2\u0010 R\u0016\u0010\u000f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u0010 R\u0011\u0010\u0011\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b4\u0010 R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b5\u0010 ¨\u0006M"}, d2 = {"Lcom/softlabs/network/model/response/userInfo/User;", "", "id", "", "email", "", "comPointAccounts", "Lcom/softlabs/network/model/response/userInfo/ComPointAccounts;", "firstName", "lastName", UserInfoConstantsKt.ID_USER_BIRTHDAY_FIELD, "personalCode", "phone", "currency", "street", "postCode", "city", "prefix", "accounts", "", "Lcom/softlabs/network/model/response/userInfo/Account;", "country", "Lcom/softlabs/network/model/response/common/Country;", "disabledStatusCode", "", "hasPassword", "", "mustMigrateThrough", "(JLjava/lang/String;Lcom/softlabs/network/model/response/userInfo/ComPointAccounts;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/softlabs/network/model/response/common/Country;IZLjava/lang/String;)V", "getAccounts", "()Ljava/util/List;", "getBirthday", "()Ljava/lang/String;", "getCity", "getComPointAccounts", "()Lcom/softlabs/network/model/response/userInfo/ComPointAccounts;", "getCountry", "()Lcom/softlabs/network/model/response/common/Country;", "getCurrency", "getDisabledStatusCode", "()I", "getEmail", "getFirstName", "getHasPassword", "()Z", "getId", "()J", "getLastName", "getMustMigrateThrough", "getPersonalCode", "getPhone", "getPostCode", "getPrefix", "getStreet", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class User {
    private final List<Account> accounts;
    private final String birthday;
    private final String city;
    @SerializedName("compPointAccounts")
    private final ComPointAccounts comPointAccounts;
    private final Country country;
    private final String currency;
    private final int disabledStatusCode;
    private final String email;
    @SerializedName(UserInfoConstantsKt.ID_USER_FIRST_NAME_FIELD)
    private final String firstName;
    @SerializedName("isNeedCurrentPasswordWhenChanging")
    private final boolean hasPassword;
    private final long id;
    @SerializedName(UserInfoConstantsKt.ID_USER_LAST_NAME_FIELD)
    private final String lastName;
    @SerializedName("isNeedCompleteMigrationSource")
    private final String mustMigrateThrough;
    private final String personalCode;
    private final String phone;
    @SerializedName(UserInfoConstantsKt.ID_USER_POST_CODE_FIELD)
    private final String postCode;
    private final String prefix;
    private final String street;

    public User() {
        this(0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, false, null, 262143, null);
    }

    public final long component1() {
        return this.id;
    }

    public final String component10() {
        return this.street;
    }

    public final String component11() {
        return this.postCode;
    }

    public final String component12() {
        return this.city;
    }

    public final String component13() {
        return this.prefix;
    }

    public final List<Account> component14() {
        return this.accounts;
    }

    public final Country component15() {
        return this.country;
    }

    public final int component16() {
        return this.disabledStatusCode;
    }

    public final boolean component17() {
        return this.hasPassword;
    }

    public final String component18() {
        return this.mustMigrateThrough;
    }

    public final String component2() {
        return this.email;
    }

    public final ComPointAccounts component3() {
        return this.comPointAccounts;
    }

    public final String component4() {
        return this.firstName;
    }

    public final String component5() {
        return this.lastName;
    }

    public final String component6() {
        return this.birthday;
    }

    public final String component7() {
        return this.personalCode;
    }

    public final String component8() {
        return this.phone;
    }

    public final String component9() {
        return this.currency;
    }

    public final User copy(long j, String email, ComPointAccounts comPointAccounts, String str, String str2, String birthday, String personalCode, String phone, String currency, String street, String postCode, String city, String prefix, List<Account> accounts, Country country, int i, boolean z, String str3) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(birthday, "birthday");
        Intrinsics.checkNotNullParameter(personalCode, "personalCode");
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(street, "street");
        Intrinsics.checkNotNullParameter(postCode, "postCode");
        Intrinsics.checkNotNullParameter(city, "city");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(accounts, "accounts");
        return new User(j, email, comPointAccounts, str, str2, birthday, personalCode, phone, currency, street, postCode, city, prefix, accounts, country, i, z, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof User) {
            User user = (User) obj;
            return this.id == user.id && Intrinsics.areEqual(this.email, user.email) && Intrinsics.areEqual(this.comPointAccounts, user.comPointAccounts) && Intrinsics.areEqual(this.firstName, user.firstName) && Intrinsics.areEqual(this.lastName, user.lastName) && Intrinsics.areEqual(this.birthday, user.birthday) && Intrinsics.areEqual(this.personalCode, user.personalCode) && Intrinsics.areEqual(this.phone, user.phone) && Intrinsics.areEqual(this.currency, user.currency) && Intrinsics.areEqual(this.street, user.street) && Intrinsics.areEqual(this.postCode, user.postCode) && Intrinsics.areEqual(this.city, user.city) && Intrinsics.areEqual(this.prefix, user.prefix) && Intrinsics.areEqual(this.accounts, user.accounts) && Intrinsics.areEqual(this.country, user.country) && this.disabledStatusCode == user.disabledStatusCode && this.hasPassword == user.hasPassword && Intrinsics.areEqual(this.mustMigrateThrough, user.mustMigrateThrough);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int m = ((EventListDomainData$$ExternalSyntheticBackport0.m(this.id) * 31) + this.email.hashCode()) * 31;
        ComPointAccounts comPointAccounts = this.comPointAccounts;
        int hashCode = (m + (comPointAccounts == null ? 0 : comPointAccounts.hashCode())) * 31;
        String str = this.firstName;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.lastName;
        int hashCode3 = (((((((((((((((((((hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.birthday.hashCode()) * 31) + this.personalCode.hashCode()) * 31) + this.phone.hashCode()) * 31) + this.currency.hashCode()) * 31) + this.street.hashCode()) * 31) + this.postCode.hashCode()) * 31) + this.city.hashCode()) * 31) + this.prefix.hashCode()) * 31) + this.accounts.hashCode()) * 31;
        Country country = this.country;
        int hashCode4 = (((hashCode3 + (country == null ? 0 : country.hashCode())) * 31) + this.disabledStatusCode) * 31;
        boolean z = this.hasPassword;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (hashCode4 + i) * 31;
        String str3 = this.mustMigrateThrough;
        return i2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        long j = this.id;
        String str = this.email;
        ComPointAccounts comPointAccounts = this.comPointAccounts;
        String str2 = this.firstName;
        String str3 = this.lastName;
        String str4 = this.birthday;
        String str5 = this.personalCode;
        String str6 = this.phone;
        String str7 = this.currency;
        String str8 = this.street;
        String str9 = this.postCode;
        String str10 = this.city;
        String str11 = this.prefix;
        List<Account> list = this.accounts;
        Country country = this.country;
        int i = this.disabledStatusCode;
        boolean z = this.hasPassword;
        String str12 = this.mustMigrateThrough;
        return "User(id=" + j + ", email=" + str + ", comPointAccounts=" + comPointAccounts + ", firstName=" + str2 + ", lastName=" + str3 + ", birthday=" + str4 + ", personalCode=" + str5 + ", phone=" + str6 + ", currency=" + str7 + ", street=" + str8 + ", postCode=" + str9 + ", city=" + str10 + ", prefix=" + str11 + ", accounts=" + list + ", country=" + country + ", disabledStatusCode=" + i + ", hasPassword=" + z + ", mustMigrateThrough=" + str12 + ")";
    }

    public User(long j, String email, ComPointAccounts comPointAccounts, String str, String str2, String birthday, String personalCode, String phone, String currency, String street, String postCode, String city, String prefix, List<Account> accounts, Country country, int i, boolean z, String str3) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(birthday, "birthday");
        Intrinsics.checkNotNullParameter(personalCode, "personalCode");
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(street, "street");
        Intrinsics.checkNotNullParameter(postCode, "postCode");
        Intrinsics.checkNotNullParameter(city, "city");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(accounts, "accounts");
        this.id = j;
        this.email = email;
        this.comPointAccounts = comPointAccounts;
        this.firstName = str;
        this.lastName = str2;
        this.birthday = birthday;
        this.personalCode = personalCode;
        this.phone = phone;
        this.currency = currency;
        this.street = street;
        this.postCode = postCode;
        this.city = city;
        this.prefix = prefix;
        this.accounts = accounts;
        this.country = country;
        this.disabledStatusCode = i;
        this.hasPassword = z;
        this.mustMigrateThrough = str3;
    }

    public final long getId() {
        return this.id;
    }

    public final String getEmail() {
        return this.email;
    }

    public final ComPointAccounts getComPointAccounts() {
        return this.comPointAccounts;
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final String getBirthday() {
        return this.birthday;
    }

    public final String getPersonalCode() {
        return this.personalCode;
    }

    public final String getPhone() {
        return this.phone;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final String getStreet() {
        return this.street;
    }

    public final String getPostCode() {
        return this.postCode;
    }

    public final String getCity() {
        return this.city;
    }

    public final String getPrefix() {
        return this.prefix;
    }

    public /* synthetic */ User(long j, String str, ComPointAccounts comPointAccounts, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, List list, Country country, int i, boolean z, String str12, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0L : j, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? null : comPointAccounts, (i2 & 8) != 0 ? null : str2, (i2 & 16) != 0 ? null : str3, (i2 & 32) != 0 ? "" : str4, (i2 & 64) != 0 ? "" : str5, (i2 & 128) != 0 ? "" : str6, (i2 & 256) != 0 ? "" : str7, (i2 & 512) != 0 ? "" : str8, (i2 & 1024) != 0 ? "" : str9, (i2 & 2048) != 0 ? "" : str10, (i2 & 4096) == 0 ? str11 : "", (i2 & 8192) != 0 ? CollectionsKt.emptyList() : list, (i2 & 16384) != 0 ? null : country, (i2 & 32768) != 0 ? 0 : i, (i2 & 65536) == 0 ? z : false, (i2 & 131072) != 0 ? null : str12);
    }

    public final List<Account> getAccounts() {
        return this.accounts;
    }

    public final Country getCountry() {
        return this.country;
    }

    public final int getDisabledStatusCode() {
        return this.disabledStatusCode;
    }

    public final boolean getHasPassword() {
        return this.hasPassword;
    }

    public final String getMustMigrateThrough() {
        return this.mustMigrateThrough;
    }
}
