package com.livechatinc.inappchat;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.webkit.ConsoleMessage;
import android.webkit.CookieManager;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.exoplayer2.C;
import com.livechatinc.inappchat.models.NewMessageModel;
import com.softlabs.bet20.GlobalKt;
import io.sentry.android.core.SentryLogcatAdapter;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes5.dex */
public class ChatWindowViewImpl extends FrameLayout implements ChatWindowView {
    private static final int REQUEST_CODE_AUDIO_PERMISSIONS = 89292;
    private static final int REQUEST_CODE_FILE_UPLOAD = 21354;
    private boolean chatUiReady;
    private ChatWindowConfiguration config;
    private ChatWindowEventsListener eventsListener;
    private boolean initialized;
    private ViewTreeObserver.OnGlobalLayoutListener layoutListener;
    private ValueCallback<Uri[]> mUriArrayUploadCallback;
    private ValueCallback<Uri> mUriUploadCallback;
    private ProgressBar progressBar;
    private Button reloadButton;
    private TextView statusText;
    private PermissionRequest webRequestPermissions;
    private WebView webView;
    private WebView webViewPopup;

    private boolean isVersionPreHoneycomb() {
        return false;
    }

    public ChatWindowViewImpl(Context context) {
        super(context);
        this.chatUiReady = false;
        initView(context);
    }

    public ChatWindowViewImpl(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.chatUiReady = false;
        initView(context);
    }

