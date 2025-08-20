package com.softlabs.bet20.architecture.features.lobby.presentation.epoxy;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.utils.ImageViewUtilsKt;
import com.softlabs.bet20.architecture.core.view.utils.ListenersUtil;
import com.softlabs.bet20.databinding.ItemLobbyDefaultBannerBinding;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: LobbyBannerItemView.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0011B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0018\u0010\n\u001a\u00020\u000b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\rH\u0007J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/softlabs/bet20/architecture/features/lobby/presentation/epoxy/LobbyBannerItemView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "binding", "Lcom/softlabs/bet20/databinding/ItemLobbyDefaultBannerBinding;", "setClickAction", "", "action", "Lkotlin/Function0;", "setData", "data", "Lcom/softlabs/bet20/architecture/features/lobby/presentation/epoxy/LobbyBannerItemView$LobbyBannerData;", "LobbyBannerData", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class LobbyBannerItemView extends FrameLayout {
    public static final int $stable = 8;
    private final ItemLobbyDefaultBannerBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LobbyBannerItemView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        ImageViewUtilsKt.inflateSelf(this, R.layout.item_lobby_default_banner);
        ItemLobbyDefaultBannerBinding bind = ItemLobbyDefaultBannerBinding.bind(this);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
        bind.getRoot().setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LobbyBannerItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        ImageViewUtilsKt.inflateSelf(this, R.layout.item_lobby_default_banner);
        ItemLobbyDefaultBannerBinding bind = ItemLobbyDefaultBannerBinding.bind(this);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
        bind.getRoot().setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
    }

    public final void setData(LobbyBannerData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.binding.bannerHeader.setText(data.getHeaderResource());
        this.binding.bannerLabel.setText(data.getLabelResource());
        if (data.isFullBannerImage()) {
            ImageView rightSideBannerImg = this.binding.rightSideBannerImg;
            Intrinsics.checkNotNullExpressionValue(rightSideBannerImg, "rightSideBannerImg");
            rightSideBannerImg.setVisibility(8);
            ImageView fullBannerImg = this.binding.fullBannerImg;
            Intrinsics.checkNotNullExpressionValue(fullBannerImg, "fullBannerImg");
            fullBannerImg.setVisibility(0);
            this.binding.fullBannerImg.setImageDrawable(ContextCompat.getDrawable(getContext(), data.getImageResource()));
        } else {
            ImageView rightSideBannerImg2 = this.binding.rightSideBannerImg;
            Intrinsics.checkNotNullExpressionValue(rightSideBannerImg2, "rightSideBannerImg");
            rightSideBannerImg2.setVisibility(0);
            ImageView fullBannerImg2 = this.binding.fullBannerImg;
            Intrinsics.checkNotNullExpressionValue(fullBannerImg2, "fullBannerImg");
            fullBannerImg2.setVisibility(8);
            this.binding.rightSideBannerImg.setImageDrawable(ContextCompat.getDrawable(getContext(), data.getImageResource()));
        }
        ImageView badgeNewImage = this.binding.badgeNewImage;
        Intrinsics.checkNotNullExpressionValue(badgeNewImage, "badgeNewImage");
        badgeNewImage.setVisibility(data.isActiveBadgeNew() ? 0 : 8);
    }

    public final void setClickAction(final Function0<Unit> function0) {
        this.binding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyBannerItemView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LobbyBannerItemView.setClickAction$lambda$0(Function0.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setClickAction$lambda$0(Function0 function0, View view) {
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* compiled from: LobbyBannerItemView.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J;\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/softlabs/bet20/architecture/features/lobby/presentation/epoxy/LobbyBannerItemView$LobbyBannerData;", "", "headerResource", "", "labelResource", "imageResource", "isFullBannerImage", "", "isActiveBadgeNew", "(IIIZZ)V", "getHeaderResource", "()I", "getImageResource", "()Z", "getLabelResource", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class LobbyBannerData {
        public static final int $stable = 0;
        private final int headerResource;
        private final int imageResource;
        private final boolean isActiveBadgeNew;
        private final boolean isFullBannerImage;
        private final int labelResource;

        public static /* synthetic */ LobbyBannerData copy$default(LobbyBannerData lobbyBannerData, int i, int i2, int i3, boolean z, boolean z2, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = lobbyBannerData.headerResource;
            }
            if ((i4 & 2) != 0) {
                i2 = lobbyBannerData.labelResource;
            }
            int i5 = i2;
            if ((i4 & 4) != 0) {
                i3 = lobbyBannerData.imageResource;
            }
            int i6 = i3;
            if ((i4 & 8) != 0) {
                z = lobbyBannerData.isFullBannerImage;
            }
            boolean z3 = z;
            if ((i4 & 16) != 0) {
                z2 = lobbyBannerData.isActiveBadgeNew;
            }
            return lobbyBannerData.copy(i, i5, i6, z3, z2);
        }

        public final int component1() {
            return this.headerResource;
        }

        public final int component2() {
            return this.labelResource;
        }

        public final int component3() {
            return this.imageResource;
        }

        public final boolean component4() {
            return this.isFullBannerImage;
        }

        public final boolean component5() {
            return this.isActiveBadgeNew;
        }

        public final LobbyBannerData copy(int i, int i2, int i3, boolean z, boolean z2) {
            return new LobbyBannerData(i, i2, i3, z, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof LobbyBannerData) {
                LobbyBannerData lobbyBannerData = (LobbyBannerData) obj;
                return this.headerResource == lobbyBannerData.headerResource && this.labelResource == lobbyBannerData.labelResource && this.imageResource == lobbyBannerData.imageResource && this.isFullBannerImage == lobbyBannerData.isFullBannerImage && this.isActiveBadgeNew == lobbyBannerData.isActiveBadgeNew;
            }
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public int hashCode() {
            int i = ((((this.headerResource * 31) + this.labelResource) * 31) + this.imageResource) * 31;
            boolean z = this.isFullBannerImage;
            int i2 = z;
            if (z != 0) {
                i2 = 1;
            }
            int i3 = (i + i2) * 31;
            boolean z2 = this.isActiveBadgeNew;
            return i3 + (z2 ? 1 : z2 ? 1 : 0);
        }

        public String toString() {
            int i = this.headerResource;
            int i2 = this.labelResource;
            int i3 = this.imageResource;
            boolean z = this.isFullBannerImage;
            boolean z2 = this.isActiveBadgeNew;
            return "LobbyBannerData(headerResource=" + i + ", labelResource=" + i2 + ", imageResource=" + i3 + ", isFullBannerImage=" + z + ", isActiveBadgeNew=" + z2 + ")";
        }

        public LobbyBannerData(int i, int i2, int i3, boolean z, boolean z2) {
            this.headerResource = i;
            this.labelResource = i2;
            this.imageResource = i3;
            this.isFullBannerImage = z;
            this.isActiveBadgeNew = z2;
        }

        public /* synthetic */ LobbyBannerData(int i, int i2, int i3, boolean z, boolean z2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, i2, i3, (i4 & 8) != 0 ? false : z, (i4 & 16) != 0 ? false : z2);
        }

        public final int getHeaderResource() {
            return this.headerResource;
        }

        public final int getLabelResource() {
            return this.labelResource;
        }

        public final int getImageResource() {
            return this.imageResource;
        }

        public final boolean isFullBannerImage() {
            return this.isFullBannerImage;
        }

        public final boolean isActiveBadgeNew() {
            return this.isActiveBadgeNew;
        }
    }
}
