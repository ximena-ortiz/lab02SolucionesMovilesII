package com.softlabs.bet20.architecture.features.start.registration.domain.domainLocal;

import com.softlabs.bet20.architecture.core.view.utils.DateUtil;
import com.softlabs.bet20.architecture.features.language.domain.AppLanguageManager;
import com.softlabs.bet20.architecture.features.start.registration.data.models.RegistrationFieldModel;
import com.softlabs.bet20.architecture.features.start.registration.data.models.SavedDataResult;
import com.softlabs.preferences.AppPrefs;
import com.softlabs.preferences.data.DateData;
import com.softlabs.preferences.data.RegistrationConstantsKt;
import java.util.Calendar;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: RegistrationPreferences.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u0007\u001a\u00020\bJ\u001a\u0010\t\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fJ\u0015\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0002\u0010\u0013J\u0006\u0010\u0014\u001a\u00020\rJ\u0016\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0001R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/registration/domain/domainLocal/RegistrationPreferences;", "", "appPrefs", "Lcom/softlabs/preferences/AppPrefs;", "appLanguageManager", "Lcom/softlabs/bet20/architecture/features/language/domain/AppLanguageManager;", "(Lcom/softlabs/preferences/AppPrefs;Lcom/softlabs/bet20/architecture/features/language/domain/AppLanguageManager;)V", "clearCache", "", "fillWithSavedData", "Lcom/softlabs/bet20/architecture/features/start/registration/data/models/SavedDataResult;", "fields", "Ljava/util/HashMap;", "", "Lcom/softlabs/bet20/architecture/features/start/registration/data/models/RegistrationFieldModel;", "getMaxDate", "", "requiredAge", "", "(Ljava/lang/Integer;)J", "getSavedProvince", "save", "id", "data", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class RegistrationPreferences {
    public static final int $stable = 8;
    private final AppLanguageManager appLanguageManager;
    private final AppPrefs appPrefs;

    public RegistrationPreferences(AppPrefs appPrefs, AppLanguageManager appLanguageManager) {
        Intrinsics.checkNotNullParameter(appPrefs, "appPrefs");
        Intrinsics.checkNotNullParameter(appLanguageManager, "appLanguageManager");
        this.appPrefs = appPrefs;
        this.appLanguageManager = appLanguageManager;
    }

    public final void save(String id, Object data) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(data, "data");
        this.appPrefs.saveRegField(id, data);
    }

    public final SavedDataResult fillWithSavedData(HashMap<String, RegistrationFieldModel> fields) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        RegistrationFieldModel registrationFieldModel = fields.get("city");
        if (registrationFieldModel != null) {
            registrationFieldModel.setText(this.appPrefs.getRegCity().get());
        }
        RegistrationFieldModel registrationFieldModel2 = fields.get("street");
        if (registrationFieldModel2 != null) {
            registrationFieldModel2.setText(this.appPrefs.getRegStreet().get());
        }
        RegistrationFieldModel registrationFieldModel3 = fields.get("postcode");
        if (registrationFieldModel3 != null) {
            registrationFieldModel3.setText(this.appPrefs.getRegPostcode().get());
        }
        RegistrationFieldModel registrationFieldModel4 = fields.get("name");
        if (registrationFieldModel4 != null) {
            registrationFieldModel4.setText(this.appPrefs.getRegName().get());
        }
        RegistrationFieldModel registrationFieldModel5 = fields.get(RegistrationConstantsKt.ID_SURNAME_FIELD);
        if (registrationFieldModel5 != null) {
            registrationFieldModel5.setText(this.appPrefs.getRegSurname().get());
        }
        RegistrationFieldModel registrationFieldModel6 = fields.get("email");
        if (registrationFieldModel6 != null) {
            registrationFieldModel6.setText(this.appPrefs.getRegEmail().get());
        }
        RegistrationFieldModel registrationFieldModel7 = fields.get("personalCode");
        if (registrationFieldModel7 != null) {
            registrationFieldModel7.setText(this.appPrefs.getRegPersonalCode().get());
        }
        RegistrationFieldModel registrationFieldModel8 = fields.get("estonianPersonalCode");
        if (registrationFieldModel8 != null) {
            registrationFieldModel8.setText(this.appPrefs.getRegPersonalCodeTony().get());
        }
        RegistrationFieldModel registrationFieldModel9 = fields.get(RegistrationConstantsKt.ID_PERSONAL_CODE_LATVIA);
        if (registrationFieldModel9 != null) {
            registrationFieldModel9.setText(this.appPrefs.getRegPersonalCodeLatvia().get());
        }
        RegistrationFieldModel registrationFieldModel10 = fields.get("iban");
        if (registrationFieldModel10 != null) {
            registrationFieldModel10.setText(this.appPrefs.getRegIban().get());
        }
        int intValue = this.appPrefs.getRegGender().get().intValue();
        RegistrationFieldModel registrationFieldModel11 = fields.get("gender");
        if (registrationFieldModel11 != null) {
            registrationFieldModel11.setGenderId(Integer.valueOf(intValue));
        }
        int intValue2 = this.appPrefs.getRegMonth().get().intValue();
        int intValue3 = this.appPrefs.getRegDay().get().intValue();
        int intValue4 = this.appPrefs.getRegYear().get().intValue();
        if (intValue4 != -1) {
            String stringDateFromDataPicker = DateUtil.Companion.getStringDateFromDataPicker(intValue4, intValue2, intValue3, this.appLanguageManager.getCurrentAppLanguageSynchronously());
            RegistrationFieldModel registrationFieldModel12 = fields.get(RegistrationConstantsKt.ID_BIRTH_FIELD);
            if (registrationFieldModel12 != null) {
                registrationFieldModel12.setDateData(new DateData(intValue3, intValue2, intValue4, stringDateFromDataPicker));
            }
            RegistrationFieldModel registrationFieldModel13 = fields.get(RegistrationConstantsKt.ID_BIRTH_FIELD);
            if (registrationFieldModel13 != null) {
                registrationFieldModel13.setText(stringDateFromDataPicker);
            }
        }
        return new SavedDataResult(fields, this.appPrefs.getRegSelectedBonus().get().intValue(), this.appPrefs.getRegPromotions().get().booleanValue(), this.appPrefs.getRegPhone().get(), this.appPrefs.getEmail().get());
    }

    public final long getMaxDate(Integer num) {
        Calendar calendar = Calendar.getInstance();
        calendar.add(1, -(num != null ? num.intValue() : 18));
        return calendar.getTimeInMillis();
    }

    public final String getSavedProvince() {
        return this.appPrefs.getRegProvince().get();
    }

    public final void clearCache() {
        this.appPrefs.clearRegistrationCache();
    }
}
