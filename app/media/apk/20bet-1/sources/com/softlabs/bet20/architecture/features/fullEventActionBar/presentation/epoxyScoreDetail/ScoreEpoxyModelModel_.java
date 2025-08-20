package com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.epoxyScoreDetail;

import android.content.Context;
import android.view.ViewGroup;
import com.airbnb.epoxy.EpoxyController;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.EpoxyViewHolder;
import com.airbnb.epoxy.GeneratedModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.airbnb.epoxy.StringAttributeData;
import java.util.BitSet;
/* loaded from: classes5.dex */
public class ScoreEpoxyModelModel_ extends EpoxyModel<ScoreEpoxyModel> implements GeneratedModel<ScoreEpoxyModel>, ScoreEpoxyModelModelBuilder {
    private OnModelBoundListener<ScoreEpoxyModelModel_, ScoreEpoxyModel> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<ScoreEpoxyModelModel_, ScoreEpoxyModel> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<ScoreEpoxyModelModel_, ScoreEpoxyModel> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<ScoreEpoxyModelModel_, ScoreEpoxyModel> onModelVisibilityStateChangedListener_epoxyGeneratedModel;
    private final BitSet assignedAttributes_epoxyGeneratedModel = new BitSet(7);
    private int backgroundToFirstTeam_Int = 0;
    private int backgroundToSecondTeam_Int = 0;
    private int textColorToFirstTeam_Int = 0;
    private int textColorToSecondTeam_Int = 0;
    private StringAttributeData title_StringAttributeData = new StringAttributeData();
    private StringAttributeData firstTeamText_StringAttributeData = new StringAttributeData();
    private StringAttributeData secondTeamText_StringAttributeData = new StringAttributeData();

