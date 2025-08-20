package by.kirich1409.viewbindingdelegate;

import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.core.app.ActivityCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.viewbinding.ViewBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.objectweb.asm.Opcodes;
/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: ActivityViewBindings.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/viewbinding/ViewBinding;", "activity", "Landroidx/activity/ComponentActivity;", "invoke", "(Landroidx/activity/ComponentActivity;)Landroidx/viewbinding/ViewBinding;"}, k = 3, mv = {1, 8, 0}, xi = Opcodes.ARETURN)
/* loaded from: classes4.dex */
public final class ActivityViewBindings$viewBinding$7<T> extends Lambda implements Function1<ComponentActivity, T> {
    final /* synthetic */ Function1<View, T> $vbFactory;
    final /* synthetic */ int $viewBindingRootId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ActivityViewBindings$viewBinding$7(Function1<? super View, ? extends T> function1, int i) {
        super(1);
        this.$vbFactory = function1;
        this.$viewBindingRootId = i;
    }

    /* JADX WARN: Incorrect return type in method signature: (Landroidx/activity/ComponentActivity;)TT; */
    @Override // kotlin.jvm.functions.Function1
    public final ViewBinding invoke(ComponentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Function1<View, T> function1 = this.$vbFactory;
        View requireViewById = ActivityCompat.requireViewById(activity, this.$viewBindingRootId);
        Intrinsics.checkNotNullExpressionValue(requireViewById, "requireViewById(this, id)");
        return (ViewBinding) function1.invoke(requireViewById);
    }
}
