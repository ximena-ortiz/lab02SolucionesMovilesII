package com.softlabs.domain.userConfiguration;

import com.softlabs.core.extensions.CommonKt;
import com.softlabs.core.extensions.NumberKt;
import com.softlabs.core.mapper.Mapper;
import com.softlabs.database.entities.userConfiguration.UserConfigurationEntity;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
/* compiled from: UserConfigurationFromEntityMapper.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"Lcom/softlabs/domain/userConfiguration/UserConfigurationFromEntityMapper;", "Lcom/softlabs/core/mapper/Mapper;", "Lcom/softlabs/database/entities/userConfiguration/UserConfigurationEntity;", "()V", "map", "from", "database_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class UserConfigurationFromEntityMapper implements Mapper<UserConfigurationEntity, UserConfigurationEntity> {
    @Override // com.softlabs.core.mapper.Mapper
    public UserConfigurationEntity map(UserConfigurationEntity userConfigurationEntity) {
        HashMap<String, List<Integer>> hashMap;
        boolean orFalse = CommonKt.orFalse(userConfigurationEntity != null ? Boolean.valueOf(userConfigurationEntity.isRacingEnabled()) : null);
        String latrobetSessionApiUrl = userConfigurationEntity != null ? userConfigurationEntity.getLatrobetSessionApiUrl() : null;
        if (latrobetSessionApiUrl == null) {
            latrobetSessionApiUrl = "";
        }
        String companyName = userConfigurationEntity != null ? userConfigurationEntity.getCompanyName() : null;
        String str = companyName != null ? companyName : "";
        boolean orTrue = CommonKt.orTrue(userConfigurationEntity != null ? Boolean.valueOf(userConfigurationEntity.isBetSharingEnabled()) : null);
        boolean orFalse2 = CommonKt.orFalse(userConfigurationEntity != null ? Boolean.valueOf(userConfigurationEntity.getResponsibleGamingTools()) : null);
        boolean orFalse3 = CommonKt.orFalse(userConfigurationEntity != null ? Boolean.valueOf(userConfigurationEntity.isCasinoEnabled()) : null);
        int oddsFormatTypeId = userConfigurationEntity != null ? userConfigurationEntity.getOddsFormatTypeId() : 1;
        String str2 = (userConfigurationEntity == null || (str2 = userConfigurationEntity.getOddsFormatTypeName()) == null) ? "decimal" : "decimal";
        boolean orFalse4 = CommonKt.orFalse(userConfigurationEntity != null ? Boolean.valueOf(userConfigurationEntity.isBroadcastEnabled()) : null);
        boolean orFalse5 = CommonKt.orFalse(userConfigurationEntity != null ? Boolean.valueOf(userConfigurationEntity.isTaxEnabled()) : null);
        int orZero = NumberKt.orZero(userConfigurationEntity != null ? Integer.valueOf(userConfigurationEntity.getStrategyTypeTax()) : null);
        float orZero2 = NumberKt.orZero(userConfigurationEntity != null ? Float.valueOf(userConfigurationEntity.getWinTaxPercent()) : null);
        float orZero3 = NumberKt.orZero(userConfigurationEntity != null ? Float.valueOf(userConfigurationEntity.getExciseTaxPercent()) : null);
        float orZero4 = NumberKt.orZero(userConfigurationEntity != null ? Float.valueOf(userConfigurationEntity.getMinOddWhenTaxApplied()) : null);
        if (userConfigurationEntity == null || (hashMap = userConfigurationEntity.getFastAmounts()) == null) {
            hashMap = new HashMap<>();
        }
        return new UserConfigurationEntity(0L, orFalse, latrobetSessionApiUrl, str, orTrue, orFalse2, orFalse3, oddsFormatTypeId, str2, orFalse4, orFalse5, orZero, orZero2, orZero3, orZero4, hashMap, 1, null);
    }
}
