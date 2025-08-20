package com.softlabs.bet20.architecture.core.view.utils;

import kotlin.Metadata;
/* compiled from: ImageViewUtils.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007\b\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/softlabs/bet20/architecture/core/view/utils/InvalidFilePathException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class InvalidFilePathException extends Exception {
    public static final int $stable = 0;
    public static final InvalidFilePathException INSTANCE = new InvalidFilePathException();

    private InvalidFilePathException() {
        super("File path is null or empty");
    }
}
