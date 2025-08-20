package com.softlabs.bet20.architecture.features.fullEventActionBar.presentation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import coil.size.Scale;
import com.google.android.material.imageview.ShapeableImageView;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.base.BaseActivity;
import com.softlabs.bet20.architecture.core.common.utlis.MetricsUtilsKt;
import com.softlabs.bet20.architecture.core.network.NetworkManager;
import com.softlabs.bet20.architecture.core.view.utils.ImageViewUtils;
import com.softlabs.bet20.architecture.core.view.utils.TouchyWebView;
import com.softlabs.bet20.architecture.core.view.utils.WebViewFeatures;
import com.softlabs.bet20.architecture.features.environmentControl.EnvironmentControl;
import com.softlabs.bet20.architecture.features.fullEvent.data.FullEventResult;
import com.softlabs.bet20.architecture.features.fullEvent.presentation.GeneralFields;
import com.softlabs.bet20.databinding.ViewEventStatBinding;
import io.sentry.Session;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;
/* compiled from: EventStatView.kt */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\b\u0010\u001d\u001a\u00020\u001eH\u0002J\u000e\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020!J\u0012\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010#H\u0002J\u0016\u0010%\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020#J\u0010\u0010'\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020\u0015H\u0002J\u0010\u0010)\u001a\u00020\u001e2\b\u0010*\u001a\u0004\u0018\u00010+J\u0010\u0010,\u001a\u00020\u001e2\u0006\u0010-\u001a\u00020#H\u0002R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullEventActionBar/presentation/EventStatView;", "Landroid/widget/FrameLayout;", "Lorg/koin/core/component/KoinComponent;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/softlabs/bet20/databinding/ViewEventStatBinding;", "imageViewUtils", "Lcom/softlabs/bet20/architecture/core/view/utils/ImageViewUtils;", "getImageViewUtils", "()Lcom/softlabs/bet20/architecture/core/view/utils/ImageViewUtils;", "imageViewUtils$delegate", "Lkotlin/Lazy;", "isWebViewLoaded", "", "()Z", "setWebViewLoaded", "(Z)V", "parent", "Lcom/softlabs/bet20/architecture/core/common/base/BaseActivity;", "webView", "Lcom/softlabs/bet20/architecture/core/view/utils/TouchyWebView;", "addWebViewToLayout", "", "changePlaceholderByNetworkState", "networkState", "Lcom/softlabs/bet20/architecture/core/network/NetworkManager$NetworkState;", "generateUrl", "", "vendorEventId", "launch", "liveMatchTracker", "setNoInternetStub", "isNetworkDisabled", "setupInfoData", "data", "Lcom/softlabs/bet20/architecture/features/fullEventActionBar/presentation/EventInfoPresentationModel;", "showWebView", "url", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class EventStatView extends FrameLayout implements KoinComponent {
    public static final int $stable = 8;
    private final ViewEventStatBinding binding;
    private final Lazy imageViewUtils$delegate;
    private boolean isWebViewLoaded;
    private final BaseActivity parent;
    private TouchyWebView webView;

    /* compiled from: EventStatView.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NetworkManager.NetworkState.values().length];
            try {
                iArr[NetworkManager.NetworkState.ACTIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NetworkManager.NetworkState.DEACTIVATED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // org.koin.core.component.KoinComponent
    public Koin getKoin() {
        return KoinComponent.DefaultImpls.getKoin(this);
    }

    public final boolean isWebViewLoaded() {
        return this.isWebViewLoaded;
    }

    public final void setWebViewLoaded(boolean z) {
        this.isWebViewLoaded = z;
    }

    private final ImageViewUtils getImageViewUtils() {
        return (ImageViewUtils) this.imageViewUtils$delegate.getValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EventStatView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EventStatView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EventStatView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewEventStatBinding inflate = ViewEventStatBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        final EventStatView eventStatView = this;
        this.imageViewUtils$delegate = LazyKt.lazy(KoinPlatformTools.INSTANCE.defaultLazyMode(), (Function0) new Function0<ImageViewUtils>() { // from class: com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.EventStatView$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [com.softlabs.bet20.architecture.core.view.utils.ImageViewUtils, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ImageViewUtils invoke() {
                Scope rootScope;
                KoinComponent koinComponent = KoinComponent.this;
                Qualifier qualifier = r2;
                Function0<? extends ParametersHolder> function0 = r3;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(ImageViewUtils.class), qualifier, function0);
            }
        });
        this.parent = (BaseActivity) context;
    }

    public final void launch(String vendorEventId, String liveMatchTracker) {
        Intrinsics.checkNotNullParameter(vendorEventId, "vendorEventId");
        Intrinsics.checkNotNullParameter(liveMatchTracker, "liveMatchTracker");
        if (this.isWebViewLoaded) {
            return;
        }
        if (this.webView == null) {
            addWebViewToLayout();
        }
        if (liveMatchTracker.length() > 0) {
            showWebView(generateUrl(vendorEventId));
            this.binding.noInternetStub.setVisibility(8);
        }
    }

    private final void setNoInternetStub(boolean z) {
        if (this.webView == null) {
            addWebViewToLayout();
        }
        if (z) {
            TouchyWebView touchyWebView = this.webView;
            if (touchyWebView != null) {
                touchyWebView.setVisibility(8);
            }
            this.binding.noInternetStub.setVisibility(0);
            ImageViewUtils imageViewUtils = getImageViewUtils();
            ImageView noInternetImageView = this.binding.noInternetImageView;
            Intrinsics.checkNotNullExpressionValue(noInternetImageView, "noInternetImageView");
            imageViewUtils.loadGifIcon("file:///android_asset/html/7UIP.gif", noInternetImageView, (r16 & 4) != 0 ? null : null, (r16 & 8) != 0 ? null : null, (r16 & 16) != 0 ? null : null, (r16 & 32) != 0 ? null : null);
            return;
        }
        TouchyWebView touchyWebView2 = this.webView;
        if (touchyWebView2 != null) {
            touchyWebView2.setVisibility(0);
        }
        this.binding.noInternetStub.setVisibility(8);
    }

    private final String generateUrl(String str) {
        List split$default = str != null ? StringsKt.split$default((CharSequence) str, new String[]{":"}, false, 0, 6, (Object) null) : null;
        String str2 = split$default != null ? (String) split$default.get(split$default.size() - 1) : null;
        String mainUrl = EnvironmentControl.Companion.getMainUrl();
        return mainUrl + "widget?eventId=" + str2 + "&webView=true";
    }

    private final void showWebView(String str) {
        TouchyWebView touchyWebView = this.webView;
        if (touchyWebView != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            WebViewFeatures.INSTANCE.initHtml5(touchyWebView, context);
        }
        TouchyWebView touchyWebView2 = this.webView;
        if (touchyWebView2 != null) {
            touchyWebView2.loadUrl(str);
        }
        TouchyWebView touchyWebView3 = this.webView;
        if (touchyWebView3 != null) {
            touchyWebView3.setBackgroundColor(0);
        }
        TouchyWebView touchyWebView4 = this.webView;
        if (touchyWebView4 == null) {
            return;
        }
        touchyWebView4.setWebViewClient(new WebViewClient() { // from class: com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.EventStatView$showWebView$2
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView view, String url) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(url, "url");
                super.onPageFinished(view, url);
                EventStatView.this.setWebViewLoaded(true);
            }
        });
    }

    public final void setupInfoData(EventInfoPresentationModel eventInfoPresentationModel) {
        GeneralFields generalFields;
        FullEventResult status;
        GeneralFields generalFields2;
        FullEventResult status2;
        this.binding.team1TextView.setText(eventInfoPresentationModel != null ? eventInfoPresentationModel.getTeam1text() : null);
        this.binding.team2TextView.setText(eventInfoPresentationModel != null ? eventInfoPresentationModel.getTeam2text() : null);
        int i = 0;
        int team1Score = (eventInfoPresentationModel == null || (generalFields2 = eventInfoPresentationModel.getGeneralFields()) == null || (status2 = generalFields2.getStatus()) == null) ? 0 : status2.getTeam1Score();
        if (eventInfoPresentationModel != null && (generalFields = eventInfoPresentationModel.getGeneralFields()) != null && (status = generalFields.getStatus()) != null) {
            i = status.getTeam2Score();
        }
        this.binding.scoreTextView.setText(team1Score + ":" + i);
        ImageViewUtils imageViewUtils = getImageViewUtils();
        String team1FlagUrl = eventInfoPresentationModel != null ? eventInfoPresentationModel.getTeam1FlagUrl() : null;
        ShapeableImageView team1ImageView = this.binding.team1ImageView;
        Intrinsics.checkNotNullExpressionValue(team1ImageView, "team1ImageView");
        imageViewUtils.loadSvgIcon(team1FlagUrl, team1ImageView, (r23 & 4) != 0 ? null : null, (r23 & 8) != 0 ? null : null, (r23 & 16) != 0 ? null : null, (r23 & 32) != 0 ? null : null, (r23 & 64) != 0 ? null : null, (r23 & 128) != 0 ? null : Integer.valueOf((int) R.drawable.ic_earth), (r23 & 256) != 0 ? Scale.FILL : null);
        ImageViewUtils imageViewUtils2 = getImageViewUtils();
        String team2FlagUrl = eventInfoPresentationModel != null ? eventInfoPresentationModel.getTeam2FlagUrl() : null;
        ShapeableImageView team2ImageView = this.binding.team2ImageView;
        Intrinsics.checkNotNullExpressionValue(team2ImageView, "team2ImageView");
        imageViewUtils2.loadSvgIcon(team2FlagUrl, team2ImageView, (r23 & 4) != 0 ? null : null, (r23 & 8) != 0 ? null : null, (r23 & 16) != 0 ? null : null, (r23 & 32) != 0 ? null : null, (r23 & 64) != 0 ? null : null, (r23 & 128) != 0 ? null : Integer.valueOf((int) R.drawable.ic_earth), (r23 & 256) != 0 ? Scale.FILL : null);
    }

    public final void changePlaceholderByNetworkState(NetworkManager.NetworkState networkState) {
        Intrinsics.checkNotNullParameter(networkState, "networkState");
        int i = WhenMappings.$EnumSwitchMapping$0[networkState.ordinal()];
        if (i == 1) {
            setNoInternetStub(false);
        } else if (i != 2) {
        } else {
            setNoInternetStub(true);
        }
    }

    private final void addWebViewToLayout() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        TouchyWebView touchyWebView = new TouchyWebView(context);
        touchyWebView.setTag("MyWebView");
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, -2);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        layoutParams.matchConstraintMaxHeight = MetricsUtilsKt.dpToPx(340, context2);
        touchyWebView.setLayoutParams(layoutParams);
        this.binding.webViewLayout.addView(touchyWebView, 0);
        this.webView = (TouchyWebView) this.binding.webViewLayout.findViewWithTag("MyWebView");
    }
}
