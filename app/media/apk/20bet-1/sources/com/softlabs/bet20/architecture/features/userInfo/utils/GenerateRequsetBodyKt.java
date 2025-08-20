package com.softlabs.bet20.architecture.features.userInfo.utils;

import com.softlabs.core.extensions.CurrencyKt;
import com.softlabs.network.model.request.user.CountryRequestBody;
import com.softlabs.network.model.request.user.SaveRequestBody;
import com.softlabs.network.model.response.common.Country;
import com.softlabs.preferences.data.UserInfoConstantsKt;
import com.softlabs.userinfo.domain.user.domain.UserContactData;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: GenerateRequsetBody.kt */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001aO\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000e\u001a\f\u0010\u000f\u001a\u00020\u0010*\u00020\rH\u0002¨\u0006\u0011"}, d2 = {"generateSaveUserInfoRequestBody", "Lcom/softlabs/network/model/request/user/SaveRequestBody;", "loginType", "", "userFieldsData", "", "", "userId", "", "currency", "userContactData", "Lcom/softlabs/userinfo/domain/user/domain/UserContactData;", "country", "Lcom/softlabs/network/model/response/common/Country;", "(ILjava/util/Map;Ljava/lang/Long;Ljava/lang/String;Lcom/softlabs/userinfo/domain/user/domain/UserContactData;Lcom/softlabs/network/model/response/common/Country;)Lcom/softlabs/network/model/request/user/SaveRequestBody;", "toCountryRequestBody", "Lcom/softlabs/network/model/request/user/CountryRequestBody;", "app_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class GenerateRequsetBodyKt {
    public static final SaveRequestBody generateSaveUserInfoRequestBody(int i, Map<String, String> userFieldsData, Long l, String str, UserContactData userContactData, Country country) {
        Intrinsics.checkNotNullParameter(userFieldsData, "userFieldsData");
        return new SaveRequestBody(String.valueOf(l), i, userFieldsData.get("email"), userFieldsData.get(UserInfoConstantsKt.ID_USER_FIRST_NAME_FIELD), userFieldsData.get(UserInfoConstantsKt.ID_USER_LAST_NAME_FIELD), userContactData != null ? userContactData.getPhonePrefix() : null, userContactData != null ? userContactData.getPhone() : null, CurrencyKt.orEuro(str), null, userFieldsData.get("street"), userFieldsData.get("city"), userFieldsData.get(UserInfoConstantsKt.ID_USER_POST_CODE_FIELD), userFieldsData.get(UserInfoConstantsKt.ID_USER_BIRTHDAY_FIELD), userFieldsData.get("personalCode"), country != null ? toCountryRequestBody(country) : null);
    }

    private static final CountryRequestBody toCountryRequestBody(Country country) {
        return new CountryRequestBody(country.getId(), country.getCode(), country.getName());
    }
}
