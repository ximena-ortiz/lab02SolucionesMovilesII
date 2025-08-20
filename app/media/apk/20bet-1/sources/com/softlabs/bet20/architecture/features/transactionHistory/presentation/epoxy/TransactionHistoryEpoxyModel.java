package com.softlabs.bet20.architecture.features.transactionHistory.presentation.epoxy;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.utils.ViewBindingKotlinModel;
import com.softlabs.bet20.architecture.core.view.utils.ViewUtilsKt;
import com.softlabs.bet20.architecture.features.transactionHistory.domain.TransactionHistoryPresentationModel;
import com.softlabs.bet20.databinding.ItemTransactionHistoryBinding;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: TransactionHistoryEpoxyModel.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\u0015\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bHÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\tHÖ\u0001J\f\u0010\u001d\u001a\u00020\n*\u00020\u0002H\u0017R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0003\u0010\f\"\u0004\b\r\u0010\u000eR\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/softlabs/bet20/architecture/features/transactionHistory/presentation/epoxy/TransactionHistoryEpoxyModel;", "Lcom/softlabs/bet20/architecture/core/view/utils/ViewBindingKotlinModel;", "Lcom/softlabs/bet20/databinding/ItemTransactionHistoryBinding;", "isAnimationPlaying", "", "transaction", "Lcom/softlabs/bet20/architecture/features/transactionHistory/domain/TransactionHistoryPresentationModel;", "onClicked", "Lkotlin/Function1;", "", "", "(ZLcom/softlabs/bet20/architecture/features/transactionHistory/domain/TransactionHistoryPresentationModel;Lkotlin/jvm/functions/Function1;)V", "()Z", "setAnimationPlaying", "(Z)V", "getOnClicked", "()Lkotlin/jvm/functions/Function1;", "getTransaction", "()Lcom/softlabs/bet20/architecture/features/transactionHistory/domain/TransactionHistoryPresentationModel;", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "bind", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class TransactionHistoryEpoxyModel extends ViewBindingKotlinModel<ItemTransactionHistoryBinding> {
    public static final int $stable = 8;
    private boolean isAnimationPlaying;
    private final Function1<String, Unit> onClicked;
    private final TransactionHistoryPresentationModel transaction;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TransactionHistoryEpoxyModel copy$default(TransactionHistoryEpoxyModel transactionHistoryEpoxyModel, boolean z, TransactionHistoryPresentationModel transactionHistoryPresentationModel, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            z = transactionHistoryEpoxyModel.isAnimationPlaying;
        }
        if ((i & 2) != 0) {
            transactionHistoryPresentationModel = transactionHistoryEpoxyModel.transaction;
        }
        if ((i & 4) != 0) {
            function1 = transactionHistoryEpoxyModel.onClicked;
        }
        return transactionHistoryEpoxyModel.copy(z, transactionHistoryPresentationModel, function1);
    }

    public final boolean component1() {
        return this.isAnimationPlaying;
    }

    public final TransactionHistoryPresentationModel component2() {
        return this.transaction;
    }

    public final Function1<String, Unit> component3() {
        return this.onClicked;
    }

    public final TransactionHistoryEpoxyModel copy(boolean z, TransactionHistoryPresentationModel transaction, Function1<? super String, Unit> onClicked) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Intrinsics.checkNotNullParameter(onClicked, "onClicked");
        return new TransactionHistoryEpoxyModel(z, transaction, onClicked);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TransactionHistoryEpoxyModel) {
            TransactionHistoryEpoxyModel transactionHistoryEpoxyModel = (TransactionHistoryEpoxyModel) obj;
            return this.isAnimationPlaying == transactionHistoryEpoxyModel.isAnimationPlaying && Intrinsics.areEqual(this.transaction, transactionHistoryEpoxyModel.transaction) && Intrinsics.areEqual(this.onClicked, transactionHistoryEpoxyModel.onClicked);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        boolean z = this.isAnimationPlaying;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        return (((r0 * 31) + this.transaction.hashCode()) * 31) + this.onClicked.hashCode();
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        boolean z = this.isAnimationPlaying;
        TransactionHistoryPresentationModel transactionHistoryPresentationModel = this.transaction;
        Function1<String, Unit> function1 = this.onClicked;
        return "TransactionHistoryEpoxyModel(isAnimationPlaying=" + z + ", transaction=" + transactionHistoryPresentationModel + ", onClicked=" + function1 + ")";
    }

    public final boolean isAnimationPlaying() {
        return this.isAnimationPlaying;
    }

    public final void setAnimationPlaying(boolean z) {
        this.isAnimationPlaying = z;
    }

    public final TransactionHistoryPresentationModel getTransaction() {
        return this.transaction;
    }

    public final Function1<String, Unit> getOnClicked() {
        return this.onClicked;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TransactionHistoryEpoxyModel(boolean z, TransactionHistoryPresentationModel transaction, Function1<? super String, Unit> onClicked) {
        super(R.layout.item_transaction_history);
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Intrinsics.checkNotNullParameter(onClicked, "onClicked");
        this.isAnimationPlaying = z;
        this.transaction = transaction;
        this.onClicked = onClicked;
    }

    @Override // com.softlabs.bet20.architecture.core.view.utils.ViewBindingKotlinModel
    public void bind(final ItemTransactionHistoryBinding itemTransactionHistoryBinding) {
        Intrinsics.checkNotNullParameter(itemTransactionHistoryBinding, "<this>");
        itemTransactionHistoryBinding.typeText.setText(this.transaction.getTypeText());
        itemTransactionHistoryBinding.dateText.setText(this.transaction.getTime());
        itemTransactionHistoryBinding.statusText.setText(this.transaction.getStatus().getStatusText());
        TextView statusText = itemTransactionHistoryBinding.statusText;
        Intrinsics.checkNotNullExpressionValue(statusText, "statusText");
        ViewUtilsKt.setColorToText(statusText, this.transaction.getStatus().getStatusColor());
        TextView statusText2 = itemTransactionHistoryBinding.statusText;
        Intrinsics.checkNotNullExpressionValue(statusText2, "statusText");
        statusText2.setVisibility(this.transaction.getUiConfig().isShowStatus() ? 0 : 8);
        TextView statusLabel = itemTransactionHistoryBinding.statusLabel;
        Intrinsics.checkNotNullExpressionValue(statusLabel, "statusLabel");
        statusLabel.setVisibility(this.transaction.getUiConfig().isShowStatus() ? 0 : 8);
        TextView textView = itemTransactionHistoryBinding.idText;
        String id = this.transaction.getId();
        textView.setText("ID " + id);
        itemTransactionHistoryBinding.amountText.setText(this.transaction.getAmount());
        TextView amountText = itemTransactionHistoryBinding.amountText;
        Intrinsics.checkNotNullExpressionValue(amountText, "amountText");
        ViewUtilsKt.setColorToText(amountText, this.transaction.getUiConfig().getAmountColor());
        itemTransactionHistoryBinding.paymentMethodText.setText(this.transaction.getDetails());
        itemTransactionHistoryBinding.accountBalanceText.setText(String.valueOf(this.transaction.getAccountBalance()));
        itemTransactionHistoryBinding.balanceArrowImage.setImageDrawable(ContextCompat.getDrawable(itemTransactionHistoryBinding.balanceArrowImage.getContext(), this.transaction.getUiConfig().getArrowImage()));
        ImageView balanceArrowImage = itemTransactionHistoryBinding.balanceArrowImage;
        Intrinsics.checkNotNullExpressionValue(balanceArrowImage, "balanceArrowImage");
        balanceArrowImage.setVisibility(this.transaction.getUiConfig().isShowBalance() ? 0 : 8);
        TextView accountBalanceText = itemTransactionHistoryBinding.accountBalanceText;
        Intrinsics.checkNotNullExpressionValue(accountBalanceText, "accountBalanceText");
        accountBalanceText.setVisibility(this.transaction.getUiConfig().isShowBalance() ? 0 : 8);
        TextView accountBalanceLabel = itemTransactionHistoryBinding.accountBalanceLabel;
        Intrinsics.checkNotNullExpressionValue(accountBalanceLabel, "accountBalanceLabel");
        accountBalanceLabel.setVisibility(this.transaction.getUiConfig().isShowBalance() ? 0 : 8);
        if (this.transaction.getShowCancelBtn() && this.transaction.getCancelEnabled()) {
            itemTransactionHistoryBinding.cancelButton.setVisibility(0);
            itemTransactionHistoryBinding.cancelButton.setText(R.string.cancelWithdrawal);
            itemTransactionHistoryBinding.cancelButton.setClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.transactionHistory.presentation.epoxy.TransactionHistoryEpoxyModel$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TransactionHistoryEpoxyModel.bind$lambda$0(TransactionHistoryEpoxyModel.this, itemTransactionHistoryBinding, view);
                }
            });
        } else {
            itemTransactionHistoryBinding.cancelButton.setVisibility(8);
        }
        itemTransactionHistoryBinding.cancelButton.endAnimation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$0(TransactionHistoryEpoxyModel this$0, ItemTransactionHistoryBinding this_bind, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_bind, "$this_bind");
        this$0.isAnimationPlaying = true;
        this_bind.cancelButton.startAnimation();
        this$0.onClicked.invoke(this$0.transaction.getId());
    }
}