    @Override // com.airbnb.epoxy.EpoxyModel
    public int getSpanSize(int totalSpanCount, int position, int itemCount) {
        return totalSpanCount;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.airbnb.epoxy.EpoxyModel
    public int getViewType() {
        return 0;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean shouldSaveViewState() {
        return true;
    }

    @Override // com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.epoxyScoreDetail.ScoreEpoxyModelModelBuilder
    public /* bridge */ /* synthetic */ ScoreEpoxyModelModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<ScoreEpoxyModelModel_, ScoreEpoxyModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.epoxyScoreDetail.ScoreEpoxyModelModelBuilder
    public /* bridge */ /* synthetic */ ScoreEpoxyModelModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<ScoreEpoxyModelModel_, ScoreEpoxyModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.epoxyScoreDetail.ScoreEpoxyModelModelBuilder
    public /* bridge */ /* synthetic */ ScoreEpoxyModelModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<ScoreEpoxyModelModel_, ScoreEpoxyModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.epoxyScoreDetail.ScoreEpoxyModelModelBuilder
    public /* bridge */ /* synthetic */ ScoreEpoxyModelModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<ScoreEpoxyModelModel_, ScoreEpoxyModel>) listener);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void addTo(EpoxyController controller) {
        super.addTo(controller);
        addWithDebugValidation(controller);
        if (!this.assignedAttributes_epoxyGeneratedModel.get(4)) {
            throw new IllegalStateException("A value is required for setTitle");
        }
        if (!this.assignedAttributes_epoxyGeneratedModel.get(5)) {
            throw new IllegalStateException("A value is required for setFirstTeamText");
        }
        if (!this.assignedAttributes_epoxyGeneratedModel.get(6)) {
            throw new IllegalStateException("A value is required for setSecondTeamText");
        }
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public ScoreEpoxyModel buildView(ViewGroup parent) {
        ScoreEpoxyModel scoreEpoxyModel = new ScoreEpoxyModel(parent.getContext());
        scoreEpoxyModel.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -1));
        return scoreEpoxyModel;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final ScoreEpoxyModel object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final ScoreEpoxyModel object) {
        super.bind((ScoreEpoxyModelModel_) object);
        object.setTextColorToSecondTeam(this.textColorToSecondTeam_Int);
        object.setTextColorToFirstTeam(this.textColorToFirstTeam_Int);
        object.setTitle(this.title_StringAttributeData.toString(object.getContext()));
        object.setBackgroundToSecondTeam(this.backgroundToSecondTeam_Int);
        object.setFirstTeamText(this.firstTeamText_StringAttributeData.toString(object.getContext()));
        object.setSecondTeamText(this.secondTeamText_StringAttributeData.toString(object.getContext()));
        object.setBackgroundToFirstTeam(this.backgroundToFirstTeam_Int);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final ScoreEpoxyModel object, EpoxyModel previousModel) {
        if (!(previousModel instanceof ScoreEpoxyModelModel_)) {
            bind(object);
            return;
        }
        ScoreEpoxyModelModel_ scoreEpoxyModelModel_ = (ScoreEpoxyModelModel_) previousModel;
        super.bind((ScoreEpoxyModelModel_) object);
        int i = this.textColorToSecondTeam_Int;
        if (i != scoreEpoxyModelModel_.textColorToSecondTeam_Int) {
            object.setTextColorToSecondTeam(i);
        }
        int i2 = this.textColorToFirstTeam_Int;
        if (i2 != scoreEpoxyModelModel_.textColorToFirstTeam_Int) {
            object.setTextColorToFirstTeam(i2);
        }
        StringAttributeData stringAttributeData = this.title_StringAttributeData;
        if (stringAttributeData == null ? scoreEpoxyModelModel_.title_StringAttributeData != null : !stringAttributeData.equals(scoreEpoxyModelModel_.title_StringAttributeData)) {
            object.setTitle(this.title_StringAttributeData.toString(object.getContext()));
        }
        int i3 = this.backgroundToSecondTeam_Int;
        if (i3 != scoreEpoxyModelModel_.backgroundToSecondTeam_Int) {
            object.setBackgroundToSecondTeam(i3);
        }
        StringAttributeData stringAttributeData2 = this.firstTeamText_StringAttributeData;
        if (stringAttributeData2 == null ? scoreEpoxyModelModel_.firstTeamText_StringAttributeData != null : !stringAttributeData2.equals(scoreEpoxyModelModel_.firstTeamText_StringAttributeData)) {
            object.setFirstTeamText(this.firstTeamText_StringAttributeData.toString(object.getContext()));
        }
        StringAttributeData stringAttributeData3 = this.secondTeamText_StringAttributeData;
        if (stringAttributeData3 == null ? scoreEpoxyModelModel_.secondTeamText_StringAttributeData != null : !stringAttributeData3.equals(scoreEpoxyModelModel_.secondTeamText_StringAttributeData)) {
            object.setSecondTeamText(this.secondTeamText_StringAttributeData.toString(object.getContext()));
        }
        int i4 = this.backgroundToFirstTeam_Int;
        if (i4 != scoreEpoxyModelModel_.backgroundToFirstTeam_Int) {
            object.setBackgroundToFirstTeam(i4);
        }
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(final ScoreEpoxyModel object, int position) {
        OnModelBoundListener<ScoreEpoxyModelModel_, ScoreEpoxyModel> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.epoxyScoreDetail.ScoreEpoxyModelModelBuilder
    public ScoreEpoxyModelModel_ onBind(OnModelBoundListener<ScoreEpoxyModelModel_, ScoreEpoxyModel> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(ScoreEpoxyModel object) {
        super.unbind((ScoreEpoxyModelModel_) object);
        OnModelUnboundListener<ScoreEpoxyModelModel_, ScoreEpoxyModel> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
    }

    @Override // com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.epoxyScoreDetail.ScoreEpoxyModelModelBuilder
    public ScoreEpoxyModelModel_ onUnbind(OnModelUnboundListener<ScoreEpoxyModelModel_, ScoreEpoxyModel> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final ScoreEpoxyModel object) {
        OnModelVisibilityStateChangedListener<ScoreEpoxyModelModel_, ScoreEpoxyModel> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.epoxyScoreDetail.ScoreEpoxyModelModelBuilder
    public ScoreEpoxyModelModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<ScoreEpoxyModelModel_, ScoreEpoxyModel> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final ScoreEpoxyModel object) {
        OnModelVisibilityChangedListener<ScoreEpoxyModelModel_, ScoreEpoxyModel> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.epoxyScoreDetail.ScoreEpoxyModelModelBuilder
    public ScoreEpoxyModelModel_ onVisibilityChanged(OnModelVisibilityChangedListener<ScoreEpoxyModelModel_, ScoreEpoxyModel> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.epoxyScoreDetail.ScoreEpoxyModelModelBuilder
    public ScoreEpoxyModelModel_ backgroundToFirstTeam(int backgroundToFirstTeam) {
        onMutation();
        this.backgroundToFirstTeam_Int = backgroundToFirstTeam;
        return this;
    }

    public int backgroundToFirstTeam() {
        return this.backgroundToFirstTeam_Int;
    }

    @Override // com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.epoxyScoreDetail.ScoreEpoxyModelModelBuilder
    public ScoreEpoxyModelModel_ backgroundToSecondTeam(int backgroundToSecondTeam) {
        onMutation();
        this.backgroundToSecondTeam_Int = backgroundToSecondTeam;
        return this;
    }

    public int backgroundToSecondTeam() {
        return this.backgroundToSecondTeam_Int;
    }

    @Override // com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.epoxyScoreDetail.ScoreEpoxyModelModelBuilder
    public ScoreEpoxyModelModel_ textColorToFirstTeam(int textColorToFirstTeam) {
        onMutation();
        this.textColorToFirstTeam_Int = textColorToFirstTeam;
        return this;
    }

    public int textColorToFirstTeam() {
        return this.textColorToFirstTeam_Int;
    }

    @Override // com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.epoxyScoreDetail.ScoreEpoxyModelModelBuilder
    public ScoreEpoxyModelModel_ textColorToSecondTeam(int textColorToSecondTeam) {
        onMutation();
        this.textColorToSecondTeam_Int = textColorToSecondTeam;
        return this;
    }

    public int textColorToSecondTeam() {
        return this.textColorToSecondTeam_Int;
    }

    public CharSequence getTitle(Context context) {
        return this.title_StringAttributeData.toString(context);
    }

    @Override // com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.epoxyScoreDetail.ScoreEpoxyModelModelBuilder
    public ScoreEpoxyModelModel_ title(CharSequence title) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(4);
        if (title == null) {
            throw new IllegalArgumentException("title cannot be null");
        }
        this.title_StringAttributeData.setValue(title);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.epoxyScoreDetail.ScoreEpoxyModelModelBuilder
    public ScoreEpoxyModelModel_ title(int stringRes) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(4);
        this.title_StringAttributeData.setValue(stringRes);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.epoxyScoreDetail.ScoreEpoxyModelModelBuilder
    public ScoreEpoxyModelModel_ title(int stringRes, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(4);
        this.title_StringAttributeData.setValue(stringRes, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.epoxyScoreDetail.ScoreEpoxyModelModelBuilder
    public ScoreEpoxyModelModel_ titleQuantityRes(int pluralRes, int quantity, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(4);
        this.title_StringAttributeData.setValue(pluralRes, quantity, formatArgs);
        return this;
    }

    public CharSequence getFirstTeamText(Context context) {
        return this.firstTeamText_StringAttributeData.toString(context);
    }

    @Override // com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.epoxyScoreDetail.ScoreEpoxyModelModelBuilder
    public ScoreEpoxyModelModel_ firstTeamText(CharSequence firstTeamText) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(5);
        if (firstTeamText == null) {
            throw new IllegalArgumentException("firstTeamText cannot be null");
        }
        this.firstTeamText_StringAttributeData.setValue(firstTeamText);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.epoxyScoreDetail.ScoreEpoxyModelModelBuilder
    public ScoreEpoxyModelModel_ firstTeamText(int stringRes) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(5);
        this.firstTeamText_StringAttributeData.setValue(stringRes);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.epoxyScoreDetail.ScoreEpoxyModelModelBuilder
    public ScoreEpoxyModelModel_ firstTeamText(int stringRes, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(5);
        this.firstTeamText_StringAttributeData.setValue(stringRes, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.epoxyScoreDetail.ScoreEpoxyModelModelBuilder
    public ScoreEpoxyModelModel_ firstTeamTextQuantityRes(int pluralRes, int quantity, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(5);
        this.firstTeamText_StringAttributeData.setValue(pluralRes, quantity, formatArgs);
        return this;
    }

    public CharSequence getSecondTeamText(Context context) {
        return this.secondTeamText_StringAttributeData.toString(context);
    }

    @Override // com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.epoxyScoreDetail.ScoreEpoxyModelModelBuilder
    public ScoreEpoxyModelModel_ secondTeamText(CharSequence secondTeamText) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(6);
        if (secondTeamText == null) {
            throw new IllegalArgumentException("secondTeamText cannot be null");
        }
        this.secondTeamText_StringAttributeData.setValue(secondTeamText);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.epoxyScoreDetail.ScoreEpoxyModelModelBuilder
    public ScoreEpoxyModelModel_ secondTeamText(int stringRes) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(6);
        this.secondTeamText_StringAttributeData.setValue(stringRes);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.epoxyScoreDetail.ScoreEpoxyModelModelBuilder
    public ScoreEpoxyModelModel_ secondTeamText(int stringRes, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(6);
        this.secondTeamText_StringAttributeData.setValue(stringRes, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.epoxyScoreDetail.ScoreEpoxyModelModelBuilder
    public ScoreEpoxyModelModel_ secondTeamTextQuantityRes(int pluralRes, int quantity, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(6);
        this.secondTeamText_StringAttributeData.setValue(pluralRes, quantity, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.epoxyScoreDetail.ScoreEpoxyModelModelBuilder
    /* renamed from: id */
    public ScoreEpoxyModelModel_ mo6831id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.epoxyScoreDetail.ScoreEpoxyModelModelBuilder
    /* renamed from: id */
    public ScoreEpoxyModelModel_ mo6836id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.epoxyScoreDetail.ScoreEpoxyModelModelBuilder
    /* renamed from: id */
    public ScoreEpoxyModelModel_ mo6832id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.epoxyScoreDetail.ScoreEpoxyModelModelBuilder
    /* renamed from: id */
    public ScoreEpoxyModelModel_ mo6833id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.epoxyScoreDetail.ScoreEpoxyModelModelBuilder
    /* renamed from: id */
    public ScoreEpoxyModelModel_ mo6835id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.epoxyScoreDetail.ScoreEpoxyModelModelBuilder
    /* renamed from: id */
    public ScoreEpoxyModelModel_ mo6834id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<ScoreEpoxyModel> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.epoxyScoreDetail.ScoreEpoxyModelModelBuilder
    /* renamed from: spanSizeOverride */
    public ScoreEpoxyModelModel_ mo6837spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<ScoreEpoxyModel> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<ScoreEpoxyModel> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<ScoreEpoxyModel> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<ScoreEpoxyModel> reset() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        this.assignedAttributes_epoxyGeneratedModel.clear();
        this.backgroundToFirstTeam_Int = 0;
        this.backgroundToSecondTeam_Int = 0;
        this.textColorToFirstTeam_Int = 0;
        this.textColorToSecondTeam_Int = 0;
        this.title_StringAttributeData = new StringAttributeData();
        this.firstTeamText_StringAttributeData = new StringAttributeData();
        this.secondTeamText_StringAttributeData = new StringAttributeData();
        super.reset();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if ((o instanceof ScoreEpoxyModelModel_) && super.equals(o)) {
            ScoreEpoxyModelModel_ scoreEpoxyModelModel_ = (ScoreEpoxyModelModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (scoreEpoxyModelModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (scoreEpoxyModelModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (scoreEpoxyModelModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) == (scoreEpoxyModelModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null) && this.backgroundToFirstTeam_Int == scoreEpoxyModelModel_.backgroundToFirstTeam_Int && this.backgroundToSecondTeam_Int == scoreEpoxyModelModel_.backgroundToSecondTeam_Int && this.textColorToFirstTeam_Int == scoreEpoxyModelModel_.textColorToFirstTeam_Int && this.textColorToSecondTeam_Int == scoreEpoxyModelModel_.textColorToSecondTeam_Int) {
                StringAttributeData stringAttributeData = this.title_StringAttributeData;
                if (stringAttributeData == null ? scoreEpoxyModelModel_.title_StringAttributeData == null : stringAttributeData.equals(scoreEpoxyModelModel_.title_StringAttributeData)) {
                    StringAttributeData stringAttributeData2 = this.firstTeamText_StringAttributeData;
                    if (stringAttributeData2 == null ? scoreEpoxyModelModel_.firstTeamText_StringAttributeData == null : stringAttributeData2.equals(scoreEpoxyModelModel_.firstTeamText_StringAttributeData)) {
                        StringAttributeData stringAttributeData3 = this.secondTeamText_StringAttributeData;
                        StringAttributeData stringAttributeData4 = scoreEpoxyModelModel_.secondTeamText_StringAttributeData;
                        return stringAttributeData3 == null ? stringAttributeData4 == null : stringAttributeData3.equals(stringAttributeData4);
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        int hashCode = ((((((((((((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null ? 0 : 1)) * 31) + this.backgroundToFirstTeam_Int) * 31) + this.backgroundToSecondTeam_Int) * 31) + this.textColorToFirstTeam_Int) * 31) + this.textColorToSecondTeam_Int) * 31;
        StringAttributeData stringAttributeData = this.title_StringAttributeData;
        int hashCode2 = (hashCode + (stringAttributeData != null ? stringAttributeData.hashCode() : 0)) * 31;
        StringAttributeData stringAttributeData2 = this.firstTeamText_StringAttributeData;
        int hashCode3 = (hashCode2 + (stringAttributeData2 != null ? stringAttributeData2.hashCode() : 0)) * 31;
        StringAttributeData stringAttributeData3 = this.secondTeamText_StringAttributeData;
        return hashCode3 + (stringAttributeData3 != null ? stringAttributeData3.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "ScoreEpoxyModelModel_{backgroundToFirstTeam_Int=" + this.backgroundToFirstTeam_Int + ", backgroundToSecondTeam_Int=" + this.backgroundToSecondTeam_Int + ", textColorToFirstTeam_Int=" + this.textColorToFirstTeam_Int + ", textColorToSecondTeam_Int=" + this.textColorToSecondTeam_Int + ", title_StringAttributeData=" + this.title_StringAttributeData + ", firstTeamText_StringAttributeData=" + this.firstTeamText_StringAttributeData + ", secondTeamText_StringAttributeData=" + this.secondTeamText_StringAttributeData + "}" + super.toString();
    }
}
