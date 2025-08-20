package com.softlabs.bet20.architecture.features.casino.presentation.viewModels;

import com.softlabs.bet20.architecture.core.common.base.BaseArcViewModel;
import com.softlabs.bet20.architecture.features.casino.data.CasinoConstantsKt;
import com.softlabs.network.model.response.casino.CasinoProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CasinoSharedViewModel.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u001b\u001a\u00020\u001c2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017¨\u0006\u001d"}, d2 = {"Lcom/softlabs/bet20/architecture/features/casino/presentation/viewModels/CasinoSharedViewModel;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseArcViewModel;", "()V", "categoryOpenedType", "", "getCategoryOpenedType", "()Ljava/lang/String;", "setCategoryOpenedType", "(Ljava/lang/String;)V", "provider", "Lcom/softlabs/network/model/response/casino/CasinoProvider;", "getProvider", "()Lcom/softlabs/network/model/response/casino/CasinoProvider;", "setProvider", "(Lcom/softlabs/network/model/response/casino/CasinoProvider;)V", "providerType", "getProviderType", "setProviderType", "requireProviderLossDueToBackFromCategories", "", "getRequireProviderLossDueToBackFromCategories", "()Z", "setRequireProviderLossDueToBackFromCategories", "(Z)V", "requireProviderLossDueToBackFromCategory", "getRequireProviderLossDueToBackFromCategory", "setRequireProviderLossDueToBackFromCategory", "updateProvider", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CasinoSharedViewModel extends BaseArcViewModel {
    public static final int $stable = 8;
    private String categoryOpenedType;
    private CasinoProvider provider;
    private String providerType;
    private boolean requireProviderLossDueToBackFromCategories;
    private boolean requireProviderLossDueToBackFromCategory;

    public CasinoSharedViewModel() {
        super(null, 1, null);
        this.providerType = CasinoConstantsKt.TYPE_SLOTS;
    }

    public final CasinoProvider getProvider() {
        return this.provider;
    }

    public final void setProvider(CasinoProvider casinoProvider) {
        this.provider = casinoProvider;
    }

    public final String getProviderType() {
        return this.providerType;
    }

    public final void setProviderType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.providerType = str;
    }

    public final boolean getRequireProviderLossDueToBackFromCategory() {
        return this.requireProviderLossDueToBackFromCategory;
    }

    public final void setRequireProviderLossDueToBackFromCategory(boolean z) {
        this.requireProviderLossDueToBackFromCategory = z;
    }

    public final boolean getRequireProviderLossDueToBackFromCategories() {
        return this.requireProviderLossDueToBackFromCategories;
    }

    public final void setRequireProviderLossDueToBackFromCategories(boolean z) {
        this.requireProviderLossDueToBackFromCategories = z;
    }

    public final String getCategoryOpenedType() {
        return this.categoryOpenedType;
    }

    public final void setCategoryOpenedType(String str) {
        this.categoryOpenedType = str;
    }

    public final void updateProvider(CasinoProvider casinoProvider, String str) {
        this.provider = casinoProvider;
        if (str == null) {
            str = CasinoConstantsKt.TYPE_SLOTS;
        }
        this.providerType = str;
    }
}
