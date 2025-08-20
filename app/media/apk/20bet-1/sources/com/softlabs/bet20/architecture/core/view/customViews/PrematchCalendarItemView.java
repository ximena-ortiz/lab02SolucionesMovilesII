package com.softlabs.bet20.architecture.core.view.customViews;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.R;
import com.softlabs.bet20.databinding.ViewCalendarItemBinding;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: PrematchCalendarItemView.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001'B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0006\u0010 \u001a\u00020!J\u0006\u0010\"\u001a\u00020!J\u0006\u0010#\u001a\u00020!J\u0016\u0010$\u001a\u00020!2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010%\u001a\u00020&R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\r\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001a@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006("}, d2 = {"Lcom/softlabs/bet20/architecture/core/view/customViews/PrematchCalendarItemView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/softlabs/bet20/databinding/ViewCalendarItemBinding;", "day", "getDay", "()Ljava/lang/Integer;", "setDay", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/softlabs/bet20/architecture/core/view/customViews/PrematchCalendarItemView$OnDayClickListener;", "getListener", "()Lcom/softlabs/bet20/architecture/core/view/customViews/PrematchCalendarItemView$OnDayClickListener;", "setListener", "(Lcom/softlabs/bet20/architecture/core/view/customViews/PrematchCalendarItemView$OnDayClickListener;)V", "value", "", "selectDay", "getSelectDay", "()Z", "setSelectDay", "(Z)V", "disable", "", "doClick", "enable", "setDate", "dow", "", "OnDayClickListener", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PrematchCalendarItemView extends LinearLayout {
    public static final int $stable = 8;
    private final ViewCalendarItemBinding binding;
    private Integer day;
    private OnDayClickListener listener;
    private boolean selectDay;

    /* compiled from: PrematchCalendarItemView.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/softlabs/bet20/architecture/core/view/customViews/PrematchCalendarItemView$OnDayClickListener;", "", "onItemClick", "", GlobalKt.STORY_POSITION, "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public interface OnDayClickListener {
        void onItemClick(int i);
    }

    public final Integer getDay() {
        return this.day;
    }

    public final void setDay(Integer num) {
        this.day = num;
    }

    public final OnDayClickListener getListener() {
        return this.listener;
    }

    public final void setListener(OnDayClickListener onDayClickListener) {
        this.listener = onDayClickListener;
    }

    public final boolean getSelectDay() {
        return this.selectDay;
    }

    public final void setSelectDay(boolean z) {
        this.selectDay = z;
        if (z) {
            this.binding.root.setBackgroundResource(R.drawable.bg_item_sportmenu);
            this.binding.dateTextView.setTextColor(ContextCompat.getColor(getContext(), R.color.dtWhite));
            this.binding.dowTextView.setTextColor(ContextCompat.getColor(getContext(), R.color.dtWhite));
            return;
        }
        this.binding.root.setBackgroundResource(R.color.transparent);
        this.binding.dateTextView.setTextColor(ContextCompat.getColor(getContext(), R.color.dtGrayFont));
        this.binding.dowTextView.setTextColor(ContextCompat.getColor(getContext(), R.color.dtGrayFont));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PrematchCalendarItemView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PrematchCalendarItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrematchCalendarItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewCalendarItemBinding inflate = ViewCalendarItemBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        inflate.dateTextView.setAlpha(0.5f);
        inflate.dowTextView.setAlpha(0.5f);
    }

    public final void setDate(int i, String dow) {
        Intrinsics.checkNotNullParameter(dow, "dow");
        this.day = Integer.valueOf(i);
        this.binding.dateTextView.setText(String.valueOf(i));
        this.binding.dowTextView.setText(dow);
    }

    public final void disable() {
        this.binding.dateTextView.setAlpha(0.5f);
        this.binding.dowTextView.setAlpha(0.5f);
        this.binding.root.setOnClickListener(null);
    }

    public final void enable() {
        this.binding.dateTextView.setAlpha(1.0f);
        this.binding.dowTextView.setAlpha(1.0f);
        this.binding.root.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.core.view.customViews.PrematchCalendarItemView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PrematchCalendarItemView.enable$lambda$0(PrematchCalendarItemView.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void enable$lambda$0(PrematchCalendarItemView this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        OnDayClickListener onDayClickListener = this$0.listener;
        if (onDayClickListener != null) {
            onDayClickListener.onItemClick(Integer.parseInt(this$0.getTag().toString()));
        }
    }

    public final void doClick() {
        OnDayClickListener onDayClickListener = this.listener;
        if (onDayClickListener != null) {
            onDayClickListener.onItemClick(Integer.parseInt(getTag().toString()));
        }
    }
}
