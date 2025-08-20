package com.softlabs.network.model.request.registration;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.google.gson.annotations.SerializedName;
import com.softlabs.preferences.data.RegistrationConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: RegistrationRequestBody.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\bN\b\u0086\b\u0018\u00002\u00020\u0001Bï\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0016\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010 \u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010$\u001a\u00020\u0016¢\u0006\u0002\u0010%J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010P\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010)J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010R\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010)J\t\u0010S\u001a\u00020\u0016HÆ\u0003J\u0010\u0010T\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010)J\u000b\u0010U\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010V\u001a\u00020\u0003HÆ\u0003J\t\u0010W\u001a\u00020\u0003HÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010[\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010)J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010!HÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010b\u001a\u00020\u0016HÆ\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jú\u0002\u0010i\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010$\u001a\u00020\u0016HÆ\u0001¢\u0006\u0002\u0010jJ\u0013\u0010k\u001a\u00020\u00162\b\u0010l\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010m\u001a\u00020\u0012HÖ\u0001J\t\u0010n\u001a\u00020\u0003HÖ\u0001R\u0011\u0010$\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\n\n\u0002\u0010*\u001a\u0004\b(\u0010)R\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010,R\u0013\u0010\"\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010,R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010,R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010,R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010,R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010,R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010,R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0012¢\u0006\n\n\u0002\u0010*\u001a\u0004\b4\u0010)R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010,R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010,R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010,R\u0016\u0010\u0019\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u0010,R\u0013\u0010 \u001a\u0004\u0018\u00010!¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u0010,R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u0010,R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u0010,R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b>\u0010,R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b?\u0010,R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b@\u0010,R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bA\u0010,R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\bB\u0010'R\u0015\u0010\u001d\u001a\u0004\u0018\u00010\u0012¢\u0006\n\n\u0002\u0010*\u001a\u0004\bC\u0010)R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0012¢\u0006\n\n\u0002\u0010*\u001a\u0004\bD\u0010)R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bE\u0010,R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bF\u0010,R\u0013\u0010#\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bG\u0010,R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bH\u0010,R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bI\u0010,¨\u0006o"}, d2 = {"Lcom/softlabs/network/model/request/registration/RegistrationRequestBody;", "", "currency", "", "city", "street", RemoteConfigConstants.RequestFieldKey.COUNTRY_CODE, RegistrationConstantsKt.ID_BIRTH_FIELD, "email", RegistrationConstantsKt.ID_EMAIL_CODE_FIELD, "name", RegistrationConstantsKt.ID_SURNAME_FIELD, "password", "prefix", "phone", RegistrationConstantsKt.ID_SMS_FIELD, "postcode", RegistrationConstantsKt.ID_BONUSES_FIELD, "", "personalCode", RegistrationConstantsKt.ID_PROVINCE_FIELD, RegistrationConstantsKt.ID_PROMOTION_FIELD, "", "gender", "btag", "langIso", "gpsAdId", RegistrationConstantsKt.ID_PROMO_CODE, "iban", "provider", "sessionId", "idToken", "limits", "Lcom/softlabs/network/model/request/registration/RequestLimit;", "code", "state", "acceptPolicy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;ZLjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/softlabs/network/model/request/registration/RequestLimit;Ljava/lang/String;Ljava/lang/String;Z)V", "getAcceptPolicy", "()Z", "getBonusType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getBtag", "()Ljava/lang/String;", "getCity", "getCode", "getCountryCode", "getCurrency", "getDob", "getEmail", "getEmailCode", "getGender", "getGpsAdId", "getIban", "getIdToken", "getLangIso", "getLimits", "()Lcom/softlabs/network/model/request/registration/RequestLimit;", "getName", "getPassword", "getPersonalCode", "getPhone", "getPostcode", "getPrefix", "getPromoCode", "getPromotion", "getProvider", "getProvinceId", "getSessionId", "getSmsCode", "getState", "getStreet", "getSurname", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component3", "component30", "component31", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;ZLjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/softlabs/network/model/request/registration/RequestLimit;Ljava/lang/String;Ljava/lang/String;Z)Lcom/softlabs/network/model/request/registration/RegistrationRequestBody;", "equals", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class RegistrationRequestBody {
    private final boolean acceptPolicy;
    private final Integer bonusType;
    private final String btag;
    private final String city;
    private final String code;
    @SerializedName("country")
    private final String countryCode;
    private final String currency;
    private final String dob;
    private final String email;
    private final String emailCode;
    private final Integer gender;
    private final String gpsAdId;
    private final String iban;
    private final String idToken;
    @SerializedName("langiso")
    private final String langIso;
    private final RequestLimit limits;
    private final String name;
    private final String password;
    private final String personalCode;
    private final String phone;
    private final String postcode;
    private final String prefix;
    private final String promoCode;
    private final boolean promotion;
    private final Integer provider;
    private final Integer provinceId;
    private final String sessionId;
    private final String smsCode;
    private final String state;
    private final String street;
    private final String surname;

    public final String component1() {
        return this.currency;
    }

    public final String component10() {
        return this.password;
    }

    public final String component11() {
        return this.prefix;
    }

    public final String component12() {
        return this.phone;
    }

    public final String component13() {
        return this.smsCode;
    }

    public final String component14() {
        return this.postcode;
    }

    public final Integer component15() {
        return this.bonusType;
    }

    public final String component16() {
        return this.personalCode;
    }

    public final Integer component17() {
        return this.provinceId;
    }

    public final boolean component18() {
        return this.promotion;
    }

    public final Integer component19() {
        return this.gender;
    }

    public final String component2() {
        return this.city;
    }

    public final String component20() {
        return this.btag;
    }

    public final String component21() {
        return this.langIso;
    }

    public final String component22() {
        return this.gpsAdId;
    }

    public final String component23() {
        return this.promoCode;
    }

    public final String component24() {
        return this.iban;
    }

    public final Integer component25() {
        return this.provider;
    }

    public final String component26() {
        return this.sessionId;
    }

    public final String component27() {
        return this.idToken;
    }

    public final RequestLimit component28() {
        return this.limits;
    }

    public final String component29() {
        return this.code;
    }

    public final String component3() {
        return this.street;
    }

    public final String component30() {
        return this.state;
    }

    public final boolean component31() {
        return this.acceptPolicy;
    }

    public final String component4() {
        return this.countryCode;
    }

    public final String component5() {
        return this.dob;
    }

    public final String component6() {
        return this.email;
    }

    public final String component7() {
        return this.emailCode;
    }

    public final String component8() {
        return this.name;
    }

    public final String component9() {
        return this.surname;
    }

    public final RegistrationRequestBody copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, Integer num, String str15, Integer num2, boolean z, Integer num3, String btag, String langIso, String str16, String str17, String str18, Integer num4, String str19, String str20, RequestLimit requestLimit, String str21, String str22, boolean z2) {
        Intrinsics.checkNotNullParameter(btag, "btag");
        Intrinsics.checkNotNullParameter(langIso, "langIso");
        return new RegistrationRequestBody(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, num, str15, num2, z, num3, btag, langIso, str16, str17, str18, num4, str19, str20, requestLimit, str21, str22, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RegistrationRequestBody) {
            RegistrationRequestBody registrationRequestBody = (RegistrationRequestBody) obj;
            return Intrinsics.areEqual(this.currency, registrationRequestBody.currency) && Intrinsics.areEqual(this.city, registrationRequestBody.city) && Intrinsics.areEqual(this.street, registrationRequestBody.street) && Intrinsics.areEqual(this.countryCode, registrationRequestBody.countryCode) && Intrinsics.areEqual(this.dob, registrationRequestBody.dob) && Intrinsics.areEqual(this.email, registrationRequestBody.email) && Intrinsics.areEqual(this.emailCode, registrationRequestBody.emailCode) && Intrinsics.areEqual(this.name, registrationRequestBody.name) && Intrinsics.areEqual(this.surname, registrationRequestBody.surname) && Intrinsics.areEqual(this.password, registrationRequestBody.password) && Intrinsics.areEqual(this.prefix, registrationRequestBody.prefix) && Intrinsics.areEqual(this.phone, registrationRequestBody.phone) && Intrinsics.areEqual(this.smsCode, registrationRequestBody.smsCode) && Intrinsics.areEqual(this.postcode, registrationRequestBody.postcode) && Intrinsics.areEqual(this.bonusType, registrationRequestBody.bonusType) && Intrinsics.areEqual(this.personalCode, registrationRequestBody.personalCode) && Intrinsics.areEqual(this.provinceId, registrationRequestBody.provinceId) && this.promotion == registrationRequestBody.promotion && Intrinsics.areEqual(this.gender, registrationRequestBody.gender) && Intrinsics.areEqual(this.btag, registrationRequestBody.btag) && Intrinsics.areEqual(this.langIso, registrationRequestBody.langIso) && Intrinsics.areEqual(this.gpsAdId, registrationRequestBody.gpsAdId) && Intrinsics.areEqual(this.promoCode, registrationRequestBody.promoCode) && Intrinsics.areEqual(this.iban, registrationRequestBody.iban) && Intrinsics.areEqual(this.provider, registrationRequestBody.provider) && Intrinsics.areEqual(this.sessionId, registrationRequestBody.sessionId) && Intrinsics.areEqual(this.idToken, registrationRequestBody.idToken) && Intrinsics.areEqual(this.limits, registrationRequestBody.limits) && Intrinsics.areEqual(this.code, registrationRequestBody.code) && Intrinsics.areEqual(this.state, registrationRequestBody.state) && this.acceptPolicy == registrationRequestBody.acceptPolicy;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        String str = this.currency;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.city;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.street;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.countryCode;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.dob;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.email;
        int hashCode6 = (hashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.emailCode;
        int hashCode7 = (hashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.name;
        int hashCode8 = (hashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.surname;
        int hashCode9 = (hashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.password;
        int hashCode10 = (hashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.prefix;
        int hashCode11 = (hashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.phone;
        int hashCode12 = (hashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.smsCode;
        int hashCode13 = (hashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.postcode;
        int hashCode14 = (hashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        Integer num = this.bonusType;
        int hashCode15 = (hashCode14 + (num == null ? 0 : num.hashCode())) * 31;
        String str15 = this.personalCode;
        int hashCode16 = (hashCode15 + (str15 == null ? 0 : str15.hashCode())) * 31;
        Integer num2 = this.provinceId;
        int hashCode17 = (hashCode16 + (num2 == null ? 0 : num2.hashCode())) * 31;
        boolean z = this.promotion;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (hashCode17 + i) * 31;
        Integer num3 = this.gender;
        int hashCode18 = (((((i2 + (num3 == null ? 0 : num3.hashCode())) * 31) + this.btag.hashCode()) * 31) + this.langIso.hashCode()) * 31;
        String str16 = this.gpsAdId;
        int hashCode19 = (hashCode18 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.promoCode;
        int hashCode20 = (hashCode19 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.iban;
        int hashCode21 = (hashCode20 + (str18 == null ? 0 : str18.hashCode())) * 31;
        Integer num4 = this.provider;
        int hashCode22 = (hashCode21 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str19 = this.sessionId;
        int hashCode23 = (hashCode22 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.idToken;
        int hashCode24 = (hashCode23 + (str20 == null ? 0 : str20.hashCode())) * 31;
        RequestLimit requestLimit = this.limits;
        int hashCode25 = (hashCode24 + (requestLimit == null ? 0 : requestLimit.hashCode())) * 31;
        String str21 = this.code;
        int hashCode26 = (hashCode25 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.state;
        int hashCode27 = (hashCode26 + (str22 != null ? str22.hashCode() : 0)) * 31;
        boolean z2 = this.acceptPolicy;
        return hashCode27 + (z2 ? 1 : z2 ? 1 : 0);
    }

    public String toString() {
        String str = this.currency;
        String str2 = this.city;
        String str3 = this.street;
        String str4 = this.countryCode;
        String str5 = this.dob;
        String str6 = this.email;
        String str7 = this.emailCode;
        String str8 = this.name;
        String str9 = this.surname;
        String str10 = this.password;
        String str11 = this.prefix;
        String str12 = this.phone;
        String str13 = this.smsCode;
        String str14 = this.postcode;
        Integer num = this.bonusType;
        String str15 = this.personalCode;
        Integer num2 = this.provinceId;
        boolean z = this.promotion;
        Integer num3 = this.gender;
        String str16 = this.btag;
        String str17 = this.langIso;
        String str18 = this.gpsAdId;
        String str19 = this.promoCode;
        String str20 = this.iban;
        Integer num4 = this.provider;
        String str21 = this.sessionId;
        String str22 = this.idToken;
        RequestLimit requestLimit = this.limits;
        String str23 = this.code;
        String str24 = this.state;
        boolean z2 = this.acceptPolicy;
        return "RegistrationRequestBody(currency=" + str + ", city=" + str2 + ", street=" + str3 + ", countryCode=" + str4 + ", dob=" + str5 + ", email=" + str6 + ", emailCode=" + str7 + ", name=" + str8 + ", surname=" + str9 + ", password=" + str10 + ", prefix=" + str11 + ", phone=" + str12 + ", smsCode=" + str13 + ", postcode=" + str14 + ", bonusType=" + num + ", personalCode=" + str15 + ", provinceId=" + num2 + ", promotion=" + z + ", gender=" + num3 + ", btag=" + str16 + ", langIso=" + str17 + ", gpsAdId=" + str18 + ", promoCode=" + str19 + ", iban=" + str20 + ", provider=" + num4 + ", sessionId=" + str21 + ", idToken=" + str22 + ", limits=" + requestLimit + ", code=" + str23 + ", state=" + str24 + ", acceptPolicy=" + z2 + ")";
    }

    public RegistrationRequestBody(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, Integer num, String str15, Integer num2, boolean z, Integer num3, String btag, String langIso, String str16, String str17, String str18, Integer num4, String str19, String str20, RequestLimit requestLimit, String str21, String str22, boolean z2) {
        Intrinsics.checkNotNullParameter(btag, "btag");
        Intrinsics.checkNotNullParameter(langIso, "langIso");
        this.currency = str;
        this.city = str2;
        this.street = str3;
        this.countryCode = str4;
        this.dob = str5;
        this.email = str6;
        this.emailCode = str7;
        this.name = str8;
        this.surname = str9;
        this.password = str10;
        this.prefix = str11;
        this.phone = str12;
        this.smsCode = str13;
        this.postcode = str14;
        this.bonusType = num;
        this.personalCode = str15;
        this.provinceId = num2;
        this.promotion = z;
        this.gender = num3;
        this.btag = btag;
        this.langIso = langIso;
        this.gpsAdId = str16;
        this.promoCode = str17;
        this.iban = str18;
        this.provider = num4;
        this.sessionId = str19;
        this.idToken = str20;
        this.limits = requestLimit;
        this.code = str21;
        this.state = str22;
        this.acceptPolicy = z2;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final String getCity() {
        return this.city;
    }

    public final String getStreet() {
        return this.street;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getDob() {
        return this.dob;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getEmailCode() {
        return this.emailCode;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSurname() {
        return this.surname;
    }

    public final String getPassword() {
        return this.password;
    }

    public final String getPrefix() {
        return this.prefix;
    }

    public final String getPhone() {
        return this.phone;
    }

    public final String getSmsCode() {
        return this.smsCode;
    }

    public final String getPostcode() {
        return this.postcode;
    }

    public final Integer getBonusType() {
        return this.bonusType;
    }

    public final String getPersonalCode() {
        return this.personalCode;
    }

    public final Integer getProvinceId() {
        return this.provinceId;
    }

    public final boolean getPromotion() {
        return this.promotion;
    }

    public /* synthetic */ RegistrationRequestBody(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, Integer num, String str15, Integer num2, boolean z, Integer num3, String str16, String str17, String str18, String str19, String str20, Integer num4, String str21, String str22, RequestLimit requestLimit, String str23, String str24, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & 128) != 0 ? null : str8, (i & 256) != 0 ? null : str9, (i & 512) != 0 ? null : str10, (i & 1024) != 0 ? null : str11, (i & 2048) != 0 ? null : str12, (i & 4096) != 0 ? null : str13, (i & 8192) != 0 ? null : str14, (i & 16384) != 0 ? null : num, (32768 & i) != 0 ? null : str15, (65536 & i) != 0 ? null : num2, (131072 & i) != 0 ? false : z, (262144 & i) != 0 ? 0 : num3, (524288 & i) != 0 ? "" : str16, (1048576 & i) != 0 ? "" : str17, (2097152 & i) != 0 ? null : str18, (4194304 & i) != 0 ? null : str19, (8388608 & i) != 0 ? null : str20, (16777216 & i) != 0 ? null : num4, (33554432 & i) != 0 ? null : str21, (67108864 & i) != 0 ? null : str22, requestLimit, (268435456 & i) != 0 ? null : str23, (536870912 & i) != 0 ? null : str24, (i & 1073741824) != 0 ? true : z2);
    }

    public final Integer getGender() {
        return this.gender;
    }

    public final String getBtag() {
        return this.btag;
    }

    public final String getLangIso() {
        return this.langIso;
    }

    public final String getGpsAdId() {
        return this.gpsAdId;
    }

    public final String getPromoCode() {
        return this.promoCode;
    }

    public final String getIban() {
        return this.iban;
    }

    public final Integer getProvider() {
        return this.provider;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final String getIdToken() {
        return this.idToken;
    }

    public final RequestLimit getLimits() {
        return this.limits;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getState() {
        return this.state;
    }

    public final boolean getAcceptPolicy() {
        return this.acceptPolicy;
    }
}
