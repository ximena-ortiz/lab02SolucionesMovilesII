package com.skydoves.balloon;

import android.content.Context;
import android.graphics.Typeface;
import android.text.method.MovementMethod;
import com.skydoves.balloon.extensions.ContextExtensionKt;
import io.sentry.protocol.OperatingSystem;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
/* compiled from: TextForm.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001%B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\r\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u00188\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u001f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0010R\u0013\u0010!\u001a\u0004\u0018\u00010\"¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/skydoves/balloon/TextForm;", "", "builder", "Lcom/skydoves/balloon/TextForm$Builder;", "(Lcom/skydoves/balloon/TextForm$Builder;)V", "movementMethod", "Landroid/text/method/MovementMethod;", "getMovementMethod", "()Landroid/text/method/MovementMethod;", "text", "", "getText", "()Ljava/lang/CharSequence;", "textColor", "", "getTextColor", "()I", "textGravity", "getTextGravity", "textIsHtml", "", "getTextIsHtml", "()Z", "textLineSpacing", "", "getTextLineSpacing", "()Ljava/lang/Float;", "Ljava/lang/Float;", "textSize", "getTextSize", "()F", "textStyle", "getTextStyle", "textTypeface", "Landroid/graphics/Typeface;", "getTextTypeface", "()Landroid/graphics/Typeface;", "Builder", "balloon_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class TextForm {
    private final MovementMethod movementMethod;
    private final CharSequence text;
    private final int textColor;
    private final int textGravity;
    private final boolean textIsHtml;
    private final Float textLineSpacing;
    private final float textSize;
    private final int textStyle;
    private final Typeface textTypeface;

    public /* synthetic */ TextForm(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    private TextForm(Builder builder) {
        this.text = builder.getText();
        this.textSize = builder.getTextSize();
        this.textColor = builder.getTextColor();
        this.textIsHtml = builder.getTextIsHtml();
        this.movementMethod = builder.getMovementMethod();
        this.textStyle = builder.getTextTypeface();
        this.textTypeface = builder.getTextTypefaceObject();
        this.textLineSpacing = builder.getTextLineSpacing();
        this.textGravity = builder.getTextGravity();
    }

    public final CharSequence getText() {
        return this.text;
    }

    public final float getTextSize() {
        return this.textSize;
    }

    public final int getTextColor() {
        return this.textColor;
    }

    public final boolean getTextIsHtml() {
        return this.textIsHtml;
    }

    public final MovementMethod getMovementMethod() {
        return this.movementMethod;
    }

    public final int getTextStyle() {
        return this.textStyle;
    }

    public final Typeface getTextTypeface() {
        return this.textTypeface;
    }

    public final Float getTextLineSpacing() {
        return this.textLineSpacing;
    }

    public final int getTextGravity() {
        return this.textGravity;
    }

    /* compiled from: TextForm.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u00108\u001a\u000209J\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010:\u001a\u00020\bJ\u000e\u0010\u0012\u001a\u00020\u00002\u0006\u0010:\u001a\u00020\u000eJ\u0010\u0010\u0018\u001a\u00020\u00002\b\b\u0001\u0010:\u001a\u00020\u0014J\u0010\u0010;\u001a\u00020\u00002\b\b\u0001\u0010:\u001a\u00020\u0014J\u000e\u0010\u001c\u001a\u00020\u00002\u0006\u0010:\u001a\u00020\u0014J\u000e\u0010!\u001a\u00020\u00002\u0006\u0010:\u001a\u00020\u001dJ\u0017\u0010'\u001a\u00020\u00002\n\b\u0001\u0010:\u001a\u0004\u0018\u00010#¢\u0006\u0002\u0010<J\u0010\u0010=\u001a\u00020\u00002\b\b\u0001\u0010:\u001a\u00020\u0014J\u0010\u0010>\u001a\u00020\u00002\b\b\u0001\u0010:\u001a\u00020\u0014J\u0010\u0010-\u001a\u00020\u00002\b\b\u0001\u0010:\u001a\u00020#J\u0010\u0010?\u001a\u00020\u00002\b\b\u0001\u0010:\u001a\u00020\u0014J\u0010\u00101\u001a\u00020\u00002\b\u0010:\u001a\u0004\u0018\u000102J\u000e\u00101\u001a\u00020\u00002\u0006\u0010:\u001a\u00020\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R(\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR$\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u000e@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R&\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u00148\u0006@FX\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u0014@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019R$\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0007\u001a\u00020\u001d@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R*\u0010$\u001a\u0004\u0018\u00010#2\b\u0010\u0007\u001a\u0004\u0018\u00010#@FX\u0086\u000e¢\u0006\u0010\n\u0002\u0010)\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R&\u0010*\u001a\u00020#2\u0006\u0010\u0007\u001a\u00020#8\u0006@FX\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R$\u0010/\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u0014@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u0017\"\u0004\b1\u0010\u0019R(\u00103\u001a\u0004\u0018\u0001022\b\u0010\u0007\u001a\u0004\u0018\u000102@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u0006@"}, d2 = {"Lcom/skydoves/balloon/TextForm$Builder;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "<set-?>", "Landroid/text/method/MovementMethod;", "movementMethod", "getMovementMethod", "()Landroid/text/method/MovementMethod;", "setMovementMethod", "(Landroid/text/method/MovementMethod;)V", "", "text", "getText", "()Ljava/lang/CharSequence;", "setText", "(Ljava/lang/CharSequence;)V", "", "textColor", "getTextColor", "()I", "setTextColor", "(I)V", "textGravity", "getTextGravity", "setTextGravity", "", "textIsHtml", "getTextIsHtml", "()Z", "setTextIsHtml", "(Z)V", "", "textLineSpacing", "getTextLineSpacing", "()Ljava/lang/Float;", "setTextLineSpacing", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "textSize", "getTextSize", "()F", "setTextSize", "(F)V", "textTypeface", "getTextTypeface", "setTextTypeface", "Landroid/graphics/Typeface;", "textTypefaceObject", "getTextTypefaceObject", "()Landroid/graphics/Typeface;", "setTextTypefaceObject", "(Landroid/graphics/Typeface;)V", OperatingSystem.JsonKeys.BUILD, "Lcom/skydoves/balloon/TextForm;", "value", "setTextColorResource", "(Ljava/lang/Float;)Lcom/skydoves/balloon/TextForm$Builder;", "setTextLineSpacingResource", "setTextResource", "setTextSizeResource", "balloon_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @TextFormDsl
    /* loaded from: classes5.dex */
    public static final class Builder {
        private final Context context;
        private MovementMethod movementMethod;
        private CharSequence text;
        private int textColor;
        private int textGravity;
        private boolean textIsHtml;
        private Float textLineSpacing;
        private float textSize;
        private int textTypeface;
        private Typeface textTypefaceObject;

        public Builder(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.context = context;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            this.text = "";
            this.textSize = 12.0f;
            this.textColor = -1;
            this.textGravity = 17;
        }

        public final Context getContext() {
            return this.context;
        }

        public final CharSequence getText() {
            return this.text;
        }

        /* renamed from: setText  reason: collision with other method in class */
        public final /* synthetic */ void m6584setText(CharSequence charSequence) {
            Intrinsics.checkNotNullParameter(charSequence, "<set-?>");
            this.text = charSequence;
        }

        public final float getTextSize() {
            return this.textSize;
        }

        /* renamed from: setTextSize  reason: collision with other method in class */
        public final /* synthetic */ void m6589setTextSize(float f) {
            this.textSize = f;
        }

        public final int getTextColor() {
            return this.textColor;
        }

        /* renamed from: setTextColor  reason: collision with other method in class */
        public final /* synthetic */ void m6585setTextColor(int i) {
            this.textColor = i;
        }

        public final boolean getTextIsHtml() {
            return this.textIsHtml;
        }

        /* renamed from: setTextIsHtml  reason: collision with other method in class */
        public final /* synthetic */ void m6587setTextIsHtml(boolean z) {
            this.textIsHtml = z;
        }

        public final MovementMethod getMovementMethod() {
            return this.movementMethod;
        }

        /* renamed from: setMovementMethod  reason: collision with other method in class */
        public final /* synthetic */ void m6583setMovementMethod(MovementMethod movementMethod) {
            this.movementMethod = movementMethod;
        }

        public final int getTextTypeface() {
            return this.textTypeface;
        }

        /* renamed from: setTextTypeface  reason: collision with other method in class */
        public final /* synthetic */ void m6590setTextTypeface(int i) {
            this.textTypeface = i;
        }

        public final Typeface getTextTypefaceObject() {
            return this.textTypefaceObject;
        }

        public final /* synthetic */ void setTextTypefaceObject(Typeface typeface) {
            this.textTypefaceObject = typeface;
        }

        public final Float getTextLineSpacing() {
            return this.textLineSpacing;
        }

        /* renamed from: setTextLineSpacing  reason: collision with other method in class */
        public final /* synthetic */ void m6588setTextLineSpacing(Float f) {
            this.textLineSpacing = f;
        }

        public final int getTextGravity() {
            return this.textGravity;
        }

        /* renamed from: setTextGravity  reason: collision with other method in class */
        public final /* synthetic */ void m6586setTextGravity(int i) {
            this.textGravity = i;
        }

        public final Builder setText(CharSequence value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.text = value;
            return this;
        }

        public final Builder setTextResource(int i) {
            String string = this.context.getString(i);
            Intrinsics.checkNotNullExpressionValue(string, "context.getString(value)");
            this.text = string;
            return this;
        }

        public final Builder setTextSize(float f) {
            this.textSize = f;
            return this;
        }

        public final Builder setTextSizeResource(int i) {
            Context context = this.context;
            this.textSize = ContextExtensionKt.px2Sp(context, ContextExtensionKt.dimen(context, i));
            return this;
        }

        public final Builder setTextColor(int i) {
            this.textColor = i;
            return this;
        }

        public final Builder setTextIsHtml(boolean z) {
            this.textIsHtml = z;
            return this;
        }

        public final Builder setMovementMethod(MovementMethod value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.movementMethod = value;
            return this;
        }

        public final Builder setTextColorResource(int i) {
            this.textColor = ContextExtensionKt.contextColor(this.context, i);
            return this;
        }

        public final Builder setTextLineSpacing(Float f) {
            this.textLineSpacing = f;
            return this;
        }

        public final Builder setTextLineSpacingResource(int i) {
            this.textLineSpacing = Float.valueOf(ContextExtensionKt.dimen(this.context, i));
            return this;
        }

        public final Builder setTextTypeface(int i) {
            this.textTypeface = i;
            return this;
        }

        public final Builder setTextTypeface(Typeface typeface) {
            this.textTypefaceObject = typeface;
            return this;
        }

        public final Builder setTextGravity(int i) {
            this.textGravity = i;
            return this;
        }

        public final TextForm build() {
            return new TextForm(this, null);
        }
    }
}
