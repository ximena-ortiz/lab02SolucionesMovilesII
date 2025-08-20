package com.softlabs.bet20.architecture.features.web.presentation;

import android.app.Activity;
import android.app.DownloadManager;
import android.database.Cursor;
import android.net.Uri;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: WebContentViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.web.presentation.WebContentViewModel$changeProgress$1", f = "WebContentViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class WebContentViewModel$changeProgress$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ long $downloadId;
    final /* synthetic */ DownloadManager $manager;
    int label;
    final /* synthetic */ WebContentViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebContentViewModel$changeProgress$1(long j, DownloadManager downloadManager, WebContentViewModel webContentViewModel, Activity activity, Continuation<? super WebContentViewModel$changeProgress$1> continuation) {
        super(2, continuation);
        this.$downloadId = j;
        this.$manager = downloadManager;
        this.this$0 = webContentViewModel;
        this.$activity = activity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WebContentViewModel$changeProgress$1(this.$downloadId, this.$manager, this.this$0, this.$activity, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WebContentViewModel$changeProgress$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            boolean z2 = true;
            while (z2) {
                DownloadManager.Query query = new DownloadManager.Query();
                query.setFilterById(this.$downloadId);
                Cursor query2 = this.$manager.query(query);
                if (query2.getCount() == 0) {
                    this.$manager.remove(this.$downloadId);
                    query2.close();
                    return Unit.INSTANCE;
                }
                query2.moveToFirst();
                if (query2.getInt(query2.getColumnIndex("status")) == 8) {
                    this.this$0.isSuccess = true;
                    z2 = false;
                }
                query2.close();
            }
            z = this.this$0.isSuccess;
            if (z) {
                this.this$0.isSuccess = false;
                Uri uriForDownloadedFile = this.$manager.getUriForDownloadedFile(this.$downloadId);
                WebContentViewModel webContentViewModel = this.this$0;
                Activity activity = this.$activity;
                Intrinsics.checkNotNull(uriForDownloadedFile);
                webContentViewModel.silentInstall(activity, uriForDownloadedFile);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
