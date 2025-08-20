package com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy;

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
import com.softlabs.bet20.architecture.features.accountVerification.domain.UserItem;
import com.softlabs.bet20.architecture.features.accountVerification.domain.VerificationStatus;
import java.util.BitSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
/* loaded from: classes5.dex */
public class DocumentItemModel_ extends EpoxyModel<DocumentItem> implements GeneratedModel<DocumentItem>, DocumentItemModelBuilder {
    private UserItem clickTrashIcon_UserItem;
    private OnModelBoundListener<DocumentItemModel_, DocumentItem> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<DocumentItemModel_, DocumentItem> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<DocumentItemModel_, DocumentItem> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<DocumentItemModel_, DocumentItem> onModelVisibilityStateChangedListener_epoxyGeneratedModel;
    private VerificationStatus status_VerificationStatus;
    private final BitSet assignedAttributes_epoxyGeneratedModel = new BitSet(9);
    private String clickQuestionIcon_String = null;
    private Function0<Unit> clickRemoveCircle_Function0 = null;
    private Function0<Unit> clickRefreshIcon_Function0 = null;
    private Function0<Unit> clickDocumentItem_Function0 = null;
    private Boolean isShowAnimation_Boolean = null;
    private StringAttributeData title_StringAttributeData = new StringAttributeData();
    private StringAttributeData updateAt_StringAttributeData = new StringAttributeData((CharSequence) null);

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

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.DocumentItemModelBuilder
    public /* bridge */ /* synthetic */ DocumentItemModelBuilder clickDocumentItem(Function0 clickDocumentItem) {
        return clickDocumentItem((Function0<Unit>) clickDocumentItem);
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.DocumentItemModelBuilder
    public /* bridge */ /* synthetic */ DocumentItemModelBuilder clickRefreshIcon(Function0 clickRefreshIcon) {
        return clickRefreshIcon((Function0<Unit>) clickRefreshIcon);
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.DocumentItemModelBuilder
    public /* bridge */ /* synthetic */ DocumentItemModelBuilder clickRemoveCircle(Function0 clickRemoveCircle) {
        return clickRemoveCircle((Function0<Unit>) clickRemoveCircle);
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.DocumentItemModelBuilder
    public /* bridge */ /* synthetic */ DocumentItemModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<DocumentItemModel_, DocumentItem>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.DocumentItemModelBuilder
    public /* bridge */ /* synthetic */ DocumentItemModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<DocumentItemModel_, DocumentItem>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.DocumentItemModelBuilder
    public /* bridge */ /* synthetic */ DocumentItemModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<DocumentItemModel_, DocumentItem>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.DocumentItemModelBuilder
    public /* bridge */ /* synthetic */ DocumentItemModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<DocumentItemModel_, DocumentItem>) listener);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void addTo(EpoxyController controller) {
        super.addTo(controller);
        addWithDebugValidation(controller);
        if (!this.assignedAttributes_epoxyGeneratedModel.get(3)) {
            throw new IllegalStateException("A value is required for setClickTrashIcon");
        }
        if (!this.assignedAttributes_epoxyGeneratedModel.get(7)) {
            throw new IllegalStateException("A value is required for setTitle");
        }
        if (!this.assignedAttributes_epoxyGeneratedModel.get(0)) {
            throw new IllegalStateException("A value is required for setStatus");
        }
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public DocumentItem buildView(ViewGroup parent) {
        DocumentItem documentItem = new DocumentItem(parent.getContext());
        documentItem.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        return documentItem;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final DocumentItem object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final DocumentItem object) {
        super.bind((DocumentItemModel_) object);
        object.setClickTrashIcon(this.clickTrashIcon_UserItem);
        object.setClickQuestionIcon(this.clickQuestionIcon_String);
        object.setClickDocumentItem(this.clickDocumentItem_Function0);
        object.setTitle(this.title_StringAttributeData.toString(object.getContext()));
        object.setUpdateAt(this.updateAt_StringAttributeData.toString(object.getContext()));
        object.setClickRemoveCircle(this.clickRemoveCircle_Function0);
        object.setClickRefreshIcon(this.clickRefreshIcon_Function0);
        object.isShowAnimation(this.isShowAnimation_Boolean);
        object.setStatus(this.status_VerificationStatus);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final DocumentItem object, EpoxyModel previousModel) {
        if (!(previousModel instanceof DocumentItemModel_)) {
            bind(object);
            return;
        }
        DocumentItemModel_ documentItemModel_ = (DocumentItemModel_) previousModel;
        super.bind((DocumentItemModel_) object);
        UserItem userItem = this.clickTrashIcon_UserItem;
        if (userItem == null ? documentItemModel_.clickTrashIcon_UserItem != null : !userItem.equals(documentItemModel_.clickTrashIcon_UserItem)) {
            object.setClickTrashIcon(this.clickTrashIcon_UserItem);
        }
        String str = this.clickQuestionIcon_String;
        if (str == null ? documentItemModel_.clickQuestionIcon_String != null : !str.equals(documentItemModel_.clickQuestionIcon_String)) {
            object.setClickQuestionIcon(this.clickQuestionIcon_String);
        }
        Function0<Unit> function0 = this.clickDocumentItem_Function0;
        if (function0 == null ? documentItemModel_.clickDocumentItem_Function0 != null : !function0.equals(documentItemModel_.clickDocumentItem_Function0)) {
            object.setClickDocumentItem(this.clickDocumentItem_Function0);
        }
        StringAttributeData stringAttributeData = this.title_StringAttributeData;
        if (stringAttributeData == null ? documentItemModel_.title_StringAttributeData != null : !stringAttributeData.equals(documentItemModel_.title_StringAttributeData)) {
            object.setTitle(this.title_StringAttributeData.toString(object.getContext()));
        }
        StringAttributeData stringAttributeData2 = this.updateAt_StringAttributeData;
        if (stringAttributeData2 == null ? documentItemModel_.updateAt_StringAttributeData != null : !stringAttributeData2.equals(documentItemModel_.updateAt_StringAttributeData)) {
            object.setUpdateAt(this.updateAt_StringAttributeData.toString(object.getContext()));
        }
        Function0<Unit> function02 = this.clickRemoveCircle_Function0;
        if (function02 == null ? documentItemModel_.clickRemoveCircle_Function0 != null : !function02.equals(documentItemModel_.clickRemoveCircle_Function0)) {
            object.setClickRemoveCircle(this.clickRemoveCircle_Function0);
        }
        Function0<Unit> function03 = this.clickRefreshIcon_Function0;
        if (function03 == null ? documentItemModel_.clickRefreshIcon_Function0 != null : !function03.equals(documentItemModel_.clickRefreshIcon_Function0)) {
            object.setClickRefreshIcon(this.clickRefreshIcon_Function0);
        }
        Boolean bool = this.isShowAnimation_Boolean;
        if (bool == null ? documentItemModel_.isShowAnimation_Boolean != null : !bool.equals(documentItemModel_.isShowAnimation_Boolean)) {
            object.isShowAnimation(this.isShowAnimation_Boolean);
        }
        VerificationStatus verificationStatus = this.status_VerificationStatus;
        VerificationStatus verificationStatus2 = documentItemModel_.status_VerificationStatus;
        if (verificationStatus != null) {
            if (verificationStatus.equals(verificationStatus2)) {
                return;
            }
        } else if (verificationStatus2 == null) {
            return;
        }
        object.setStatus(this.status_VerificationStatus);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(final DocumentItem object, int position) {
        OnModelBoundListener<DocumentItemModel_, DocumentItem> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.DocumentItemModelBuilder
    public DocumentItemModel_ onBind(OnModelBoundListener<DocumentItemModel_, DocumentItem> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(DocumentItem object) {
        super.unbind((DocumentItemModel_) object);
        OnModelUnboundListener<DocumentItemModel_, DocumentItem> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
        object.setClickQuestionIcon(null);
        object.setClickRemoveCircle(null);
        object.setClickRefreshIcon(null);
        object.setClickDocumentItem(null);
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.DocumentItemModelBuilder
    public DocumentItemModel_ onUnbind(OnModelUnboundListener<DocumentItemModel_, DocumentItem> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final DocumentItem object) {
        OnModelVisibilityStateChangedListener<DocumentItemModel_, DocumentItem> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.DocumentItemModelBuilder
    public DocumentItemModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<DocumentItemModel_, DocumentItem> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final DocumentItem object) {
        OnModelVisibilityChangedListener<DocumentItemModel_, DocumentItem> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.DocumentItemModelBuilder
    public DocumentItemModel_ onVisibilityChanged(OnModelVisibilityChangedListener<DocumentItemModel_, DocumentItem> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.DocumentItemModelBuilder
    public DocumentItemModel_ status(VerificationStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("status cannot be null");
        }
        this.assignedAttributes_epoxyGeneratedModel.set(0);
        onMutation();
        this.status_VerificationStatus = status;
        return this;
    }

    public VerificationStatus status() {
        return this.status_VerificationStatus;
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.DocumentItemModelBuilder
    public DocumentItemModel_ clickQuestionIcon(String clickQuestionIcon) {
        onMutation();
        this.clickQuestionIcon_String = clickQuestionIcon;
        return this;
    }

    public String clickQuestionIcon() {
        return this.clickQuestionIcon_String;
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.DocumentItemModelBuilder
    public DocumentItemModel_ clickRemoveCircle(Function0<Unit> clickRemoveCircle) {
        onMutation();
        this.clickRemoveCircle_Function0 = clickRemoveCircle;
        return this;
    }

    public Function0<Unit> clickRemoveCircle() {
        return this.clickRemoveCircle_Function0;
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.DocumentItemModelBuilder
    public DocumentItemModel_ clickTrashIcon(UserItem clickTrashIcon) {
        if (clickTrashIcon == null) {
            throw new IllegalArgumentException("clickTrashIcon cannot be null");
        }
        this.assignedAttributes_epoxyGeneratedModel.set(3);
        onMutation();
        this.clickTrashIcon_UserItem = clickTrashIcon;
        return this;
    }

    public UserItem clickTrashIcon() {
        return this.clickTrashIcon_UserItem;
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.DocumentItemModelBuilder
    public DocumentItemModel_ clickRefreshIcon(Function0<Unit> clickRefreshIcon) {
        onMutation();
        this.clickRefreshIcon_Function0 = clickRefreshIcon;
        return this;
    }

    public Function0<Unit> clickRefreshIcon() {
        return this.clickRefreshIcon_Function0;
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.DocumentItemModelBuilder
    public DocumentItemModel_ clickDocumentItem(Function0<Unit> clickDocumentItem) {
        onMutation();
        this.clickDocumentItem_Function0 = clickDocumentItem;
        return this;
    }

    public Function0<Unit> clickDocumentItem() {
        return this.clickDocumentItem_Function0;
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.DocumentItemModelBuilder
    public DocumentItemModel_ isShowAnimation(Boolean isShowAnimation) {
        onMutation();
        this.isShowAnimation_Boolean = isShowAnimation;
        return this;
    }

    public Boolean isShowAnimation() {
        return this.isShowAnimation_Boolean;
    }

    public CharSequence getTitle(Context context) {
        return this.title_StringAttributeData.toString(context);
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.DocumentItemModelBuilder
    public DocumentItemModel_ title(CharSequence title) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(7);
        if (title == null) {
            throw new IllegalArgumentException("title cannot be null");
        }
        this.title_StringAttributeData.setValue(title);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.DocumentItemModelBuilder
    public DocumentItemModel_ title(int stringRes) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(7);
        this.title_StringAttributeData.setValue(stringRes);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.DocumentItemModelBuilder
    public DocumentItemModel_ title(int stringRes, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(7);
        this.title_StringAttributeData.setValue(stringRes, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.DocumentItemModelBuilder
    public DocumentItemModel_ titleQuantityRes(int pluralRes, int quantity, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(7);
        this.title_StringAttributeData.setValue(pluralRes, quantity, formatArgs);
        return this;
    }

    public CharSequence getUpdateAt(Context context) {
        return this.updateAt_StringAttributeData.toString(context);
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.DocumentItemModelBuilder
    public DocumentItemModel_ updateAt(CharSequence updateAt) {
        onMutation();
        this.updateAt_StringAttributeData.setValue(updateAt);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.DocumentItemModelBuilder
    public DocumentItemModel_ updateAt(int stringRes) {
        onMutation();
        this.updateAt_StringAttributeData.setValue(stringRes);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.DocumentItemModelBuilder
    public DocumentItemModel_ updateAt(int stringRes, Object... formatArgs) {
        onMutation();
        this.updateAt_StringAttributeData.setValue(stringRes, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.DocumentItemModelBuilder
    public DocumentItemModel_ updateAtQuantityRes(int pluralRes, int quantity, Object... formatArgs) {
        onMutation();
        this.updateAt_StringAttributeData.setValue(pluralRes, quantity, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.DocumentItemModelBuilder
    /* renamed from: id */
    public DocumentItemModel_ mo6650id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.DocumentItemModelBuilder
    /* renamed from: id */
    public DocumentItemModel_ mo6655id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.DocumentItemModelBuilder
    /* renamed from: id */
    public DocumentItemModel_ mo6651id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.DocumentItemModelBuilder
    /* renamed from: id */
    public DocumentItemModel_ mo6652id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.DocumentItemModelBuilder
    /* renamed from: id */
    public DocumentItemModel_ mo6654id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.DocumentItemModelBuilder
    /* renamed from: id */
    public DocumentItemModel_ mo6653id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<DocumentItem> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.DocumentItemModelBuilder
    /* renamed from: spanSizeOverride */
    public DocumentItemModel_ mo6656spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<DocumentItem> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<DocumentItem> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<DocumentItem> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<DocumentItem> reset() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        this.assignedAttributes_epoxyGeneratedModel.clear();
        this.status_VerificationStatus = null;
        this.clickQuestionIcon_String = null;
        this.clickRemoveCircle_Function0 = null;
        this.clickTrashIcon_UserItem = null;
        this.clickRefreshIcon_Function0 = null;
        this.clickDocumentItem_Function0 = null;
        this.isShowAnimation_Boolean = null;
        this.title_StringAttributeData = new StringAttributeData();
        this.updateAt_StringAttributeData = new StringAttributeData((CharSequence) null);
        super.reset();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if ((o instanceof DocumentItemModel_) && super.equals(o)) {
            DocumentItemModel_ documentItemModel_ = (DocumentItemModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (documentItemModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (documentItemModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (documentItemModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) != (documentItemModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            VerificationStatus verificationStatus = this.status_VerificationStatus;
            if (verificationStatus == null ? documentItemModel_.status_VerificationStatus == null : verificationStatus.equals(documentItemModel_.status_VerificationStatus)) {
                String str = this.clickQuestionIcon_String;
                if (str == null ? documentItemModel_.clickQuestionIcon_String == null : str.equals(documentItemModel_.clickQuestionIcon_String)) {
                    Function0<Unit> function0 = this.clickRemoveCircle_Function0;
                    if (function0 == null ? documentItemModel_.clickRemoveCircle_Function0 == null : function0.equals(documentItemModel_.clickRemoveCircle_Function0)) {
                        UserItem userItem = this.clickTrashIcon_UserItem;
                        if (userItem == null ? documentItemModel_.clickTrashIcon_UserItem == null : userItem.equals(documentItemModel_.clickTrashIcon_UserItem)) {
                            Function0<Unit> function02 = this.clickRefreshIcon_Function0;
                            if (function02 == null ? documentItemModel_.clickRefreshIcon_Function0 == null : function02.equals(documentItemModel_.clickRefreshIcon_Function0)) {
                                Function0<Unit> function03 = this.clickDocumentItem_Function0;
                                if (function03 == null ? documentItemModel_.clickDocumentItem_Function0 == null : function03.equals(documentItemModel_.clickDocumentItem_Function0)) {
                                    Boolean bool = this.isShowAnimation_Boolean;
                                    if (bool == null ? documentItemModel_.isShowAnimation_Boolean == null : bool.equals(documentItemModel_.isShowAnimation_Boolean)) {
                                        StringAttributeData stringAttributeData = this.title_StringAttributeData;
                                        if (stringAttributeData == null ? documentItemModel_.title_StringAttributeData == null : stringAttributeData.equals(documentItemModel_.title_StringAttributeData)) {
                                            StringAttributeData stringAttributeData2 = this.updateAt_StringAttributeData;
                                            StringAttributeData stringAttributeData3 = documentItemModel_.updateAt_StringAttributeData;
                                            return stringAttributeData2 == null ? stringAttributeData3 == null : stringAttributeData2.equals(stringAttributeData3);
                                        }
                                        return false;
                                    }
                                    return false;
                                }
                                return false;
                            }
                            return false;
                        }
                        return false;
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
        int hashCode = ((((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null ? 0 : 1)) * 31;
        VerificationStatus verificationStatus = this.status_VerificationStatus;
        int hashCode2 = (hashCode + (verificationStatus != null ? verificationStatus.hashCode() : 0)) * 31;
        String str = this.clickQuestionIcon_String;
        int hashCode3 = (hashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        Function0<Unit> function0 = this.clickRemoveCircle_Function0;
        int hashCode4 = (hashCode3 + (function0 != null ? function0.hashCode() : 0)) * 31;
        UserItem userItem = this.clickTrashIcon_UserItem;
        int hashCode5 = (hashCode4 + (userItem != null ? userItem.hashCode() : 0)) * 31;
        Function0<Unit> function02 = this.clickRefreshIcon_Function0;
        int hashCode6 = (hashCode5 + (function02 != null ? function02.hashCode() : 0)) * 31;
        Function0<Unit> function03 = this.clickDocumentItem_Function0;
        int hashCode7 = (hashCode6 + (function03 != null ? function03.hashCode() : 0)) * 31;
        Boolean bool = this.isShowAnimation_Boolean;
        int hashCode8 = (hashCode7 + (bool != null ? bool.hashCode() : 0)) * 31;
        StringAttributeData stringAttributeData = this.title_StringAttributeData;
        int hashCode9 = (hashCode8 + (stringAttributeData != null ? stringAttributeData.hashCode() : 0)) * 31;
        StringAttributeData stringAttributeData2 = this.updateAt_StringAttributeData;
        return hashCode9 + (stringAttributeData2 != null ? stringAttributeData2.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "DocumentItemModel_{status_VerificationStatus=" + this.status_VerificationStatus + ", clickQuestionIcon_String=" + this.clickQuestionIcon_String + ", clickTrashIcon_UserItem=" + this.clickTrashIcon_UserItem + ", isShowAnimation_Boolean=" + this.isShowAnimation_Boolean + ", title_StringAttributeData=" + this.title_StringAttributeData + ", updateAt_StringAttributeData=" + this.updateAt_StringAttributeData + "}" + super.toString();
    }
}
