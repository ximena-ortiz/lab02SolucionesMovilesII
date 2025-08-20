package com.google.accompanist.insets;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: WindowInsets.kt */
@Deprecated(message = "\naccompanist/insets is deprecated.\nFor more migration information, please visit https://google.github.io/accompanist/insets/#migration\n", replaceWith = @ReplaceWith(expression = "WindowInsets", imports = {"androidx.compose.foundation.layout.WindowInsets"}))
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\bg\u0018\u0000 \u00112\u00020\u0001:\u0002\u0011\u0012J:\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0016R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0012\u0010\n\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0005R\u0012\u0010\f\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0005R\u0012\u0010\u000e\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0013À\u0006\u0001"}, d2 = {"Lcom/google/accompanist/insets/WindowInsets;", "", "displayCutout", "Lcom/google/accompanist/insets/WindowInsets$Type;", "getDisplayCutout", "()Lcom/google/accompanist/insets/WindowInsets$Type;", "ime", "getIme", "navigationBars", "getNavigationBars", "statusBars", "getStatusBars", "systemBars", "getSystemBars", "systemGestures", "getSystemGestures", "copy", "Companion", "Type", "insets_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface WindowInsets {
    public static final Companion Companion = Companion.$$INSTANCE;

    WindowInsets copy(Type type, Type type2, Type type3, Type type4, Type type5);

    Type getDisplayCutout();

    Type getIme();

    Type getNavigationBars();

    Type getStatusBars();

    Type getSystemBars();

    Type getSystemGestures();

    /* compiled from: WindowInsets.kt */
    /* renamed from: com.google.accompanist.insets.WindowInsets$-CC */
    /* loaded from: classes4.dex */
    public final /* synthetic */ class CC {
        static {
            Companion companion = WindowInsets.Companion;
        }

        public static /* synthetic */ WindowInsets copy$default(WindowInsets windowInsets, Type type, Type type2, Type type3, Type type4, Type type5, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    type = windowInsets.getNavigationBars();
                }
                if ((i & 2) != 0) {
                    type2 = windowInsets.getStatusBars();
                }
                Type type6 = type2;
                if ((i & 4) != 0) {
                    type3 = windowInsets.getSystemGestures();
                }
                Type type7 = type3;
                if ((i & 8) != 0) {
                    type4 = windowInsets.getIme();
                }
                Type type8 = type4;
                if ((i & 16) != 0) {
                    type5 = windowInsets.getDisplayCutout();
                }
                return windowInsets.copy(type, type6, type7, type8, type5);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }

        public static WindowInsets $default$copy(WindowInsets _this, Type navigationBars, Type statusBars, Type systemGestures, Type ime, Type displayCutout) {
            Intrinsics.checkNotNullParameter(navigationBars, "navigationBars");
            Intrinsics.checkNotNullParameter(statusBars, "statusBars");
            Intrinsics.checkNotNullParameter(systemGestures, "systemGestures");
            Intrinsics.checkNotNullParameter(ime, "ime");
            Intrinsics.checkNotNullParameter(displayCutout, "displayCutout");
            return new ImmutableWindowInsets(systemGestures, navigationBars, statusBars, ime, displayCutout);
        }
    }

    /* compiled from: WindowInsets.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/google/accompanist/insets/WindowInsets$Companion;", "", "()V", "Empty", "Lcom/google/accompanist/insets/WindowInsets;", "getEmpty", "()Lcom/google/accompanist/insets/WindowInsets;", "insets_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final WindowInsets Empty = new ImmutableWindowInsets(null, null, null, null, null, 31, null);

        private Companion() {
        }

        public final WindowInsets getEmpty() {
            return Empty;
        }
    }

    /* compiled from: WindowInsets.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\bg\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aR\u0012\u0010\u0002\u001a\u00020\u0001X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00068gX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0012\u0010\t\u001a\u00020\nX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0012\u0010\u0011\u001a\u00020\nX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\fR\u0012\u0010\u0012\u001a\u00020\u0001X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0004R\u0014\u0010\u0014\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0010R\u0014\u0010\u0016\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0010R\u0014\u0010\u0018\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0010ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001bÀ\u0006\u0001"}, d2 = {"Lcom/google/accompanist/insets/WindowInsets$Type;", "Lcom/google/accompanist/insets/Insets;", "animatedInsets", "getAnimatedInsets", "()Lcom/google/accompanist/insets/Insets;", "animationFraction", "", "getAnimationFraction", "()F", "animationInProgress", "", "getAnimationInProgress", "()Z", "bottom", "", "getBottom", "()I", "isVisible", "layoutInsets", "getLayoutInsets", TtmlNode.LEFT, "getLeft", TtmlNode.RIGHT, "getRight", "top", "getTop", "Companion", "insets_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @Deprecated(message = "accompanist/insets is deprecated", replaceWith = @ReplaceWith(expression = "WindowInsets", imports = {"androidx.compose.foundation.layout.WindowInsets"}))
    /* loaded from: classes4.dex */
    public interface Type extends Insets {
        public static final Companion Companion = Companion.$$INSTANCE;

        Insets getAnimatedInsets();

        float getAnimationFraction();

        boolean getAnimationInProgress();

        @Override // com.google.accompanist.insets.Insets
        int getBottom();

        Insets getLayoutInsets();

        @Override // com.google.accompanist.insets.Insets
        int getLeft();

        @Override // com.google.accompanist.insets.Insets
        int getRight();

        @Override // com.google.accompanist.insets.Insets
        int getTop();

        boolean isVisible();

        /* compiled from: WindowInsets.kt */
        /* renamed from: com.google.accompanist.insets.WindowInsets$Type$-CC */
        /* loaded from: classes4.dex */
        public final /* synthetic */ class CC {
            public static int $default$getLeft(Type _this) {
                return (_this.getAnimationInProgress() ? _this.getAnimatedInsets() : _this.getLayoutInsets()).getLeft();
            }

            public static int $default$getTop(Type _this) {
                return (_this.getAnimationInProgress() ? _this.getAnimatedInsets() : _this.getLayoutInsets()).getTop();
            }

            public static int $default$getRight(Type _this) {
                return (_this.getAnimationInProgress() ? _this.getAnimatedInsets() : _this.getLayoutInsets()).getRight();
            }

            public static int $default$getBottom(Type _this) {
                return (_this.getAnimationInProgress() ? _this.getAnimatedInsets() : _this.getLayoutInsets()).getBottom();
            }
        }

        /* compiled from: WindowInsets.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/google/accompanist/insets/WindowInsets$Type$Companion;", "", "()V", "Empty", "Lcom/google/accompanist/insets/WindowInsets$Type;", "getEmpty", "()Lcom/google/accompanist/insets/WindowInsets$Type;", "insets_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        /* loaded from: classes4.dex */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            private static final Type Empty = new ImmutableWindowInsetsType(null, null, false, false, 0.0f, 31, null);

            private Companion() {
            }

            public final Type getEmpty() {
                return Empty;
            }
        }
    }
}
