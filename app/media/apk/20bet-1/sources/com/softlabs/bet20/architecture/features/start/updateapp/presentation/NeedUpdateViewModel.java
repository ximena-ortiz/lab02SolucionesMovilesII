package com.softlabs.bet20.architecture.features.start.updateapp.presentation;

import android.app.Activity;
import android.app.DownloadManager;
import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import android.widget.ProgressBar;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.features.environmentControl.EnvironmentControl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
/* compiled from: NeedUpdateViewModel.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J6\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u001cH\u0002J\u0006\u0010\u001d\u001a\u00020\u0007J,\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u001cJ\u0018\u0010!\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u0010H\u0002J\u000e\u0010#\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0018R\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0005R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\b\"\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/updateapp/presentation/NeedUpdateViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "dlProgress", "", "Ljava/lang/Integer;", "isSuccess", "", "()Z", "setSuccess", "(Z)V", "updateFailed", "Landroidx/lifecycle/MutableLiveData;", "getUpdateFailed", "()Landroidx/lifecycle/MutableLiveData;", "updateFileUri", "Landroid/net/Uri;", "changeProgress", "", "manager", "Landroid/app/DownloadManager;", "downloadId", "", "activity", "Landroid/app/Activity;", "mProgressBar", "Landroid/widget/ProgressBar;", "onDownloadComplete", "Lkotlin/Function0;", "checkAlreadyDownloaded", "downloadUpdateApp", "url", "", "silentInstall", "uriApp", "tryInstallUpdate", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class NeedUpdateViewModel extends ViewModel {
    public static final int $stable = 8;
    private Integer dlProgress;
    private boolean isSuccess;
    private final MutableLiveData<Boolean> updateFailed = new MutableLiveData<>();
    private Uri updateFileUri;

    public final MutableLiveData<Boolean> getUpdateFailed() {
        return this.updateFailed;
    }

    public final boolean isSuccess() {
        return this.isSuccess;
    }

    public final void setSuccess(boolean z) {
        this.isSuccess = z;
    }

    public final void downloadUpdateApp(String url, Activity activity, ProgressBar mProgressBar, Function0<Unit> onDownloadComplete) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(mProgressBar, "mProgressBar");
        Intrinsics.checkNotNullParameter(onDownloadComplete, "onDownloadComplete");
        try {
            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(url));
            request.setAllowedNetworkTypes(3);
            request.setTitle(EnvironmentControl.Companion.getCurrentEnvironment().getApkName());
            request.setDescription(activity.getString(R.string.downloading));
            request.allowScanningByMediaScanner();
            request.setNotificationVisibility(1);
            request.setMimeType(activity.getString(R.string.mime_type_download_app));
            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, EnvironmentControl.Companion.getCurrentEnvironment().getApkName());
            Object systemService = activity.getSystemService("download");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.DownloadManager");
            DownloadManager downloadManager = (DownloadManager) systemService;
            changeProgress(downloadManager, downloadManager.enqueue(request), activity, mProgressBar, onDownloadComplete);
        } catch (Exception unused) {
            this.updateFailed.postValue(true);
        }
    }

    private final void changeProgress(DownloadManager downloadManager, long j, Activity activity, ProgressBar progressBar, Function0<Unit> function0) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new NeedUpdateViewModel$changeProgress$1(j, downloadManager, this, progressBar, function0, activity, null), 2, null);
    }

    public final boolean checkAlreadyDownloaded() {
        return this.updateFileUri != null;
    }

    public final void tryInstallUpdate(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Uri uri = this.updateFileUri;
        if (uri != null) {
            silentInstall(activity, uri);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void silentInstall(Activity activity, Uri uri) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setDataAndType(uri, "application/vnd.android.package-archive");
        intent.addFlags(1);
        intent.addFlags(268435456);
        activity.startActivity(intent);
    }
}
