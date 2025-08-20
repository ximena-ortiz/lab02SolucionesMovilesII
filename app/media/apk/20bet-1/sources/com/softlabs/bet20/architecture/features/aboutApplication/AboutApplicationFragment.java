package com.softlabs.bet20.architecture.features.aboutApplication;

import android.content.ComponentCallbacks;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Toast;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.firebase.messaging.Constants;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.base.BaseFragment;
import com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil;
import com.softlabs.bet20.architecture.core.view.customViews.ActionFieldView;
import com.softlabs.bet20.architecture.core.view.customViews.CustomActionBar;
import com.softlabs.bet20.architecture.features.environmentControl.EnvironmentControl;
import com.softlabs.bet20.architecture.features.web.presentation.WebContentType;
import com.softlabs.bet20.databinding.FragmentAboutApplicationBinding;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
/* compiled from: AboutApplicationFragment.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000b\u001a\u00020\fH\u0002J\b\u0010\r\u001a\u00020\fH\u0002J$\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u001a\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u0018\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u001c"}, d2 = {"Lcom/softlabs/bet20/architecture/features/aboutApplication/AboutApplicationFragment;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseFragment;", "()V", "binding", "Lcom/softlabs/bet20/databinding/FragmentAboutApplicationBinding;", "navigationUtil", "Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "getNavigationUtil", "()Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "navigationUtil$delegate", "Lkotlin/Lazy;", "initViews", "", "initializeActionBar", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "openWebView", Constants.ScionAnalytics.PARAM_LABEL, "", GlobalKt.ARG_TITLE, "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class AboutApplicationFragment extends BaseFragment {
    public static final int $stable = 8;
    private FragmentAboutApplicationBinding binding;
    private final Lazy navigationUtil$delegate;

    public AboutApplicationFragment() {
        final AboutApplicationFragment aboutApplicationFragment = this;
        final Function0<ParametersHolder> function0 = new Function0<ParametersHolder>() { // from class: com.softlabs.bet20.architecture.features.aboutApplication.AboutApplicationFragment$navigationUtil$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                return ParametersHolderKt.parametersOf(AboutApplicationFragment.this.requireParentFragment());
            }
        };
        this.navigationUtil$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<NavigationUtil>() { // from class: com.softlabs.bet20.architecture.features.aboutApplication.AboutApplicationFragment$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil] */
            @Override // kotlin.jvm.functions.Function0
            public final NavigationUtil invoke() {
                ComponentCallbacks componentCallbacks = aboutApplicationFragment;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(NavigationUtil.class), r2, function0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NavigationUtil getNavigationUtil() {
        return (NavigationUtil) this.navigationUtil$delegate.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentAboutApplicationBinding inflate = FragmentAboutApplicationBinding.inflate(inflater, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        LinearLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initializeActionBar();
        initViews();
    }

    private final void initializeActionBar() {
        FragmentAboutApplicationBinding fragmentAboutApplicationBinding = this.binding;
        if (fragmentAboutApplicationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentAboutApplicationBinding = null;
        }
        CustomActionBar customActionBar = fragmentAboutApplicationBinding.actionBar;
        String obj = getResources().getText(R.string.aboutUs).toString();
        int statusBarHeight = getStatusBarHeight();
        Intrinsics.checkNotNull(customActionBar);
        customActionBar.init((r17 & 1) != 0 ? false : false, obj, (r17 & 4) != 0 ? null : new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.aboutApplication.AboutApplicationFragment$initializeActionBar$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2() {
                NavigationUtil navigationUtil;
                navigationUtil = AboutApplicationFragment.this.getNavigationUtil();
                navigationUtil.popBackStack();
            }
        }, (r17 & 8) != 0 ? null : null, (r17 & 16) != 0 ? null : null, (r17 & 32) != 0 ? null : null, statusBarHeight);
    }

    private final void initViews() {
        FragmentAboutApplicationBinding fragmentAboutApplicationBinding = this.binding;
        if (fragmentAboutApplicationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentAboutApplicationBinding = null;
        }
        fragmentAboutApplicationBinding.imgLogo.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.aboutApplication.AboutApplicationFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AboutApplicationFragment.initViews$lambda$9$lambda$0(AboutApplicationFragment.this, view);
            }
        });
        ActionFieldView bettingRulesView = fragmentAboutApplicationBinding.bettingRulesView;
        Intrinsics.checkNotNullExpressionValue(bettingRulesView, "bettingRulesView");
        String string = getString(R.string.bettingRules);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        ActionFieldView.setUp$default(bettingRulesView, null, null, string, new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.aboutApplication.AboutApplicationFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AboutApplicationFragment.initViews$lambda$9$lambda$1(AboutApplicationFragment.this, view);
            }
        }, 3, null);
        ActionFieldView mainSourceView = fragmentAboutApplicationBinding.mainSourceView;
        Intrinsics.checkNotNullExpressionValue(mainSourceView, "mainSourceView");
        String string2 = getString(R.string.f65jadx_deobf_0x00001d11);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        ActionFieldView.setUp$default(mainSourceView, null, null, string2, new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.aboutApplication.AboutApplicationFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AboutApplicationFragment.initViews$lambda$9$lambda$2(AboutApplicationFragment.this, view);
            }
        }, 3, null);
        ActionFieldView termsView = fragmentAboutApplicationBinding.termsView;
        Intrinsics.checkNotNullExpressionValue(termsView, "termsView");
        String string3 = getString(R.string.terms);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        ActionFieldView.setUp$default(termsView, null, null, string3, new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.aboutApplication.AboutApplicationFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AboutApplicationFragment.initViews$lambda$9$lambda$3(AboutApplicationFragment.this, view);
            }
        }, 3, null);
        ActionFieldView refundView = fragmentAboutApplicationBinding.refundView;
        Intrinsics.checkNotNullExpressionValue(refundView, "refundView");
        refundView.setVisibility("".length() == 0 ? 0 : 8);
        ActionFieldView refundView2 = fragmentAboutApplicationBinding.refundView;
        Intrinsics.checkNotNullExpressionValue(refundView2, "refundView");
        String string4 = getString(R.string.refundPolicy);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        ActionFieldView.setUp$default(refundView2, null, null, string4, new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.aboutApplication.AboutApplicationFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AboutApplicationFragment.initViews$lambda$9$lambda$4(AboutApplicationFragment.this, view);
            }
        }, 3, null);
        ActionFieldView privacyView = fragmentAboutApplicationBinding.privacyView;
        Intrinsics.checkNotNullExpressionValue(privacyView, "privacyView");
        String string5 = getString(R.string.policyAbout);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        ActionFieldView.setUp$default(privacyView, null, null, string5, new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.aboutApplication.AboutApplicationFragment$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AboutApplicationFragment.initViews$lambda$9$lambda$5(AboutApplicationFragment.this, view);
            }
        }, 3, null);
        ActionFieldView faqView = fragmentAboutApplicationBinding.faqView;
        Intrinsics.checkNotNullExpressionValue(faqView, "faqView");
        String string6 = getString(R.string.faq);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        ActionFieldView.setUp$default(faqView, null, null, string6, new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.aboutApplication.AboutApplicationFragment$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AboutApplicationFragment.initViews$lambda$9$lambda$6(AboutApplicationFragment.this, view);
            }
        }, 3, null);
        ActionFieldView responsibleView = fragmentAboutApplicationBinding.responsibleView;
        Intrinsics.checkNotNullExpressionValue(responsibleView, "responsibleView");
        String string7 = getString(R.string.responsibleGaming);
        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
        ActionFieldView.setUp$default(responsibleView, null, null, string7, new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.aboutApplication.AboutApplicationFragment$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AboutApplicationFragment.initViews$lambda$9$lambda$7(AboutApplicationFragment.this, view);
            }
        }, 3, null);
        ActionFieldView aboutView = fragmentAboutApplicationBinding.aboutView;
        Intrinsics.checkNotNullExpressionValue(aboutView, "aboutView");
        String string8 = getString(R.string.aboutCompany);
        Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
        ActionFieldView.setUp$default(aboutView, null, null, string8, new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.aboutApplication.AboutApplicationFragment$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AboutApplicationFragment.initViews$lambda$9$lambda$8(AboutApplicationFragment.this, view);
            }
        }, 3, null);
        fragmentAboutApplicationBinding.versionNumber.setText("Version: 1.19.1.223524");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$9$lambda$0(AboutApplicationFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (EnvironmentControl.Companion.getAvailable()) {
            Toast.makeText(this$0.requireContext(), EnvironmentControl.Companion.getCurrentEnvironment().getTypeName(), 1).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$9$lambda$1(AboutApplicationFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String string = this$0.getString(R.string.bettingRules);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this$0.openWebView("betting-rules", string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$9$lambda$2(AboutApplicationFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String string = this$0.getString(R.string.f65jadx_deobf_0x00001d11);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this$0.openWebView("information-source", string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$9$lambda$3(AboutApplicationFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String string = this$0.getString(R.string.terms);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this$0.openWebView(AboutApplicationFragmentKt.TERMS_LABEL, string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$9$lambda$4(AboutApplicationFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String string = this$0.getString(R.string.refundPolicy);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this$0.openWebView("refund-policy", string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$9$lambda$5(AboutApplicationFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String string = this$0.getString(R.string.policyAbout);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this$0.openWebView(AboutApplicationFragmentKt.PRIVACY_POLICY_LABEL, string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$9$lambda$6(AboutApplicationFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String string = this$0.getString(R.string.faq);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this$0.openWebView("faq", string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$9$lambda$7(AboutApplicationFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String string = this$0.getString(R.string.responsibleGaming);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this$0.openWebView("responsible-gaming", string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$9$lambda$8(AboutApplicationFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String string = this$0.getString(R.string.aboutCompany);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this$0.openWebView("about-us", string);
    }

    private final void openWebView(String str, String str2) {
        String str3 = "mobile-app/label-page/" + str;
        if (isClickAllowed()) {
            getNavigationUtil().openWebView((r21 & 1) != 0 ? null : str3, str2, (r21 & 4) != 0 ? null : null, (r21 & 8) != 0 ? false : false, (r21 & 16) != 0 ? false : false, (r21 & 32) != 0 ? false : false, (r21 & 64) != 0 ? WebContentType.OTHER.INSTANCE : WebContentType.ABOUT.INSTANCE, (r21 & 128) != 0 ? false : false);
        }
    }
}
