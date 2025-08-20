package com.softlabs.bet20.architecture.features.userInfo.presentation.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.messaging.Constants;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.utils.ListenersUtil;
import com.softlabs.bet20.architecture.features.start.registration.presentation.ValidationResult;
import com.softlabs.bet20.architecture.features.start.registration.presentation.ValidationsProvider;
import com.softlabs.bet20.architecture.features.userInfo.data.model.UserInfoFieldModel;
import com.softlabs.bet20.databinding.FieldUserInfoBinding;
import io.sentry.Session;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;
/* compiled from: UserInfoFieldView.kt */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001.B\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0006\u0010\u001b\u001a\u00020\u001cJ\u0006\u0010\u001d\u001a\u00020\u001eJ\u0018\u0010\u001f\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\u001c2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u000e\u0010!\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\"\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\u001eH\u0016J\u0010\u0010$\u001a\u00020\u00192\b\u0010%\u001a\u0004\u0018\u00010\u001cJ\b\u0010&\u001a\u00020\u0019H\u0002J\"\u0010'\u001a\u00020\u00192\u0006\u0010(\u001a\u00020)2\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0001\u0010*\u001a\u00020\nH\u0002J\b\u0010+\u001a\u00020\u0019H\u0002J\u000e\u0010,\u001a\u00020\u001e2\u0006\u0010-\u001a\u00020\u001cR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015¨\u0006/"}, d2 = {"Lcom/softlabs/bet20/architecture/features/userInfo/presentation/view/UserInfoFieldView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lorg/koin/core/component/KoinComponent;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/softlabs/bet20/databinding/FieldUserInfoBinding;", "data", "Lcom/softlabs/bet20/architecture/features/userInfo/data/model/UserInfoFieldModel$UsualField;", "uiState", "Lcom/softlabs/bet20/architecture/features/userInfo/presentation/view/UserInfoFieldView$UiState;", "validationsProvider", "Lcom/softlabs/bet20/architecture/features/start/registration/presentation/ValidationsProvider;", "getValidationsProvider", "()Lcom/softlabs/bet20/architecture/features/start/registration/presentation/ValidationsProvider;", "validationsProvider$delegate", "Lkotlin/Lazy;", "applyOnFocusChange", "", "applyOnTextChange", "getFieldText", "", "isVisible", "", "saveInput", "input", "setData", "setEnabled", "enabled", "setError", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "setNormalBorder", "setTextInputLayoutHintColor", "textInputLayout", "Lcom/google/android/material/textfield/TextInputLayout;", "colorIdRes", "setYellowBolder", "validateWithExistingText", "id", "UiState", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class UserInfoFieldView extends ConstraintLayout implements KoinComponent {
    public static final int $stable = 8;
    private final FieldUserInfoBinding binding;
    private UserInfoFieldModel.UsualField data;
    private UiState uiState;
    private final Lazy validationsProvider$delegate;

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean applyOnTextChange$lambda$2(TextView textView, int i, KeyEvent keyEvent) {
        return false;
    }

    @Override // org.koin.core.component.KoinComponent
    public Koin getKoin() {
        return KoinComponent.DefaultImpls.getKoin(this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UserInfoFieldView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UserInfoFieldView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserInfoFieldView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        FieldUserInfoBinding inflate = FieldUserInfoBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        final UserInfoFieldView userInfoFieldView = this;
        this.validationsProvider$delegate = LazyKt.lazy(KoinPlatformTools.INSTANCE.defaultLazyMode(), (Function0) new Function0<ValidationsProvider>() { // from class: com.softlabs.bet20.architecture.features.userInfo.presentation.view.UserInfoFieldView$special$$inlined$inject$default$1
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
        this.uiState = UiState.Usual.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ValidationsProvider getValidationsProvider() {
        return (ValidationsProvider) this.validationsProvider$delegate.getValue();
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        this.binding.inputText.setEnabled(z);
        this.binding.getRoot().setAlpha(!z ? 0.25f : 1.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0021, code lost:
        if (kotlin.jvm.internal.Intrinsics.areEqual(r0 != null ? r0.getId() : null, "currency") != false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getFieldText() {
        /*
            r3 = this;
            com.softlabs.bet20.architecture.features.userInfo.data.model.UserInfoFieldModel$UsualField r0 = r3.data
            r1 = 0
            if (r0 == 0) goto La
            java.lang.String r0 = r0.getId()
            goto Lb
        La:
            r0 = r1
        Lb:
            java.lang.String r2 = "birthday"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto L23
            com.softlabs.bet20.architecture.features.userInfo.data.model.UserInfoFieldModel$UsualField r0 = r3.data
            if (r0 == 0) goto L1b
            java.lang.String r1 = r0.getId()
        L1b:
            java.lang.String r0 = "currency"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L48
        L23:
            com.softlabs.bet20.databinding.FieldUserInfoBinding r0 = r3.binding
            android.widget.TextView r0 = r0.text
            java.lang.CharSequence r0 = r0.getText()
            java.lang.String r1 = "getText(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            int r0 = r0.length()
            if (r0 <= 0) goto L38
            r0 = 1
            goto L39
        L38:
            r0 = 0
        L39:
            if (r0 == 0) goto L48
            com.softlabs.bet20.databinding.FieldUserInfoBinding r0 = r3.binding
            android.widget.TextView r0 = r0.text
            java.lang.CharSequence r0 = r0.getText()
            java.lang.String r0 = r0.toString()
            goto L54
        L48:
            com.softlabs.bet20.databinding.FieldUserInfoBinding r0 = r3.binding
            com.google.android.material.textfield.TextInputEditText r0 = r0.inputText
            android.text.Editable r0 = r0.getText()
            java.lang.String r0 = java.lang.String.valueOf(r0)
        L54:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.userInfo.presentation.view.UserInfoFieldView.getFieldText():java.lang.String");
    }

    public final boolean isVisible() {
        UserInfoFieldModel.UsualField usualField = this.data;
        if (usualField != null) {
            return usualField.isVisible();
        }
        return false;
    }

    public final void setData(final UserInfoFieldModel.UsualField data) {
        Intrinsics.checkNotNullParameter(data, "data");
        setEnabled(data.isEnabled());
        this.data = data;
        String text = data.getText();
        boolean z = true;
        if (text == null || text.length() == 0) {
            setYellowBolder();
        }
        if (data.getInputType() != null) {
            this.binding.inputText.setInputType(data.getInputType().intValue());
        }
        if (data.getOnClick() != null) {
            this.binding.actionHolder.setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
            this.binding.actionHolder.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.userInfo.presentation.view.UserInfoFieldView$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    UserInfoFieldView.setData$lambda$0(UserInfoFieldModel.UsualField.this, view);
                }
            });
            this.binding.inputHolder.setVisibility(8);
            this.binding.actionHolder.setVisibility(0);
            String text2 = data.getText();
            if (text2 != null && text2.length() != 0) {
                z = false;
            }
            if (z) {
                this.binding.hint.setVisibility(0);
                this.binding.textHolder.setVisibility(8);
                this.binding.hint.setText(data.getHint());
                return;
            }
            this.binding.textHolder.setVisibility(0);
            this.binding.hint.setVisibility(8);
            this.binding.upperHint.setText(data.getHint());
            this.binding.text.setText(data.getText());
            this.binding.actionHolder.setBackgroundResource(R.drawable.bg_textinputlayout_border);
            setNormalBorder();
            return;
        }
        TextInputLayout textInputLayout = new TextInputLayout(getContext());
        TextInputEditText textInputEditText = new TextInputEditText(textInputLayout.getContext());
        textInputLayout.setHint(data.getHint());
        textInputEditText.setText(data.getText());
        this.binding.actionHolder.setVisibility(8);
        this.binding.inputHolder.setVisibility(0);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new UserInfoFieldView$setData$2(this, data, null), 3, null);
        applyOnTextChange(data);
        applyOnFocusChange(data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setData$lambda$0(UserInfoFieldModel.UsualField data, View view) {
        Intrinsics.checkNotNullParameter(data, "$data");
        Function1<String, Unit> onClick = data.getOnClick();
        Intrinsics.checkNotNull(onClick);
        onClick.invoke(data.getId());
    }

    private final void applyOnTextChange(final UserInfoFieldModel.UsualField usualField) {
        TextInputEditText inputText = this.binding.inputText;
        Intrinsics.checkNotNullExpressionValue(inputText, "inputText");
        inputText.addTextChangedListener(new TextWatcher() { // from class: com.softlabs.bet20.architecture.features.userInfo.presentation.view.UserInfoFieldView$applyOnTextChange$$inlined$doOnTextChanged$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            /* JADX WARN: Code restructure failed: missing block: B:30:0x00f1, code lost:
                if ((java.lang.String.valueOf(r7).length() > 0) == false) goto L33;
             */
            /* JADX WARN: Removed duplicated region for block: B:12:0x0050  */
            /* JADX WARN: Removed duplicated region for block: B:16:0x006c  */
            @Override // android.text.TextWatcher
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onTextChanged(java.lang.CharSequence r7, int r8, int r9, int r10) {
                /*
                    Method dump skipped, instructions count: 279
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.userInfo.presentation.view.UserInfoFieldView$applyOnTextChange$$inlined$doOnTextChanged$1.onTextChanged(java.lang.CharSequence, int, int, int):void");
            }
        });
        this.binding.inputText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.softlabs.bet20.architecture.features.userInfo.presentation.view.UserInfoFieldView$$ExternalSyntheticLambda0
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                boolean applyOnTextChange$lambda$2;
                applyOnTextChange$lambda$2 = UserInfoFieldView.applyOnTextChange$lambda$2(textView, i, keyEvent);
                return applyOnTextChange$lambda$2;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean validateWithExistingText(java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.userInfo.presentation.view.UserInfoFieldView.validateWithExistingText(java.lang.String):boolean");
    }

    private final void applyOnFocusChange(final UserInfoFieldModel.UsualField usualField) {
        this.binding.inputText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.softlabs.bet20.architecture.features.userInfo.presentation.view.UserInfoFieldView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                UserInfoFieldView.applyOnFocusChange$lambda$4(UserInfoFieldView.this, usualField, view, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void applyOnFocusChange$lambda$4(UserInfoFieldView this$0, UserInfoFieldModel.UsualField data, View view, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(data, "$data");
        if (!view.hasFocus()) {
            String valueOf = String.valueOf(this$0.binding.inputText.getText());
            ValidationResult minLengthValid = this$0.getValidationsProvider().minLengthValid(valueOf, data.getMinLength());
            ValidationResult notOnlyNumbersValid = this$0.getValidationsProvider().notOnlyNumbersValid(valueOf, data.getOnlyNumbersForbidden());
            ValidationResult notOnlyLettersValid = this$0.getValidationsProvider().notOnlyLettersValid(valueOf, data.getOnlyLettersForbidden());
            ValidationResult notOnlySpacesValid = this$0.getValidationsProvider().notOnlySpacesValid(valueOf);
            ValidationResult charactersValid = this$0.getValidationsProvider().charactersValid(valueOf, data.getAllowSpecialCharacters(), data.getId());
            if (minLengthValid instanceof ValidationResult.Error) {
                this$0.setError(((ValidationResult.Error) minLengthValid).getError());
                return;
            } else if (notOnlyNumbersValid instanceof ValidationResult.Error) {
                this$0.setError(((ValidationResult.Error) notOnlyNumbersValid).getError());
                return;
            } else if (notOnlyLettersValid instanceof ValidationResult.Error) {
                this$0.setError(((ValidationResult.Error) notOnlyLettersValid).getError());
                return;
            } else if (charactersValid instanceof ValidationResult.Error) {
                this$0.setError(((ValidationResult.Error) charactersValid).getError());
                return;
            } else if (notOnlySpacesValid instanceof ValidationResult.Error) {
                this$0.setError(((ValidationResult.Error) notOnlySpacesValid).getError());
                return;
            } else if (Intrinsics.areEqual(data.getId(), "email")) {
                ValidationResult emailValid = this$0.getValidationsProvider().emailValid(valueOf);
                if (emailValid instanceof ValidationResult.Error) {
                    this$0.setError(((ValidationResult.Error) emailValid).getError());
                    return;
                }
                return;
            } else {
                this$0.setNormalBorder();
                return;
            }
        }
        UiState uiState = this$0.uiState;
        if (uiState instanceof UiState.Usual) {
            this$0.setNormalBorder();
        } else if (uiState instanceof UiState.Error) {
            UiState.Error error = uiState instanceof UiState.Error ? (UiState.Error) uiState : null;
            if (error != null) {
                this$0.setError(error.getErrorString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setYellowBolder() {
        UserInfoFieldModel.UsualField usualField = this.data;
        if ((usualField != null ? usualField.getOnClick() : null) != null) {
            this.binding.actionHolder.setBackgroundResource(R.drawable.bg_textinputlayout_border_yellow);
        } else {
            this.binding.inputLayout.setBackgroundResource(R.drawable.bg_textinputlayout_border_yellow);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setNormalBorder() {
        this.uiState = UiState.Usual.INSTANCE;
        this.binding.inputError.setVisibility(8);
        this.binding.inputError.setText("");
        UserInfoFieldModel.UsualField usualField = this.data;
        if ((usualField != null ? usualField.getOnClick() : null) != null) {
            this.binding.actionHolder.setBackgroundResource(R.drawable.bg_textinputlayout_border);
        } else {
            this.binding.inputLayout.setBackgroundResource(R.drawable.bg_textinputlayout_border);
        }
    }

    public final void setError(String str) {
        this.uiState = new UiState.Error(str);
        this.binding.inputError.setVisibility(0);
        this.binding.inputError.setText(str);
        UserInfoFieldModel.UsualField usualField = this.data;
        if ((usualField != null ? usualField.getOnClick() : null) != null) {
            this.binding.actionHolder.setBackgroundResource(R.drawable.bg_textinputlayout_border_error);
        } else {
            this.binding.inputLayout.setBackgroundResource(R.drawable.bg_textinputlayout_border_error);
        }
    }

    private static final void saveInput$changeHintColor(UserInfoFieldView userInfoFieldView, int i) {
        TextInputLayout inputLayout = userInfoFieldView.binding.inputLayout;
        Intrinsics.checkNotNullExpressionValue(inputLayout, "inputLayout");
        Context context = userInfoFieldView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        userInfoFieldView.setTextInputLayoutHintColor(inputLayout, context, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveInput(String str, UserInfoFieldModel.UsualField usualField) {
        UserInfoFieldModel.UsualField usualField2 = this.data;
        if (usualField2 != null) {
            usualField2.setText(str);
        }
        if (str.length() == 0) {
            saveInput$changeHintColor(this, R.color.dtWhite);
        } else if (usualField.getMaxLength() == null) {
            saveInput$changeHintColor(this, R.color.dtGrayFont);
        } else if (str.length() <= usualField.getMaxLength().intValue()) {
            saveInput$changeHintColor(this, R.color.dtGrayFont);
        }
    }

    private final void setTextInputLayoutHintColor(TextInputLayout textInputLayout, Context context, int i) {
        textInputLayout.setDefaultHintTextColor(ColorStateList.valueOf(ContextCompat.getColor(context, i)));
    }

    /* compiled from: UserInfoFieldView.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/softlabs/bet20/architecture/features/userInfo/presentation/view/UserInfoFieldView$UiState;", "", "()V", "Error", "Usual", "Lcom/softlabs/bet20/architecture/features/userInfo/presentation/view/UserInfoFieldView$UiState$Error;", "Lcom/softlabs/bet20/architecture/features/userInfo/presentation/view/UserInfoFieldView$UiState$Usual;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static abstract class UiState {
        public static final int $stable = 0;

        public /* synthetic */ UiState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* compiled from: UserInfoFieldView.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/softlabs/bet20/architecture/features/userInfo/presentation/view/UserInfoFieldView$UiState$Error;", "Lcom/softlabs/bet20/architecture/features/userInfo/presentation/view/UserInfoFieldView$UiState;", "errorString", "", "(Ljava/lang/String;)V", "getErrorString", "()Ljava/lang/String;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes6.dex */
        public static final class Error extends UiState {
            public static final int $stable = 0;
            private final String errorString;

            public Error(String str) {
                super(null);
                this.errorString = str;
            }

            public final String getErrorString() {
                return this.errorString;
            }
        }

        private UiState() {
        }

        /* compiled from: UserInfoFieldView.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/userInfo/presentation/view/UserInfoFieldView$UiState$Usual;", "Lcom/softlabs/bet20/architecture/features/userInfo/presentation/view/UserInfoFieldView$UiState;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes6.dex */
        public static final class Usual extends UiState {
            public static final int $stable = 0;
            public static final Usual INSTANCE = new Usual();

            private Usual() {
                super(null);
            }
        }
    }
}
