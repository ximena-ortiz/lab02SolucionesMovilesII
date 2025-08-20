package com.softlabs.bet20.architecture.features.start.registration.domain.domainLocal;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.softlabs.bet20.architecture.features.start.registration.data.models.ConfigurationResult;
import com.softlabs.bet20.architecture.features.start.registration.data.models.RegistrationFieldModel;
import com.softlabs.network.model.response.common.Country;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
/* compiled from: UpdateRegistrationFieldsForCountryUseCaseImpl.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J~\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052.\u0010\u0006\u001a*\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\b0\u0007j\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\b`\t2\"\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\u0007j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b`\t2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\u000fH&¨\u0006\u0010"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/registration/domain/domainLocal/UpdateRegistrationFieldsForCountryUseCase;", "", "updateRegistrationFieldsForCountry", "Lcom/softlabs/bet20/architecture/features/start/registration/data/models/ConfigurationResult;", RemoteConfigConstants.RequestFieldKey.COUNTRY_CODE, "", "fieldsConfiguration", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "fields", "Lcom/softlabs/bet20/architecture/features/start/registration/data/models/RegistrationFieldModel;", "allowedCountries", "Lcom/softlabs/network/model/response/common/Country;", "previousRequiredAge", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface UpdateRegistrationFieldsForCountryUseCase {
    ConfigurationResult updateRegistrationFieldsForCountry(String str, HashMap<String, List<String>> hashMap, HashMap<String, RegistrationFieldModel> hashMap2, List<Country> list, int i);
}
