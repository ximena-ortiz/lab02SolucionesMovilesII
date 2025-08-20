package com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import coil.size.Scale;
import coil.transform.RoundedCornersTransformation;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.messaging.Constants;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.utils.ImageViewUtils;
import com.softlabs.bet20.architecture.core.view.utils.ImageViewUtilsKt;
import com.softlabs.bet20.architecture.core.view.utils.ListenersUtil;
import com.softlabs.bet20.architecture.features.start.registration.data.models.PhoneData;
import com.softlabs.bet20.architecture.features.start.registration.presentation.ValidationsProvider;
import com.softlabs.bet20.databinding.ItemRegistrationPhoneBinding;
import com.softlabs.bet20.databinding.ViewInputFieldBinding;
import io.sentry.Session;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;
/* compiled from: PhoneSectionModel.kt */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0006\u0010\u001a\u001a\u00020\u001bJ\u0006\u0010\u001c\u001a\u00020\u001bJ\u000e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 J\u0010\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020#H\u0016J\u000e\u0010$\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020\u001bJ\u0010\u0010&\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020\u001bH\u0002J\u000e\u0010(\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020\u001bR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0011\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0010\u001a\u0004\b\u0017\u0010\u0018¨\u0006)"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/registration/presentation/epoxy/models/PhoneSectionModel;", "Landroid/widget/LinearLayout;", "Lorg/koin/core/component/KoinComponent;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "binding", "Lcom/softlabs/bet20/databinding/ItemRegistrationPhoneBinding;", "imageViewUtils", "Lcom/softlabs/bet20/architecture/core/view/utils/ImageViewUtils;", "getImageViewUtils", "()Lcom/softlabs/bet20/architecture/core/view/utils/ImageViewUtils;", "imageViewUtils$delegate", "Lkotlin/Lazy;", "phoneView", "Lcom/softlabs/bet20/databinding/ViewInputFieldBinding;", "getPhoneView", "()Lcom/softlabs/bet20/databinding/ViewInputFieldBinding;", "validationsProvider", "Lcom/softlabs/bet20/architecture/features/start/registration/presentation/ValidationsProvider;", "getValidationsProvider", "()Lcom/softlabs/bet20/architecture/features/start/registration/presentation/ValidationsProvider;", "validationsProvider$delegate", "getPhone", "", "getPrefix", "setData", "", "data", "Lcom/softlabs/bet20/architecture/features/start/registration/data/models/PhoneData;", "setEnabled", "enabled", "", "setPhoneError", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "setPhoneFlag", "flagUrl", "setSmsError", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class PhoneSectionModel extends LinearLayout implements KoinComponent {
    public static final int $stable = 8;
    private final ItemRegistrationPhoneBinding binding;
    private final Lazy imageViewUtils$delegate;
    private final Lazy validationsProvider$delegate;

    @Override // org.koin.core.component.KoinComponent
    public Koin getKoin() {
        return KoinComponent.DefaultImpls.getKoin(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhoneSectionModel(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        final PhoneSectionModel phoneSectionModel = this;
        this.validationsProvider$delegate = LazyKt.lazy(KoinPlatformTools.INSTANCE.defaultLazyMode(), (Function0) new Function0<ValidationsProvider>() { // from class: com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.PhoneSectionModel$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, com.softlabs.bet20.architecture.features.start.registration.presentation.ValidationsProvider] */
            @Override // kotlin.jvm.functions.Function0
            public final ValidationsProvider invoke() {
                Scope rootScope;
                KoinComponent koinComponent = KoinComponent.this;
                Qualifier qualifier = r2;
                Function0<? extends ParametersHolder> function0 = r3;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(ValidationsProvider.class), qualifier, function0);
            }
        });
        this.imageViewUtils$delegate = LazyKt.lazy(KoinPlatformTools.INSTANCE.defaultLazyMode(), (Function0) new Function0<ImageViewUtils>() { // from class: com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.PhoneSectionModel$special$$inlined$inject$default$2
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
        ImageViewUtilsKt.inflateSelf(this, R.layout.item_registration_phone);
        ItemRegistrationPhoneBinding bind = ItemRegistrationPhoneBinding.bind(this);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
        bind.phoneFlagHolder.setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
        bind.sendButton.setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
        TextInputEditText inputText = bind.phoneView.inputText;
        Intrinsics.checkNotNullExpressionValue(inputText, "inputText");
        inputText.addTextChangedListener(new TextWatcher() { // from class: com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.PhoneSectionModel$special$$inlined$addTextChangedListener$default$1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                ItemRegistrationPhoneBinding itemRegistrationPhoneBinding;
                ItemRegistrationPhoneBinding itemRegistrationPhoneBinding2;
                ItemRegistrationPhoneBinding itemRegistrationPhoneBinding3;
                Editable editable2 = editable;
                if (editable2 == null || editable2.length() == 0) {
                    itemRegistrationPhoneBinding3 = PhoneSectionModel.this.binding;
                    itemRegistrationPhoneBinding3.phoneView.inputLayout.setBackgroundResource(R.drawable.bg_textinputlayout_border);
                    return;
                }
                itemRegistrationPhoneBinding = PhoneSectionModel.this.binding;
                if (itemRegistrationPhoneBinding.phoneView.inputText.hasFocus()) {
                    itemRegistrationPhoneBinding2 = PhoneSectionModel.this.binding;
                    itemRegistrationPhoneBinding2.phoneView.inputLayout.setBackgroundResource(R.drawable.bg_textinputlayout_border_fill);
                }
            }
        });
        bind.phoneView.inputText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.PhoneSectionModel$$ExternalSyntheticLambda0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                PhoneSectionModel._init_$lambda$5(PhoneSectionModel.this, view, z);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhoneSectionModel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        final PhoneSectionModel phoneSectionModel = this;
        this.validationsProvider$delegate = LazyKt.lazy(KoinPlatformTools.INSTANCE.defaultLazyMode(), (Function0) new Function0<ValidationsProvider>() { // from class: com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.PhoneSectionModel$special$$inlined$inject$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, com.softlabs.bet20.architecture.features.start.registration.presentation.ValidationsProvider] */
            @Override // kotlin.jvm.functions.Function0
            public final ValidationsProvider invoke() {
                Scope rootScope;
                KoinComponent koinComponent = KoinComponent.this;
                Qualifier qualifier = r2;
                Function0<? extends ParametersHolder> function0 = r3;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(ValidationsProvider.class), qualifier, function0);
            }
        });
        this.imageViewUtils$delegate = LazyKt.lazy(KoinPlatformTools.INSTANCE.defaultLazyMode(), (Function0) new Function0<ImageViewUtils>() { // from class: com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.PhoneSectionModel$special$$inlined$inject$default$4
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
        ImageViewUtilsKt.inflateSelf(this, R.layout.item_registration_phone);
        ItemRegistrationPhoneBinding bind = ItemRegistrationPhoneBinding.bind(this);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
        bind.phoneFlagHolder.setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
        bind.sendButton.setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
        TextInputEditText inputText = bind.phoneView.inputText;
        Intrinsics.checkNotNullExpressionValue(inputText, "inputText");
        inputText.addTextChangedListener(new TextWatcher() { // from class: com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.PhoneSectionModel$special$$inlined$addTextChangedListener$default$2
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                ItemRegistrationPhoneBinding itemRegistrationPhoneBinding;
                ItemRegistrationPhoneBinding itemRegistrationPhoneBinding2;
                ItemRegistrationPhoneBinding itemRegistrationPhoneBinding3;
                Editable editable2 = editable;
                if (editable2 == null || editable2.length() == 0) {
                    itemRegistrationPhoneBinding3 = PhoneSectionModel.this.binding;
                    itemRegistrationPhoneBinding3.phoneView.inputLayout.setBackgroundResource(R.drawable.bg_textinputlayout_border);
                    return;
                }
                itemRegistrationPhoneBinding = PhoneSectionModel.this.binding;
                if (itemRegistrationPhoneBinding.phoneView.inputText.hasFocus()) {
                    itemRegistrationPhoneBinding2 = PhoneSectionModel.this.binding;
                    itemRegistrationPhoneBinding2.phoneView.inputLayout.setBackgroundResource(R.drawable.bg_textinputlayout_border_fill);
                }
            }
        });
        bind.phoneView.inputText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.PhoneSectionModel$$ExternalSyntheticLambda0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                PhoneSectionModel._init_$lambda$5(PhoneSectionModel.this, view, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ValidationsProvider getValidationsProvider() {
        return (ValidationsProvider) this.validationsProvider$delegate.getValue();
    }

    private final ImageViewUtils getImageViewUtils() {
        return (ImageViewUtils) this.imageViewUtils$delegate.getValue();
    }

    public final ViewInputFieldBinding getPhoneView() {
        ViewInputFieldBinding phoneView = this.binding.phoneView;
        Intrinsics.checkNotNullExpressionValue(phoneView, "phoneView");
        return phoneView;
    }

    public final String getPhone() {
        return String.valueOf(this.binding.phoneView.inputText.getText());
    }

    public final String getPrefix() {
        return this.binding.phoneCode.getText().toString();
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        this.binding.phoneView.inputText.setEnabled(z);
        this.binding.phoneFlagHolder.setEnabled(z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c3, code lost:
        if ((r2.length() > 0) == true) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0130  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setData(final com.softlabs.bet20.architecture.features.start.registration.data.models.PhoneData r8) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.PhoneSectionModel.setData(com.softlabs.bet20.architecture.features.start.registration.data.models.PhoneData):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setData$lambda$1(PhoneData data, View view) {
        Intrinsics.checkNotNullParameter(data, "$data");
        Function0<Unit> onPrefixClick = data.getOnPrefixClick();
        if (onPrefixClick != null) {
            onPrefixClick.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setData$lambda$2(PhoneData data, View view) {
        Intrinsics.checkNotNullParameter(data, "$data");
        Function0<Unit> onPrefixClick = data.getOnPrefixClick();
        if (onPrefixClick != null) {
            onPrefixClick.invoke();
        }
    }

    private final void setPhoneFlag(String str) {
        ImageViewUtils imageViewUtils = getImageViewUtils();
        ImageView phoneFlag = this.binding.phoneFlag;
        Intrinsics.checkNotNullExpressionValue(phoneFlag, "phoneFlag");
        Integer valueOf = Integer.valueOf((int) R.drawable.ic_earth);
        imageViewUtils.loadPngOrSvgImage(str, phoneFlag, (r23 & 4) != 0 ? null : new RoundedCornersTransformation(2.0f), (r23 & 8) != 0 ? null : null, (r23 & 16) != 0 ? null : null, (r23 & 32) != 0 ? null : valueOf, (r23 & 64) != 0 ? null : Integer.valueOf((int) R.drawable.ic_placeholder), (r23 & 128) != 0 ? null : valueOf, (r23 & 256) != 0 ? Scale.FILL : null);
    }

    public final void setPhoneError(String error) {
        Intrinsics.checkNotNullParameter(error, "error");
        TextView inputError = this.binding.phoneView.inputError;
        Intrinsics.checkNotNullExpressionValue(inputError, "inputError");
        inputError.setVisibility(0);
        this.binding.phoneView.inputError.setText(error);
        this.binding.phoneView.inputLayout.setBackgroundResource(R.drawable.bg_textinputlayout_border_error);
    }

    public final void setSmsError(String error) {
        Intrinsics.checkNotNullParameter(error, "error");
        TextView inputError = this.binding.smsView.inputError;
        Intrinsics.checkNotNullExpressionValue(inputError, "inputError");
        inputError.setVisibility(0);
        this.binding.smsView.inputError.setText(error);
        this.binding.smsView.inputLayout.setBackgroundResource(R.drawable.bg_textinputlayout_border_error);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$5(PhoneSectionModel this$0, View view, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (view.hasFocus()) {
            return;
        }
        this$0.binding.phoneView.inputLayout.setBackgroundResource(R.drawable.bg_textinputlayout_border);
    }
}
