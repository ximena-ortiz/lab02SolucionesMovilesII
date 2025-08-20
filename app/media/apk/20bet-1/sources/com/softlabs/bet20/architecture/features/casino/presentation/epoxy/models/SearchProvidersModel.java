package com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import coil.size.Scale;
import coil.transform.CircleCropTransformation;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.DebounceEditText;
import com.softlabs.bet20.architecture.core.view.utils.ImageViewUtils;
import com.softlabs.bet20.architecture.features.accountVerification.presentation.AccountVerificationFragmentKt;
import com.softlabs.bet20.databinding.ItemCasinoSearchProvidersBinding;
import com.softlabs.network.model.response.casino.CasinoProvider;
import io.sentry.Session;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;
/* compiled from: SearchProvidersModel.kt */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u0006\u0010\u001c\u001a\u00020\u001dJ\b\u0010\u001e\u001a\u00020\u001dH\u0002J½\u0001\u0010\u001f\u001a\u00020\u001d2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001d0!2\u0010\b\u0002\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010!2\u0010\b\u0002\u0010#\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010!2\u0016\b\u0002\u0010$\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u001d\u0018\u00010%2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(2%\b\u0002\u0010)\u001a\u001f\u0012\u0013\u0012\u00110*¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(-\u0012\u0004\u0012\u00020\u001d\u0018\u00010%2\u0016\b\u0002\u0010.\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u001d\u0018\u00010%2\b\b\u0002\u0010/\u001a\u0002002\u0016\b\u0002\u00101\u001a\u0010\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\u001d\u0018\u00010%J\u0006\u00102\u001a\u00020\u001dJ0\u00103\u001a\u00020\u001d2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001d0!2\u0006\u0010'\u001a\u00020(2\u0010\b\u0002\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010!H\u0002J\u0010\u00104\u001a\u00020\u001d2\u0006\u00105\u001a\u000200H\u0016J2\u00106\u001a\u00020\u001d2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001d0!2\b\u0010'\u001a\u0004\u0018\u00010(2\u0010\b\u0002\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010!H\u0002J\u0006\u00107\u001a\u00020\u001dJ\u0016\u00108\u001a\u00020\u001d2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001d0!H\u0002R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0014\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u00069"}, d2 = {"Lcom/softlabs/bet20/architecture/features/casino/presentation/epoxy/models/SearchProvidersModel;", "Landroid/widget/FrameLayout;", "Lorg/koin/core/component/KoinComponent;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/softlabs/bet20/databinding/ItemCasinoSearchProvidersBinding;", "imageViewUtils", "Lcom/softlabs/bet20/architecture/core/view/utils/ImageViewUtils;", "getImageViewUtils", "()Lcom/softlabs/bet20/architecture/core/view/utils/ImageViewUtils;", "imageViewUtils$delegate", "Lkotlin/Lazy;", FirebaseAnalytics.Event.SEARCH, "Lcom/softlabs/bet20/architecture/core/view/customViews/DebounceEditText;", "getSearch", "()Lcom/softlabs/bet20/architecture/core/view/customViews/DebounceEditText;", "searchCross", "Landroid/widget/ImageView;", "getSearchCross", "()Landroid/widget/ImageView;", "endLoading", "", "hideProvider", Session.JsonKeys.INIT, "onProvidersClick", "Lkotlin/Function0;", "onCancelProviderClick", "onCancelSearchClick", "onSearchDone", "Lkotlin/Function1;", "", "provider", "Lcom/softlabs/network/model/response/casino/CasinoProvider;", "onRequestFocus", "Landroid/view/View;", "Lkotlin/ParameterName;", "name", "view", "onTextChanged", "searchDisabled", "", "fastBetShow", "onError", "selectProvider", "setEnabled", "value", "showProviderSection", "startLoading", "unSelectProvider", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SearchProvidersModel extends FrameLayout implements KoinComponent {
    public static final int $stable = 8;
    private final ItemCasinoSearchProvidersBinding binding;
    private final Lazy imageViewUtils$delegate;

    @Override // org.koin.core.component.KoinComponent
    public Koin getKoin() {
        return KoinComponent.DefaultImpls.getKoin(this);
    }

    private final ImageViewUtils getImageViewUtils() {
        return (ImageViewUtils) this.imageViewUtils$delegate.getValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SearchProvidersModel(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SearchProvidersModel(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchProvidersModel(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ItemCasinoSearchProvidersBinding inflate = ItemCasinoSearchProvidersBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        final SearchProvidersModel searchProvidersModel = this;
        this.imageViewUtils$delegate = LazyKt.lazy(KoinPlatformTools.INSTANCE.defaultLazyMode(), (Function0) new Function0<ImageViewUtils>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.SearchProvidersModel$special$$inlined$inject$default$1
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
    }

    public final void init(final Function0<Unit> onProvidersClick, final Function0<Unit> function0, final Function0<Unit> function02, final Function1<? super String, Unit> function1, final CasinoProvider casinoProvider, final Function1<? super View, Unit> function12, final Function1<? super String, Unit> function13, final boolean z, final Function1<? super Boolean, Unit> function14) {
        Intrinsics.checkNotNullParameter(onProvidersClick, "onProvidersClick");
        this.binding.searchHolder.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.SearchProvidersModel$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchProvidersModel.init$lambda$0(Function1.this, function12, this, z, view);
            }
        });
        if (z) {
            this.binding.search.setFocusable(false);
            this.binding.search.setClickable(false);
            this.binding.search.setKeyListener(null);
            this.binding.search.setMovementMethod(null);
        } else {
            this.binding.search.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.SearchProvidersModel$$ExternalSyntheticLambda1
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    boolean init$lambda$1;
                    init$lambda$1 = SearchProvidersModel.init$lambda$1(SearchProvidersModel.this, function1, function14, onProvidersClick, casinoProvider, function0, textView, i, keyEvent);
                    return init$lambda$1;
                }
            });
            this.binding.search.setListener(new DebounceEditText.OnImeBackListener() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.SearchProvidersModel$init$3
                @Override // com.softlabs.bet20.architecture.core.view.customViews.DebounceEditText.OnImeBackListener
                public void onImeBack(DebounceEditText editText) {
                    Intrinsics.checkNotNullParameter(editText, "editText");
                    SearchProvidersModel.this.getSearch().clearFocus();
                    Function1<Boolean, Unit> function15 = function14;
                    if (function15 != null) {
                        function15.invoke(true);
                    }
                }
            });
            this.binding.search.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.SearchProvidersModel$$ExternalSyntheticLambda2
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z2) {
                    SearchProvidersModel.init$lambda$2(SearchProvidersModel.this, function14, function12, view, z2);
                }
            });
            DebounceEditText search = this.binding.search;
            Intrinsics.checkNotNullExpressionValue(search, "search");
            search.addTextChangedListener(new TextWatcher() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.SearchProvidersModel$init$$inlined$doOnTextChanged$1
                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable editable) {
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                /* JADX WARN: Code restructure failed: missing block: B:10:0x002a, code lost:
                    if ((r2.length() > 0) == true) goto L9;
                 */
                @Override // android.text.TextWatcher
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void onTextChanged(java.lang.CharSequence r2, int r3, int r4, int r5) {
                    /*
                        r1 = this;
                        com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.SearchProvidersModel r3 = com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.SearchProvidersModel.this
                        com.softlabs.bet20.databinding.ItemCasinoSearchProvidersBinding r3 = com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.SearchProvidersModel.access$getBinding$p(r3)
                        com.softlabs.bet20.architecture.core.view.customViews.DebounceEditText r3 = r3.search
                        boolean r3 = r3.hasFocus()
                        if (r3 == 0) goto L41
                        com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.SearchProvidersModel r3 = com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.SearchProvidersModel.this
                        com.softlabs.bet20.databinding.ItemCasinoSearchProvidersBinding r3 = com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.SearchProvidersModel.access$getBinding$p(r3)
                        android.widget.ImageView r3 = r3.searchCross
                        java.lang.String r4 = "searchCross"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
                        android.view.View r3 = (android.view.View) r3
                        r4 = 0
                        if (r2 == 0) goto L2d
                        int r5 = r2.length()
                        r0 = 1
                        if (r5 <= 0) goto L29
                        r5 = r0
                        goto L2a
                    L29:
                        r5 = r4
                    L2a:
                        if (r5 != r0) goto L2d
                        goto L2e
                    L2d:
                        r0 = r4
                    L2e:
                        if (r0 == 0) goto L31
                        goto L33
                    L31:
                        r4 = 8
                    L33:
                        r3.setVisibility(r4)
                        kotlin.jvm.functions.Function1 r3 = r2
                        if (r3 == 0) goto L41
                        java.lang.String r2 = java.lang.String.valueOf(r2)
                        r3.invoke(r2)
                    L41:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.SearchProvidersModel$init$$inlined$doOnTextChanged$1.onTextChanged(java.lang.CharSequence, int, int, int):void");
                }
            });
            this.binding.searchCross.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.SearchProvidersModel$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SearchProvidersModel.init$lambda$4(SearchProvidersModel.this, function02, onProvidersClick, casinoProvider, function0, view);
                }
            });
        }
        if (casinoProvider == null) {
            unSelectProvider(onProvidersClick);
        } else {
            selectProvider(onProvidersClick, casinoProvider, function0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$0(Function1 function1, Function1 function12, SearchProvidersModel this$0, boolean z, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (function1 != null) {
            function1.invoke(false);
        }
        if (function12 != null) {
            DebounceEditText search = this$0.binding.search;
            Intrinsics.checkNotNullExpressionValue(search, "search");
            function12.invoke(search);
        }
        if (z) {
            return;
        }
        this$0.binding.search.requestFocus();
        this$0.hideProvider();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean init$lambda$1(SearchProvidersModel this$0, Function1 function1, Function1 function12, Function0 onProvidersClick, CasinoProvider casinoProvider, Function0 function0, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(onProvidersClick, "$onProvidersClick");
        if (i == 6) {
            String valueOf = String.valueOf(this$0.binding.search.getText());
            if (function1 != null) {
                function1.invoke(valueOf);
            }
            this$0.binding.search.clearFocus();
            if (function12 != null) {
                function12.invoke(true);
            }
            this$0.binding.space.requestFocus();
            this$0.showProviderSection(onProvidersClick, casinoProvider, function0);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$2(SearchProvidersModel this$0, Function1 function1, Function1 function12, View view, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (view.hasFocus()) {
            this$0.hideProvider();
            if (function1 != null) {
                function1.invoke(false);
            }
            if (function12 != null) {
                DebounceEditText search = this$0.binding.search;
                Intrinsics.checkNotNullExpressionValue(search, "search");
                function12.invoke(search);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$4(SearchProvidersModel this$0, Function0 function0, Function0 onProvidersClick, CasinoProvider casinoProvider, Function0 function02, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(onProvidersClick, "$onProvidersClick");
        ImageView searchCross = this$0.binding.searchCross;
        Intrinsics.checkNotNullExpressionValue(searchCross, "searchCross");
        searchCross.setVisibility(8);
        if (function0 != null) {
            function0.invoke();
        }
        this$0.binding.search.clearFocus();
        this$0.binding.space.requestFocus();
        this$0.showProviderSection(onProvidersClick, casinoProvider, function02);
        this$0.binding.search.setText("");
    }

    public final DebounceEditText getSearch() {
        DebounceEditText search = this.binding.search;
        Intrinsics.checkNotNullExpressionValue(search, "search");
        return search;
    }

    public final ImageView getSearchCross() {
        ImageView searchCross = this.binding.searchCross;
        Intrinsics.checkNotNullExpressionValue(searchCross, "searchCross");
        return searchCross;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void showProviderSection$default(SearchProvidersModel searchProvidersModel, Function0 function0, CasinoProvider casinoProvider, Function0 function02, int i, Object obj) {
        if ((i & 4) != 0) {
            function02 = null;
        }
        searchProvidersModel.showProviderSection(function0, casinoProvider, function02);
    }

    private final void showProviderSection(Function0<Unit> function0, CasinoProvider casinoProvider, Function0<Unit> function02) {
        if (casinoProvider == null) {
            unSelectProvider(function0);
        } else {
            selectProvider(function0, casinoProvider, function02);
        }
        ConstraintLayout searchHolder = this.binding.searchHolder;
        Intrinsics.checkNotNullExpressionValue(searchHolder, "searchHolder");
        ConstraintLayout constraintLayout = searchHolder;
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        if (layoutParams != null) {
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            layoutParams2.setMarginEnd(AccountVerificationFragmentKt.getPx(8));
            constraintLayout.setLayoutParams(layoutParams2);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        this.binding.searchHolder.setEnabled(z);
        this.binding.providers.setEnabled(z);
        this.binding.search.setEnabled(z);
        this.binding.providerSelected.setEnabled(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void selectProvider$default(SearchProvidersModel searchProvidersModel, Function0 function0, CasinoProvider casinoProvider, Function0 function02, int i, Object obj) {
        if ((i & 4) != 0) {
            function02 = null;
        }
        searchProvidersModel.selectProvider(function0, casinoProvider, function02);
    }

    private final void selectProvider(final Function0<Unit> function0, CasinoProvider casinoProvider, final Function0<Unit> function02) {
        LinearLayout providers = this.binding.providers;
        Intrinsics.checkNotNullExpressionValue(providers, "providers");
        providers.setVisibility(8);
        ConstraintLayout providerSelected = this.binding.providerSelected;
        Intrinsics.checkNotNullExpressionValue(providerSelected, "providerSelected");
        providerSelected.setVisibility(0);
        this.binding.providerCross.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.SearchProvidersModel$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchProvidersModel.selectProvider$lambda$6(SearchProvidersModel.this, function0, function02, view);
            }
        });
        this.binding.providerSelected.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.SearchProvidersModel$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchProvidersModel.selectProvider$lambda$7(Function0.this, view);
            }
        });
        this.binding.providerName.setText(casinoProvider.getTitle());
        ImageViewUtils imageViewUtils = getImageViewUtils();
        String logoUrl = casinoProvider.getLogoUrl();
        ImageView image = this.binding.image;
        Intrinsics.checkNotNullExpressionValue(image, "image");
        Integer valueOf = Integer.valueOf((int) R.drawable.ic_dices_provider);
        imageViewUtils.loadPngOrSvgImage(logoUrl, image, (r23 & 4) != 0 ? null : new CircleCropTransformation(), (r23 & 8) != 0 ? null : null, (r23 & 16) != 0 ? null : null, (r23 & 32) != 0 ? null : valueOf, (r23 & 64) != 0 ? null : valueOf, (r23 & 128) != 0 ? null : null, (r23 & 256) != 0 ? Scale.FILL : Scale.FIT);
        ConstraintLayout searchHolder = this.binding.searchHolder;
        Intrinsics.checkNotNullExpressionValue(searchHolder, "searchHolder");
        ConstraintLayout constraintLayout = searchHolder;
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        if (layoutParams != null) {
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            layoutParams2.endToStart = this.binding.space.getId();
            constraintLayout.setLayoutParams(layoutParams2);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void selectProvider$lambda$6(SearchProvidersModel this$0, Function0 onProvidersClick, Function0 function0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(onProvidersClick, "$onProvidersClick");
        this$0.unSelectProvider(onProvidersClick);
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void selectProvider$lambda$7(Function0 onProvidersClick, View view) {
        Intrinsics.checkNotNullParameter(onProvidersClick, "$onProvidersClick");
        onProvidersClick.invoke();
    }

    private final void unSelectProvider(final Function0<Unit> function0) {
        LinearLayout providers = this.binding.providers;
        Intrinsics.checkNotNullExpressionValue(providers, "providers");
        providers.setVisibility(0);
        ConstraintLayout providerSelected = this.binding.providerSelected;
        Intrinsics.checkNotNullExpressionValue(providerSelected, "providerSelected");
        providerSelected.setVisibility(8);
        this.binding.providers.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.SearchProvidersModel$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchProvidersModel.unSelectProvider$lambda$9(Function0.this, view);
            }
        });
        ConstraintLayout searchHolder = this.binding.searchHolder;
        Intrinsics.checkNotNullExpressionValue(searchHolder, "searchHolder");
        ConstraintLayout constraintLayout = searchHolder;
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        if (layoutParams != null) {
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            layoutParams2.endToStart = this.binding.providers.getId();
            constraintLayout.setLayoutParams(layoutParams2);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void unSelectProvider$lambda$9(Function0 onProvidersClick, View view) {
        Intrinsics.checkNotNullParameter(onProvidersClick, "$onProvidersClick");
        onProvidersClick.invoke();
    }

    private final void hideProvider() {
        ConstraintLayout providerSelected = this.binding.providerSelected;
        Intrinsics.checkNotNullExpressionValue(providerSelected, "providerSelected");
        providerSelected.setVisibility(8);
        LinearLayout providers = this.binding.providers;
        Intrinsics.checkNotNullExpressionValue(providers, "providers");
        providers.setVisibility(8);
        ConstraintLayout searchHolder = this.binding.searchHolder;
        Intrinsics.checkNotNullExpressionValue(searchHolder, "searchHolder");
        ConstraintLayout constraintLayout = searchHolder;
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        ConstraintLayout.LayoutParams layoutParams3 = layoutParams2;
        layoutParams3.setMarginEnd(AccountVerificationFragmentKt.getPx(0));
        layoutParams3.endToStart = this.binding.providers.getId();
        constraintLayout.setLayoutParams(layoutParams2);
    }

    public final void startLoading() {
        ConstraintLayout mainHolder = this.binding.mainHolder;
        Intrinsics.checkNotNullExpressionValue(mainHolder, "mainHolder");
        mainHolder.setVisibility(8);
        ConstraintLayout loadersHolder = this.binding.loadersHolder;
        Intrinsics.checkNotNullExpressionValue(loadersHolder, "loadersHolder");
        loadersHolder.setVisibility(0);
        this.binding.loaderView1.playAnimation();
        this.binding.loaderView2.playAnimation();
    }

    public final void endLoading() {
        this.binding.loaderView1.cancelAnimation();
        this.binding.loaderView2.cancelAnimation();
        ConstraintLayout mainHolder = this.binding.mainHolder;
        Intrinsics.checkNotNullExpressionValue(mainHolder, "mainHolder");
        mainHolder.setVisibility(0);
        ConstraintLayout loadersHolder = this.binding.loadersHolder;
        Intrinsics.checkNotNullExpressionValue(loadersHolder, "loadersHolder");
        loadersHolder.setVisibility(8);
    }

    public final void onError() {
        endLoading();
        ConstraintLayout mainHolder = this.binding.mainHolder;
        Intrinsics.checkNotNullExpressionValue(mainHolder, "mainHolder");
        mainHolder.setVisibility(8);
    }
}
