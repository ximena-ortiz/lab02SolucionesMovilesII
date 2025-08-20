package com.softlabs.bet20.architecture.features.start.registration.presentation;

import android.content.Context;
import android.content.res.ColorStateList;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Patterns;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.messaging.Constants;
import com.softlabs.bet20.R;
import com.softlabs.bet20.databinding.ViewInputFieldBinding;
import io.sentry.Session;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: RegistrationInputFieldView.kt */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001:\u0001QB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u00105\u001a\u00020\f2\u0006\u00106\u001a\u00020\u0017H\u0002J\u0010\u00107\u001a\u00020\f2\u0006\u00106\u001a\u00020\u0017H\u0002J\u0006\u00108\u001a\u00020\u0017J\u0018\u00109\u001a\u00020/2\u0010\b\u0002\u0010-\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010.J\u0010\u0010:\u001a\u00020\f2\u0006\u00106\u001a\u00020\u0017H\u0002J\u0010\u0010;\u001a\u00020\f2\u0006\u00106\u001a\u00020\u0017H\u0002J\u0010\u0010<\u001a\u00020\f2\u0006\u00106\u001a\u00020\u0017H\u0002J\u0010\u0010=\u001a\u00020\f2\u0006\u00106\u001a\u00020\u0017H\u0002J\u0010\u0010>\u001a\u00020\f2\u0006\u00106\u001a\u00020\u0017H\u0002J\b\u0010?\u001a\u00020/H\u0002J\b\u0010@\u001a\u00020AH\u0003J\u0010\u0010,\u001a\u00020/2\u0006\u00106\u001a\u00020\u0017H\u0002J\u0010\u0010B\u001a\u00020/2\u0006\u0010\u001c\u001a\u00020CH\u0007J\u000e\u0010D\u001a\u00020/2\u0006\u0010E\u001a\u00020\u0017J\"\u0010F\u001a\u00020/2\u0006\u0010G\u001a\u00020H2\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010I\u001a\u00020\tH\u0002Jo\u0010J\u001a\u00020/2\u0006\u0010%\u001a\u00020\u00172\u0006\u00100\u001a\u00020\t2\u0006\u0010K\u001a\u00020\u00172\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010,\u001a\u00020\f2\n\b\u0002\u0010L\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010+\u001a\u00020\f2\b\b\u0002\u0010*\u001a\u00020\f¢\u0006\u0002\u0010MJ\u0018\u0010N\u001a\u00020/2\u0006\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010O\u001a\u00020\fJ\u000e\u0010P\u001a\u00020\f2\u0006\u00100\u001a\u00020\tR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0018\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0012\u0010\"\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010#R\u000e\u0010$\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010%\u001a\u00020\u0017X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u000e\u0010*\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010-\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010.X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u00100\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104¨\u0006R"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/registration/presentation/RegistrationInputFieldView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "allowSpecialCharacters", "", "allowValidation", "getAllowValidation", "()Z", "setAllowValidation", "(Z)V", "binding", "Lcom/softlabs/bet20/databinding/ViewInputFieldBinding;", "getBinding", "()Lcom/softlabs/bet20/databinding/ViewInputFieldBinding;", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "inputText", "Lcom/google/android/material/textfield/TextInputEditText;", "getInputText", "()Lcom/google/android/material/textfield/TextInputEditText;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/softlabs/bet20/architecture/features/start/registration/presentation/RegistrationInputFieldView$OnFieldChangeListener;", "getListener", "()Lcom/softlabs/bet20/architecture/features/start/registration/presentation/RegistrationInputFieldView$OnFieldChangeListener;", "setListener", "(Lcom/softlabs/bet20/architecture/features/start/registration/presentation/RegistrationInputFieldView$OnFieldChangeListener;)V", "maxLength", "Ljava/lang/Integer;", "minLength", "name", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "onlyLettersForbidden", "onlyNumbersForbidden", "saveInput", "scrollAction", "Lkotlin/Function0;", "", "step", "getStep", "()I", "setStep", "(I)V", "charactersValid", "input", "emailValid", "getText", "initializeScrollingFeature", "maxLengthValid", "minLengthValid", "notEmptyValid", "notOnlyLettersValid", "notOnlyNumbersValid", "onNoError", "onTouch", "Landroid/view/View$OnTouchListener;", "setClickListener", "Landroid/view/View$OnClickListener;", "setText", "text", "setTextInputLayoutHintColor", "textInputLayout", "Lcom/google/android/material/textfield/TextInputLayout;", "colorIdRes", "setUp", "hint", "inputType", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/Integer;ZLjava/lang/Integer;Ljava/lang/Integer;ZZZ)V", "showError", "allowScroll", "validate", "OnFieldChangeListener", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class RegistrationInputFieldView extends LinearLayout {
    public static final int $stable = 8;
    private boolean allowSpecialCharacters;
    private boolean allowValidation;
    private final ViewInputFieldBinding binding;
    private String error;
    private OnFieldChangeListener listener;
    private Integer maxLength;
    private int minLength;
    public String name;
    private boolean onlyLettersForbidden;
    private boolean onlyNumbersForbidden;
    private boolean saveInput;
    private Function0<Unit> scrollAction;
    private int step;

    /* compiled from: RegistrationInputFieldView.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/registration/presentation/RegistrationInputFieldView$OnFieldChangeListener;", "", "onChange", "", "key", "", "value", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public interface OnFieldChangeListener {
        void onChange(String str, String str2);
    }

    public final ViewInputFieldBinding getBinding() {
        return this.binding;
    }

    public final OnFieldChangeListener getListener() {
        return this.listener;
    }

    public final void setListener(OnFieldChangeListener onFieldChangeListener) {
        this.listener = onFieldChangeListener;
    }

    public final String getName() {
        String str = this.name;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("name");
        return null;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final boolean getAllowValidation() {
        return this.allowValidation;
    }

    public final void setAllowValidation(boolean z) {
        this.allowValidation = z;
    }

    public final int getStep() {
        return this.step;
    }

    public final void setStep(int i) {
        this.step = i;
    }

    public final TextInputEditText getInputText() {
        TextInputEditText inputText = this.binding.inputText;
        Intrinsics.checkNotNullExpressionValue(inputText, "inputText");
        return inputText;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RegistrationInputFieldView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RegistrationInputFieldView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RegistrationInputFieldView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewInputFieldBinding inflate = ViewInputFieldBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        this.step = 1;
        this.error = "";
    }

    public final void setClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.binding.inputText.setOnTouchListener(onTouch());
        this.binding.inputText.setOnClickListener(listener);
        this.binding.inputText.setFocusable(false);
        this.binding.inputText.setLongClickable(false);
    }

    public final void setUp(String name, int i, String hint, Integer num, boolean z, Integer num2, Integer num3, boolean z2, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(hint, "hint");
        setName(name);
        this.step = i;
        this.allowSpecialCharacters = z2;
        this.onlyNumbersForbidden = z3;
        this.onlyLettersForbidden = z4;
        this.saveInput = z;
        this.maxLength = num;
        this.binding.inputLayout.setHint(hint);
        if (num2 != null) {
            this.binding.inputText.setInputType(num2.intValue());
        }
        if (num3 != null) {
            this.minLength = num3.intValue();
        }
        TextInputEditText inputText = this.binding.inputText;
        Intrinsics.checkNotNullExpressionValue(inputText, "inputText");
        inputText.addTextChangedListener(new TextWatcher() { // from class: com.softlabs.bet20.architecture.features.start.registration.presentation.RegistrationInputFieldView$setUp$$inlined$doOnTextChanged$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                boolean maxLengthValid;
                String str;
                boolean charactersValid;
                RegistrationInputFieldView.this.saveInput(String.valueOf(charSequence));
                maxLengthValid = RegistrationInputFieldView.this.maxLengthValid(String.valueOf(charSequence));
                if (maxLengthValid) {
                    charactersValid = RegistrationInputFieldView.this.charactersValid(String.valueOf(charSequence));
                    if (charactersValid) {
                        RegistrationInputFieldView.this.onNoError();
                        return;
                    }
                }
                RegistrationInputFieldView registrationInputFieldView = RegistrationInputFieldView.this;
                str = registrationInputFieldView.error;
                registrationInputFieldView.showError(str, false);
            }
        });
        this.binding.inputText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.softlabs.bet20.architecture.features.start.registration.presentation.RegistrationInputFieldView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z5) {
                RegistrationInputFieldView.setUp$lambda$1(RegistrationInputFieldView.this, view, z5);
            }
        });
        this.binding.inputText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.softlabs.bet20.architecture.features.start.registration.presentation.RegistrationInputFieldView$$ExternalSyntheticLambda2
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                boolean up$lambda$2;
                up$lambda$2 = RegistrationInputFieldView.setUp$lambda$2(RegistrationInputFieldView.this, textView, i2, keyEvent);
                return up$lambda$2;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUp$lambda$1(RegistrationInputFieldView this$0, View view, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (view.hasFocus()) {
            return;
        }
        String valueOf = String.valueOf(this$0.binding.inputText.getText());
        if (!this$0.minLengthValid(valueOf) || !this$0.notOnlyNumbersValid(valueOf) || !this$0.notOnlyLettersValid(valueOf) || !this$0.charactersValid(valueOf)) {
            this$0.showError(this$0.error, false);
        } else {
            this$0.onNoError();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setUp$lambda$2(RegistrationInputFieldView this$0, TextView textView, int i, KeyEvent keyEvent) {
        Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (i != 5 || (function0 = this$0.scrollAction) == null) {
            return false;
        }
        function0.invoke();
        return false;
    }

    public final boolean validate(int i) {
        if (this.step == i && this.allowValidation) {
            String valueOf = String.valueOf(this.binding.inputText.getText());
            if (!notEmptyValid(valueOf) || !minLengthValid(valueOf) || !emailValid(valueOf) || !charactersValid(valueOf) || !notOnlyNumbersValid(valueOf) || !notOnlyLettersValid(valueOf)) {
                showError$default(this, this.error, false, 2, null);
                return false;
            }
            onNoError();
            return true;
        }
        return true;
    }

    private static final void saveInput$doOnChange(RegistrationInputFieldView registrationInputFieldView, String str) {
        OnFieldChangeListener onFieldChangeListener;
        if (!registrationInputFieldView.saveInput || (onFieldChangeListener = registrationInputFieldView.listener) == null) {
            return;
        }
        onFieldChangeListener.onChange(registrationInputFieldView.getName(), str);
    }

    private static final void saveInput$changeHintColor(RegistrationInputFieldView registrationInputFieldView, int i) {
        TextInputLayout inputLayout = registrationInputFieldView.binding.inputLayout;
        Intrinsics.checkNotNullExpressionValue(inputLayout, "inputLayout");
        Context context = registrationInputFieldView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        registrationInputFieldView.setTextInputLayoutHintColor(inputLayout, context, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveInput(String str) {
        if (str.length() == 0) {
            saveInput$doOnChange(this, str);
            saveInput$changeHintColor(this, R.color.dtWhite);
        } else if (this.maxLength == null) {
            saveInput$doOnChange(this, str);
            saveInput$changeHintColor(this, R.color.dtGrayFont);
        } else {
            int length = str.length();
            Integer num = this.maxLength;
            Intrinsics.checkNotNull(num);
            if (length <= num.intValue()) {
                saveInput$doOnChange(this, str);
                saveInput$changeHintColor(this, R.color.dtGrayFont);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean maxLengthValid(String str) {
        if (this.maxLength != null) {
            int length = str.length();
            Integer num = this.maxLength;
            Intrinsics.checkNotNull(num);
            if (length > num.intValue()) {
                TextInputEditText textInputEditText = this.binding.inputText;
                String substring = str.substring(0, str.length() - 1);
                Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                textInputEditText.setText(substring);
                this.binding.inputText.setSelection(this.binding.inputText.length());
                String string = getContext().getString(R.string.maximumLength);
                Integer num2 = this.maxLength;
                this.error = string + " " + num2;
                return false;
            }
            return true;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean charactersValid(String str) {
        if (this.allowSpecialCharacters) {
            return true;
        }
        String str2 = str;
        boolean matches = Pattern.compile(ValidationsProviderKt.REGEX_ALL_LANGUAGE).matcher(str2).matches();
        boolean matches2 = Pattern.compile(ValidationsProviderKt.REGEX_ADDITIONAL_SYMBOLS).matcher(str2).matches();
        boolean matches3 = Pattern.compile(ValidationsProviderKt.REGEX_EN_ONLY).matcher(str2).matches();
        String name = getName();
        if (Intrinsics.areEqual(name, "street")) {
            if (matches) {
                if (matches3) {
                    return true;
                }
                String string = getContext().getString(R.string.mustContainEither);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                this.error = string;
            } else if (matches2) {
                return true;
            } else {
                String string2 = getContext().getString(R.string.enteringSpecialCharacters);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                this.error = string2;
            }
            return false;
        } else if (Intrinsics.areEqual(name, "postcode")) {
            if (matches3) {
                return true;
            }
            String string3 = getContext().getString(R.string.mustContainEither);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            this.error = string3;
            return false;
        } else if (matches) {
            return true;
        } else {
            String string4 = getContext().getString(R.string.mustContainEither);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            this.error = string4;
            return false;
        }
    }

    private final boolean minLengthValid(String str) {
        if (str.length() < this.minLength) {
            String string = getContext().getString(R.string.minimumLength);
            int i = this.minLength;
            this.error = string + " " + i;
            return false;
        }
        return true;
    }

    private final boolean notOnlyNumbersValid(String str) {
        if (this.onlyNumbersForbidden && Pattern.compile(ValidationsProviderKt.REGEX_NUMBERS).matcher(str).matches()) {
            String string = getContext().getString(R.string.onlyNumbersForbidden);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.error = string;
            return false;
        }
        return true;
    }

    private final boolean notOnlyLettersValid(String str) {
        if (this.onlyLettersForbidden && Pattern.compile(ValidationsProviderKt.REGEX_LETTERS).matcher(str).matches()) {
            String string = getContext().getString(R.string.onlyLettersForbidden);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.error = string;
            return false;
        }
        return true;
    }

    private final boolean notEmptyValid(String str) {
        if (str.length() == 0) {
            String string = getContext().getString(R.string.cantBeEmpty);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.error = string;
            return false;
        }
        return true;
    }

    private final boolean emailValid(String str) {
        if (!Intrinsics.areEqual(getName(), "email") || Patterns.EMAIL_ADDRESS.matcher(str).matches()) {
            return true;
        }
        String string = getContext().getString(R.string.emailNotValid);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.error = string;
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onNoError() {
        TextView inputError = this.binding.inputError;
        Intrinsics.checkNotNullExpressionValue(inputError, "inputError");
        inputError.setVisibility(8);
        this.binding.inputError.setText("");
        this.binding.inputLayout.setBackgroundResource(R.drawable.bg_textinputlayout_border);
        this.error = "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void initializeScrollingFeature$default(RegistrationInputFieldView registrationInputFieldView, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = null;
        }
        registrationInputFieldView.initializeScrollingFeature(function0);
    }

    public final void initializeScrollingFeature(Function0<Unit> function0) {
        this.scrollAction = function0;
    }

    public static /* synthetic */ void showError$default(RegistrationInputFieldView registrationInputFieldView, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        registrationInputFieldView.showError(str, z);
    }

    public final void showError(String error, boolean z) {
        Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(error, "error");
        TextView inputError = this.binding.inputError;
        Intrinsics.checkNotNullExpressionValue(inputError, "inputError");
        String str = error;
        inputError.setVisibility(str.length() > 0 ? 0 : 8);
        this.binding.inputError.setText(str);
        this.binding.inputLayout.setBackgroundResource(R.drawable.bg_textinputlayout_border_error);
        if (!z || (function0 = this.scrollAction) == null) {
            return;
        }
        function0.invoke();
    }

    public final void setText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        TextInputLayout inputLayout = this.binding.inputLayout;
        Intrinsics.checkNotNullExpressionValue(inputLayout, "inputLayout");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        setTextInputLayoutHintColor(inputLayout, context, R.color.dtGrayFont);
        this.binding.inputText.setText(text);
    }

    public final String getText() {
        return String.valueOf(this.binding.inputText.getText());
    }

    private final View.OnTouchListener onTouch() {
        return new View.OnTouchListener() { // from class: com.softlabs.bet20.architecture.features.start.registration.presentation.RegistrationInputFieldView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean onTouch$lambda$3;
                onTouch$lambda$3 = RegistrationInputFieldView.onTouch$lambda$3(RegistrationInputFieldView.this, view, motionEvent);
                return onTouch$lambda$3;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onTouch$lambda$3(RegistrationInputFieldView this$0, View view, MotionEvent event) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() == 2 || event.getAction() == 0) {
            view.setAlpha(0.7f);
            this$0.binding.inputLayout.setAlpha(0.7f);
            return false;
        } else if (event.getAction() == 3 || event.getAction() == 1) {
            view.setAlpha(1.0f);
            this$0.binding.inputLayout.setAlpha(1.0f);
            return false;
        } else {
            return false;
        }
    }

    private final void setTextInputLayoutHintColor(TextInputLayout textInputLayout, Context context, int i) {
        textInputLayout.setDefaultHintTextColor(ColorStateList.valueOf(ContextCompat.getColor(context, i)));
    }
}
