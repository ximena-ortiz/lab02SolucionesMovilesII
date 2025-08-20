package com.softlabs.bet20.architecture.core.view.utils;

import android.content.Context;
import android.os.Build;
import android.widget.ImageView;
import coil.ComponentRegistry;
import coil.ImageLoader;
import coil.decode.GifDecoder;
import coil.decode.ImageDecoderDecoder;
import coil.decode.SvgDecoder;
import coil.request.CachePolicy;
import coil.request.ErrorResult;
import coil.request.ImageRequest;
import coil.request.SuccessResult;
import coil.size.Scale;
import coil.transform.RoundedCornersTransformation;
import coil.transform.Transformation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ImageViewUtils.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004JS\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00112\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0002\u0010\u0015J{\u0010\u0016\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00112\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00112\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u00132\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u001a\u001a\u00020\u001b¢\u0006\u0002\u0010\u001cJ{\u0010\u001d\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00112\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00112\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u00132\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u001a\u001a\u00020\u001b¢\u0006\u0002\u0010\u001eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/softlabs/bet20/architecture/core/view/utils/ImageViewUtils;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "imageLoaderGif", "Lcoil/ImageLoader;", "imageLoaderSvg", "loadGifIcon", "", "url", "", "imageView", "Landroid/widget/ImageView;", "transformations", "Lcoil/transform/Transformation;", "onError", "Lkotlin/Function0;", "errorIcon", "", "placeHolderIcon", "(Ljava/lang/String;Landroid/widget/ImageView;Lcoil/transform/Transformation;Lkotlin/jvm/functions/Function0;Ljava/lang/Integer;Ljava/lang/Integer;)V", "loadPngOrSvgImage", "onSuccess", "loadingPlaceholderIcon", "defaultPlaceholderIcon", "scale", "Lcoil/size/Scale;", "(Ljava/lang/String;Landroid/widget/ImageView;Lcoil/transform/Transformation;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcoil/size/Scale;)V", "loadSvgIcon", "(Ljava/lang/String;Landroid/widget/ImageView;Lkotlin/jvm/functions/Function0;Lcoil/transform/Transformation;Lkotlin/jvm/functions/Function0;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcoil/size/Scale;)V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ImageViewUtils {
    public static final int $stable = 8;
    private final Context context;
    private final ImageLoader imageLoaderGif;
    private final ImageLoader imageLoaderSvg;

    public ImageViewUtils(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        ImageLoader.Builder builder = new ImageLoader.Builder(context);
        ComponentRegistry.Builder builder2 = new ComponentRegistry.Builder();
        builder2.add(new SvgDecoder.Factory(false, 1, null));
        Unit unit = Unit.INSTANCE;
        this.imageLoaderSvg = builder.components(builder2.build()).build();
        ImageLoader.Builder builder3 = new ImageLoader.Builder(context);
        ComponentRegistry.Builder builder4 = new ComponentRegistry.Builder();
        if (Build.VERSION.SDK_INT >= 28) {
            builder4.add(new ImageDecoderDecoder.Factory(false, 1, null));
        } else {
            builder4.add(new GifDecoder.Factory(false, 1, null));
        }
        Unit unit2 = Unit.INSTANCE;
        this.imageLoaderGif = builder3.components(builder4.build()).build();
    }

    public final void loadGifIcon(String str, ImageView imageView, Transformation transformation, final Function0<Unit> function0, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        if (transformation == null) {
            transformation = new RoundedCornersTransformation(3.0f);
        }
        this.imageLoaderGif.enqueue(new ImageRequest.Builder(this.context).data(str).scale(Scale.FILL).transformations(transformation).crossfade(true).crossfade(200).listener(new ImageRequest.Listener() { // from class: com.softlabs.bet20.architecture.core.view.utils.ImageViewUtils$loadGifIcon$$inlined$listener$default$1
            @Override // coil.request.ImageRequest.Listener
            public void onCancel(ImageRequest imageRequest) {
            }

            @Override // coil.request.ImageRequest.Listener
            public void onStart(ImageRequest imageRequest) {
            }

            @Override // coil.request.ImageRequest.Listener
            public void onSuccess(ImageRequest imageRequest, SuccessResult successResult) {
            }

            @Override // coil.request.ImageRequest.Listener
            public void onError(ImageRequest imageRequest, ErrorResult errorResult) {
                Function0 function02 = Function0.this;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        }).placeholder(num2 != null ? num2.intValue() : 0).error(num != null ? num.intValue() : 0).memoryCachePolicy(CachePolicy.ENABLED).target(imageView).build());
    }

    public final void loadSvgIcon(String str, ImageView imageView, final Function0<Unit> function0, Transformation transformation, final Function0<Unit> function02, Integer num, Integer num2, Integer num3, Scale scale) {
        int placeHolderIcon;
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(scale, "scale");
        if (transformation == null) {
            transformation = new RoundedCornersTransformation(3.0f);
        }
        ImageRequest.Builder listener = new ImageRequest.Builder(this.context).data(str).scale(scale).transformations(transformation).crossfade(true).crossfade(200).listener(new ImageRequest.Listener() { // from class: com.softlabs.bet20.architecture.core.view.utils.ImageViewUtils$loadSvgIcon$$inlined$listener$default$1
            @Override // coil.request.ImageRequest.Listener
            public void onCancel(ImageRequest imageRequest) {
            }

            @Override // coil.request.ImageRequest.Listener
            public void onStart(ImageRequest imageRequest) {
            }

            @Override // coil.request.ImageRequest.Listener
            public void onError(ImageRequest imageRequest, ErrorResult errorResult) {
                Function0 function03 = Function0.this;
                if (function03 != null) {
                    function03.invoke();
                }
            }

            @Override // coil.request.ImageRequest.Listener
            public void onSuccess(ImageRequest imageRequest, SuccessResult successResult) {
                Function0 function03 = function0;
                if (function03 != null) {
                    function03.invoke();
                }
            }
        });
        if (str == null) {
            str = "";
        }
        placeHolderIcon = ImageViewUtilsKt.placeHolderIcon(num2, num3, str);
        this.imageLoaderSvg.enqueue(listener.placeholder(placeHolderIcon).error(num != null ? num.intValue() : 0).memoryCachePolicy(CachePolicy.ENABLED).target(imageView).build());
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0018, code lost:
        if (kotlin.text.StringsKt.endsWith(r11, ".svg", false) == true) goto L5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void loadPngOrSvgImage(java.lang.String r11, android.widget.ImageView r12, coil.transform.Transformation r13, kotlin.jvm.functions.Function0<kotlin.Unit> r14, kotlin.jvm.functions.Function0<kotlin.Unit> r15, java.lang.Integer r16, java.lang.Integer r17, java.lang.Integer r18, coil.size.Scale r19) {
        /*
            r10 = this;
            r1 = r11
            java.lang.String r0 = "imageView"
            r2 = r12
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "scale"
            r9 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r0 = 0
            if (r1 == 0) goto L1b
            java.lang.String r3 = ".svg"
            boolean r3 = kotlin.text.StringsKt.endsWith(r11, r3, r0)
            r4 = 1
            if (r3 != r4) goto L1b
            goto L1c
        L1b:
            r4 = r0
        L1c:
            if (r4 == 0) goto L30
            r0 = r10
            r1 = r11
            r2 = r12
            r3 = r15
            r4 = r13
            r5 = r14
            r6 = r16
            r7 = r17
            r8 = r18
            r9 = r19
            r0.loadSvgIcon(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            goto L4d
        L30:
            if (r1 != 0) goto L34
            java.lang.String r1 = ""
        L34:
            r3 = r1
            if (r16 == 0) goto L3b
            int r0 = r16.intValue()
        L3b:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
            r1 = r12
            r2 = r3
            r3 = r13
            r4 = r15
            r5 = r14
            r7 = r17
            r8 = r18
            r9 = r19
            com.softlabs.bet20.architecture.core.view.utils.ImageViewUtilsKt.loadPngIcon(r1, r2, r3, r4, r5, r6, r7, r8, r9)
        L4d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.core.view.utils.ImageViewUtils.loadPngOrSvgImage(java.lang.String, android.widget.ImageView, coil.transform.Transformation, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, java.lang.Integer, java.lang.Integer, java.lang.Integer, coil.size.Scale):void");
    }
}
