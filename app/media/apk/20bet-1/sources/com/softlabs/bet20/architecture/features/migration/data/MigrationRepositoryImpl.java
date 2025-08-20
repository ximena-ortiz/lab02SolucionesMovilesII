package com.softlabs.bet20.architecture.features.migration.data;

import androidx.core.app.NotificationCompat;
import com.softlabs.network.api.migration.MigrationApi;
import com.softlabs.network.model.error.RegistrationError;
import com.softlabs.network.model.request.migration.MigrationRequest;
import com.softlabs.network.model.response.migration.DocumentTypesResponse;
import com.softlabs.network.retrofit.ApiResult;
import com.softlabs.network.utils.UtilsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
/* compiled from: MigrationRepository.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nJ\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0006H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"Lcom/softlabs/bet20/architecture/features/migration/data/MigrationRepositoryImpl;", "Lcom/softlabs/bet20/architecture/features/migration/data/MigrationRepository;", NotificationCompat.CATEGORY_SERVICE, "Lcom/softlabs/network/api/migration/MigrationApi;", "(Lcom/softlabs/network/api/migration/MigrationApi;)V", "completeMigration", "Lcom/softlabs/network/retrofit/ApiResult;", "", "data", "Lcom/softlabs/network/model/request/migration/MigrationRequest;", "(Lcom/softlabs/network/model/request/migration/MigrationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDocumentTypes", "Lcom/softlabs/network/model/response/migration/DocumentTypesResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class MigrationRepositoryImpl implements MigrationRepository {
    public static final int $stable = 8;
    private final MigrationApi service;

    public MigrationRepositoryImpl(MigrationApi service) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.service = service;
    }

    @Override // com.softlabs.bet20.architecture.features.migration.data.MigrationRepository
    public Object getDocumentTypes(Continuation<? super ApiResult<DocumentTypesResponse>> continuation) {
        return UtilsKt.handleRequest$default(false, null, new MigrationRepositoryImpl$getDocumentTypes$2(this, null), continuation, 3, null);
    }

    @Override // com.softlabs.bet20.architecture.features.migration.data.MigrationRepository
    public Object completeMigration(MigrationRequest migrationRequest, Continuation<? super ApiResult<Unit>> continuation) {
        return UtilsKt.handleRequest$default(false, Reflection.getOrCreateKotlinClass(RegistrationError.class), new MigrationRepositoryImpl$completeMigration$2(this, migrationRequest, null), continuation, 1, null);
    }
}
