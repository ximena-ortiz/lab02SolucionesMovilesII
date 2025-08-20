package com.softlabs.bet20.architecture.features.start.registration.domain;

import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.utlis.ResourceProvider;
import com.softlabs.bet20.architecture.features.environmentControl.EnvironmentControl;
import com.softlabs.bet20.architecture.features.language.domain.AppLanguageManagerKt;
import com.softlabs.bet20.architecture.features.language.domain.AppTranslationsManager;
import com.softlabs.bet20.architecture.features.start.registration.data.models.BetLimitRegistrationModel;
import com.softlabs.bet20.architecture.features.start.registration.data.models.EmailData;
import com.softlabs.bet20.architecture.features.start.registration.data.models.PhoneData;
import com.softlabs.bet20.architecture.features.start.registration.data.models.RegistrationBonus;
import com.softlabs.bet20.architecture.features.start.registration.data.models.RegistrationData;
import com.softlabs.bet20.architecture.features.start.registration.data.models.RegistrationFieldModel;
import com.softlabs.bet20.architecture.features.start.registration.data.models.RegistrationPresentationModel;
import com.softlabs.core.utils.CurrencyUtilKt;
import com.softlabs.database.entities.RegistrationIpData;
import com.softlabs.network.model.response.bet_limits.BetLimitItem;
import com.softlabs.network.model.response.common.Country;
import com.softlabs.network.model.response.common.Currency;
import com.softlabs.network.model.response.configurations.ConfigForm;
import com.softlabs.network.model.response.configurations.ConfigRegistrationChild;
import com.softlabs.network.model.response.configurations.InternalRegistrationConfiguration;
import com.softlabs.network.model.response.configurations.ResendTimers;
import com.softlabs.preferences.data.LoginType;
import com.softlabs.preferences.data.RegistrationConstantsKt;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
/* compiled from: MapToPresentation.kt */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a8\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0002\u001a<\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00150\u0014j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0015`\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\r\u001a\u00020\u000eH\u0002\u001a&\u0010\u001b\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\t2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002\u001a.\u0010\u001f\u001a\u00020\u00182\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001e0\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\tH\u0002\u001a\\\u0010!\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010\t2\u0006\u0010#\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u001a22\u0010$\u001a.\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\t\u0018\u00010\u0014j\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\t\u0018\u0001`\u00162\u0006\u0010\u000f\u001a\u00020\u0010H\u0002\u001a\u0015\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010(\u001a\u00020'¢\u0006\u0002\u0010)\u001a\u001f\u0010*\u001a\u00020\u001a2\b\u0010+\u001a\u0004\u0018\u00010,2\b\u0010-\u001a\u0004\u0018\u00010'¢\u0006\u0002\u0010.\u001af\u0010/\u001a\u0004\u0018\u00010\"2\u0006\u0010#\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u001a22\u0010$\u001a.\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\t\u0018\u00010\u0014j\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\t\u0018\u0001`\u00162\u0006\u0010\u000f\u001a\u00020\u00102\u000e\u00100\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010\tH\u0002\u001at\u00101\u001a\u0002022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t2\u0006\u0010\u0019\u001a\u00020\u001a2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\r\u001a\u00020\u000e2\u0006\u00103\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u001022\u0010$\u001a.\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\t\u0018\u00010\u0014j\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\t\u0018\u0001`\u0016\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"DEFAULT_LIMIT_AMOUNT", "", "casinoBonusTextPath", "", "casinoBonusValuePath", "noSignUpBonusNeededPath", "sportsBonusTextPath", "sportsBonusValuePath", "generateBonuses", "", "Lcom/softlabs/bet20/architecture/features/start/registration/data/models/RegistrationBonus;", "currencies", "Lcom/softlabs/network/model/response/common/Currency;", "resourceProvider", "Lcom/softlabs/bet20/architecture/core/common/utlis/ResourceProvider;", "appTranslationsManager", "Lcom/softlabs/bet20/architecture/features/language/domain/AppTranslationsManager;", "ipData", "Lcom/softlabs/database/entities/RegistrationIpData;", "generateFieldHashMap", "Ljava/util/HashMap;", "Lcom/softlabs/bet20/architecture/features/start/registration/data/models/RegistrationFieldModel;", "Lkotlin/collections/HashMap;", "registrationData", "Lcom/softlabs/bet20/architecture/features/start/registration/data/models/RegistrationData;", "configuration", "Lcom/softlabs/network/model/response/configurations/InternalRegistrationConfiguration;", "getPhoneData", "Lcom/softlabs/bet20/architecture/features/start/registration/data/models/PhoneData;", "countries", "Lcom/softlabs/network/model/response/common/Country;", "getRegistrationDataByIp", "allowedCountries", "mapAllAllowedLimits", "Lcom/softlabs/bet20/architecture/features/start/registration/data/models/BetLimitRegistrationModel;", "currency", "betLimitPeriods", "Lcom/softlabs/network/model/response/bet_limits/BetLimitItem;", "mapAuthTypeToProviderType", "", "input", "(I)Ljava/lang/Integer;", "mapConfigRegistrationChildToInternalRegistrationConfiguration", "data", "Lcom/softlabs/network/model/response/configurations/ConfigRegistrationChild;", "providerTypeId", "(Lcom/softlabs/network/model/response/configurations/ConfigRegistrationChild;Ljava/lang/Integer;)Lcom/softlabs/network/model/response/configurations/InternalRegistrationConfiguration;", "mapDefaultLimitForRegistration", "allAllowedBetLimits", "mapToPresentation", "Lcom/softlabs/bet20/architecture/features/start/registration/data/models/RegistrationPresentationModel;", AppLanguageManagerKt.ARG_LANGUAGE_URL, "app_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class MapToPresentationKt {
    private static final long DEFAULT_LIMIT_AMOUNT = 50000;
    private static final String casinoBonusTextPath = "welcome bonus_._description_._welcome package up to";
    private static final String casinoBonusValuePath = "welcome bonus_._amount_._1500 eur +150 fs";
    private static final String noSignUpBonusNeededPath = "welcome bonus_._description_._no sign up bonus needed";
    private static final String sportsBonusTextPath = "welcome bonus_._description_._welcome bonus on the first deposit up to";
    private static final String sportsBonusValuePath = "welcome bonus_._amount_._100eur";

    public static /* synthetic */ RegistrationPresentationModel mapToPresentation$default(List list, InternalRegistrationConfiguration internalRegistrationConfiguration, RegistrationIpData registrationIpData, ResourceProvider resourceProvider, String str, AppTranslationsManager appTranslationsManager, HashMap hashMap, int i, Object obj) {
        if ((i & 4) != 0) {
            registrationIpData = null;
        }
        return mapToPresentation(list, internalRegistrationConfiguration, registrationIpData, resourceProvider, str, appTranslationsManager, hashMap);
    }

    public static final RegistrationPresentationModel mapToPresentation(List<Currency> currencies, InternalRegistrationConfiguration configuration, RegistrationIpData registrationIpData, ResourceProvider resourceProvider, String languageUrl, AppTranslationsManager appTranslationsManager, HashMap<String, List<BetLimitItem>> hashMap) {
        Intrinsics.checkNotNullParameter(currencies, "currencies");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(languageUrl, "languageUrl");
        Intrinsics.checkNotNullParameter(appTranslationsManager, "appTranslationsManager");
        RegistrationData registrationDataByIp = getRegistrationDataByIp(configuration.getAllowedCountries(), registrationIpData, currencies);
        List<RegistrationBonus> generateBonuses = generateBonuses(currencies, resourceProvider, appTranslationsManager, registrationIpData);
        HashMap<String, RegistrationFieldModel> generateFieldHashMap = generateFieldHashMap(registrationDataByIp, configuration, resourceProvider);
        PhoneData phoneData = getPhoneData(configuration.getAllowedCountries(), registrationDataByIp, configuration);
        String str = EnvironmentControl.Companion.getMainUrl() + languageUrl + "/mobile-app/label-page/privacy?webView=true";
        String str2 = EnvironmentControl.Companion.getMainUrl() + languageUrl + "/mobile-app/label-page/terms?webView=true";
        List<BetLimitRegistrationModel> mapAllAllowedLimits = mapAllAllowedLimits(registrationDataByIp.getCurrency(), configuration, hashMap, appTranslationsManager);
        BetLimitRegistrationModel mapDefaultLimitForRegistration = mapDefaultLimitForRegistration(registrationDataByIp.getCurrency(), configuration, hashMap, appTranslationsManager, mapAllAllowedLimits);
        Integer emailCodeTimer = configuration.getEmailCodeTimer();
        return new RegistrationPresentationModel(generateBonuses, 0, generateFieldHashMap, registrationDataByIp.getCountry().getAlpha2(), registrationDataByIp.getCurrency(), null, null, null, 0, false, false, false, false, false, null, null, phoneData, null, str, str2, 0, mapDefaultLimitForRegistration, mapAllAllowedLimits, new EmailData(null, false, false, null, null, null, null, emailCodeTimer != null ? emailCodeTimer.intValue() : 0, null, 383, null), configuration, 1, 1245152, null);
    }

    private static final PhoneData getPhoneData(List<Country> list, RegistrationData registrationData, InternalRegistrationConfiguration internalRegistrationConfiguration) {
        String prefix = registrationData.getPrefix();
        boolean z = list.size() != 1;
        Integer phoneCodeTimer = internalRegistrationConfiguration.getPhoneCodeTimer();
        return new PhoneData(prefix, null, null, false, false, null, null, null, null, null, null, null, null, z, phoneCodeTimer != null ? phoneCodeTimer.intValue() : 0, 8190, null);
    }

    static /* synthetic */ List generateBonuses$default(List list, ResourceProvider resourceProvider, AppTranslationsManager appTranslationsManager, RegistrationIpData registrationIpData, int i, Object obj) {
        if ((i & 8) != 0) {
            registrationIpData = null;
        }
        return generateBonuses(list, resourceProvider, appTranslationsManager, registrationIpData);
    }

    private static final List<RegistrationBonus> generateBonuses(List<Currency> list, ResourceProvider resourceProvider, AppTranslationsManager appTranslationsManager, RegistrationIpData registrationIpData) {
        boolean z = false;
        String translate$default = AppTranslationsManager.DefaultImpls.translate$default(appTranslationsManager, sportsBonusValuePath, false, 2, null);
        String translate$default2 = AppTranslationsManager.DefaultImpls.translate$default(appTranslationsManager, casinoBonusValuePath, false, 2, null);
        String translate$default3 = AppTranslationsManager.DefaultImpls.translate$default(appTranslationsManager, sportsBonusTextPath, false, 2, null);
        String translate$default4 = AppTranslationsManager.DefaultImpls.translate$default(appTranslationsManager, casinoBonusTextPath, false, 2, null);
        String translate$default5 = AppTranslationsManager.DefaultImpls.translate$default(appTranslationsManager, noSignUpBonusNeededPath, false, 2, null);
        String str = translate$default;
        for (Currency currency : list) {
            if (StringsKt.contains$default((CharSequence) str, (CharSequence) currency.getCode(), false, 2, (Object) null)) {
                String currencySymbol = CurrencyUtilKt.getCurrencySymbol(currency.getCode());
                translate$default2 = currencySymbol + " " + StringsKt.replace$default(translate$default2, currency.getCode(), "", false, 4, (Object) null);
                str = currencySymbol + " " + StringsKt.replace$default(str, currency.getCode(), "", false, 4, (Object) null);
            }
        }
        String str2 = translate$default3 + " " + ((Object) str);
        String str3 = translate$default4 + " " + ((Object) translate$default2);
        int color = resourceProvider.getColor(R.color.accent_gr_dark);
        if (registrationIpData != null && registrationIpData.isBlockedCasino()) {
            z = true;
        }
        ArrayList arrayList = new ArrayList();
        RegistrationBonus registrationBonus = new RegistrationBonus(1, R.string.sports, str2, Integer.valueOf((int) R.drawable.ic_registration_sport_bonus), Integer.valueOf((int) R.drawable.bg_registration_sport_bonus), color, null, 64, null);
        RegistrationBonus registrationBonus2 = new RegistrationBonus(2, R.string.casino, str3, Integer.valueOf((int) R.drawable.ic_registration_casino_bonus), Integer.valueOf((int) R.drawable.bg_registration_casino_bonus), color, null, 64, null);
        arrayList.add(new RegistrationBonus(0, R.string.noBonus, translate$default5, Integer.valueOf((int) R.drawable.ic_registration_no_bonus), Integer.valueOf((int) R.drawable.bg_registration_no_bonus), color, null, 64, null));
        arrayList.add(registrationBonus);
        if (!z) {
            arrayList.add(registrationBonus2);
        }
        return CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.softlabs.bet20.architecture.features.start.registration.domain.MapToPresentationKt$generateBonuses$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((RegistrationBonus) t).getId()), Integer.valueOf(((RegistrationBonus) t2).getId()));
            }
        });
    }

    private static final HashMap<String, RegistrationFieldModel> generateFieldHashMap(RegistrationData registrationData, InternalRegistrationConfiguration internalRegistrationConfiguration, ResourceProvider resourceProvider) {
        Integer registrationType = internalRegistrationConfiguration.getRegistrationType();
        int i = (registrationType != null && registrationType.intValue() == 2) ? 1 : 0;
        Pair[] pairArr = new Pair[15];
        pairArr[0] = TuplesKt.to("country", new RegistrationFieldModel("country", false, resourceProvider.getString(R.string.country), null, registrationData.getCountry().getName(), null, null, null, null, false, false, true, null, null, i, null, registrationData.getDisableCountryField(), false, 2, null, false, false, 3848170, null));
        pairArr[1] = TuplesKt.to(RegistrationConstantsKt.ID_PROVINCE_FIELD, new RegistrationFieldModel(RegistrationConstantsKt.ID_PROVINCE_FIELD, false, resourceProvider.getString(R.string.region), null, null, null, null, null, null, false, false, true, null, null, i, null, false, false, 2, null, false, false, 3913722, null));
        pairArr[2] = TuplesKt.to("city", new RegistrationFieldModel("city", false, resourceProvider.getString(R.string.city), null, null, 100, 2, null, null, true, false, false, null, null, i, null, false, false, 1, null, false, false, 3915162, null));
        pairArr[3] = TuplesKt.to("street", new RegistrationFieldModel("street", false, resourceProvider.getString(R.string.streetNum), null, null, 100, 2, null, null, true, false, false, null, null, i, null, false, false, 1, null, false, false, 3915162, null));
        pairArr[4] = TuplesKt.to("postcode", new RegistrationFieldModel("postcode", false, resourceProvider.getString(R.string.postcode), null, null, 10, 2, null, null, false, true, false, null, null, i, null, false, false, 1, null, false, false, 3914650, null));
        pairArr[5] = TuplesKt.to("name", new RegistrationFieldModel("name", false, resourceProvider.getString(R.string.firstName), null, null, 100, null, null, null, true, false, false, null, null, i, null, false, false, 1, null, false, false, 3915226, null));
        pairArr[6] = TuplesKt.to(RegistrationConstantsKt.ID_SURNAME_FIELD, new RegistrationFieldModel(RegistrationConstantsKt.ID_SURNAME_FIELD, false, resourceProvider.getString(R.string.lastName), null, null, 100, null, null, null, true, false, false, null, null, i, null, false, false, 1, null, false, false, 3915226, null));
        pairArr[7] = TuplesKt.to(RegistrationConstantsKt.ID_BIRTH_FIELD, new RegistrationFieldModel(RegistrationConstantsKt.ID_BIRTH_FIELD, false, resourceProvider.getString(R.string.dateOfBirth), null, null, null, null, null, null, false, false, false, null, null, i, null, false, false, 2, null, false, false, 3915770, null));
        pairArr[8] = TuplesKt.to("gender", new RegistrationFieldModel("gender", false, resourceProvider.getString(R.string.gender), null, null, null, null, null, null, false, false, false, null, null, i, null, false, false, 2, null, false, false, 3915770, null));
        pairArr[9] = TuplesKt.to("currency", new RegistrationFieldModel("currency", false, resourceProvider.getString(R.string.currency), null, registrationData.getCurrency(), null, null, null, null, false, false, true, null, null, i, null, registrationData.getDisableCurrencyField(), false, 2, null, false, false, 3848170, null));
        pairArr[10] = TuplesKt.to("personalCode", new RegistrationFieldModel("personalCode", false, resourceProvider.getString(R.string.idNumber), null, null, 20, null, null, null, false, false, false, null, null, i != 0 ? 2 : 0, null, false, false, 1, null, false, false, 3915738, null));
        pairArr[11] = TuplesKt.to("estonianPersonalCode", new RegistrationFieldModel("estonianPersonalCode", false, resourceProvider.getString(R.string.idNumber), null, null, 20, null, null, null, false, false, false, null, null, i != 0 ? 2 : 0, null, false, false, 1, null, false, false, 3915738, null));
        pairArr[12] = TuplesKt.to(RegistrationConstantsKt.ID_PROMO_CODE, new RegistrationFieldModel(RegistrationConstantsKt.ID_PROMO_CODE, false, resourceProvider.getString(R.string.promoCodeOptional), null, null, null, null, null, null, false, false, false, null, null, i != 0 ? 2 : 0, null, false, true, 1, null, false, false, 3784698, null));
        pairArr[13] = TuplesKt.to(RegistrationConstantsKt.ID_PERSONAL_CODE_LATVIA, new RegistrationFieldModel(RegistrationConstantsKt.ID_PERSONAL_CODE_LATVIA, false, resourceProvider.getString(R.string.personalId), null, null, 12, null, null, null, false, false, false, null, null, i != 0 ? 2 : 0, 2, false, false, 1, Integer.valueOf((int) R.string.personalCodeConsists), false, false, 3358682, null));
        pairArr[14] = TuplesKt.to("iban", new RegistrationFieldModel("iban", false, resourceProvider.getString(R.string.iban), null, null, null, null, null, null, false, false, false, null, null, i != 0 ? 2 : 0, 4096, false, false, 1, null, true, false, 2834426, null));
        return MapsKt.hashMapOf(pairArr);
    }

    private static final RegistrationData getRegistrationDataByIp(List<Country> list, RegistrationIpData registrationIpData, List<Currency> list2) {
        Object obj;
        Country country;
        Country copy;
        RegistrationData registrationData = new RegistrationData();
        boolean z = list.size() == 1;
        boolean z2 = list2.size() == 1;
        if (registrationIpData != null || z || z2) {
            Object obj2 = null;
            if (z) {
                country = (Country) CollectionsKt.first((List<? extends Object>) list);
            } else {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (Intrinsics.areEqual(((Country) obj).getAlpha2(), registrationIpData != null ? registrationIpData.getCountryCode() : null)) {
                        break;
                    }
                }
                country = (Country) obj;
            }
            if (country != null) {
                copy = r6.copy((r18 & 1) != 0 ? r6.name : country.getName(), (r18 & 2) != 0 ? r6.code : null, (r18 & 4) != 0 ? r6.dialCode : null, (r18 & 8) != 0 ? r6.id : country.getId(), (r18 & 16) != 0 ? r6.alpha2 : country.getAlpha2(), (r18 & 32) != 0 ? r6.requiredAge : 0, (r18 & 64) != 0 ? registrationData.getCountry().flagUrl : null);
                registrationData.setCountry(copy);
                registrationData.setPrefix(StringsKt.replace$default(country.getDialCode(), "+", "", false, 4, (Object) null));
                registrationData.setDisableCountryField(z);
            }
            if (z2) {
                registrationData.setCurrency(((Currency) CollectionsKt.first((List<? extends Object>) list2)).getCode());
                registrationData.setDisableCurrencyField(true);
            } else {
                if ((registrationIpData != null ? registrationIpData.getCurrency() : null) != null) {
                    Iterator<T> it2 = list2.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next = it2.next();
                        if (Intrinsics.areEqual(((Currency) next).getCode(), registrationIpData.getCurrency())) {
                            obj2 = next;
                            break;
                        }
                    }
                    if (obj2 != null) {
                        registrationData.setCurrency(registrationIpData.getCurrency());
                    }
                }
            }
        }
        return registrationData;
    }

    /* JADX WARN: Removed duplicated region for block: B:97:0x011d A[EDGE_INSN: B:97:0x011d->B:80:0x011d ?: BREAK  , SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final com.softlabs.bet20.architecture.features.start.registration.data.models.BetLimitRegistrationModel mapDefaultLimitForRegistration(java.lang.String r18, com.softlabs.network.model.response.configurations.InternalRegistrationConfiguration r19, java.util.HashMap<java.lang.String, java.util.List<com.softlabs.network.model.response.bet_limits.BetLimitItem>> r20, com.softlabs.bet20.architecture.features.language.domain.AppTranslationsManager r21, java.util.List<com.softlabs.bet20.architecture.features.start.registration.data.models.BetLimitRegistrationModel> r22) {
        /*
            Method dump skipped, instructions count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.start.registration.domain.MapToPresentationKt.mapDefaultLimitForRegistration(java.lang.String, com.softlabs.network.model.response.configurations.InternalRegistrationConfiguration, java.util.HashMap, com.softlabs.bet20.architecture.features.language.domain.AppTranslationsManager, java.util.List):com.softlabs.bet20.architecture.features.start.registration.data.models.BetLimitRegistrationModel");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009a  */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [int] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final java.util.List<com.softlabs.bet20.architecture.features.start.registration.data.models.BetLimitRegistrationModel> mapAllAllowedLimits(java.lang.String r21, com.softlabs.network.model.response.configurations.InternalRegistrationConfiguration r22, java.util.HashMap<java.lang.String, java.util.List<com.softlabs.network.model.response.bet_limits.BetLimitItem>> r23, com.softlabs.bet20.architecture.features.language.domain.AppTranslationsManager r24) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.start.registration.domain.MapToPresentationKt.mapAllAllowedLimits(java.lang.String, com.softlabs.network.model.response.configurations.InternalRegistrationConfiguration, java.util.HashMap, com.softlabs.bet20.architecture.features.language.domain.AppTranslationsManager):java.util.List");
    }

    public static final Integer mapAuthTypeToProviderType(int i) {
        if (i == LoginType.TYPE_SMART_ID.getLoginTypeId()) {
            return 1;
        }
        return i == LoginType.TYPE_EPARAKST.getLoginTypeId() ? 3 : null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final InternalRegistrationConfiguration mapConfigRegistrationChildToInternalRegistrationConfiguration(ConfigRegistrationChild configRegistrationChild, Integer num) {
        List<Country> emptyList;
        ResendTimers resendTimers;
        ResendTimers resendTimers2;
        HashMap<String, List<ConfigForm>> forms;
        List<ConfigForm> list;
        HashMap<String, List<ConfigForm>> forms2;
        HashMap hashMap = new HashMap();
        if (configRegistrationChild != null && (forms2 = configRegistrationChild.getForms()) != null) {
            for (Map.Entry<String, List<ConfigForm>> entry : forms2.entrySet()) {
                ArrayList arrayList = new ArrayList();
                for (ConfigForm configForm : entry.getValue()) {
                    arrayList.add(configForm.getName());
                }
                hashMap.put(entry.getKey(), arrayList);
            }
        }
        Integer valueOf = Integer.valueOf(configRegistrationChild != null ? configRegistrationChild.getMobileFormType() : 1);
        if (configRegistrationChild == null || (emptyList = configRegistrationChild.getCountries()) == null) {
            emptyList = CollectionsKt.emptyList();
        }
        List<Country> list2 = emptyList;
        ConfigForm configForm2 = null;
        if (configRegistrationChild != null && (forms = configRegistrationChild.getForms()) != null && (list = forms.get("default")) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((ConfigForm) next).getName(), "limits")) {
                    configForm2 = next;
                    break;
                }
            }
            configForm2 = configForm2;
        }
        ConfigForm configForm3 = configForm2;
        int i = 0;
        Integer valueOf2 = Integer.valueOf((configRegistrationChild == null || (resendTimers2 = configRegistrationChild.getResendTimers()) == null) ? 0 : resendTimers2.getMail());
        if (configRegistrationChild != null && (resendTimers = configRegistrationChild.getResendTimers()) != null) {
            i = resendTimers.getPhone();
        }
        return new InternalRegistrationConfiguration(num, valueOf, list2, hashMap, configForm3, valueOf2, Integer.valueOf(i));
    }
}
