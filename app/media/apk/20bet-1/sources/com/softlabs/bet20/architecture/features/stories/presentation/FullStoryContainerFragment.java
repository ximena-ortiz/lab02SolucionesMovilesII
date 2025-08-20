package com.softlabs.bet20.architecture.features.stories.presentation;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.utils.CubeOutScalingTransformation;
import com.softlabs.bet20.databinding.FragmentFullStoryContainerBinding;
import com.softlabs.network.model.response.stories.StoriesDataModel;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
/* compiled from: FullStoryContainerFragment.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 12\u00020\u0001:\u00011B\u0017\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\b\u0010*\u001a\u00020\u0004H\u0002J\u0012\u0010+\u001a\u00020\u00042\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\u001a\u0010.\u001a\u00020\u00042\u0006\u0010/\u001a\u0002002\b\u0010,\u001a\u0004\u0018\u00010-H\u0016R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010$\u001a\u0004\u0018\u00010%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u00062"}, d2 = {"Lcom/softlabs/bet20/architecture/features/stories/presentation/FullStoryContainerFragment;", "Landroidx/fragment/app/Fragment;", "onExitClick", "Lkotlin/Function0;", "", "(Lkotlin/jvm/functions/Function0;)V", "binding", "Lcom/softlabs/bet20/databinding/FragmentFullStoryContainerBinding;", "getBinding", "()Lcom/softlabs/bet20/databinding/FragmentFullStoryContainerBinding;", "binding$delegate", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "getOnExitClick", "()Lkotlin/jvm/functions/Function0;", GlobalKt.STORY_POSITION, "", "getPosition", "()Ljava/lang/Integer;", "setPosition", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "stories", "", "Lcom/softlabs/network/model/response/stories/StoriesDataModel$Story;", "viewPager", "Landroidx/viewpager2/widget/ViewPager2;", "getViewPager$app_bet20com_productionRelease", "()Landroidx/viewpager2/widget/ViewPager2;", "setViewPager$app_bet20com_productionRelease", "(Landroidx/viewpager2/widget/ViewPager2;)V", "wasAnimationClosed", "", "getWasAnimationClosed", "()Z", "setWasAnimationClosed", "(Z)V", "webViewStory", "Landroid/widget/FrameLayout;", "getWebViewStory", "()Landroid/widget/FrameLayout;", "setWebViewStory", "(Landroid/widget/FrameLayout;)V", "initFullStoryAdapter", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "Landroid/view/View;", "Companion", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class FullStoryContainerFragment extends Fragment {
    public static final int CURRENT = 2;
    public static final int NEXT = 0;
    public static final int PREVIOUS = 1;
    private final ViewBindingProperty binding$delegate;
    private final Function0<Unit> onExitClick;
    private Integer position;
    private List<StoriesDataModel.Story> stories;
    private ViewPager2 viewPager;
    private boolean wasAnimationClosed;
    private FrameLayout webViewStory;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(FullStoryContainerFragment.class, "binding", "getBinding()Lcom/softlabs/bet20/databinding/FragmentFullStoryContainerBinding;", 0))};
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public FullStoryContainerFragment() {
        this(null, 1, null);
    }

    public /* synthetic */ FullStoryContainerFragment(Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : function0);
    }

    public final Function0<Unit> getOnExitClick() {
        return this.onExitClick;
    }

    public FullStoryContainerFragment(Function0<Unit> function0) {
        super(R.layout.fragment_full_story_container);
        this.onExitClick = function0;
        this.position = 0;
        this.binding$delegate = FragmentViewBindings.viewBindingFragmentWithCallbacks(this, new Function1<FullStoryContainerFragment, FragmentFullStoryContainerBinding>() { // from class: com.softlabs.bet20.architecture.features.stories.presentation.FullStoryContainerFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            public final FragmentFullStoryContainerBinding invoke(FullStoryContainerFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return FragmentFullStoryContainerBinding.bind(fragment.requireView());
            }
        }, UtilsKt.emptyVbCallback());
    }

    public final Integer getPosition() {
        return this.position;
    }

    public final void setPosition(Integer num) {
        this.position = num;
    }

    private final FragmentFullStoryContainerBinding getBinding() {
        return (FragmentFullStoryContainerBinding) this.binding$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final ViewPager2 getViewPager$app_bet20com_productionRelease() {
        return this.viewPager;
    }

    public final void setViewPager$app_bet20com_productionRelease(ViewPager2 viewPager2) {
        this.viewPager = viewPager2;
    }

    public final FrameLayout getWebViewStory() {
        return this.webViewStory;
    }

    public final void setWebViewStory(FrameLayout frameLayout) {
        this.webViewStory = frameLayout;
    }

    public final boolean getWasAnimationClosed() {
        return this.wasAnimationClosed;
    }

    public final void setWasAnimationClosed(boolean z) {
        this.wasAnimationClosed = z;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            Serializable serializable = arguments.getSerializable(GlobalKt.STORY_LIST);
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type kotlin.collections.List<com.softlabs.network.model.response.stories.StoriesDataModel.Story>");
            this.stories = (List) serializable;
            this.position = Integer.valueOf(arguments.getInt(GlobalKt.STORY_POSITION));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.webViewStory = getBinding().webViewStory;
        this.viewPager = getBinding().viewpagerFullStory;
        initFullStoryAdapter();
    }

    private final void initFullStoryAdapter() {
        if (this.stories != null) {
            ViewPager2 viewPager2 = this.viewPager;
            if (viewPager2 != null) {
                List<StoriesDataModel.Story> list = this.stories;
                Intrinsics.checkNotNull(list);
                viewPager2.setAdapter(new FullStoryAdapter(list, this));
            }
            ViewPager2 viewPager22 = this.viewPager;
            if (viewPager22 != null) {
                viewPager22.setPageTransformer(new CubeOutScalingTransformation());
            }
            ViewPager2 viewPager23 = this.viewPager;
            if (viewPager23 != null) {
                Integer num = this.position;
                Intrinsics.checkNotNull(num);
                viewPager23.setCurrentItem(num.intValue(), false);
            }
        }
    }

    /* compiled from: FullStoryContainerFragment.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/softlabs/bet20/architecture/features/stories/presentation/FullStoryContainerFragment$Companion;", "", "()V", "CURRENT", "", "NEXT", "PREVIOUS", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
