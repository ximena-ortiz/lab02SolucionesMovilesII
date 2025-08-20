package com.softlabs.bet20.architecture.features.environmentControl;

import com.softlabs.bet20.BuildConfig;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ApplicationInfo.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\b\u0010\u0000\u001a\u00020\u0001H\u0007\u001a\b\u0010\u0002\u001a\u00020\u0003H\u0002¨\u0006\u0004"}, d2 = {"getBrandNameByAppName", "", "getSupportChatType", "Lcom/softlabs/bet20/architecture/features/environmentControl/SupportChatType;", "app_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ApplicationInfoKt {
    @Deprecated(message = "удалить как только бек починит валюты в реге. Больше нигде не использовать !!!")
    public static final Object getBrandNameByAppName() {
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SupportChatType getSupportChatType() {
        return Intrinsics.areEqual(BuildConfig.SUPPORT_CHAT_TYPE, SupportChatType.IN_APP_CHAT.getTitle()) ? SupportChatType.IN_APP_CHAT : SupportChatType.DEFAULT;
    }
}
