package androidx.constraintlayout.compose;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.core.parser.CLArray;
import androidx.constraintlayout.core.parser.CLObject;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: MotionModifierScope.kt */
@ExperimentalMotionApi
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010\u0016\u001a\u00020\u0015H\u0002J\b\u0010\u0017\u001a\u00020\u0015H\u0002J\r\u0010\u0018\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0019J\u001f\u0010\u001a\u001a\u00020\u00152\u0017\u0010\u001b\u001a\u0013\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00150\u001c¢\u0006\u0002\b\u001eJ\u001f\u0010\u001f\u001a\u00020\u00152\u0017\u0010 \u001a\u0013\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00150\u001c¢\u0006\u0002\b\u001eJ\u001f\u0010\"\u001a\u00020\u00152\u0017\u0010#\u001a\u0013\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00150\u001c¢\u0006\u0002\b\u001eJ\r\u0010%\u001a\u00020\u0015H\u0000¢\u0006\u0002\b&R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Landroidx/constraintlayout/compose/MotionModifierScope;", "", "id", "(Ljava/lang/Object;)V", "containerObject", "Landroidx/constraintlayout/core/parser/CLObject;", "keyAttributesArray", "Landroidx/constraintlayout/core/parser/CLArray;", "keyCyclesArray", "keyFramesObject", "keyPositionsArray", "motionArc", "Landroidx/constraintlayout/compose/Arc;", "getMotionArc", "()Landroidx/constraintlayout/compose/Arc;", "setMotionArc", "(Landroidx/constraintlayout/compose/Arc;)V", "onSwipeObject", "stringId", "Landroidx/constraintlayout/compose/ConstrainedLayoutReference;", "addKeyAttributesIfMissing", "", "addKeyCyclesIfMissing", "addKeyPositionsIfMissing", "getObject", "getObject$compose_release", "keyAttributes", "keyAttributesContent", "Lkotlin/Function1;", "Landroidx/constraintlayout/compose/KeyAttributesScope;", "Lkotlin/ExtensionFunctionType;", "keyCycles", "keyCyclesContent", "Landroidx/constraintlayout/compose/KeyCyclesScope;", "keyPositions", "keyPositionsContent", "Landroidx/constraintlayout/compose/KeyPositionsScope;", "reset", "reset$compose_release", "compose_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
/* loaded from: classes3.dex */
public final class MotionModifierScope {
    public static final int $stable = 8;
    private final CLObject containerObject;
    private final CLArray keyAttributesArray;
    private final CLArray keyCyclesArray;
    private final CLObject keyFramesObject;
    private final CLArray keyPositionsArray;
    private Arc motionArc;
    private final CLObject onSwipeObject;
    private final ConstrainedLayoutReference stringId;

    public MotionModifierScope(Object id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.stringId = new ConstrainedLayoutReference(id.toString());
        this.containerObject = new CLObject(new char[0]);
        this.keyFramesObject = new CLObject(new char[0]);
        this.keyAttributesArray = new CLArray(new char[0]);
        this.keyPositionsArray = new CLArray(new char[0]);
        this.keyCyclesArray = new CLArray(new char[0]);
        this.onSwipeObject = new CLObject(new char[0]);
        this.motionArc = Arc.Companion.getNone();
    }

    public final void reset$compose_release() {
        this.containerObject.clear();
        this.keyFramesObject.clear();
        this.keyAttributesArray.clear();
        this.onSwipeObject.clear();
    }

    private final void addKeyAttributesIfMissing() {
        this.containerObject.put("KeyFrames", this.keyFramesObject);
        this.keyFramesObject.put(TypedValues.AttributesType.NAME, this.keyAttributesArray);
    }

    private final void addKeyPositionsIfMissing() {
        this.containerObject.put("KeyFrames", this.keyFramesObject);
        this.keyFramesObject.put("KeyPositions", this.keyPositionsArray);
    }

    private final void addKeyCyclesIfMissing() {
        this.containerObject.put("KeyFrames", this.keyFramesObject);
        this.keyFramesObject.put("KeyCycles", this.keyCyclesArray);
    }

    public final Arc getMotionArc() {
        return this.motionArc;
    }

    public final void setMotionArc(Arc arc) {
        Intrinsics.checkNotNullParameter(arc, "<set-?>");
        this.motionArc = arc;
    }

    public final void keyAttributes(Function1<? super KeyAttributesScope, Unit> keyAttributesContent) {
        Intrinsics.checkNotNullParameter(keyAttributesContent, "keyAttributesContent");
        KeyAttributesScope keyAttributesScope = new KeyAttributesScope(this.stringId);
        keyAttributesContent.invoke(keyAttributesScope);
        addKeyAttributesIfMissing();
        this.keyAttributesArray.add(keyAttributesScope.getKeyFramePropsObject$compose_release());
    }

    public final void keyPositions(Function1<? super KeyPositionsScope, Unit> keyPositionsContent) {
        Intrinsics.checkNotNullParameter(keyPositionsContent, "keyPositionsContent");
        KeyPositionsScope keyPositionsScope = new KeyPositionsScope(this.stringId);
        keyPositionsContent.invoke(keyPositionsScope);
        addKeyPositionsIfMissing();
        this.keyPositionsArray.add(keyPositionsScope.getKeyFramePropsObject$compose_release());
    }

    public final void keyCycles(Function1<? super KeyCyclesScope, Unit> keyCyclesContent) {
        Intrinsics.checkNotNullParameter(keyCyclesContent, "keyCyclesContent");
        KeyCyclesScope keyCyclesScope = new KeyCyclesScope(this.stringId);
        keyCyclesContent.invoke(keyCyclesScope);
        addKeyCyclesIfMissing();
        this.keyCyclesArray.add(keyCyclesScope.getKeyFramePropsObject$compose_release());
    }

    public final CLObject getObject$compose_release() {
        this.containerObject.putString(TypedValues.TransitionType.S_PATH_MOTION_ARC, this.motionArc.getName());
        this.containerObject.putString("from", TtmlNode.START);
        this.containerObject.putString(TypedValues.TransitionType.S_TO, TtmlNode.END);
        return this.containerObject;
    }
}
