package com.softlabs.bet20.architecture.features.migration.domain;

import com.softlabs.core.domain.UseCase;
import com.softlabs.network.model.response.migration.DocumentTypesResponse;
import com.softlabs.network.retrofit.ApiResult;
import kotlin.Metadata;
import kotlin.Unit;
/* compiled from: LoadDocumentTypesUseCase.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001¨\u0006\u0005"}, d2 = {"Lcom/softlabs/bet20/architecture/features/migration/domain/LoadDocumentTypesUseCase;", "Lcom/softlabs/core/domain/UseCase;", "", "Lcom/softlabs/network/retrofit/ApiResult;", "Lcom/softlabs/network/model/response/migration/DocumentTypesResponse;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface LoadDocumentTypesUseCase extends UseCase<Unit, ApiResult<? extends DocumentTypesResponse>> {
}
