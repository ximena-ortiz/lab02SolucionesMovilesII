package com.softlabs.bet20.architecture.features.start.registration.domain.domainLocal;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.softlabs.bet20.architecture.features.start.registration.data.models.RegistrationFieldModel;
import com.softlabs.bet20.architecture.features.start.registration.data.models.RegistrationPresentationModel;
import java.util.HashMap;
import kotlin.Metadata;
/* compiled from: UpdateRegistrationFieldsUseCaseImpl.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J6\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\tH&¨\u0006\n"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/registration/domain/domainLocal/UpdateRegistrationFieldsUseCase;", "", "updateRegistrationFields", "Ljava/util/HashMap;", "", "Lcom/softlabs/bet20/architecture/features/start/registration/data/models/RegistrationFieldModel;", "Lkotlin/collections/HashMap;", RemoteConfigConstants.RequestFieldKey.COUNTRY_CODE, "registrationPresentationModel", "Lcom/softlabs/bet20/architecture/features/start/registration/data/models/RegistrationPresentationModel;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface UpdateRegistrationFieldsUseCase {
    HashMap<String, RegistrationFieldModel> updateRegistrationFields(String str, RegistrationPresentationModel registrationPresentationModel);
}
