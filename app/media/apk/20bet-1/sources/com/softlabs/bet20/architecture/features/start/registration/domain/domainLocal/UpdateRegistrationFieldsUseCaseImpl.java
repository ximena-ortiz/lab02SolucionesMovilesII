package com.softlabs.bet20.architecture.features.start.registration.domain.domainLocal;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.softlabs.bet20.architecture.features.start.registration.data.models.ConfigurationResult;
import com.softlabs.bet20.architecture.features.start.registration.data.models.RegistrationFieldModel;
import com.softlabs.bet20.architecture.features.start.registration.data.models.RegistrationPresentationModel;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: UpdateRegistrationFieldsUseCaseImpl.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J6\u0010\u0005\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b`\t2\b\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/registration/domain/domainLocal/UpdateRegistrationFieldsUseCaseImpl;", "Lcom/softlabs/bet20/architecture/features/start/registration/domain/domainLocal/UpdateRegistrationFieldsUseCase;", "updateRegistrationFieldsForCountryUseCase", "Lcom/softlabs/bet20/architecture/features/start/registration/domain/domainLocal/UpdateRegistrationFieldsForCountryUseCase;", "(Lcom/softlabs/bet20/architecture/features/start/registration/domain/domainLocal/UpdateRegistrationFieldsForCountryUseCase;)V", "updateRegistrationFields", "Ljava/util/HashMap;", "", "Lcom/softlabs/bet20/architecture/features/start/registration/data/models/RegistrationFieldModel;", "Lkotlin/collections/HashMap;", RemoteConfigConstants.RequestFieldKey.COUNTRY_CODE, "registrationPresentationModel", "Lcom/softlabs/bet20/architecture/features/start/registration/data/models/RegistrationPresentationModel;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class UpdateRegistrationFieldsUseCaseImpl implements UpdateRegistrationFieldsUseCase {
    public static final int $stable = 8;
    private final UpdateRegistrationFieldsForCountryUseCase updateRegistrationFieldsForCountryUseCase;

    public UpdateRegistrationFieldsUseCaseImpl(UpdateRegistrationFieldsForCountryUseCase updateRegistrationFieldsForCountryUseCase) {
        Intrinsics.checkNotNullParameter(updateRegistrationFieldsForCountryUseCase, "updateRegistrationFieldsForCountryUseCase");
        this.updateRegistrationFieldsForCountryUseCase = updateRegistrationFieldsForCountryUseCase;
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.domain.domainLocal.UpdateRegistrationFieldsUseCase
    public HashMap<String, RegistrationFieldModel> updateRegistrationFields(String str, RegistrationPresentationModel registrationPresentationModel) {
        Intrinsics.checkNotNullParameter(registrationPresentationModel, "registrationPresentationModel");
        ConfigurationResult updateRegistrationFieldsForCountry = this.updateRegistrationFieldsForCountryUseCase.updateRegistrationFieldsForCountry(str, registrationPresentationModel.getRegistrationConfiguration().getFieldsConfiguration(), registrationPresentationModel.getFields(), registrationPresentationModel.getRegistrationConfiguration().getAllowedCountries(), registrationPresentationModel.getRequiredAge());
        registrationPresentationModel.setRequiredAge(updateRegistrationFieldsForCountry.getRequiredAge());
        registrationPresentationModel.setBonusesEnabled(updateRegistrationFieldsForCountry.getBonusesEnabled());
        registrationPresentationModel.setPromotionsEnabled(updateRegistrationFieldsForCountry.getPromotionsEnabled());
        registrationPresentationModel.getPasswordData().setPasswordEnabled(updateRegistrationFieldsForCountry.getPasswordSectionEnabled());
        registrationPresentationModel.getPhoneData().setPhoneFieldEnabled(updateRegistrationFieldsForCountry.getPhoneFieldEnabled());
        registrationPresentationModel.getPhoneData().setSmsFieldEnabled(updateRegistrationFieldsForCountry.getSmsFieldEnabled());
        registrationPresentationModel.getEmailData().setEmailCodeEnabled(updateRegistrationFieldsForCountry.getEmailCodeFieldEnabled());
        registrationPresentationModel.getEmailData().setEmailEnabled(updateRegistrationFieldsForCountry.getEmailFieldEnabled());
        registrationPresentationModel.setNationalitySwitchSelected(false);
        registrationPresentationModel.setNationalitySwitchEnabled(updateRegistrationFieldsForCountry.getNationalitySwitchEnabled());
        return updateRegistrationFieldsForCountry.getFields();
    }
}