    private void initView(Context context) {
        setFitsSystemWindows(true);
        setVisibility(8);
        LayoutInflater.from(context).inflate(R.layout.view_chat_window_internal, (ViewGroup) this, true);
        this.webView = (WebView) findViewById(R.id.chat_window_web_view);
        this.statusText = (TextView) findViewById(R.id.chat_window_status_text);
        this.progressBar = (ProgressBar) findViewById(R.id.chat_window_progress);
        Button button = (Button) findViewById(R.id.chat_window_button);
        this.reloadButton = button;
        button.setOnClickListener(new View.OnClickListener() { // from class: com.livechatinc.inappchat.ChatWindowViewImpl.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ChatWindowViewImpl.this.reload();
            }
        });
        if (Build.VERSION.RELEASE.matches("4\\.4(\\.[12])?")) {
            String userAgentString = this.webView.getSettings().getUserAgentString();
            WebSettings settings = this.webView.getSettings();
            settings.setUserAgentString(userAgentString + " AndroidNoFilesharing");
        }
        CookieManager.getInstance().setAcceptCookie(true);
        this.webView.setFocusable(true);
        WebSettings settings2 = this.webView.getSettings();
        settings2.setJavaScriptEnabled(true);
        settings2.setAppCacheEnabled(true);
        settings2.setJavaScriptCanOpenWindowsAutomatically(true);
        settings2.setSupportMultipleWindows(true);
        settings2.setDomStorageEnabled(true);
        settings2.setMediaPlaybackRequiresUserGesture(false);
        CookieManager.getInstance().setAcceptThirdPartyCookies(this.webView, true);
        this.webView.setWebViewClient(new LCWebViewClient());
        this.webView.setWebChromeClient(new LCWebChromeClient());
        this.webView.requestFocus(130);
        this.webView.setVisibility(8);
        this.webView.setOnTouchListener(new View.OnTouchListener() { // from class: com.livechatinc.inappchat.ChatWindowViewImpl.2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if ((action == 0 || action == 1) && !view.hasFocus()) {
                    view.requestFocus();
                    return false;
                }
                return false;
            }
        });
        this.webView.addJavascriptInterface(new ChatWindowJsInterface(this), ChatWindowJsInterface.BRIDGE_OBJECT_NAME);
        adjustResizeOnGlobalLayout(this.webView, getActivity());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Activity getActivity() {
        for (Context context = getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }

    private void adjustResizeOnGlobalLayout(final WebView webView, Activity activity) {
        if (shouldAdjustLayout(getActivity())) {
            View decorView = activity.getWindow().getDecorView();
            this.layoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.livechatinc.inappchat.ChatWindowViewImpl.3
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    View decorView2 = ChatWindowViewImpl.this.getActivity().getWindow().getDecorView();
                    ChatWindowViewImpl chatWindowViewImpl = ChatWindowViewImpl.this;
                    DisplayMetrics displayMetrics = chatWindowViewImpl.getResources().getDisplayMetrics();
                    Rect rect = new Rect();
                    decorView2.getWindowVisibleDisplayFrame(rect);
                    int i = displayMetrics.heightPixels - rect.bottom;
                    if (chatWindowViewImpl.getPaddingBottom() != i) {
                        chatWindowViewImpl.setPadding(chatWindowViewImpl.getPaddingLeft(), chatWindowViewImpl.getPaddingTop(), chatWindowViewImpl.getPaddingRight(), i);
                    } else if (i != 0) {
                        webView.evaluateJavascript("if (document.activeElement) { document.activeElement.scrollIntoView({behavior: \"smooth\", block: \"center\", inline: \"nearest\"}); }", null);
                    }
                }
            };
            decorView.getViewTreeObserver().addOnGlobalLayoutListener(this.layoutListener);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeLayoutListener();
        this.webView.destroy();
        super.onDetachedFromWindow();
    }

    private void removeLayoutListener() {
        if (this.layoutListener == null) {
            return;
        }
        getActivity().getWindow().getDecorView().getViewTreeObserver().removeOnGlobalLayoutListener(this.layoutListener);
    }

    private boolean shouldAdjustLayout(Activity activity) {
        return Build.VERSION.SDK_INT < 30 && (activity.getWindow().getAttributes().flags & 1024) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reload() {
        if (this.initialized) {
            this.chatUiReady = false;
            this.webView.reload();
            return;
        }
        reinitialize();
    }

    private void reinitialize() {
        this.webView.setVisibility(8);
        this.progressBar.setVisibility(0);
        this.statusText.setVisibility(8);
        this.reloadButton.setVisibility(8);
        this.initialized = false;
        initialize();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String constructChatUrl(JSONObject jSONObject) {
        try {
            String str = jSONObject.getString("chat_url").replace("{%license%}", this.config.getParams().get(ChatWindowConfiguration.KEY_LICENCE_NUMBER)).replace("{%group%}", this.config.getParams().get(ChatWindowConfiguration.KEY_GROUP_ID)) + "&native_platform=android";
            if (this.config.getParams().get(ChatWindowConfiguration.KEY_VISITOR_NAME) != null) {
                str = str + "&name=" + URLEncoder.encode(this.config.getParams().get(ChatWindowConfiguration.KEY_VISITOR_NAME), C.UTF8_NAME).replace("+", "%20");
            }
            if (this.config.getParams().get(ChatWindowConfiguration.KEY_VISITOR_EMAIL) != null) {
                str = str + "&email=" + URLEncoder.encode(this.config.getParams().get(ChatWindowConfiguration.KEY_VISITOR_EMAIL), C.UTF8_NAME);
            }
            String escapeCustomParams = escapeCustomParams(this.config.getParams(), str);
            if (!TextUtils.isEmpty(escapeCustomParams)) {
                str = str + "&params=" + escapeCustomParams;
            }
            if (str.startsWith("http")) {
                return str;
            }
            return GlobalKt.PROTOCOL + str;
        } catch (UnsupportedEncodingException | JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    private String escapeCustomParams(Map<String, String> map, String str) {
        String str2 = "";
        for (String str3 : map.keySet()) {
            if (str3.startsWith(ChatWindowConfiguration.CUSTOM_PARAM_PREFIX)) {
                String encode = Uri.encode(str3.replace(ChatWindowConfiguration.CUSTOM_PARAM_PREFIX, ""));
                String encode2 = Uri.encode(map.get(str3));
                if (!TextUtils.isEmpty(str2)) {
                    str2 = str2 + "&";
                }
                str2 = str2 + encode + "=" + encode2;
            }
        }
        return Uri.encode(str2);
    }

    private void checkConfiguration() {
        if (this.config == null) {
            throw new IllegalStateException("Config must be provided before initialization");
        }
        if (this.initialized) {
            throw new IllegalStateException("Chat Window already initialized");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onHideChatWindow() {
        post(new Runnable() { // from class: com.livechatinc.inappchat.ChatWindowViewImpl.4
            @Override // java.lang.Runnable
            public void run() {
                ChatWindowViewImpl.this.hideChatWindow();
            }
        });
    }

    @Override // com.livechatinc.inappchat.ChatWindowView
    public void showChatWindow() {
        setVisibility(0);
        if (this.eventsListener != null) {
            post(new Runnable() { // from class: com.livechatinc.inappchat.ChatWindowViewImpl.5
                @Override // java.lang.Runnable
                public void run() {
                    ChatWindowViewImpl.this.eventsListener.onChatWindowVisibilityChanged(true);
                }
            });
        }
    }

    @Override // com.livechatinc.inappchat.ChatWindowView
    public void hideChatWindow() {
        setVisibility(8);
        if (this.eventsListener != null) {
            post(new Runnable() { // from class: com.livechatinc.inappchat.ChatWindowViewImpl.6
                @Override // java.lang.Runnable
                public void run() {
                    ChatWindowViewImpl.this.eventsListener.onChatWindowVisibilityChanged(false);
                }
            });
        }
    }

    @Override // com.livechatinc.inappchat.ChatWindowView
    public boolean isChatLoaded() {
        return this.chatUiReady;
    }

    @Override // com.livechatinc.inappchat.ChatWindowView
    public boolean onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        PermissionRequest permissionRequest;
        if (i != REQUEST_CODE_AUDIO_PERMISSIONS || (permissionRequest = this.webRequestPermissions) == null) {
            return false;
        }
        permissionRequest.grant(new String[]{"android.webkit.resource.AUDIO_CAPTURE", "android.webkit.resource.VIDEO_CAPTURE"});
        this.webRequestPermissions = null;
        return true;
    }

    @Override // com.livechatinc.inappchat.ChatWindowView
    public boolean onBackPressed() {
        if (isShown()) {
            onHideChatWindow();
            return true;
        }
        return false;
    }

    @Override // com.livechatinc.inappchat.ChatWindowView
    public boolean setConfiguration(ChatWindowConfiguration chatWindowConfiguration) {
        ChatWindowConfiguration chatWindowConfiguration2 = this.config;
        boolean z = chatWindowConfiguration2 != null && chatWindowConfiguration2.equals(chatWindowConfiguration);
        this.config = chatWindowConfiguration;
        return !z;
    }

    @Override // com.livechatinc.inappchat.ChatWindowView
    public void initialize() {
        checkConfiguration();
        this.initialized = true;
        Volley.newRequestQueue(getContext()).add(new JsonObjectRequest(0, "https://cdn.livechatinc.com/app/mobile/urls.json", null, new Response.Listener<JSONObject>() { // from class: com.livechatinc.inappchat.ChatWindowViewImpl.7
            @Override // com.android.volley.Response.Listener
            public void onResponse(JSONObject jSONObject) {
                Log.d("ChatWindowView", "Response: " + jSONObject);
                String constructChatUrl = ChatWindowViewImpl.this.constructChatUrl(jSONObject);
                Log.d("ChatWindowView", "constructed url: " + constructChatUrl);
                ChatWindowViewImpl.this.initialized = true;
                if (constructChatUrl != null && ChatWindowViewImpl.this.getContext() != null) {
                    ChatWindowViewImpl.this.webView.loadUrl(constructChatUrl);
                    ChatWindowViewImpl.this.webView.setVisibility(0);
                }
                if (ChatWindowViewImpl.this.eventsListener != null) {
                    ChatWindowViewImpl.this.eventsListener.onWindowInitialized();
                }
            }
        }, new Response.ErrorListener() { // from class: com.livechatinc.inappchat.ChatWindowViewImpl.8
            @Override // com.android.volley.Response.ErrorListener
            public void onErrorResponse(VolleyError volleyError) {
                Log.d("ChatWindowView", "Error response: " + volleyError);
                boolean z = false;
                ChatWindowViewImpl.this.initialized = false;
                int i = volleyError.networkResponse != null ? volleyError.networkResponse.statusCode : -1;
                if (ChatWindowViewImpl.this.eventsListener != null && ChatWindowViewImpl.this.eventsListener.onError(ChatWindowErrorType.InitialConfiguration, i, volleyError.getMessage())) {
                    z = true;
                }
                if (ChatWindowViewImpl.this.getContext() != null) {
                    ChatWindowViewImpl.this.onErrorDetected(z, ChatWindowErrorType.InitialConfiguration, i, volleyError.getMessage());
                }
            }
        }));
    }

    @Override // com.livechatinc.inappchat.ChatWindowView
    public boolean onActivityResult(int i, int i2, Intent intent) {
        if (i == REQUEST_CODE_FILE_UPLOAD) {
            if (i2 == -1 && intent != null) {
                receiveUploadedData(intent);
                return true;
            }
            resetAllUploadCallbacks();
            return true;
        }
        return false;
    }

    @Override // com.livechatinc.inappchat.ChatWindowView
    public void setEventsListener(ChatWindowEventsListener chatWindowEventsListener) {
        this.eventsListener = chatWindowEventsListener;
    }

    @Override // com.livechatinc.inappchat.ChatWindowView
    public void reload(Boolean bool) {
        if (bool.booleanValue()) {
            reinitialize();
            return;
        }
        this.chatUiReady = false;
        this.webView.reload();
    }

    private void receiveUploadedData(Intent intent) {
        if (isUriArrayUpload()) {
            receiveUploadedUriArray(intent);
        } else if (isVersionPreHoneycomb()) {
            receiveUploadedUriPreHoneycomb(intent);
        } else {
            receiveUploadedUri(intent);
        }
    }

    private boolean isUriArrayUpload() {
        return this.mUriArrayUploadCallback != null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onUiReady() {
        this.chatUiReady = true;
        post(new Runnable() { // from class: com.livechatinc.inappchat.ChatWindowViewImpl.9
            @Override // java.lang.Runnable
            public void run() {
                ChatWindowViewImpl.this.hideProgressBar();
            }
        });
    }

    protected void hideProgressBar() {
        this.progressBar.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onNewMessageReceived(final NewMessageModel newMessageModel) {
        if (this.eventsListener != null) {
            post(new Runnable() { // from class: com.livechatinc.inappchat.ChatWindowViewImpl.10
                @Override // java.lang.Runnable
                public void run() {
                    ChatWindowViewImpl.this.eventsListener.onNewMessage(newMessageModel, ChatWindowViewImpl.this.isShown());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public class LCWebViewClient extends WebViewClient {
        LCWebViewClient() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            if (str.startsWith("https://www.facebook.com/dialog/return/arbiter") && ChatWindowViewImpl.this.webViewPopup != null) {
                ChatWindowViewImpl.this.webViewPopup.setVisibility(8);
                ChatWindowViewImpl chatWindowViewImpl = ChatWindowViewImpl.this;
                chatWindowViewImpl.removeView(chatWindowViewImpl.webViewPopup);
                ChatWindowViewImpl.this.webViewPopup = null;
            }
            super.onPageFinished(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, final WebResourceError webResourceError) {
            final boolean z = ChatWindowViewImpl.this.eventsListener != null && ChatWindowViewImpl.this.eventsListener.onError(ChatWindowErrorType.WebViewClient, webResourceError.getErrorCode(), String.valueOf(webResourceError.getDescription()));
            ChatWindowViewImpl.this.post(new Runnable() { // from class: com.livechatinc.inappchat.ChatWindowViewImpl.LCWebViewClient.1
                @Override // java.lang.Runnable
                public void run() {
                    ChatWindowViewImpl.this.onErrorDetected(z, ChatWindowErrorType.WebViewClient, webResourceError.getErrorCode(), String.valueOf(webResourceError.getDescription()));
                }
            });
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            SentryLogcatAdapter.e("ChatWindow Widget", "onReceivedError: " + webResourceError.getErrorCode() + ": desc: " + ((Object) webResourceError.getDescription()) + " url: " + webResourceRequest.getUrl());
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, final int i, final String str, String str2) {
            final boolean z = ChatWindowViewImpl.this.eventsListener != null && ChatWindowViewImpl.this.eventsListener.onError(ChatWindowErrorType.WebViewClient, i, str);
            ChatWindowViewImpl.this.post(new Runnable() { // from class: com.livechatinc.inappchat.ChatWindowViewImpl.LCWebViewClient.2
                @Override // java.lang.Runnable
                public void run() {
                    ChatWindowViewImpl.this.onErrorDetected(z, ChatWindowErrorType.WebViewClient, i, str);
                }
            });
            super.onReceivedError(webView, i, str, str2);
            SentryLogcatAdapter.e("ChatWindow Widget", "onReceivedError: " + i + ": desc: " + str + " url: " + str2);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            return handleUri(webView, Uri.parse(str));
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            return handleUri(webView, webResourceRequest.getUrl());
        }

        private boolean handleUri(WebView webView, Uri uri) {
            String uri2 = uri.toString();
            Log.i("ChatWindowView", "handle url: " + uri2);
            if (uri2.matches("https://.+facebook.+(/dialog/oauth\\?|/login\\.php\\?|/dialog/return/arbiter\\?).+")) {
                return false;
            }
            if (ChatWindowViewImpl.this.webViewPopup != null) {
                ChatWindowViewImpl.this.webViewPopup.setVisibility(8);
                ChatWindowViewImpl chatWindowViewImpl = ChatWindowViewImpl.this;
                chatWindowViewImpl.removeView(chatWindowViewImpl.webViewPopup);
                ChatWindowViewImpl.this.webViewPopup = null;
            }
            if (uri2.equals(webView.getOriginalUrl()) || ChatWindowViewImpl.isSecureLivechatIncDomain(uri.getHost())) {
                return false;
            }
            if (ChatWindowViewImpl.this.eventsListener == null || !ChatWindowViewImpl.this.eventsListener.handleUri(uri)) {
                ChatWindowViewImpl.this.getContext().startActivity(new Intent("android.intent.action.VIEW", uri));
                return true;
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onErrorDetected(boolean z, ChatWindowErrorType chatWindowErrorType, int i, String str) {
        this.progressBar.setVisibility(8);
        if (z) {
            return;
        }
        if (this.chatUiReady && chatWindowErrorType == ChatWindowErrorType.WebViewClient && i == -2) {
            return;
        }
        this.webView.setVisibility(8);
        this.statusText.setVisibility(0);
        this.reloadButton.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isSecureLivechatIncDomain(String str) {
        return str != null && Pattern.compile("(secure-?(lc|dal|fra|)\\.(livechat|livechatinc)\\.com)").matcher(str).find();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public class LCWebChromeClient extends WebChromeClient {
        LCWebChromeClient() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
            ChatWindowViewImpl.this.webViewPopup = new WebView(ChatWindowViewImpl.this.getContext());
            CookieManager.getInstance();
            CookieManager.getInstance().setAcceptThirdPartyCookies(ChatWindowViewImpl.this.webViewPopup, true);
            ChatWindowViewImpl.this.webViewPopup.setVerticalScrollBarEnabled(false);
            ChatWindowViewImpl.this.webViewPopup.setHorizontalScrollBarEnabled(false);
            ChatWindowViewImpl.this.webViewPopup.setWebViewClient(new LCWebViewClient());
            ChatWindowViewImpl.this.webViewPopup.getSettings().setJavaScriptEnabled(true);
            ChatWindowViewImpl.this.webViewPopup.getSettings().setSavePassword(false);
            ChatWindowViewImpl.this.webViewPopup.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            ChatWindowViewImpl chatWindowViewImpl = ChatWindowViewImpl.this;
            chatWindowViewImpl.addView(chatWindowViewImpl.webViewPopup);
            ((WebView.WebViewTransport) message.obj).setWebView(ChatWindowViewImpl.this.webViewPopup);
            message.sendToTarget();
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public void onCloseWindow(WebView webView) {
            Log.d("onCloseWindow", "called");
        }

        public void openFileChooser(ValueCallback<Uri> valueCallback) {
            ChatWindowViewImpl.this.chooseUriToUpload(valueCallback);
        }

        public void openFileChooser(ValueCallback<Uri> valueCallback, String str) {
            ChatWindowViewImpl.this.chooseUriToUpload(valueCallback);
        }

        public void openFileChooser(ValueCallback<Uri> valueCallback, String str, String str2) {
            ChatWindowViewImpl.this.chooseUriToUpload(valueCallback);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
            ChatWindowViewImpl.this.chooseUriArrayToUpload(valueCallback);
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public void onPermissionRequest(PermissionRequest permissionRequest) {
            ChatWindowViewImpl.this.webRequestPermissions = permissionRequest;
            ChatWindowViewImpl.this.eventsListener.onRequestAudioPermissions(new String[]{"android.permission.RECORD_AUDIO", "android.permission.CAMERA", "android.permission.MODIFY_AUDIO_SETTINGS"}, ChatWindowViewImpl.REQUEST_CODE_AUDIO_PERMISSIONS);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(final ConsoleMessage consoleMessage) {
            if (consoleMessage.messageLevel() == ConsoleMessage.MessageLevel.ERROR) {
                final boolean z = ChatWindowViewImpl.this.eventsListener != null && ChatWindowViewImpl.this.eventsListener.onError(ChatWindowErrorType.Console, -1, consoleMessage.message());
                ChatWindowViewImpl.this.post(new Runnable() { // from class: com.livechatinc.inappchat.ChatWindowViewImpl.LCWebChromeClient.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ChatWindowViewImpl.this.onErrorDetected(z, ChatWindowErrorType.Console, -1, consoleMessage.message());
                    }
                });
            }
            Log.i("ChatWindowView", "onConsoleMessage" + consoleMessage.messageLevel().name() + " " + consoleMessage.message());
            return super.onConsoleMessage(consoleMessage);
        }
    }

    private void receiveUploadedUriArray(Intent intent) {
        Uri[] uriArr;
        try {
            uriArr = new Uri[]{Uri.parse(intent.getDataString())};
        } catch (Exception unused) {
            uriArr = null;
        }
        this.mUriArrayUploadCallback.onReceiveValue(uriArr);
        this.mUriArrayUploadCallback = null;
    }

    private void receiveUploadedUriPreHoneycomb(Intent intent) {
        this.mUriUploadCallback.onReceiveValue(intent.getData());
        this.mUriUploadCallback = null;
    }

    private void receiveUploadedUri(Intent intent) {
        Uri uri;
        try {
            uri = Uri.fromFile(new File(UriUtils.getFilePathFromUri(getContext(), intent.getData())));
        } catch (Exception unused) {
            uri = null;
        }
        this.mUriUploadCallback.onReceiveValue(uri);
        this.mUriUploadCallback = null;
    }

    private void resetAllUploadCallbacks() {
        resetUriUploadCallback();
        resetUriArrayUploadCallback();
    }

    private void resetUriUploadCallback() {
        ValueCallback<Uri> valueCallback = this.mUriUploadCallback;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(null);
            this.mUriUploadCallback = null;
        }
    }

    private void resetUriArrayUploadCallback() {
        ValueCallback<Uri[]> valueCallback = this.mUriArrayUploadCallback;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(null);
            this.mUriArrayUploadCallback = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void chooseUriToUpload(ValueCallback<Uri> valueCallback) {
        resetAllUploadCallbacks();
        this.mUriUploadCallback = valueCallback;
        startFileChooserActivity();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void chooseUriArrayToUpload(ValueCallback<Uri[]> valueCallback) {
        resetAllUploadCallbacks();
        this.mUriArrayUploadCallback = valueCallback;
        startFileChooserActivity();
    }

    private void startFileChooserActivity() {
        if (this.eventsListener != null) {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.addCategory("android.intent.category.OPENABLE");
            intent.setType("*/*");
            this.eventsListener.onStartFilePickerActivity(intent, REQUEST_CODE_FILE_UPLOAD);
            return;
        }
        SentryLogcatAdapter.e("ChatWindowView", "You must provide a listener to handle file sharing");
        Toast.makeText(getContext(), R.string.cant_share_files, 0).show();
    }
}
