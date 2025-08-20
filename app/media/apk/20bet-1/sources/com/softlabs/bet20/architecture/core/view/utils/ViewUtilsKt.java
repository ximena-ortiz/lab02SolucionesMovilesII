package com.softlabs.bet20.architecture.core.view.utils;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.textfield.TextInputLayout;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.utlis.MetricsUtilsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ViewUtils.kt */
@Metadata(d1 = {"\u0000L\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001a!\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0002\u0010\u0005\u001a6\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r\u001a,\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r\u001a\u001e\u0010\u0012\u001a\u00020\u0007*\u00020\u00132\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00070\u0015\u001a\u0014\u0010\u0016\u001a\u00020\u0007*\u00020\u00172\b\b\u0001\u0010\u0018\u001a\u00020\u0001\u001a<\u0010\u0019\u001a\u00020\u0007*\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\b\u0003\u0010\u001d\u001a\u00020\u00012\b\b\u0003\u0010\u001e\u001a\u00020\u00012\b\b\u0003\u0010\u001f\u001a\u00020\u00012\b\b\u0003\u0010 \u001a\u00020\u0001\u001a#\u0010!\u001a\u00020\u0007*\u00020\t2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\"\u001a\u0014\u0010#\u001a\u00020\u0007*\u00020\u001a2\b\b\u0001\u0010$\u001a\u00020\u0001¨\u0006%"}, d2 = {"calculateSnackMargins", "", "isBottomBar", "", "isCouponVisible", "(ZLjava/lang/Boolean;)I", "fadeInAnimation", "", "viewToFadeIn", "Landroid/view/View;", "duration", "", "alpha", "", "values1", "values2", "fadeOutAnimation", "viewToFadeOut", "onScrollListener", "Landroidx/recyclerview/widget/RecyclerView;", "onScroll", "Lkotlin/Function1;", "setColorToText", "Landroid/widget/TextView;", "color", "setInputBoxSelectorStyle", "Lcom/google/android/material/textfield/TextInputLayout;", "input", "Landroid/text/Editable;", "drawableSelect", "drawableUnselect", "hintTextColorSelect", "hintTextColorUnSelect", "setMargins", "(Landroid/view/View;ZLjava/lang/Boolean;)V", "setTextInputLayoutHintColor", "colorIdRes", "app_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ViewUtilsKt {
    public static final void onScrollListener(RecyclerView recyclerView, final Function1<? super Integer, Unit> onScroll) {
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        Intrinsics.checkNotNullParameter(onScroll, "onScroll");
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.softlabs.bet20.architecture.core.view.utils.ViewUtilsKt$onScrollListener$1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView2, int i, int i2) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrolled(recyclerView2, i, i2);
                if (i2 > 0) {
                    onScroll.invoke(Integer.valueOf(i2));
                }
            }
        });
    }

    public static /* synthetic */ void setInputBoxSelectorStyle$default(TextInputLayout textInputLayout, Editable editable, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            i = R.drawable.bg_textinputlayout_border_fill;
        }
        int i6 = i;
        if ((i5 & 4) != 0) {
            i2 = R.drawable.bg_textinputlayout_border;
        }
        int i7 = i2;
        if ((i5 & 8) != 0) {
            i3 = R.color.dtGrayFont;
        }
        int i8 = i3;
        if ((i5 & 16) != 0) {
            i4 = R.color.dtWhite;
        }
        setInputBoxSelectorStyle(textInputLayout, editable, i6, i7, i8, i4);
    }

    public static final void setInputBoxSelectorStyle(TextInputLayout textInputLayout, Editable editable, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(textInputLayout, "<this>");
        Editable editable2 = editable;
        boolean z = false;
        if (editable2 == null || editable2.length() == 0) {
            i = i2;
        }
        textInputLayout.setBackgroundResource(i);
        if (editable2 == null || editable2.length() == 0) {
            z = true;
        }
        if (z) {
            i3 = i4;
        }
        setTextInputLayoutHintColor(textInputLayout, i3);
    }

    public static final void setTextInputLayoutHintColor(TextInputLayout textInputLayout, int i) {
        Intrinsics.checkNotNullParameter(textInputLayout, "<this>");
        textInputLayout.setDefaultHintTextColor(ColorStateList.valueOf(ContextCompat.getColor(textInputLayout.getContext(), i)));
    }

    public static /* synthetic */ void fadeInAnimation$default(View view, long j, float f, float f2, float f3, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 500;
        }
        long j2 = j;
        float f4 = (i & 4) != 0 ? 0.0f : f;
        float f5 = (i & 8) != 0 ? 0.0f : f2;
        if ((i & 16) != 0) {
            f3 = 1.0f;
        }
        fadeInAnimation(view, j2, f4, f5, f3);
    }

    public static final void fadeInAnimation(final View viewToFadeIn, long j, final float f, float f2, float f3) {
        Intrinsics.checkNotNullParameter(viewToFadeIn, "viewToFadeIn");
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(viewToFadeIn, "alpha", f2, f3);
        ofFloat.setDuration(j);
        ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.softlabs.bet20.architecture.core.view.utils.ViewUtilsKt$fadeInAnimation$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                viewToFadeIn.setVisibility(0);
                viewToFadeIn.setAlpha(f);
            }
        });
        ofFloat.start();
    }

    public static /* synthetic */ void fadeOutAnimation$default(View view, long j, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 500;
        }
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        if ((i & 8) != 0) {
            f2 = 0.0f;
        }
        fadeOutAnimation(view, j, f, f2);
    }

    public static final void fadeOutAnimation(final View viewToFadeOut, long j, float f, float f2) {
        Intrinsics.checkNotNullParameter(viewToFadeOut, "viewToFadeOut");
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(viewToFadeOut, "alpha", f, f2);
        ofFloat.setDuration(j);
        ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.softlabs.bet20.architecture.core.view.utils.ViewUtilsKt$fadeOutAnimation$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                viewToFadeOut.setVisibility(8);
            }
        });
        ofFloat.start();
    }

    public static final void setColorToText(TextView textView, int i) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setTextColor(ContextCompat.getColor(textView.getContext(), i));
    }

    public static /* synthetic */ void setMargins$default(View view, boolean z, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        setMargins(view, z, bool);
    }

    public static final void setMargins(View view, boolean z, Boolean bool) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null) {
            return;
        }
        int i = marginLayoutParams.leftMargin;
        int i2 = marginLayoutParams.topMargin;
        int i3 = marginLayoutParams.rightMargin;
        int calculateSnackMargins = calculateSnackMargins(z, bool);
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        marginLayoutParams.setMargins(i, i2, i3, MetricsUtilsKt.dpToPx(calculateSnackMargins, context));
        view.setLayoutParams(marginLayoutParams);
    }

    static /* synthetic */ int calculateSnackMargins$default(boolean z, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return calculateSnackMargins(z, bool);
    }

    private static final int calculateSnackMargins(boolean z, Boolean bool) {
        int margin;
        int height;
        if (Intrinsics.areEqual((Object) bool, (Object) true)) {
            if (!z) {
                return ViewBottomMargins.SNACK_MARGINS_WITH_FAB.getMargin();
            }
            margin = ViewBottomMargins.SNACK_MARGINS_WITH_FAB.getMargin();
            height = ViewHeights.BOTTOM_BAR_HEIGHT.getHeight();
        } else if (!z) {
            return ViewBottomMargins.SNACK_MARGINS.getMargin();
        } else {
            margin = ViewBottomMargins.SNACK_MARGINS.getMargin();
            height = ViewHeights.BOTTOM_BAR_HEIGHT.getHeight();
        }
        return margin + height;
    }
}
