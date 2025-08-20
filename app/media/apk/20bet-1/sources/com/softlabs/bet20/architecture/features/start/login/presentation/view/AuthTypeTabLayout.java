package com.softlabs.bet20.architecture.features.start.login.presentation.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.cardview.widget.CardView;
import com.google.android.material.tabs.TabLayout;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.features.configuration.data.model.LoginConfigurationModel;
import com.softlabs.bet20.databinding.LayoutAuthTypeBinding;
import com.softlabs.preferences.data.LoginType;
import io.sentry.Session;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
/* compiled from: AuthTypeTabLayout.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u001e\u0010\u0016\u001a\u00020\u0013*\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\n2\b\b\u0001\u0010\u0018\u001a\u00020\nH\u0002R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0019"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/login/presentation/view/AuthTypeTabLayout;", "Landroidx/cardview/widget/CardView;", "Lorg/koin/core/component/KoinComponent;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/softlabs/bet20/databinding/LayoutAuthTypeBinding;", "tabLayout", "Lcom/google/android/material/tabs/TabLayout;", "getTabLayout", "()Lcom/google/android/material/tabs/TabLayout;", "setData", "", "data", "Lcom/softlabs/bet20/architecture/features/configuration/data/model/LoginConfigurationModel;", "insertTab", "id", "layoutTab", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class AuthTypeTabLayout extends CardView implements KoinComponent {
    public static final int $stable = 8;
    private final LayoutAuthTypeBinding binding;

    @Override // org.koin.core.component.KoinComponent
    public Koin getKoin() {
        return KoinComponent.DefaultImpls.getKoin(this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AuthTypeTabLayout(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AuthTypeTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthTypeTabLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutAuthTypeBinding inflate = LayoutAuthTypeBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
    }

    public final TabLayout getTabLayout() {
        TabLayout tabLayout = this.binding.tabLayout;
        Intrinsics.checkNotNullExpressionValue(tabLayout, "tabLayout");
        return tabLayout;
    }

    public final void setData(LoginConfigurationModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
        List<Integer> loginTypes = data.getLoginTypes();
        if (loginTypes != null) {
            for (Number number : loginTypes) {
                int intValue = number.intValue();
                if (intValue == LoginType.TYPE_PHONE.getLoginTypeId()) {
                    TabLayout tabLayout = this.binding.tabLayout;
                    Intrinsics.checkNotNullExpressionValue(tabLayout, "tabLayout");
                    insertTab(tabLayout, LoginType.TYPE_PHONE.getLoginTypeId(), R.layout.view_auth_phone);
                }
                if (intValue == LoginType.TYPE_EMAIL.getLoginTypeId()) {
                    TabLayout tabLayout2 = this.binding.tabLayout;
                    Intrinsics.checkNotNullExpressionValue(tabLayout2, "tabLayout");
                    insertTab(tabLayout2, LoginType.TYPE_EMAIL.getLoginTypeId(), R.layout.view_auth_email);
                }
                if (intValue == LoginType.TYPE_SMART_ID.getLoginTypeId()) {
                    TabLayout tabLayout3 = this.binding.tabLayout;
                    Intrinsics.checkNotNullExpressionValue(tabLayout3, "tabLayout");
                    insertTab(tabLayout3, LoginType.TYPE_SMART_ID.getLoginTypeId(), R.layout.view_auth_smart_id);
                }
                if (intValue == LoginType.TYPE_EPARAKST.getLoginTypeId()) {
                    TabLayout tabLayout4 = this.binding.tabLayout;
                    Intrinsics.checkNotNullExpressionValue(tabLayout4, "tabLayout");
                    insertTab(tabLayout4, LoginType.TYPE_EPARAKST.getLoginTypeId(), R.layout.view_auth_eparaksts);
                }
            }
        }
    }

    private final void insertTab(TabLayout tabLayout, int i, int i2) {
        tabLayout.addTab(tabLayout.newTab().setId(i).setCustomView(i2));
    }
}
