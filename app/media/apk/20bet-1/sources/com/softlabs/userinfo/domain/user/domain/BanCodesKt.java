package com.softlabs.userinfo.domain.user.domain;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
/* compiled from: BanCodes.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"BANNED_BLOCKED_USER_UPLOAD", "", "FORBIDDEN", "allBanCodes", "", "getAllBanCodes", "()Ljava/util/List;", "blockingBanCodes", "getBlockingBanCodes", "userInfo_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class BanCodesKt {
    public static final int BANNED_BLOCKED_USER_UPLOAD = 5;
    public static final int FORBIDDEN = 403;
    private static final List<Integer> allBanCodes = CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 3, 4, 5, 6, 7});
    private static final List<Integer> blockingBanCodes = CollectionsKt.listOf((Object[]) new Integer[]{1, 3, 6, 7});

    public static final List<Integer> getAllBanCodes() {
        return allBanCodes;
    }

    public static final List<Integer> getBlockingBanCodes() {
        return blockingBanCodes;
    }
}
