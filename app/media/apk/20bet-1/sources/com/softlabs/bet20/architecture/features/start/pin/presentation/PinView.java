package com.softlabs.bet20.architecture.features.start.pin.presentation;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.biometric.BiometricManager;
import androidx.core.content.res.ResourcesCompat;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.features.start.pin.data.PinResult;
import com.softlabs.bet20.databinding.ViewPinBinding;
import io.sentry.Session;
import java.util.List;
import java.util.concurrent.CancellationException;
import javax.crypto.Cipher;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
/* compiled from: PinView.kt */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010!\u001a\u00020 H\u0002J\u0006\u0010\"\u001a\u00020\u0010J\u0010\u0010#\u001a\u00020 2\b\b\u0002\u0010$\u001a\u00020\u0010J\b\u0010%\u001a\u00020 H\u0002J\u0006\u0010&\u001a\u00020 JH\u0010'\u001a\u00020 2\u0006\u0010\u0019\u001a\u00020\u00102\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u001e2\b\b\u0002\u0010(\u001a\u00020\u00102\b\b\u0002\u0010)\u001a\u00020\u00102\u0010\b\u0002\u0010*\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010+J\u000e\u0010,\u001a\u00020 2\u0006\u0010-\u001a\u00020.J\b\u0010/\u001a\u00020 H\u0002J\u0006\u00100\u001a\u00020 J\u000e\u00101\u001a\u00020 2\u0006\u00102\u001a\u00020\u0010J\u0010\u00103\u001a\u00020 2\u0006\u00104\u001a\u00020\tH\u0002J\b\u00105\u001a\u00020 H\u0002J\b\u00106\u001a\u00020 H\u0002J\b\u00107\u001a\u00020 H\u0002J\b\u00108\u001a\u00020 H\u0002J\u0006\u00109\u001a\u00020 J\f\u0010:\u001a\u00020 *\u00020\u001cH\u0002R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 \u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/pin/presentation/PinView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "animationJob", "Lkotlinx/coroutines/Job;", "binding", "Lcom/softlabs/bet20/databinding/ViewPinBinding;", "changePinMode", "", "currentIndicator", "enteredPin", "", "incorrectInRow", "indicatorList", "", "Landroid/widget/ImageView;", "inputPin", "isCheckPin", "numbers", "", "Landroid/widget/TextView;", "onPinEntered", "Lkotlin/Function1;", "Lcom/softlabs/bet20/architecture/features/start/pin/data/PinResult;", "", "animateStep", "biometricLoginAllowed", "endAnimationJob", "asError", "fillAllDots", "hideBiometricButton", "initialize", "changePin", "biometricsEnabled", "onBiometricAuth", "Lkotlin/Function0;", "onAuthenticationSucceeded", "cipher", "Ljavax/crypto/Cipher;", "onEraseClicked", "onIncorrectForCreatePin", "onIncorrectForEnterPin", "isLastAttempt", "onNumberClicked", "number", "onPinFullyEntered", "refreshEnterIndicators", "resetPinState", "startAnimationJob", "startChangePin", "additionalPressedHandling", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class PinView extends LinearLayout {
    public static final int $stable = 8;
    private Job animationJob;
    private final ViewPinBinding binding;
    private boolean changePinMode;
    private int currentIndicator;
    private String enteredPin;
    private int incorrectInRow;
    private List<ImageView> indicatorList;
    private String inputPin;
    private boolean isCheckPin;
    private final List<TextView> numbers;
    private Function1<? super PinResult, Unit> onPinEntered;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PinView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PinView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PinView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewPinBinding inflate = ViewPinBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        this.inputPin = "";
        this.enteredPin = "";
        this.isCheckPin = true;
        this.numbers = CollectionsKt.listOf((Object[]) new TextView[]{inflate.number0, inflate.number1, inflate.number2, inflate.number3, inflate.number4, inflate.number5, inflate.number6, inflate.number7, inflate.number8, inflate.number9});
        for (final int i2 = 0; i2 < 10; i2++) {
            TextView textView = this.numbers.get(i2);
            Intrinsics.checkNotNullExpressionValue(textView, "get(...)");
            additionalPressedHandling(textView);
            this.numbers.get(i2).setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.PinView$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PinView.lambda$2$lambda$0(PinView.this, i2, view);
                }
            });
        }
        inflate.eraseButton.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.PinView$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PinView.lambda$2$lambda$1(PinView.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final void lambda$2$lambda$0(PinView this$0, int i, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onNumberClicked(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final void lambda$2$lambda$1(PinView this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onEraseClicked();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void initialize$default(PinView pinView, boolean z, Function1 function1, boolean z2, boolean z3, Function0 function0, int i, Object obj) {
        boolean z4 = (i & 4) != 0 ? false : z2;
        boolean z5 = (i & 8) != 0 ? false : z3;
        Function0<Unit> function02 = function0;
        if ((i & 16) != 0) {
            function02 = null;
        }
        pinView.initialize(z, function1, z4, z5, function02);
    }

    public final void initialize(boolean z, Function1<? super PinResult, Unit> onPinEntered, boolean z2, boolean z3, final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(onPinEntered, "onPinEntered");
        this.isCheckPin = z;
        this.onPinEntered = onPinEntered;
        this.changePinMode = z2;
        ViewPinBinding viewPinBinding = this.binding;
        if (!z) {
            viewPinBinding.header.setText(R.string.createPin);
        } else {
            viewPinBinding.header.setText(R.string.enterPin);
        }
        if (z3 && biometricLoginAllowed() && !z2 && z && function0 != null) {
            viewPinBinding.biometricButton.setVisibility(0);
            viewPinBinding.biometricButton.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.PinView$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PinView.initialize$lambda$4$lambda$3(PinView.this, function0, view);
                }
            });
            function0.invoke();
        } else {
            viewPinBinding.biometricButton.setVisibility(8);
        }
        ImageView enterIndicator1 = viewPinBinding.enterIndicator1;
        Intrinsics.checkNotNullExpressionValue(enterIndicator1, "enterIndicator1");
        ImageView enterIndicator2 = viewPinBinding.enterIndicator2;
        Intrinsics.checkNotNullExpressionValue(enterIndicator2, "enterIndicator2");
        ImageView enterIndicator3 = viewPinBinding.enterIndicator3;
        Intrinsics.checkNotNullExpressionValue(enterIndicator3, "enterIndicator3");
        ImageView enterIndicator4 = viewPinBinding.enterIndicator4;
        Intrinsics.checkNotNullExpressionValue(enterIndicator4, "enterIndicator4");
        this.indicatorList = CollectionsKt.mutableListOf(enterIndicator1, enterIndicator2, enterIndicator3, enterIndicator4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initialize$lambda$4$lambda$3(PinView this$0, Function0 function0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.inputPin.length() < 4) {
            function0.invoke();
        }
    }

    public final void hideBiometricButton() {
        ImageView biometricButton = this.binding.biometricButton;
        Intrinsics.checkNotNullExpressionValue(biometricButton, "biometricButton");
        biometricButton.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPinFullyEntered() {
        if (this.isCheckPin) {
            startAnimationJob();
            Function1<? super PinResult, Unit> function1 = this.onPinEntered;
            if (function1 != null) {
                function1.invoke(new PinResult.Check(this.inputPin));
                return;
            }
            return;
        }
        if (this.enteredPin.length() == 0) {
            this.binding.header.setText(R.string.repeatPin);
            this.enteredPin = this.inputPin;
            this.inputPin = "";
            refreshEnterIndicators();
        } else if (Intrinsics.areEqual(this.inputPin, this.enteredPin)) {
            if (!this.changePinMode) {
                startAnimationJob();
            }
            Function1<? super PinResult, Unit> function12 = this.onPinEntered;
            if (function12 != null) {
                function12.invoke(new PinResult.Create(this.inputPin));
            }
        } else {
            onIncorrectForCreatePin();
        }
    }

    public final void startChangePin() {
        endAnimationJob(false);
        this.binding.header.setText(R.string.createPin);
        this.isCheckPin = false;
        this.inputPin = "";
        refreshEnterIndicators();
    }

    private final void onNumberClicked(int i) {
        if (this.inputPin.length() < 4) {
            String str = this.inputPin;
            this.inputPin = str + i;
            refreshEnterIndicators();
            if (this.inputPin.length() == 4) {
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new PinView$onNumberClicked$1(this, null), 3, null);
            }
        }
    }

    private final void additionalPressedHandling(TextView textView) {
        textView.setOnTouchListener(new View.OnTouchListener() { // from class: com.softlabs.bet20.architecture.features.start.pin.presentation.PinView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean additionalPressedHandling$lambda$5;
                additionalPressedHandling$lambda$5 = PinView.additionalPressedHandling$lambda$5(view, motionEvent);
                return additionalPressedHandling$lambda$5;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean additionalPressedHandling$lambda$5(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            view.setBackgroundResource(R.drawable.bg_circle_pressed);
            return false;
        } else if (action == 1 || action == 3) {
            view.setBackgroundResource(R.drawable.bg_circle_gray20);
            return false;
        } else {
            return false;
        }
    }

    public final void onIncorrectForCreatePin() {
        this.incorrectInRow++;
        this.binding.indicatorsContainer.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.shake));
        this.inputPin = "";
        refreshEnterIndicators();
        if (this.incorrectInRow == 1) {
            this.incorrectInRow = 0;
            this.binding.header.setText(R.string.createPin);
            this.inputPin = "";
            this.enteredPin = "";
            refreshEnterIndicators();
        }
    }

    public final void onIncorrectForEnterPin(boolean z) {
        TextView lastTryText = this.binding.lastTryText;
        Intrinsics.checkNotNullExpressionValue(lastTryText, "lastTryText");
        lastTryText.setVisibility(z ^ true ? 4 : 0);
        resetPinState();
    }

    private final void resetPinState() {
        this.inputPin = "";
        refreshEnterIndicators();
    }

    public final boolean biometricLoginAllowed() {
        BiometricManager from = BiometricManager.from(getContext());
        Intrinsics.checkNotNullExpressionValue(from, "from(...)");
        return from.canAuthenticate(15) == 0;
    }

    public final void onAuthenticationSucceeded(Cipher cipher) {
        Intrinsics.checkNotNullParameter(cipher, "cipher");
        startAnimationJob();
        Function1<? super PinResult, Unit> function1 = this.onPinEntered;
        if (function1 != null) {
            function1.invoke(new PinResult.BiometricSuccess(cipher));
        }
    }

    private final void onEraseClicked() {
        if (this.inputPin.length() > 0) {
            String str = this.inputPin;
            String substring = str.substring(0, str.length() - 1);
            Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            this.inputPin = substring;
            refreshEnterIndicators();
        }
    }

    private final void refreshEnterIndicators() {
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        Drawable drawable4;
        ViewPinBinding viewPinBinding = this.binding;
        ImageView imageView = viewPinBinding.enterIndicator1;
        if (this.inputPin.length() > 0) {
            drawable = ResourcesCompat.getDrawable(getResources(), R.drawable.bg_pin_circle_entered, null);
        } else {
            drawable = ResourcesCompat.getDrawable(getResources(), R.drawable.bg_pin_circle_unentered, null);
        }
        imageView.setBackground(drawable);
        ImageView imageView2 = viewPinBinding.enterIndicator2;
        if (this.inputPin.length() > 1) {
            drawable2 = ResourcesCompat.getDrawable(getResources(), R.drawable.bg_pin_circle_entered, null);
        } else {
            drawable2 = ResourcesCompat.getDrawable(getResources(), R.drawable.bg_pin_circle_unentered, null);
        }
        imageView2.setBackground(drawable2);
        ImageView imageView3 = viewPinBinding.enterIndicator3;
        if (this.inputPin.length() > 2) {
            drawable3 = ResourcesCompat.getDrawable(getResources(), R.drawable.bg_pin_circle_entered, null);
        } else {
            drawable3 = ResourcesCompat.getDrawable(getResources(), R.drawable.bg_pin_circle_unentered, null);
        }
        imageView3.setBackground(drawable3);
        ImageView imageView4 = viewPinBinding.enterIndicator4;
        if (this.inputPin.length() > 3) {
            drawable4 = ResourcesCompat.getDrawable(getResources(), R.drawable.bg_pin_circle_entered, null);
        } else {
            drawable4 = ResourcesCompat.getDrawable(getResources(), R.drawable.bg_pin_circle_unentered, null);
        }
        imageView4.setBackground(drawable4);
    }

    private final void startAnimationJob() {
        Job launch$default;
        launch$default = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new PinView$startAnimationJob$1(this, null), 3, null);
        this.animationJob = launch$default;
    }

    public static /* synthetic */ void endAnimationJob$default(PinView pinView, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        pinView.endAnimationJob(z);
    }

    public final void endAnimationJob(boolean z) {
        Job job = this.animationJob;
        if (job != null) {
            if (job == null) {
                Intrinsics.throwUninitializedPropertyAccessException("animationJob");
                job = null;
            }
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.binding.biometricButton.setEnabled(false);
        this.inputPin = "";
        this.enteredPin = "";
        if (z) {
            this.binding.indicatorsContainer.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.shake));
            refreshEnterIndicators();
            return;
        }
        fillAllDots();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void animateStep() {
        fillAllDots();
        List<ImageView> list = this.indicatorList;
        List<ImageView> list2 = null;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("indicatorList");
            list = null;
        }
        list.get(this.currentIndicator).setBackground(ResourcesCompat.getDrawable(getResources(), R.drawable.bg_pin_circle_white, null));
        int i = this.currentIndicator + 1;
        this.currentIndicator = i;
        List<ImageView> list3 = this.indicatorList;
        if (list3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("indicatorList");
        } else {
            list2 = list3;
        }
        if (i == list2.size()) {
            this.currentIndicator = 0;
        }
    }

    private final void fillAllDots() {
        ViewPinBinding viewPinBinding = this.binding;
        viewPinBinding.enterIndicator1.setBackground(ResourcesCompat.getDrawable(getResources(), R.drawable.bg_pin_circle_entered, null));
        viewPinBinding.enterIndicator2.setBackground(ResourcesCompat.getDrawable(getResources(), R.drawable.bg_pin_circle_entered, null));
        viewPinBinding.enterIndicator3.setBackground(ResourcesCompat.getDrawable(getResources(), R.drawable.bg_pin_circle_entered, null));
        viewPinBinding.enterIndicator4.setBackground(ResourcesCompat.getDrawable(getResources(), R.drawable.bg_pin_circle_entered, null));
    }
}
