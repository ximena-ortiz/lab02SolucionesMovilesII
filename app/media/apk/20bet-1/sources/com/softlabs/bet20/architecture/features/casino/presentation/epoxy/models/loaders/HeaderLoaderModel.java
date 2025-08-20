package com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.loaders;

import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.utils.ViewBindingKotlinModel;
import com.softlabs.bet20.databinding.ViewCasinoHeaderLoaderBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: HeaderLoaderModel.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\f\u0010\u0004\u001a\u00020\u0005*\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"Lcom/softlabs/bet20/architecture/features/casino/presentation/epoxy/models/loaders/HeaderLoaderModel;", "Lcom/softlabs/bet20/architecture/core/view/utils/ViewBindingKotlinModel;", "Lcom/softlabs/bet20/databinding/ViewCasinoHeaderLoaderBinding;", "()V", "bind", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class HeaderLoaderModel extends ViewBindingKotlinModel<ViewCasinoHeaderLoaderBinding> {
    public static final int $stable = 0;

    public HeaderLoaderModel() {
        super(R.layout.view_casino_header_loader);
    }

    @Override // com.softlabs.bet20.architecture.core.view.utils.ViewBindingKotlinModel
    public void bind(ViewCasinoHeaderLoaderBinding viewCasinoHeaderLoaderBinding) {
        Intrinsics.checkNotNullParameter(viewCasinoHeaderLoaderBinding, "<this>");
        viewCasinoHeaderLoaderBinding.loaderView.playAnimation();
    }
}
