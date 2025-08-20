package io.sentry.android.okhttp;

import androidx.core.app.NotificationCompat;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import io.sentry.Breadcrumb;
import io.sentry.Hint;
import io.sentry.IHub;
import io.sentry.ISpan;
import io.sentry.SentryBaseEvent;
import io.sentry.SpanContext;
import io.sentry.SpanDataConvention;
import io.sentry.SpanStatus;
import io.sentry.TypeCheckHint;
import io.sentry.protocol.Response;
import io.sentry.util.UrlUtils;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Request;
/* compiled from: SentryOkHttpEvent.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J-\u0010\u0012\u001a\u00020\u00132%\b\u0002\u0010\u0014\u001a\u001f\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0015J5\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u000f2%\b\u0002\u0010\u0014\u001a\u001f\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0015J\u0010\u0010\u001b\u001a\u00020\u00132\b\u0010\u001c\u001a\u0004\u0018\u00010\u000fJ\u0010\u0010\u001d\u001a\u00020\u00132\b\u0010\u001e\u001a\u0004\u0018\u00010\u000fJ\u000e\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020!J\u000e\u0010\"\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010#\u001a\u00020\u00132\u0006\u0010 \u001a\u00020!J\u000e\u0010$\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u000fR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\u0004\u0018\u00010\nX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lio/sentry/android/okhttp/SentryOkHttpEvent;", "", "hub", "Lio/sentry/IHub;", SentryBaseEvent.JsonKeys.REQUEST, "Lokhttp3/Request;", "(Lio/sentry/IHub;Lokhttp3/Request;)V", "breadcrumb", "Lio/sentry/Breadcrumb;", "callRootSpan", "Lio/sentry/ISpan;", "getCallRootSpan$sentry_android_okhttp_release", "()Lio/sentry/ISpan;", "eventSpans", "", "", Response.TYPE, "Lokhttp3/Response;", "finishEvent", "", "beforeFinish", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", TtmlNode.TAG_SPAN, "finishSpan", NotificationCompat.CATEGORY_EVENT, "setError", "errorMessage", "setProtocol", "protocolName", "setRequestBodySize", "byteCount", "", "setResponse", "setResponseBodySize", "startSpan", "sentry-android-okhttp_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SentryOkHttpEvent {
    private final Breadcrumb breadcrumb;
    private final ISpan callRootSpan;
    private final Map<String, ISpan> eventSpans;
    private final IHub hub;
    private final Request request;
    private okhttp3.Response response;

    public SentryOkHttpEvent(IHub hub, Request request) {
        ISpan iSpan;
        Intrinsics.checkNotNullParameter(hub, "hub");
        Intrinsics.checkNotNullParameter(request, "request");
        this.hub = hub;
        this.request = request;
        this.eventSpans = new ConcurrentHashMap();
        UrlUtils.UrlDetails parse = UrlUtils.parse(request.url().toString());
        Intrinsics.checkNotNullExpressionValue(parse, "parse(request.url.toString())");
        String urlOrFallback = parse.getUrlOrFallback();
        Intrinsics.checkNotNullExpressionValue(urlOrFallback, "urlDetails.urlOrFallback");
        String host = request.url().host();
        String encodedPath = request.url().encodedPath();
        String method = request.method();
        ISpan span = hub.getSpan();
        if (span != null) {
            iSpan = span.startChild("http.client", method + ' ' + urlOrFallback);
        } else {
            iSpan = null;
        }
        this.callRootSpan = iSpan;
        SpanContext spanContext = iSpan != null ? iSpan.getSpanContext() : null;
        if (spanContext != null) {
            spanContext.setOrigin(SentryOkHttpEventKt.TRACE_ORIGIN);
        }
        parse.applyToSpan(iSpan);
        Breadcrumb http = Breadcrumb.http(urlOrFallback, method);
        Intrinsics.checkNotNullExpressionValue(http, "http(url, method)");
        this.breadcrumb = http;
        http.setData("host", host);
        http.setData("path", encodedPath);
        if (iSpan != null) {
            iSpan.setData("url", urlOrFallback);
        }
        if (iSpan != null) {
            iSpan.setData("host", host);
        }
        if (iSpan != null) {
            iSpan.setData("path", encodedPath);
        }
        if (iSpan != null) {
            iSpan.setData(SpanDataConvention.HTTP_METHOD_KEY, method);
        }
    }

    public final ISpan getCallRootSpan$sentry_android_okhttp_release() {
        return this.callRootSpan;
    }

    public final void setResponse(okhttp3.Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        this.response = response;
        this.breadcrumb.setData("protocol", response.protocol().name());
        this.breadcrumb.setData(Response.JsonKeys.STATUS_CODE, Integer.valueOf(response.code()));
        ISpan iSpan = this.callRootSpan;
        if (iSpan != null) {
            iSpan.setData("protocol", response.protocol().name());
        }
        ISpan iSpan2 = this.callRootSpan;
        if (iSpan2 != null) {
            iSpan2.setData(SpanDataConvention.HTTP_STATUS_CODE_KEY, Integer.valueOf(response.code()));
        }
        ISpan iSpan3 = this.callRootSpan;
        if (iSpan3 == null) {
            return;
        }
        iSpan3.setStatus(SpanStatus.fromHttpStatusCode(response.code()));
    }

    public final void setProtocol(String str) {
        if (str != null) {
            this.breadcrumb.setData("protocol", str);
            ISpan iSpan = this.callRootSpan;
            if (iSpan != null) {
                iSpan.setData("protocol", str);
            }
        }
    }

    public final void setRequestBodySize(long j) {
        if (j > -1) {
            this.breadcrumb.setData("request_content_length", Long.valueOf(j));
            ISpan iSpan = this.callRootSpan;
            if (iSpan != null) {
                iSpan.setData("http.request_content_length", Long.valueOf(j));
            }
        }
    }

    public final void setResponseBodySize(long j) {
        if (j > -1) {
            this.breadcrumb.setData("response_content_length", Long.valueOf(j));
            ISpan iSpan = this.callRootSpan;
            if (iSpan != null) {
                iSpan.setData(SpanDataConvention.HTTP_RESPONSE_CONTENT_LENGTH_KEY, Long.valueOf(j));
            }
        }
    }

    public final void setError(String str) {
        if (str != null) {
            this.breadcrumb.setData("error_message", str);
            ISpan iSpan = this.callRootSpan;
            if (iSpan != null) {
                iSpan.setData("error_message", str);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void startSpan(String event) {
        ISpan iSpan;
        Intrinsics.checkNotNullParameter(event, "event");
        switch (event.hashCode()) {
            case -1551625182:
                if (event.equals(SentryOkHttpEventListener.SECURE_CONNECT_EVENT)) {
                    iSpan = this.eventSpans.get(SentryOkHttpEventListener.CONNECT_EVENT);
                    break;
                }
                iSpan = this.callRootSpan;
                break;
            case -21341816:
                if (event.equals(SentryOkHttpEventListener.RESPONSE_HEADERS_EVENT)) {
                    iSpan = this.eventSpans.get(SentryOkHttpEventListener.CONNECTION_EVENT);
                    break;
                }
                iSpan = this.callRootSpan;
                break;
            case 1302741330:
                if (event.equals(SentryOkHttpEventListener.REQUEST_BODY_EVENT)) {
                    iSpan = this.eventSpans.get(SentryOkHttpEventListener.CONNECTION_EVENT);
                    break;
                }
                iSpan = this.callRootSpan;
                break;
            case 1382943190:
                if (event.equals(SentryOkHttpEventListener.REQUEST_HEADERS_EVENT)) {
                    iSpan = this.eventSpans.get(SentryOkHttpEventListener.CONNECTION_EVENT);
                    break;
                }
                iSpan = this.callRootSpan;
                break;
            case 1676238560:
                if (event.equals(SentryOkHttpEventListener.RESPONSE_BODY_EVENT)) {
                    iSpan = this.eventSpans.get(SentryOkHttpEventListener.CONNECTION_EVENT);
                    break;
                }
                iSpan = this.callRootSpan;
                break;
            default:
                iSpan = this.callRootSpan;
                break;
        }
        if (iSpan == null) {
            iSpan = this.callRootSpan;
        }
        if (iSpan != null) {
            ISpan startChild = iSpan.startChild("http.client." + event);
            if (startChild == null) {
                return;
            }
            startChild.getSpanContext().setOrigin(SentryOkHttpEventKt.TRACE_ORIGIN);
            this.eventSpans.put(event, startChild);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void finishSpan$default(SentryOkHttpEvent sentryOkHttpEvent, String str, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = null;
        }
        sentryOkHttpEvent.finishSpan(str, function1);
    }

    public final void finishSpan(String event, Function1<? super ISpan, Unit> function1) {
        Intrinsics.checkNotNullParameter(event, "event");
        ISpan iSpan = this.eventSpans.get(event);
        if (iSpan == null) {
            return;
        }
        if (function1 != null) {
            function1.invoke(iSpan);
        }
        ISpan iSpan2 = this.callRootSpan;
        if (iSpan2 != null && function1 != null) {
            function1.invoke(iSpan2);
        }
        iSpan.finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void finishEvent$default(SentryOkHttpEvent sentryOkHttpEvent, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = null;
        }
        sentryOkHttpEvent.finishEvent(function1);
    }

    public final void finishEvent(Function1<? super ISpan, Unit> function1) {
        if (this.callRootSpan == null) {
            return;
        }
        ArrayList<ISpan> arrayList = new ArrayList();
        for (Object obj : this.eventSpans.values()) {
            if (!((ISpan) obj).isFinished()) {
                arrayList.add(obj);
            }
        }
        for (ISpan iSpan : arrayList) {
            iSpan.finish(SpanStatus.DEADLINE_EXCEEDED);
        }
        if (function1 != null) {
            function1.invoke(this.callRootSpan);
        }
        this.callRootSpan.finish();
        Hint hint = new Hint();
        hint.set(TypeCheckHint.OKHTTP_REQUEST, this.request);
        okhttp3.Response response = this.response;
        if (response != null) {
            hint.set(TypeCheckHint.OKHTTP_RESPONSE, response);
        }
        this.hub.addBreadcrumb(this.breadcrumb, hint);
    }
}
