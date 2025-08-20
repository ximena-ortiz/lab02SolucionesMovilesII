package com.softlabs.bet20.architecture.core.view.utils;

import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import androidx.viewbinding.ViewBinding;
import com.airbnb.epoxy.EpoxyModel;
import com.softlabs.bet20.R;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ViewBindingKotlinModel.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\b'\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003B\u000f\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0004H\u0016J\b\u0010\u0011\u001a\u00020\u0006H\u0014J\u0011\u0010\u000e\u001a\u00020\u000f*\u00028\u0000H&¢\u0006\u0002\u0010\u0012R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/softlabs/bet20/architecture/core/view/utils/ViewBindingKotlinModel;", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/viewbinding/ViewBinding;", "Lcom/airbnb/epoxy/EpoxyModel;", "Landroid/view/View;", "layoutRes", "", "(I)V", "bindingMethod", "Ljava/lang/reflect/Method;", "getBindingMethod", "()Ljava/lang/reflect/Method;", "bindingMethod$delegate", "Lkotlin/Lazy;", "bind", "", "view", "getDefaultLayout", "(Landroidx/viewbinding/ViewBinding;)V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public abstract class ViewBindingKotlinModel<T extends ViewBinding> extends EpoxyModel<View> {
    public static final int $stable = 8;
    private final Lazy bindingMethod$delegate = LazyKt.lazy(new Function0<Method>(this) { // from class: com.softlabs.bet20.architecture.core.view.utils.ViewBindingKotlinModel$bindingMethod$2
        final /* synthetic */ ViewBindingKotlinModel<T> this$0;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
            this.this$0 = this;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Method invoke() {
            Method bindMethodFrom;
            bindMethodFrom = ViewBindingKotlinModelKt.getBindMethodFrom(this.this$0.getClass());
            return bindMethodFrom;
        }
    });
    private final int layoutRes;

    public abstract void bind(T t);

    public ViewBindingKotlinModel(int i) {
        this.layoutRes = i;
    }

    private final Method getBindingMethod() {
        return (Method) this.bindingMethod$delegate.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Object tag = view.getTag(R.id.epoxy_viewbinding);
        ViewBinding viewBinding = tag instanceof ViewBinding ? (ViewBinding) tag : null;
        if (viewBinding == null) {
            Object invoke = getBindingMethod().invoke(null, view);
            Intrinsics.checkNotNull(invoke, "null cannot be cast to non-null type T of com.softlabs.bet20.architecture.core.view.utils.ViewBindingKotlinModel");
            viewBinding = (ViewBinding) invoke;
            view.setTag(R.id.epoxy_viewbinding, viewBinding);
        }
        bind((ViewBindingKotlinModel<T>) viewBinding);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        return this.layoutRes;
    }
}
