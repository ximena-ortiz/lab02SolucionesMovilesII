package com.softlabs.bet20.architecture.features.amplitude;

import android.app.Application;
import com.amplitude.api.Amplitude;
import com.amplitude.api.AmplitudeClient;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.softlabs.bet20.BuildConfig;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.features.environmentControl.EnvironmentControl;
import com.softlabs.bet20.architecture.features.web.domain.CashType;
import com.softlabs.core.domain.enums.OddsFormatType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DebugKt;
import org.json.JSONObject;
/* compiled from: AmplitudeUtils.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 ^2\u00020\u0001:\u0001^B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\tJ\u0006\u0010\u0010\u001a\u00020\fJ\u0018\u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001J\"\u0010\u0013\u001a\u00020\f2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\tJ\u0006\u0010\u0018\u001a\u00020\fJ\u000e\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u000eJ\u0006\u0010\u001b\u001a\u00020\fJ\u0006\u0010\u001c\u001a\u00020\fJ\u0006\u0010\u001d\u001a\u00020\fJ\u0006\u0010\u001e\u001a\u00020\fJ\u0006\u0010\u001f\u001a\u00020\fJ\u0006\u0010 \u001a\u00020\fJ\u0016\u0010!\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\tJ\u001e\u0010#\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u000eJ\u001e\u0010%\u001a\u00020\f2\u0006\u0010&\u001a\u00020\t2\u0006\u0010'\u001a\u00020\t2\u0006\u0010(\u001a\u00020\tJ\u0006\u0010)\u001a\u00020\fJ\u000e\u0010*\u001a\u00020\f2\u0006\u0010+\u001a\u00020,J\u0006\u0010-\u001a\u00020\fJ\u0006\u0010.\u001a\u00020\fJ\u0006\u0010/\u001a\u00020\fJ\u000e\u00100\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\tJ\u0006\u00101\u001a\u00020\fJ\u0006\u00102\u001a\u00020\fJ\u000e\u00103\u001a\u00020\f2\u0006\u00104\u001a\u00020\tJ\u0006\u00105\u001a\u00020\fJ\u0006\u00106\u001a\u00020\fJ\u0006\u00107\u001a\u00020\fJ\u0016\u00108\u001a\u00020\f2\u0006\u00109\u001a\u00020\t2\u0006\u0010:\u001a\u00020\tJ\u0006\u0010;\u001a\u00020\fJ\u0006\u0010<\u001a\u00020\fJ\u0006\u0010=\u001a\u00020\fJ\u0006\u0010>\u001a\u00020\fJ\u0006\u0010?\u001a\u00020\fJ\u000e\u0010@\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\tJ\u000e\u0010A\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\tJ\u000e\u0010B\u001a\u00020\f2\u0006\u0010C\u001a\u00020\u0016J\u0018\u0010D\u001a\u00020\f2\u0006\u0010C\u001a\u00020\t2\b\b\u0002\u0010E\u001a\u00020\u0016J\u000e\u0010F\u001a\u00020\f2\u0006\u0010G\u001a\u00020\tJ\u0006\u0010H\u001a\u00020\fJ\u000e\u0010I\u001a\u00020\f2\u0006\u0010J\u001a\u00020\tJ\u0006\u0010K\u001a\u00020\fJ\u0006\u0010L\u001a\u00020\fJ\u000e\u0010M\u001a\u00020\f2\u0006\u0010N\u001a\u00020\tJ\u000e\u0010O\u001a\u00020\f2\u0006\u0010P\u001a\u00020\u000eJ\u0006\u0010Q\u001a\u00020\fJ\u0006\u0010R\u001a\u00020\fJ\u0016\u0010S\u001a\u00020\f2\u0006\u0010T\u001a\u00020\u000e2\u0006\u0010U\u001a\u00020\tJ\u000e\u0010V\u001a\u00020\f2\u0006\u0010W\u001a\u00020\u000eJ\b\u0010X\u001a\u00020\fH\u0002J\u0006\u0010Y\u001a\u00020\fJ\u001c\u0010Z\u001a\u00020\f2\b\u0010[\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\\\u001a\u0004\u0018\u00010]R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006_"}, d2 = {"Lcom/softlabs/bet20/architecture/features/amplitude/AmplitudeUtils;", "", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "(Landroid/app/Application;)V", "amplitudeClient", "Lcom/amplitude/api/AmplitudeClient;", "kotlin.jvm.PlatformType", RemoteConfigConstants.RequestFieldKey.APP_ID, "", "currentScreen", "authFail", "", "errorCode", "", "errorDesc", "authSuccess", "betFailure", "message", "betOddSelected", "selectedTabName", "isTop", "", "screenName", "betOutcomeDelete", "betSettingsChanged", "settingType", "betShareMenuCopyCodeChooseEvent", "betShareMenuEnterCodeChooseEvent", "betShareMenuOpenFromBetSlip", "betShareMenuOpenFromMyBets", "betShareMenuShareLinkChooseEvent", "betSlipCleaned", "betSlipOpen", "outcomesNumber", "betSuccess", "isSingle", "casinoGameStart", "gameName", "gameCategory", "casinoMode", "casinoOpened", "changeOddsFormatEvent", "oddsFormatType", "Lcom/softlabs/core/domain/enums/OddsFormatType;", "depOpened", "forecastRandomEvent", "forecastShakeEvent", "fullEventChangedGroup", "fullEventOpened", "fullEventStats", "fullEventStreamStart", GlobalKt.ARG_SPORT_NAME, "fullEventStreamStop", "fullLeagueOpened", "guestEntrance", "languageChange", "selectedLanguage", "languageChangedFrom", "latrobetClose", "latrobetOpenFromLobby", "latrobetOpenFromMoreFragment", "lineSportOpened", "liveOpened", "lobbySearchResult", "logoutEvent", "onFastBetSwitch", "value", "onKeyBoardTypeSelected", "fromSettings", "promotionPromoOpen", "idPromo", "promotionsScreenOpened", "regFail", "errorMessage", "regOpened", "regSuccess", "sportCategorySelect", "nameSportsDiscipline", "sportDateChanged", GlobalKt.STORY_POSITION, "sportLeagueSelected", "statisticsOpened", "storiesOpened", "idStory", "titleStory", "updateAmplitudeScreen", "destinationId", "vipCasinoOpened", "vipSportOpened", "webOpenedEvents", "url", GlobalKt.ARG_CASH_TYPE, "Lcom/softlabs/bet20/architecture/features/web/domain/CashType;", "Companion", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class AmplitudeUtils {
    private final AmplitudeClient amplitudeClient;
    private final String appId;
    private String currentScreen;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: AmplitudeUtils.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OddsFormatType.values().length];
            try {
                iArr[OddsFormatType.ODDS_FORMAT_DECIMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OddsFormatType.ODDS_FORMAT_AMERICAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OddsFormatType.ODDS_FORMAT_FRACTIONAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[OddsFormatType.ODDS_FORMAT_MALAYSIAN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[OddsFormatType.ODDS_FORMAT_INDONESIAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[OddsFormatType.ODDS_FORMAT_HONG_KONG.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public AmplitudeUtils(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        AmplitudeClient trackSessionEvents = Amplitude.getInstance().initialize(application.getApplicationContext(), EnvironmentControl.Companion.getCurrentEnvironment().getAmplitudeToken()).enableForegroundTracking(application).trackSessionEvents(true);
        this.amplitudeClient = trackSessionEvents;
        String packageName = application.getApplicationContext().getPackageName();
        this.appId = packageName;
        trackSessionEvents.setUserProperties(new JSONObject().put("app_id", packageName));
    }

    public final void updateAmplitudeScreen(int i) {
        String str = AmplitudeUtilsKt.CASINO_SCREEN_AMPLITUDE_EVENT;
        switch (i) {
            case R.id.navigationBetSlip /* 2131362774 */:
                str = AmplitudeUtilsKt.BET_SCREEN_AMPLITUDE_EVENT;
                break;
            case R.id.navigationCasinoFragment /* 2131362775 */:
            case R.id.navigationCategoriesFragment /* 2131362776 */:
            case R.id.navigationCategoryFragment /* 2131362777 */:
            case R.id.navigationProvidersFragment /* 2131362811 */:
                break;
            case R.id.navigationEventsFragment /* 2131362784 */:
                str = AmplitudeUtilsKt.EVENTS_SCREEN_AMPLITUDE_EVENT;
                break;
            case R.id.navigationForecastFragment /* 2131362786 */:
                str = AmplitudeUtilsKt.FORECAST_SCREEN_AMPLITUDE_EVENT;
                break;
            case R.id.navigationFullEvent /* 2131362788 */:
                str = AmplitudeUtilsKt.FULLEVENT_SCREEN_AMPLITUDE_EVENT;
                break;
            case R.id.navigationFullLeagueFragment /* 2131362789 */:
                str = AmplitudeUtilsKt.FULL_LEAGUE_SCREEN_AMPLITUDE_EVENT;
                break;
            case R.id.navigationLive /* 2131362795 */:
                str = AmplitudeUtilsKt.LIVE_SCREEN_AMPLITUDE_EVENT;
                break;
            case R.id.navigationLobby /* 2131362796 */:
                str = AmplitudeUtilsKt.LOBBY_SCREEN_AMPLITUDE_EVENT;
                break;
            case R.id.navigationPreMatchLeaguesFragment /* 2131362808 */:
                str = AmplitudeUtilsKt.LEAGUES_SCREEN_AMPLITUDE_EVENT;
                break;
            case R.id.navigationPrematchFragment /* 2131362809 */:
                str = AmplitudeUtilsKt.SPORT_SCREEN_AMPLITUDE_EVENT;
                break;
            case R.id.navigationSearchFragment /* 2131362815 */:
                str = AmplitudeUtilsKt.SEARCH_SCREEN_AMPLITUDE_EVENT;
                break;
            default:
                str = null;
                break;
        }
        this.currentScreen = str;
    }

    public final void languageChange(String selectedLanguage, String languageChangedFrom) {
        Intrinsics.checkNotNullParameter(selectedLanguage, "selectedLanguage");
        Intrinsics.checkNotNullParameter(languageChangedFrom, "languageChangedFrom");
        this.amplitudeClient.logEvent(AmplitudeUtilsKt.SETTINGS_LANGUAGE_CHANGE, new JSONObject().put("language_selected", selectedLanguage).put(" language_initial", languageChangedFrom));
    }

    public final void onFastBetSwitch(boolean z) {
        this.amplitudeClient.logEvent("settings_fastbet_change", new JSONObject().put(GlobalKt.ARG_DISPLAY_MODE, z ? DebugKt.DEBUG_PROPERTY_VALUE_ON : DebugKt.DEBUG_PROPERTY_VALUE_OFF).put(FirebaseAnalytics.Param.SCREEN_NAME, AmplitudeUtilsKt.SETTINGS_SCREEN));
    }

    public static /* synthetic */ void onKeyBoardTypeSelected$default(AmplitudeUtils amplitudeUtils, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        amplitudeUtils.onKeyBoardTypeSelected(str, z);
    }

    public final void onKeyBoardTypeSelected(String value, boolean z) {
        Intrinsics.checkNotNullParameter(value, "value");
        JSONObject put = new JSONObject().put("type", value);
        if (z) {
            put.put(FirebaseAnalytics.Param.SCREEN_NAME, AmplitudeUtilsKt.SETTINGS_SCREEN);
        }
        this.amplitudeClient.logEvent("settings_keyboard_view", put);
    }

    public final void lobbySearchResult(String screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.amplitudeClient.logEvent("lobby_search_result", new JSONObject().put(FirebaseAnalytics.Param.SCREEN_NAME, screenName));
    }

    public static /* synthetic */ void authFail$default(AmplitudeUtils amplitudeUtils, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        if ((i2 & 2) != 0) {
            str = "";
        }
        amplitudeUtils.authFail(i, str);
    }

    public final void authFail(int i, String errorDesc) {
        Intrinsics.checkNotNullParameter(errorDesc, "errorDesc");
        AmplitudeClient amplitudeClient = this.amplitudeClient;
        JSONObject jSONObject = new JSONObject();
        amplitudeClient.logEvent("auth_fail", jSONObject.put("error_type", i + ": " + errorDesc));
    }

    public final void authSuccess() {
        this.amplitudeClient.logEvent("auth_success");
    }

    public final void guestEntrance() {
        this.amplitudeClient.logEvent("guest_entrance");
    }

    public final void betSlipOpen(int i, String screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.amplitudeClient.logEvent("bet_betslip_open", new JSONObject().put("outcomes_number", i).put(FirebaseAnalytics.Param.SCREEN_NAME, screenName));
    }

    public final void betFailure(int i, Object obj) {
        AmplitudeClient amplitudeClient = this.amplitudeClient;
        JSONObject jSONObject = new JSONObject();
        amplitudeClient.logEvent("error_type", jSONObject.put("error_type", i + ": " + obj));
    }

    public final void betSuccess(int i, boolean z, int i2) {
        JSONObject put = new JSONObject().put("outcomes_number", i).put("bet_type", z ? "single" : "multybet").put("selected_setting", i2 != 1 ? i2 != 2 ? "always" : "higher" : "never");
        String str = this.currentScreen;
        if (str != null) {
            put.put(FirebaseAnalytics.Param.SCREEN_NAME, !Intrinsics.areEqual(str, AmplitudeUtilsKt.BET_SCREEN_AMPLITUDE_EVENT) ? AmplitudeUtilsKt.FASTBET_MENU_AMPLITUDE_EVENT : this.currentScreen);
        }
        this.amplitudeClient.logEvent("bet_success", put);
    }

    public final void betSlipCleaned() {
        this.amplitudeClient.logEvent("bet_betslip_cleaned");
    }

    public final void betSettingsChanged(int i) {
        this.amplitudeClient.logEvent("bet_settings_changed", new JSONObject().put("type_selected", i != 1 ? i != 2 ? "always" : "higher" : "never"));
    }

    public final void betOutcomeDelete() {
        this.amplitudeClient.logEvent("bet_outcome_delete", new JSONObject().put(FirebaseAnalytics.Param.SCREEN_NAME, AmplitudeUtilsKt.BET_SCREEN_AMPLITUDE_EVENT));
    }

    public final void fullEventChangedGroup(String selectedTabName) {
        Intrinsics.checkNotNullParameter(selectedTabName, "selectedTabName");
        this.amplitudeClient.logEvent("fullevent_changed_group", new JSONObject().put("group_name", selectedTabName));
    }

    public static /* synthetic */ void betOddSelected$default(AmplitudeUtils amplitudeUtils, String str, boolean z, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        amplitudeUtils.betOddSelected(str, z, str2);
    }

    public final void betOddSelected(String str, boolean z, String screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        JSONObject put = new JSONObject().put("top", String.valueOf(z)).put(FirebaseAnalytics.Param.SCREEN_NAME, screenName);
        if (str != null) {
            put.put("fullevent_group", str);
        }
        this.amplitudeClient.logEvent("bet_odd_selected", put);
    }

    public final void fullEventOpened() {
        this.amplitudeClient.logEvent("fullevent_opened", new JSONObject().put(FirebaseAnalytics.Param.SCREEN_NAME, AmplitudeUtilsKt.FULLEVENT_SCREEN_AMPLITUDE_EVENT));
    }

    public final void fullLeagueOpened() {
        this.amplitudeClient.logEvent("fullLeague_opened", new JSONObject().put(FirebaseAnalytics.Param.SCREEN_NAME, AmplitudeUtilsKt.FULL_LEAGUE_SCREEN_AMPLITUDE_EVENT));
    }

    public final void fullEventStats() {
        this.amplitudeClient.logEvent("fullevent_stats");
    }

    public final void lineSportOpened() {
        this.amplitudeClient.logEvent("lobby_sport", new JSONObject().put(FirebaseAnalytics.Param.SCREEN_NAME, AmplitudeUtilsKt.SPORT_SCREEN_AMPLITUDE_EVENT));
    }

    public final void sportDateChanged(int i) {
        this.amplitudeClient.logEvent("sport_date_changed", new JSONObject().put("data_position", i + 1));
    }

    public final void liveOpened() {
        this.amplitudeClient.logEvent("live_opened", new JSONObject().put(FirebaseAnalytics.Param.SCREEN_NAME, AmplitudeUtilsKt.LIVE_SCREEN_AMPLITUDE_EVENT));
    }

    public final void sportLeagueSelected() {
        this.amplitudeClient.logEvent("sport_league_select", new JSONObject().put(FirebaseAnalytics.Param.SCREEN_NAME, AmplitudeUtilsKt.SPORT_SCREEN_AMPLITUDE_EVENT));
    }

    public final void regOpened() {
        this.amplitudeClient.logEvent("reg_opened", new JSONObject().put(FirebaseAnalytics.Param.SCREEN_NAME, "reg_screen"));
    }

    public final void regFail(String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        this.amplitudeClient.logEvent("reg_failed", new JSONObject().put("error_type", errorMessage));
    }

    public final void regSuccess() {
        this.amplitudeClient.logEvent("reg_success");
    }

    public final void fullEventStreamStart(String sportName) {
        Intrinsics.checkNotNullParameter(sportName, "sportName");
        this.amplitudeClient.logEvent("fullevent_stream_start", new JSONObject().put("sport_type", sportName));
    }

    public final void fullEventStreamStop() {
        this.amplitudeClient.logEvent("fullevent_stream_stop");
    }

    public final void vipSportOpened() {
        this.amplitudeClient.logEvent("vipsport_opened", new JSONObject().put(FirebaseAnalytics.Param.SCREEN_NAME, "vip_sport_screen"));
    }

    private final void vipCasinoOpened() {
        this.amplitudeClient.logEvent("vipcasino_opened", new JSONObject().put(FirebaseAnalytics.Param.SCREEN_NAME, "vip_casino_screen"));
    }

    public final void statisticsOpened() {
        this.amplitudeClient.logEvent("statistics_opened", new JSONObject().put(FirebaseAnalytics.Param.SCREEN_NAME, "statistics_screen"));
    }

    public final void depOpened() {
        this.amplitudeClient.logEvent("dep_opened", new JSONObject().put(FirebaseAnalytics.Param.SCREEN_NAME, "deposit_screen"));
    }

    public final void storiesOpened(int i, String titleStory) {
        Intrinsics.checkNotNullParameter(titleStory, "titleStory");
        this.amplitudeClient.logEvent("stories_opened", new JSONObject().put("stories_id", i).put("stories_name", titleStory));
    }

    public final void sportCategorySelect(String nameSportsDiscipline) {
        Intrinsics.checkNotNullParameter(nameSportsDiscipline, "nameSportsDiscipline");
        this.amplitudeClient.logEvent("sport_category_select", new JSONObject().put("category_name", nameSportsDiscipline));
    }

    public static /* synthetic */ void webOpenedEvents$default(AmplitudeUtils amplitudeUtils, String str, CashType cashType, int i, Object obj) {
        if ((i & 2) != 0) {
            cashType = null;
        }
        amplitudeUtils.webOpenedEvents(str, cashType);
    }

    public final void webOpenedEvents(String str, CashType cashType) {
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode == -2014096802) {
                if (str.equals(BuildConfig.VIP_SPORT_URL)) {
                    vipSportOpened();
                }
            } else if (hashCode == -1973954761) {
                if (str.equals(BuildConfig.VIP_CASINO_URL)) {
                    vipCasinoOpened();
                }
            } else if (hashCode == 474554894 && str.equals(BuildConfig.RESULT_URL)) {
                statisticsOpened();
            }
        } else if (cashType == CashType.DEPOSIT) {
            depOpened();
        }
    }

    public final void casinoOpened() {
        this.amplitudeClient.logEvent("casino_opened", new JSONObject().put(FirebaseAnalytics.Param.SCREEN_NAME, AmplitudeUtilsKt.CASINO_SCREEN_AMPLITUDE_EVENT));
    }

    public final void casinoGameStart(String gameName, String gameCategory, String casinoMode) {
        Intrinsics.checkNotNullParameter(gameName, "gameName");
        Intrinsics.checkNotNullParameter(gameCategory, "gameCategory");
        Intrinsics.checkNotNullParameter(casinoMode, "casinoMode");
        this.amplitudeClient.logEvent("casino_game", new JSONObject().put("game_name", gameName).put("game_category", gameCategory).put("game_type_category", casinoMode));
    }

    public final void promotionsScreenOpened() {
        this.amplitudeClient.logEvent(AmplitudeUtilsKt.MORE_PROMOTION_SCREEN_AMPLITUDE_EVENT, new JSONObject().put(FirebaseAnalytics.Param.SCREEN_NAME, AmplitudeUtilsKt.PROMOTION_SCREEN_AMPLITUDE_EVENT));
    }

    public final void promotionPromoOpen(String idPromo) {
        Intrinsics.checkNotNullParameter(idPromo, "idPromo");
        this.amplitudeClient.logEvent(AmplitudeUtilsKt.PROMOTION_PROMO_OPENED_AMPLITUDE_EVENT, new JSONObject().put("promo_id", idPromo));
    }

    public final void logoutEvent(String screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.amplitudeClient.logEvent("logout", new JSONObject().put(FirebaseAnalytics.Param.SCREEN_NAME, screenName));
    }

    public final void changeOddsFormatEvent(OddsFormatType oddsFormatType) {
        String str;
        Intrinsics.checkNotNullParameter(oddsFormatType, "oddsFormatType");
        switch (WhenMappings.$EnumSwitchMapping$0[oddsFormatType.ordinal()]) {
            case 1:
                str = "decimal";
                break;
            case 2:
                str = "american";
                break;
            case 3:
                str = "fractional";
                break;
            case 4:
                str = "malaysian";
                break;
            case 5:
                str = "indonesian";
                break;
            case 6:
                str = "hongkong";
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        this.amplitudeClient.logEvent("settings_type_odds", new JSONObject().put(FirebaseAnalytics.Param.SCREEN_NAME, AmplitudeUtilsKt.SETTINGS_SCREEN).put("type_name", str));
    }

    public final void forecastRandomEvent() {
        this.amplitudeClient.logEvent("forecast_random");
    }

    public final void forecastShakeEvent() {
        this.amplitudeClient.logEvent("forecast_shake");
    }

    public final void betShareMenuOpenFromBetSlip() {
        this.amplitudeClient.logEvent("bet_share_menu_open", new JSONObject().put(FirebaseAnalytics.Param.SCREEN_NAME, "betslip"));
    }

    public final void betShareMenuOpenFromMyBets() {
        this.amplitudeClient.logEvent("bet_share_menu_open", new JSONObject().put(FirebaseAnalytics.Param.SCREEN_NAME, "mybets"));
    }

    public final void betShareMenuCopyCodeChooseEvent() {
        this.amplitudeClient.logEvent("bet_share_menu_copycode_choose");
    }

    public final void betShareMenuShareLinkChooseEvent() {
        this.amplitudeClient.logEvent("bet_share_menu_sharelink_choose");
    }

    public final void betShareMenuEnterCodeChooseEvent() {
        this.amplitudeClient.logEvent("bet_share_menu_entercode_choose");
    }

    public final void latrobetOpenFromLobby() {
        this.amplitudeClient.logEvent("latrobet_open", new JSONObject().put(FirebaseAnalytics.Param.SCREEN_NAME, GlobalKt.ARG_LOBBY));
    }

    public final void latrobetOpenFromMoreFragment() {
        this.amplitudeClient.logEvent("latrobet_open", new JSONObject().put(FirebaseAnalytics.Param.SCREEN_NAME, "more"));
    }

    public final void latrobetClose() {
        this.amplitudeClient.logEvent("latrobet_close");
    }

    /* compiled from: AmplitudeUtils.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¨\u0006\u0006"}, d2 = {"Lcom/softlabs/bet20/architecture/features/amplitude/AmplitudeUtils$Companion;", "", "()V", "getScreenNameByCurrentDestination", "", "currentNavDestination", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String getScreenNameByCurrentDestination(String str) {
            if (str != null) {
                String str2 = str;
                return StringsKt.contains$default((CharSequence) str2, (CharSequence) AmplitudeUtilsKt.LIVE_FRAGMENT, false, 2, (Object) null) ? AmplitudeUtilsKt.LIVE_SCREEN_AMPLITUDE_EVENT : StringsKt.contains$default((CharSequence) str2, (CharSequence) AmplitudeUtilsKt.PREMATCH_FRAGMENT, false, 2, (Object) null) ? AmplitudeUtilsKt.SPORT_SCREEN_AMPLITUDE_EVENT : StringsKt.contains$default((CharSequence) str2, (CharSequence) AmplitudeUtilsKt.LOBBY_FRAGMENT, false, 2, (Object) null) ? AmplitudeUtilsKt.LOBBY_SCREEN_AMPLITUDE_EVENT : StringsKt.contains$default((CharSequence) str2, (CharSequence) AmplitudeUtilsKt.EVENTS_FRAGMENT, false, 2, (Object) null) ? AmplitudeUtilsKt.EVENTS_SCREEN_AMPLITUDE_EVENT : StringsKt.contains$default((CharSequence) str2, (CharSequence) AmplitudeUtilsKt.SEARCH_FRAGMENT, false, 2, (Object) null) ? AmplitudeUtilsKt.SEARCH_SCREEN_AMPLITUDE_EVENT : "";
            }
            return "";
        }
    }
}
