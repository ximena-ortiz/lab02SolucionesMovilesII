package com.softlabs.bet20.architecture.core.view.customViews;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.PrematchCalendarItemView;
import com.softlabs.bet20.architecture.features.language.domain.AppLanguageManagerKt;
import com.softlabs.bet20.databinding.ViewPrematchCalendarBinding;
import io.sentry.Session;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: PrematchCalendarView.kt */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u00015B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u000e\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\tJ\u000e\u00100\u001a\u00020.2\u0006\u0010/\u001a\u00020\tJ\u0006\u00101\u001a\u00020\u0010J\u0006\u00102\u001a\u00020.J\u000e\u00103\u001a\u00020.2\u0006\u00104\u001a\u00020\tR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\u00020\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001c\u0010'\u001a\u0004\u0018\u00010(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u00066"}, d2 = {"Lcom/softlabs/bet20/architecture/core/view/customViews/PrematchCalendarView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/softlabs/bet20/databinding/ViewPrematchCalendarBinding;", "calendarPosition", "days", "Ljava/util/ArrayList;", "Ljava/util/Date;", "getDays", "()Ljava/util/ArrayList;", "setDays", "(Ljava/util/ArrayList;)V", "defaultDay", "getDefaultDay", "()Ljava/util/Date;", "setDefaultDay", "(Ljava/util/Date;)V", FirebaseAnalytics.Param.ITEMS, "", "Lcom/softlabs/bet20/architecture/core/view/customViews/PrematchCalendarItemView;", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", AppLanguageManagerKt.ARG_LANGUAGE_LOCALE, "Ljava/util/Locale;", "getLanguageLocale", "()Ljava/util/Locale;", "setLanguageLocale", "(Ljava/util/Locale;)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/softlabs/bet20/architecture/core/view/customViews/PrematchCalendarView$OnItemClickListener;", "getListener", "()Lcom/softlabs/bet20/architecture/core/view/customViews/PrematchCalendarView$OnItemClickListener;", "setListener", "(Lcom/softlabs/bet20/architecture/core/view/customViews/PrematchCalendarView$OnItemClickListener;)V", "disableDay", "", "day", "enableDay", "getToday", "initCalendar", "selectDay", GlobalKt.STORY_POSITION, "OnItemClickListener", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PrematchCalendarView extends LinearLayout {
    public static final int $stable = 8;
    private final ViewPrematchCalendarBinding binding;
    private int calendarPosition;
    private ArrayList<Date> days;
    private Date defaultDay;
    private List<PrematchCalendarItemView> items;
    private Locale languageLocale;
    private OnItemClickListener listener;

    /* compiled from: PrematchCalendarView.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/softlabs/bet20/architecture/core/view/customViews/PrematchCalendarView$OnItemClickListener;", "", "onItemClick", "", GlobalKt.STORY_POSITION, "", GlobalKt.ARG_DATE, "Ljava/util/Date;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public interface OnItemClickListener {
        void onItemClick(int i, Date date);
    }

    public final OnItemClickListener getListener() {
        return this.listener;
    }

    public final void setListener(OnItemClickListener onItemClickListener) {
        this.listener = onItemClickListener;
    }

    public final List<PrematchCalendarItemView> getItems() {
        return this.items;
    }

    public final void setItems(List<PrematchCalendarItemView> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.items = list;
    }

    public final ArrayList<Date> getDays() {
        return this.days;
    }

    public final void setDays(ArrayList<Date> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.days = arrayList;
    }

    public final Date getDefaultDay() {
        return this.defaultDay;
    }

    public final void setDefaultDay(Date date) {
        this.defaultDay = date;
    }

    public final Locale getLanguageLocale() {
        return this.languageLocale;
    }

    public final void setLanguageLocale(Locale locale) {
        Intrinsics.checkNotNullParameter(locale, "<set-?>");
        this.languageLocale = locale;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PrematchCalendarView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PrematchCalendarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrematchCalendarView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.days = new ArrayList<>();
        this.languageLocale = new Locale("en_GB");
        ViewPrematchCalendarBinding inflate = ViewPrematchCalendarBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        PrematchCalendarItemView item0 = inflate.item0;
        Intrinsics.checkNotNullExpressionValue(item0, "item0");
        PrematchCalendarItemView item1 = inflate.item1;
        Intrinsics.checkNotNullExpressionValue(item1, "item1");
        PrematchCalendarItemView item2 = inflate.item2;
        Intrinsics.checkNotNullExpressionValue(item2, "item2");
        PrematchCalendarItemView item3 = inflate.item3;
        Intrinsics.checkNotNullExpressionValue(item3, "item3");
        PrematchCalendarItemView item4 = inflate.item4;
        Intrinsics.checkNotNullExpressionValue(item4, "item4");
        PrematchCalendarItemView item5 = inflate.item5;
        Intrinsics.checkNotNullExpressionValue(item5, "item5");
        PrematchCalendarItemView item6 = inflate.item6;
        Intrinsics.checkNotNullExpressionValue(item6, "item6");
        List<PrematchCalendarItemView> listOf = CollectionsKt.listOf((Object[]) new PrematchCalendarItemView[]{item0, item1, item2, item3, item4, item5, item6});
        this.items = listOf;
        for (PrematchCalendarItemView prematchCalendarItemView : listOf) {
            prematchCalendarItemView.setListener(new PrematchCalendarItemView.OnDayClickListener() { // from class: com.softlabs.bet20.architecture.core.view.customViews.PrematchCalendarView.1
                @Override // com.softlabs.bet20.architecture.core.view.customViews.PrematchCalendarItemView.OnDayClickListener
                public void onItemClick(int i2) {
                    if (i2 != PrematchCalendarView.this.calendarPosition) {
                        PrematchCalendarView.this.calendarPosition = i2;
                        int size = PrematchCalendarView.this.getItems().size();
                        int i3 = 0;
                        while (i3 < size) {
                            PrematchCalendarView.this.getItems().get(i3).setSelectDay(i3 == PrematchCalendarView.this.calendarPosition);
                            i3++;
                        }
                        OnItemClickListener listener = PrematchCalendarView.this.getListener();
                        if (listener != null) {
                            Date date = PrematchCalendarView.this.getDays().get(PrematchCalendarView.this.calendarPosition);
                            Intrinsics.checkNotNullExpressionValue(date, "get(...)");
                            listener.onItemClick(i2, date);
                        }
                    }
                }
            });
        }
        initCalendar();
    }

    public final Date getToday() {
        Date date = this.days.get(0);
        Intrinsics.checkNotNullExpressionValue(date, "get(...)");
        return date;
    }

    public final void disableDay(int i) {
        for (PrematchCalendarItemView prematchCalendarItemView : this.items) {
            Integer day = prematchCalendarItemView.getDay();
            if (day != null && day.intValue() == i) {
                prematchCalendarItemView.disable();
            }
        }
    }

    public final void enableDay(int i) {
        for (PrematchCalendarItemView prematchCalendarItemView : this.items) {
            Integer day = prematchCalendarItemView.getDay();
            if (day != null && day.intValue() == i) {
                prematchCalendarItemView.enable();
            }
        }
    }

    public final void initCalendar() {
        this.days = new ArrayList<>();
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(5);
        String string = getResources().getString(R.string.today);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.items.get(0).setDate(i, string);
        this.items.get(0).setSelectDay(true);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        this.days.add(calendar.getTime());
        this.calendarPosition = 0;
        for (int i2 = 1; i2 < 7; i2++) {
            calendar.add(5, 1);
            int i3 = calendar.get(5);
            String displayName = calendar.getDisplayName(7, 1, this.languageLocale);
            Intrinsics.checkNotNullExpressionValue(displayName, "getDisplayName(...)");
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            this.days.add(calendar.getTime());
            this.items.get(i2).setDate(i3, displayName);
        }
        for (Date date : this.days) {
            enableDay(date.getDate());
        }
        this.defaultDay = this.days.get(0);
    }

    public final void selectDay(int i) {
        int i2 = 0;
        for (Object obj : this.items) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            PrematchCalendarItemView prematchCalendarItemView = (PrematchCalendarItemView) obj;
            if (prematchCalendarItemView.getSelectDay() && i2 != i) {
                prematchCalendarItemView.setSelectDay(false);
            } else if (i2 == i) {
                prematchCalendarItemView.setSelectDay(true);
            }
            i2 = i3;
        }
        this.calendarPosition = i;
    }
}
