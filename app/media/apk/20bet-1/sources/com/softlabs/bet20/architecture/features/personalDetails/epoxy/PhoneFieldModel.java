package com.softlabs.bet20.architecture.features.personalDetails.epoxy;

import android.widget.ImageView;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.utils.ImageViewUtilsKt;
import com.softlabs.bet20.architecture.core.view.utils.ViewBindingKotlinModel;
import com.softlabs.bet20.databinding.LayoutPhoneFieldBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: PhoneFieldModel.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0002\u0010\u0007J\f\u0010\b\u001a\u00020\t*\u00020\u0002H\u0016R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/softlabs/bet20/architecture/features/personalDetails/epoxy/PhoneFieldModel;", "Lcom/softlabs/bet20/architecture/core/view/utils/ViewBindingKotlinModel;", "Lcom/softlabs/bet20/databinding/LayoutPhoneFieldBinding;", "phoneFlagPath", "", "phonePrefix", "phone", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "bind", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class PhoneFieldModel extends ViewBindingKotlinModel<LayoutPhoneFieldBinding> {
    public static final int $stable = 0;
    private final String phone;
    private final String phoneFlagPath;
    private final String phonePrefix;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhoneFieldModel(String str, String phonePrefix, String phone) {
        super(R.layout.layout_phone_field);
        Intrinsics.checkNotNullParameter(phonePrefix, "phonePrefix");
        Intrinsics.checkNotNullParameter(phone, "phone");
        this.phoneFlagPath = str;
        this.phonePrefix = phonePrefix;
        this.phone = phone;
    }

    @Override // com.softlabs.bet20.architecture.core.view.utils.ViewBindingKotlinModel
    public void bind(LayoutPhoneFieldBinding layoutPhoneFieldBinding) {
        Intrinsics.checkNotNullParameter(layoutPhoneFieldBinding, "<this>");
        if (this.phoneFlagPath != null) {
            ImageView phoneFlag = layoutPhoneFieldBinding.phoneFlag;
            Intrinsics.checkNotNullExpressionValue(phoneFlag, "phoneFlag");
            ImageViewUtilsKt.setAssetsImage(phoneFlag, this.phoneFlagPath);
        } else {
            layoutPhoneFieldBinding.phoneFlag.setVisibility(8);
        }
        layoutPhoneFieldBinding.phoneCode.setText(this.phonePrefix);
        layoutPhoneFieldBinding.phone.setText(this.phone);
    }
}
