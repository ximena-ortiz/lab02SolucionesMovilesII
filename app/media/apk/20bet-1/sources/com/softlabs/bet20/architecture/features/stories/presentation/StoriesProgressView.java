package com.softlabs.bet20.architecture.features.stories.presentation;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.features.stories.presentation.PausableProgressBar;
import com.softlabs.bet20.architecture.features.stories.presentation.StoriesProgressView;
import io.sentry.Session;
import io.sentry.protocol.SentryThread;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: StoriesProgressView.kt */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0016\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\b\u0007\u0018\u0000 ;2\u00020\u0001:\u0002;<B\u001b\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tB)\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0002\u0010\u000bJ\b\u0010!\u001a\u00020\"H\u0002J\u0010\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\bH\u0002J\u0006\u0010&\u001a\u00020\u0015J\b\u0010'\u001a\u00020\u001dH\u0002J\b\u0010(\u001a\u00020)H\u0002J\u0006\u0010*\u001a\u00020\"J\u0006\u0010+\u001a\u00020\"J\u001a\u0010,\u001a\u00020\"2\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0002J\u0006\u0010-\u001a\u00020\"J\u0006\u0010.\u001a\u00020\"J\u0006\u0010/\u001a\u00020\"J\u000e\u00100\u001a\u00020\"2\u0006\u0010\u001e\u001a\u00020\bJ\u000e\u00101\u001a\u00020\"2\u0006\u00102\u001a\u000203J\u0010\u00104\u001a\u00020\"2\b\u0010\u001f\u001a\u0004\u0018\u00010 J\u000e\u00105\u001a\u00020\"2\u0006\u00106\u001a\u000207J\u0006\u00108\u001a\u00020\"J\u0006\u00109\u001a\u00020\"J\u000e\u00109\u001a\u00020\"2\u0006\u0010:\u001a\u00020\bR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lcom/softlabs/bet20/architecture/features/stories/presentation/StoriesProgressView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "PROGRESS_BAR_LAYOUT_PARAM", "Landroid/widget/LinearLayout$LayoutParams;", "SPACE_LAYOUT_PARAM", SentryThread.JsonKeys.CURRENT, "getCurrent", "()I", "setCurrent", "(I)V", "isComplete", "", "()Z", "setComplete", "(Z)V", "isReverseStart", "isSkipStart", "progressBars", "", "Lcom/softlabs/bet20/architecture/features/stories/presentation/PausableProgressBar;", "storiesCount", "storiesListener", "Lcom/softlabs/bet20/architecture/features/stories/presentation/StoriesProgressView$StoriesListener;", "bindViews", "", "callback", "Lcom/softlabs/bet20/architecture/features/stories/presentation/PausableProgressBar$Callback;", FirebaseAnalytics.Param.INDEX, "checkIsPaused", "createProgressBar", "createSpace", "Landroid/view/View;", "destroy", "destroyPrev", Session.JsonKeys.INIT, "pause", "resume", "reverse", "setStoriesCount", "setStoriesCountWithDurations", "durations", "", "setStoriesListener", "setStoryDuration", "duration", "", "skip", "startStories", "from", "Companion", "StoriesListener", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class StoriesProgressView extends LinearLayout {
    private final LinearLayout.LayoutParams PROGRESS_BAR_LAYOUT_PARAM;
    private final LinearLayout.LayoutParams SPACE_LAYOUT_PARAM;
    private int current;
    private boolean isComplete;
    private boolean isReverseStart;
    private boolean isSkipStart;
    private final List<PausableProgressBar> progressBars;
    private int storiesCount;
    private StoriesListener storiesListener;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final List<ObjectAnimator> animations = new ArrayList();

    /* compiled from: StoriesProgressView.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&¨\u0006\u0006"}, d2 = {"Lcom/softlabs/bet20/architecture/features/stories/presentation/StoriesProgressView$StoriesListener;", "", "onComplete", "", "onNext", "onPrev", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public interface StoriesListener {
        void onComplete();

        void onNext();

        void onPrev();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StoriesProgressView(Context context) {
        this(context, (AttributeSet) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* compiled from: StoriesProgressView.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/stories/presentation/StoriesProgressView$Companion;", "", "()V", "animations", "", "Landroid/animation/ObjectAnimator;", "getAnimations", "()Ljava/util/List;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<ObjectAnimator> getAnimations() {
            return StoriesProgressView.animations;
        }
    }

    public final int getCurrent() {
        return this.current;
    }

    public final void setCurrent(int i) {
        this.current = i;
    }

    public final boolean isComplete() {
        return this.isComplete;
    }

    public final void setComplete(boolean z) {
        this.isComplete = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoriesProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.PROGRESS_BAR_LAYOUT_PARAM = new LinearLayout.LayoutParams(0, -2, 1.0f);
        this.SPACE_LAYOUT_PARAM = new LinearLayout.LayoutParams(20, -2);
        this.progressBars = new ArrayList();
        this.storiesCount = -1;
        this.current = -1;
        init(context, attributeSet);
    }

    public /* synthetic */ StoriesProgressView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoriesProgressView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.PROGRESS_BAR_LAYOUT_PARAM = new LinearLayout.LayoutParams(0, -2, 1.0f);
        this.SPACE_LAYOUT_PARAM = new LinearLayout.LayoutParams(20, -2);
        this.progressBars = new ArrayList();
        this.storiesCount = -1;
        this.current = -1;
        init(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoriesProgressView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.PROGRESS_BAR_LAYOUT_PARAM = new LinearLayout.LayoutParams(0, -2, 1.0f);
        this.SPACE_LAYOUT_PARAM = new LinearLayout.LayoutParams(20, -2);
        this.progressBars = new ArrayList();
        this.storiesCount = -1;
        this.current = -1;
        init(context, attributeSet);
    }

    private final void init(Context context, AttributeSet attributeSet) {
        setOrientation(0);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.StoriesProgressView);
        Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)");
        this.storiesCount = obtainStyledAttributes.getInt(0, 0);
        obtainStyledAttributes.recycle();
        bindViews();
    }

    private final void bindViews() {
        this.progressBars.clear();
        removeAllViews();
        int i = this.storiesCount;
        int i2 = 0;
        while (i2 < i) {
            PausableProgressBar createProgressBar = createProgressBar();
            this.progressBars.add(createProgressBar);
            addView(createProgressBar);
            i2++;
            if (i2 < this.storiesCount) {
                addView(createSpace());
            }
        }
    }

    private final PausableProgressBar createProgressBar() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        PausableProgressBar pausableProgressBar = new PausableProgressBar(context);
        pausableProgressBar.setLayoutParams(this.PROGRESS_BAR_LAYOUT_PARAM);
        return pausableProgressBar;
    }

    private final View createSpace() {
        View view = new View(getContext());
        view.setLayoutParams(this.SPACE_LAYOUT_PARAM);
        return view;
    }

    public final void setStoriesCount(int i) {
        this.storiesCount = i;
        bindViews();
    }

    public final void setStoriesListener(StoriesListener storiesListener) {
        this.storiesListener = storiesListener;
    }

    public final void skip() {
        int i;
        if (this.isSkipStart || this.isReverseStart || this.isComplete || (i = this.current) < 0) {
            return;
        }
        this.isSkipStart = true;
        this.progressBars.get(i).setMax();
    }

    public final void reverse() {
        int i;
        if (this.isSkipStart || this.isReverseStart || this.isComplete || (i = this.current) < 0) {
            return;
        }
        this.isReverseStart = true;
        this.progressBars.get(i).setMin();
    }

    public final void setStoryDuration(long j) {
        int size = this.progressBars.size();
        for (int i = 0; i < size; i++) {
            this.progressBars.get(i).setDuration(j);
            this.progressBars.get(i).setCallback(callback(i));
        }
    }

    public final void setStoriesCountWithDurations(long[] durations) {
        Intrinsics.checkNotNullParameter(durations, "durations");
        this.storiesCount = durations.length;
        bindViews();
        int size = this.progressBars.size();
        for (int i = 0; i < size; i++) {
            this.progressBars.get(i).setDuration(durations[i]);
            this.progressBars.get(i).setCallback(callback(i));
        }
    }

    private final PausableProgressBar.Callback callback(final int i) {
        return new PausableProgressBar.Callback() { // from class: com.softlabs.bet20.architecture.features.stories.presentation.StoriesProgressView$callback$1
            @Override // com.softlabs.bet20.architecture.features.stories.presentation.PausableProgressBar.Callback
            public void onStartProgress() {
                StoriesProgressView.this.setCurrent(i);
            }

            @Override // com.softlabs.bet20.architecture.features.stories.presentation.PausableProgressBar.Callback
            public void onFinishProgress() {
                boolean z;
                List list;
                StoriesProgressView.StoriesListener storiesListener;
                StoriesProgressView.StoriesListener storiesListener2;
                StoriesProgressView.StoriesListener storiesListener3;
                List list2;
                StoriesProgressView.StoriesListener storiesListener4;
                StoriesProgressView.StoriesListener storiesListener5;
                List list3;
                List list4;
                List list5;
                List list6;
                StoriesProgressView.StoriesListener storiesListener6;
                z = StoriesProgressView.this.isReverseStart;
                if (z) {
                    storiesListener5 = StoriesProgressView.this.storiesListener;
                    if (storiesListener5 != null) {
                        storiesListener6 = StoriesProgressView.this.storiesListener;
                        Intrinsics.checkNotNull(storiesListener6);
                        storiesListener6.onPrev();
                    }
                    if (StoriesProgressView.this.getCurrent() - 1 >= 0) {
                        list5 = StoriesProgressView.this.progressBars;
                        ((PausableProgressBar) list5.get(StoriesProgressView.this.getCurrent() - 1)).setMinWithoutCallback();
                        list6 = StoriesProgressView.this.progressBars;
                        StoriesProgressView storiesProgressView = StoriesProgressView.this;
                        storiesProgressView.setCurrent(storiesProgressView.getCurrent() - 1);
                        ((PausableProgressBar) list6.get(storiesProgressView.getCurrent())).startProgress();
                    } else {
                        list3 = StoriesProgressView.this.progressBars;
                        if (((PausableProgressBar) list3.get(StoriesProgressView.this.getCurrent())).getAnimation() == null) {
                            list4 = StoriesProgressView.this.progressBars;
                            ((PausableProgressBar) list4.get(StoriesProgressView.this.getCurrent())).startProgress();
                        }
                    }
                    StoriesProgressView.this.isReverseStart = false;
                    return;
                }
                int current = StoriesProgressView.this.getCurrent() + 1;
                list = StoriesProgressView.this.progressBars;
                if (current <= list.size() - 1) {
                    storiesListener3 = StoriesProgressView.this.storiesListener;
                    if (storiesListener3 != null) {
                        storiesListener4 = StoriesProgressView.this.storiesListener;
                        Intrinsics.checkNotNull(storiesListener4);
                        storiesListener4.onNext();
                    }
                    list2 = StoriesProgressView.this.progressBars;
                    ((PausableProgressBar) list2.get(current)).startProgress();
                } else {
                    StoriesProgressView.this.setComplete(false);
                    storiesListener = StoriesProgressView.this.storiesListener;
                    if (storiesListener != null) {
                        storiesListener2 = StoriesProgressView.this.storiesListener;
                        Intrinsics.checkNotNull(storiesListener2);
                        storiesListener2.onComplete();
                    }
                }
                StoriesProgressView.this.isSkipStart = false;
            }
        };
    }

    public final void startStories() {
        this.progressBars.get(0).startProgress();
    }

    public final void startStories(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            this.progressBars.get(i2).setMaxWithoutCallback();
            this.progressBars.get(i2).fillProgress();
        }
        this.progressBars.get(i).startProgress();
    }

    public final void destroy() {
        for (PausableProgressBar pausableProgressBar : this.progressBars) {
            pausableProgressBar.clear();
        }
    }

    public final void destroyPrev() {
        for (PausableProgressBar pausableProgressBar : this.progressBars) {
            pausableProgressBar.clearPrev();
        }
    }

    public final void pause() {
        int i = this.current;
        if (i < 0) {
            return;
        }
        this.progressBars.get(i).pauseProgress();
    }

    public final boolean checkIsPaused() {
        int i = this.current;
        if (i < 0) {
            return false;
        }
        return this.progressBars.get(i).isPausedAnim();
    }

    public final void resume() {
        int i = this.current;
        if (i < 0) {
            return;
        }
        this.progressBars.get(i).resumeProgress();
    }
}
