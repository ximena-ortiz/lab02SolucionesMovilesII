package com.chuckerteam.chucker.api;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import io.sentry.SentryBaseEvent;
import io.sentry.protocol.Response;
import java.io.IOException;
import kotlin.Metadata;
import okhttp3.Request;
import okio.ByteString;
/* compiled from: BodyDecoder.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u001a\u0010\b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\u000b"}, d2 = {"Lcom/chuckerteam/chucker/api/BodyDecoder;", "", "decodeRequest", "", SentryBaseEvent.JsonKeys.REQUEST, "Lokhttp3/Request;", TtmlNode.TAG_BODY, "Lokio/ByteString;", "decodeResponse", Response.TYPE, "Lokhttp3/Response;", "com.github.ChuckerTeam.Chucker.library-no-op"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface BodyDecoder {
    String decodeRequest(Request request, ByteString byteString) throws IOException;

    String decodeResponse(okhttp3.Response response, ByteString byteString) throws IOException;
}
