package com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.motion.widget.Key;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.google.android.exoplayer2.ExoPlayer;
import com.skydoves.balloon.ArrowPositionRules;
import com.skydoves.balloon.Balloon;
import com.skydoves.balloon.BalloonAnimation;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.utlis.ResourceProvider;
import com.softlabs.bet20.architecture.core.view.snacks.SnackUtilKt;
import com.softlabs.bet20.architecture.core.view.utils.ImageViewUtilsKt;
import com.softlabs.bet20.architecture.core.view.utils.ListenersUtil;
import com.softlabs.bet20.architecture.features.accountVerification.domain.UserItem;
import com.softlabs.bet20.architecture.features.accountVerification.domain.VerificationStatus;
import com.softlabs.bet20.databinding.ItemDocumentBinding;
import io.sentry.Session;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.random.Random;
import kotlin.text.StringsKt;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;
/* compiled from: DocumentItem.kt */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002J\u0017\u0010\u0015\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0007¢\u0006\u0002\u0010\u0018J\u0018\u0010\u0019\u001a\u00020\u00122\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001bH\u0007J\u0012\u0010\u001c\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0007J\u0018\u0010\u001d\u001a\u00020\u00122\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001bH\u0007J\u0018\u0010\u001e\u001a\u00020\u00122\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001bH\u0007J\u0010\u0010\u001f\u001a\u00020\u00122\u0006\u0010 \u001a\u00020!H\u0007J\b\u0010\"\u001a\u00020\u0012H\u0002J\u0010\u0010#\u001a\u00020\u00122\u0006\u0010$\u001a\u00020%H\u0007J\b\u0010&\u001a\u00020\u0012H\u0002J\u0010\u0010'\u001a\u00020\u00122\u0006\u0010(\u001a\u00020)H\u0007J\u0012\u0010*\u001a\u00020\u00122\b\u0010+\u001a\u0004\u0018\u00010)H\u0007J\b\u0010,\u001a\u00020\u0012H\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000e¨\u0006-"}, d2 = {"Lcom/softlabs/bet20/architecture/features/accountVerification/presentation/epoxy/DocumentItem;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lorg/koin/core/component/KoinComponent;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "binding", "Lcom/softlabs/bet20/databinding/ItemDocumentBinding;", "resourcesProvider", "Lcom/softlabs/bet20/architecture/core/common/utlis/ResourceProvider;", "getResourcesProvider", "()Lcom/softlabs/bet20/architecture/core/common/utlis/ResourceProvider;", "resourcesProvider$delegate", "Lkotlin/Lazy;", "createBalloonSnack", "", "message", "", "isShowAnimation", "flag", "", "(Ljava/lang/Boolean;)V", "setClickDocumentItem", "action", "Lkotlin/Function0;", "setClickQuestionIcon", "setClickRefreshIcon", "setClickRemoveCircle", "setClickTrashIcon", "item", "Lcom/softlabs/bet20/architecture/features/accountVerification/domain/UserItem;", "setStartAnimation", "setStatus", "status", "Lcom/softlabs/bet20/architecture/features/accountVerification/domain/VerificationStatus;", "setStopAnimation", "setTitle", GlobalKt.ARG_TITLE, "", "setUpdateAt", GlobalKt.ARG_DATE, "setWidthWrapContent", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class DocumentItem extends ConstraintLayout implements KoinComponent {
    public static final int $stable = 8;
    private final ItemDocumentBinding binding;
    private final Lazy resourcesProvider$delegate;

    @Override // org.koin.core.component.KoinComponent
    public Koin getKoin() {
        return KoinComponent.DefaultImpls.getKoin(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DocumentItem(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        final DocumentItem documentItem = this;
        this.resourcesProvider$delegate = LazyKt.lazy(KoinPlatformTools.INSTANCE.defaultLazyMode(), (Function0) new Function0<ResourceProvider>() { // from class: com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.DocumentItem$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [com.softlabs.bet20.architecture.core.common.utlis.ResourceProvider, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ResourceProvider invoke() {
                Scope rootScope;
                KoinComponent koinComponent = KoinComponent.this;
                Qualifier qualifier = r2;
                Function0<? extends ParametersHolder> function0 = r3;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(ResourceProvider.class), qualifier, function0);
            }
        });
        ImageViewUtilsKt.inflateSelf(this, R.layout.item_document);
        ItemDocumentBinding bind = ItemDocumentBinding.bind(this);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DocumentItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        final DocumentItem documentItem = this;
        this.resourcesProvider$delegate = LazyKt.lazy(KoinPlatformTools.INSTANCE.defaultLazyMode(), (Function0) new Function0<ResourceProvider>() { // from class: com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.DocumentItem$special$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [com.softlabs.bet20.architecture.core.common.utlis.ResourceProvider, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ResourceProvider invoke() {
                Scope rootScope;
                KoinComponent koinComponent = KoinComponent.this;
                Qualifier qualifier = r2;
                Function0<? extends ParametersHolder> function0 = r3;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(ResourceProvider.class), qualifier, function0);
            }
        });
        ImageViewUtilsKt.inflateSelf(this, R.layout.item_document);
        ItemDocumentBinding bind = ItemDocumentBinding.bind(this);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
    }

    private final ResourceProvider getResourcesProvider() {
        return (ResourceProvider) this.resourcesProvider$delegate.getValue();
    }

    public final void setTitle(CharSequence title) {
        Intrinsics.checkNotNullParameter(title, "title");
        String substringBeforeLast$default = StringsKt.substringBeforeLast$default(title.toString(), ".", (String) null, 2, (Object) null);
        String substringAfterLast$default = StringsKt.substringAfterLast$default(title.toString(), ".", (String) null, 2, (Object) null);
        this.binding.titleDocument.setText(substringBeforeLast$default);
        TextView textView = this.binding.extensionFile;
        String lowerCase = substringAfterLast$default.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        textView.setText("." + lowerCase);
    }

    public final void setUpdateAt(CharSequence charSequence) {
        if (charSequence == null) {
            this.binding.updateDateView.setVisibility(8);
            return;
        }
        TextView textView = this.binding.updateDateView;
        textView.setVisibility(0);
        textView.setText(charSequence);
    }

    public final void setStatus(VerificationStatus status) {
        String string;
        Intrinsics.checkNotNullParameter(status, "status");
        setWidthWrapContent();
        if (status == VerificationStatus.ERROR) {
            setStopAnimation();
        }
        AppCompatImageView icRefreshArrow = this.binding.icRefreshArrow;
        Intrinsics.checkNotNullExpressionValue(icRefreshArrow, "icRefreshArrow");
        icRefreshArrow.setVisibility(status.getRefreshIconVisibility() ? 0 : 8);
        AppCompatImageView icTrash = this.binding.icTrash;
        Intrinsics.checkNotNullExpressionValue(icTrash, "icTrash");
        icTrash.setVisibility(status.getTrashIconVisibility() ? 0 : 8);
        AppCompatImageView icQuestionCircle = this.binding.icQuestionCircle;
        Intrinsics.checkNotNullExpressionValue(icQuestionCircle, "icQuestionCircle");
        icQuestionCircle.setVisibility(status.getQuestionIconVisibility() ? 0 : 8);
        AppCompatImageView icRemoveCircle = this.binding.icRemoveCircle;
        Intrinsics.checkNotNullExpressionValue(icRemoveCircle, "icRemoveCircle");
        icRemoveCircle.setVisibility(status.getRemoveIconVisibility() ? 0 : 8);
        View overlay = this.binding.overlay;
        Intrinsics.checkNotNullExpressionValue(overlay, "overlay");
        overlay.setVisibility(status.getOverlayVisibility() ? 0 : 8);
        this.binding.status.setTextColor(ContextCompat.getColor(getContext(), status.getStatusColor()));
        TextView textView = this.binding.status;
        if (status == VerificationStatus.LOADING) {
            string = Random.Default.nextInt(15, 89) + "%";
        } else {
            string = getResourcesProvider().getString(status.getStatusText());
        }
        textView.setText(string);
    }

    public final void setClickQuestionIcon(final String str) {
        this.binding.icQuestionCircle.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.DocumentItem$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DocumentItem.setClickQuestionIcon$lambda$1(DocumentItem.this, str, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setClickQuestionIcon$lambda$1(DocumentItem this$0, String str, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.createBalloonSnack(str);
    }

    public final void setClickRemoveCircle(final Function0<Unit> function0) {
        this.binding.icRemoveCircle.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.DocumentItem$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DocumentItem.setClickRemoveCircle$lambda$2(Function0.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setClickRemoveCircle$lambda$2(Function0 function0, View view) {
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void setClickTrashIcon(final UserItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.binding.icTrash.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.DocumentItem$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DocumentItem.setClickTrashIcon$lambda$3(UserItem.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setClickTrashIcon$lambda$3(UserItem item, View view) {
        Intrinsics.checkNotNullParameter(item, "$item");
        Function2<Integer, String, Unit> action = item.getAction();
        if (action != null) {
            action.invoke(item.getId(), item.getLocalId());
        }
    }

    public final void setClickRefreshIcon(final Function0<Unit> function0) {
        this.binding.icRefreshArrow.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.DocumentItem$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DocumentItem.setClickRefreshIcon$lambda$4(Function0.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setClickRefreshIcon$lambda$4(Function0 function0, View view) {
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setClickDocumentItem$lambda$5(Function0 function0, View view) {
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void setClickDocumentItem(final Function0<Unit> function0) {
        this.binding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.DocumentItem$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DocumentItem.setClickDocumentItem$lambda$5(Function0.this, view);
            }
        });
        this.binding.getRoot().setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
    }

    public final void isShowAnimation(Boolean bool) {
        if (Intrinsics.areEqual((Object) bool, (Object) true)) {
            setStartAnimation();
        } else {
            setStopAnimation();
        }
    }

    private final void createBalloonSnack(String str) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Balloon.Builder builder = new Balloon.Builder(context);
        builder.setArrowDrawableResource(R.drawable.tooltip_arrow);
        builder.setMarginRightResource(R.dimen.margin05x);
        builder.setMarginLeftResource(R.dimen.margin4x);
        builder.setMarginBottomResource(R.dimen.margin3dp);
        builder.setArrowPositionRules(ArrowPositionRules.ALIGN_ANCHOR);
        builder.setHeight(Integer.MIN_VALUE);
        builder.setBackgroundColorResource(R.color.transparent);
        builder.setLayout(R.layout.view_tooltip_acc_verification);
        builder.setBalloonAnimation(BalloonAnimation.FADE);
        builder.setLifecycleOwner(builder.getLifecycleOwner());
        Balloon build = builder.build();
        TextView textView = SnackUtilKt.getTextView(build, R.id.tooltipText);
        if (str != null) {
            textView.setText(str);
        }
        AppCompatImageView icQuestionCircle = this.binding.icQuestionCircle;
        Intrinsics.checkNotNullExpressionValue(icQuestionCircle, "icQuestionCircle");
        Balloon.showAlignTop$default(build, icQuestionCircle, 0, 0, 6, null);
    }

    private final void setStopAnimation() {
        this.binding.viewGradientHolder.setVisibility(4);
        this.binding.viewGradient.clearAnimation();
    }

    private final void setStartAnimation() {
        this.binding.viewGradientHolder.setVisibility(0);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.binding.viewGradient, Key.ROTATION, 0.0f, 360.0f);
        ofFloat.setRepeatCount(-1);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setDuration(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        ofFloat.start();
    }

    private final void setWidthWrapContent() {
        ViewGroup.LayoutParams layoutParams = this.binding.titleDocument.getLayoutParams();
        layoutParams.width = -2;
        this.binding.titleDocument.setLayoutParams(layoutParams);
    }
}
