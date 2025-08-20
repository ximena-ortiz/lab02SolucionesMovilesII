package com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models;

import android.view.View;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.utils.ListenersUtil;
import com.softlabs.bet20.architecture.core.view.utils.ViewBindingKotlinModel;
import com.softlabs.bet20.databinding.ItemProvinceBinding;
import com.softlabs.network.model.response.registration.Province;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ProvinceModel.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\bJ\t\u0010\r\u001a\u00020\u0004HÆ\u0003J\u0015\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\f\u0010\u0018\u001a\u00020\u0007*\u00020\u0002H\u0016R\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/registration/presentation/epoxy/models/ProvinceModel;", "Lcom/softlabs/bet20/architecture/core/view/utils/ViewBindingKotlinModel;", "Lcom/softlabs/bet20/databinding/ItemProvinceBinding;", "province", "Lcom/softlabs/network/model/response/registration/Province;", "onClicked", "Lkotlin/Function1;", "", "(Lcom/softlabs/network/model/response/registration/Province;Lkotlin/jvm/functions/Function1;)V", "getOnClicked", "()Lkotlin/jvm/functions/Function1;", "getProvince", "()Lcom/softlabs/network/model/response/registration/Province;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "bind", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ProvinceModel extends ViewBindingKotlinModel<ItemProvinceBinding> {
    public static final int $stable = 8;
    private final Function1<Province, Unit> onClicked;
    private final Province province;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProvinceModel copy$default(ProvinceModel provinceModel, Province province, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            province = provinceModel.province;
        }
        if ((i & 2) != 0) {
            function1 = provinceModel.onClicked;
        }
        return provinceModel.copy(province, function1);
    }

    public final Province component1() {
        return this.province;
    }

    public final Function1<Province, Unit> component2() {
        return this.onClicked;
    }

    public final ProvinceModel copy(Province province, Function1<? super Province, Unit> onClicked) {
        Intrinsics.checkNotNullParameter(province, "province");
        Intrinsics.checkNotNullParameter(onClicked, "onClicked");
        return new ProvinceModel(province, onClicked);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ProvinceModel) {
            ProvinceModel provinceModel = (ProvinceModel) obj;
            return Intrinsics.areEqual(this.province, provinceModel.province) && Intrinsics.areEqual(this.onClicked, provinceModel.onClicked);
        }
        return false;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        return (this.province.hashCode() * 31) + this.onClicked.hashCode();
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        Province province = this.province;
        Function1<Province, Unit> function1 = this.onClicked;
        return "ProvinceModel(province=" + province + ", onClicked=" + function1 + ")";
    }

    public final Province getProvince() {
        return this.province;
    }

    public final Function1<Province, Unit> getOnClicked() {
        return this.onClicked;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ProvinceModel(Province province, Function1<? super Province, Unit> onClicked) {
        super(R.layout.item_province);
        Intrinsics.checkNotNullParameter(province, "province");
        Intrinsics.checkNotNullParameter(onClicked, "onClicked");
        this.province = province;
        this.onClicked = onClicked;
    }

    @Override // com.softlabs.bet20.architecture.core.view.utils.ViewBindingKotlinModel
    public void bind(ItemProvinceBinding itemProvinceBinding) {
        Intrinsics.checkNotNullParameter(itemProvinceBinding, "<this>");
        itemProvinceBinding.provinceText.setText(this.province.getName());
        itemProvinceBinding.provinceText.setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
        itemProvinceBinding.provinceText.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.ProvinceModel$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProvinceModel.bind$lambda$0(ProvinceModel.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$0(ProvinceModel this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onClicked.invoke(this$0.province);
    }
}
