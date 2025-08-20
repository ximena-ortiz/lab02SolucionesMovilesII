package by.kirich1409.viewbindingdelegate;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
/* JADX INFO: Add missing generic type declarations: [R, VB] */
/* compiled from: ViewBindingPropertyDelegate.kt */
@Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001J\u0015\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010\u0006R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"by/kirich1409/viewbindingdelegate/ViewBindingPropertyDelegateUtils$viewBindingWithLifecycle$4", "Lby/kirich1409/viewbindingdelegate/LifecycleViewBindingProperty;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "getLifecycleOwner", "thisRef", "(Ljava/lang/Object;)Landroidx/lifecycle/LifecycleOwner;", "com.github.kirich1409.ViewBindingPropertyDelegate.core"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ViewBindingPropertyDelegateUtils$viewBindingWithLifecycle$4<R, VB> extends LifecycleViewBindingProperty<R, VB> {
    private final LifecycleOwner lifecycleOwner;

    /*  JADX ERROR: NullPointerException in pass: MarkMethodsForInline
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.isRegister()" because "arg" is null
        	at jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(RegisterArg.java:173)
        	at jadx.core.dex.instructions.args.InsnArg.isSameVar(InsnArg.java:269)
        	at jadx.core.dex.visitors.MarkMethodsForInline.isSyntheticAccessPattern(MarkMethodsForInline.java:118)
        	at jadx.core.dex.visitors.MarkMethodsForInline.inlineMth(MarkMethodsForInline.java:86)
        	at jadx.core.dex.visitors.MarkMethodsForInline.process(MarkMethodsForInline.java:53)
        	at jadx.core.dex.visitors.MarkMethodsForInline.visit(MarkMethodsForInline.java:37)
        */
    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.lifecycle.Lifecycle lifecycleOwner$lambda$0(androidx.lifecycle.Lifecycle r1) {
        /*
            java.lang.String r0 = "$lifecycle"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: by.kirich1409.viewbindingdelegate.ViewBindingPropertyDelegateUtils$viewBindingWithLifecycle$4.lifecycleOwner$lambda$0(androidx.lifecycle.Lifecycle):androidx.lifecycle.Lifecycle");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ViewBindingPropertyDelegateUtils$viewBindingWithLifecycle$4(Function1<? super R, ? extends VB> function1, Function1<? super VB, Unit> function12, final Lifecycle lifecycle) {
        super(function1, function12);
        this.lifecycleOwner = new LifecycleOwner() { // from class: by.kirich1409.viewbindingdelegate.ViewBindingPropertyDelegateUtils$viewBindingWithLifecycle$4$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.LifecycleOwner
            public final Lifecycle getLifecycle() {
                return ViewBindingPropertyDelegateUtils$viewBindingWithLifecycle$4.lifecycleOwner$lambda$0(Lifecycle.this);
            }
        };
    }

    @Override // by.kirich1409.viewbindingdelegate.LifecycleViewBindingProperty
    protected LifecycleOwner getLifecycleOwner(R thisRef) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        return this.lifecycleOwner;
    }
}
