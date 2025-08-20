package com.softlabs.bet20.architecture.features.configuration.domain;

import com.softlabs.core.domain.enums.OddsFormatType;
import com.softlabs.core.extensions.CommonKt;
import com.softlabs.core.extensions.NumberKt;
import com.softlabs.core.mapper.Mapper;
import com.softlabs.database.entities.userConfiguration.UserConfigurationEntity;
import com.softlabs.network.model.response.configurations.ConfigCasino;
import com.softlabs.network.model.response.configurations.ConfigCoupon;
import com.softlabs.network.model.response.configurations.ConfigData;
import com.softlabs.network.model.response.configurations.ConfigSportsbook;
import com.softlabs.network.model.response.configurations.ConfigTax;
import com.softlabs.network.model.response.configurations.ConfigUser;
import com.softlabs.network.model.response.configurations.RacingConfig;
import com.softlabs.network.model.response.configurations.SportConfig;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
/* compiled from: UserConfigurationMapper.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0007"}, d2 = {"Lcom/softlabs/bet20/architecture/features/configuration/domain/UserConfigurationMapper;", "Lcom/softlabs/core/mapper/Mapper;", "Lcom/softlabs/network/model/response/configurations/ConfigData;", "Lcom/softlabs/database/entities/userConfiguration/UserConfigurationEntity;", "()V", "map", "from", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class UserConfigurationMapper implements Mapper<ConfigData, UserConfigurationEntity> {
    public static final int $stable = 0;

    @Override // com.softlabs.core.mapper.Mapper
    public UserConfigurationEntity map(ConfigData configData) {
        HashMap<String, List<Integer>> hashMap;
        ConfigSportsbook sportsbook;
        ConfigSportsbook sportsbook2;
        ConfigCoupon coupon;
        ConfigTax tax;
        ConfigSportsbook sportsbook3;
        ConfigCoupon coupon2;
        ConfigTax tax2;
        ConfigSportsbook sportsbook4;
        ConfigCoupon coupon3;
        ConfigTax tax3;
        ConfigSportsbook sportsbook5;
        ConfigCoupon coupon4;
        ConfigTax tax4;
        ConfigSportsbook sportsbook6;
        ConfigCoupon coupon5;
        ConfigTax tax5;
        ConfigSportsbook sportsbook7;
        ConfigSportsbook sportsbook8;
        OddsFormatType oddsFormat;
        ConfigSportsbook sportsbook9;
        OddsFormatType oddsFormat2;
        ConfigCasino casino;
        ConfigUser config;
        ConfigUser config2;
        SportConfig sport;
        ConfigUser config3;
        SportConfig sport2;
        RacingConfig racing;
        ConfigUser config4;
        SportConfig sport3;
        RacingConfig racing2;
        ConfigUser config5;
        SportConfig sport4;
        RacingConfig racing3;
        Float f = null;
        boolean orFalse = CommonKt.orFalse((configData == null || (config5 = configData.getConfig()) == null || (sport4 = config5.getSport()) == null || (racing3 = sport4.getRacing()) == null) ? null : racing3.isRacingEnabled());
        String latrobetSessionApiUrl = (configData == null || (config4 = configData.getConfig()) == null || (sport3 = config4.getSport()) == null || (racing2 = sport3.getRacing()) == null) ? null : racing2.getLatrobetSessionApiUrl();
        if (latrobetSessionApiUrl == null) {
            latrobetSessionApiUrl = "";
        }
        String companyName = (configData == null || (config3 = configData.getConfig()) == null || (sport2 = config3.getSport()) == null || (racing = sport2.getRacing()) == null) ? null : racing.getCompanyName();
        String str = companyName != null ? companyName : "";
        boolean orTrue = CommonKt.orTrue((configData == null || (config2 = configData.getConfig()) == null || (sport = config2.getSport()) == null) ? null : Boolean.valueOf(sport.getBetSharingEnabled()));
        boolean orFalse2 = CommonKt.orFalse((configData == null || (config = configData.getConfig()) == null) ? null : Boolean.valueOf(config.getResponsibleGamingTools()));
        boolean orFalse3 = CommonKt.orFalse((configData == null || (casino = configData.getCasino()) == null) ? null : Boolean.valueOf(casino.getEnabled()));
        int id = (configData == null || (sportsbook9 = configData.getSportsbook()) == null || (oddsFormat2 = sportsbook9.getOddsFormat()) == null) ? 1 : oddsFormat2.getId();
        String str2 = (configData == null || (sportsbook8 = configData.getSportsbook()) == null || (oddsFormat = sportsbook8.getOddsFormat()) == null || (str2 = oddsFormat.getTypeName()) == null) ? "decimal" : "decimal";
        boolean orFalse4 = CommonKt.orFalse((configData == null || (sportsbook7 = configData.getSportsbook()) == null) ? null : Boolean.valueOf(sportsbook7.getBroadCastsEnabled()));
        boolean orFalse5 = CommonKt.orFalse((configData == null || (sportsbook6 = configData.getSportsbook()) == null || (coupon5 = sportsbook6.getCoupon()) == null || (tax5 = coupon5.getTax()) == null) ? null : Boolean.valueOf(tax5.getEnabled()));
        int orZero = NumberKt.orZero((configData == null || (sportsbook5 = configData.getSportsbook()) == null || (coupon4 = sportsbook5.getCoupon()) == null || (tax4 = coupon4.getTax()) == null) ? null : tax4.getStrategyType());
        float orZero2 = NumberKt.orZero((configData == null || (sportsbook4 = configData.getSportsbook()) == null || (coupon3 = sportsbook4.getCoupon()) == null || (tax3 = coupon3.getTax()) == null) ? null : Float.valueOf(tax3.getWinTaxPercent()));
        float orZero3 = NumberKt.orZero((configData == null || (sportsbook3 = configData.getSportsbook()) == null || (coupon2 = sportsbook3.getCoupon()) == null || (tax2 = coupon2.getTax()) == null) ? null : Float.valueOf(tax2.getExciseTaxPercent()));
        if (configData != null && (sportsbook2 = configData.getSportsbook()) != null && (coupon = sportsbook2.getCoupon()) != null && (tax = coupon.getTax()) != null) {
            f = Float.valueOf(tax.getMinOddWhenTaxApplied());
        }
        float orZero4 = NumberKt.orZero(f);
        if (configData == null || (sportsbook = configData.getSportsbook()) == null || (hashMap = sportsbook.getFastAmounts()) == null) {
            hashMap = new HashMap<>();
        }
        return new UserConfigurationEntity(0L, orFalse, latrobetSessionApiUrl, str, orTrue, orFalse2, orFalse3, id, str2, orFalse4, orFalse5, orZero, orZero2, orZero3, orZero4, hashMap, 1, null);
    }
}
