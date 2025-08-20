package com.amplitude.api;

import android.content.Context;
import com.amplitude.api.PinnedAmplitudeClient;
import com.amplitude.util.DoubleCheck;
import com.amplitude.util.Provider;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okio.Buffer;
import okio.ByteString;
/* loaded from: classes4.dex */
public class PinnedAmplitudeClient extends AmplitudeClient {
    private static final String TAG = "com.amplitude.api.PinnedAmplitudeClient";
    protected boolean initializedSSLSocketFactory;
    protected SSLSocketFactory sslSocketFactory;
    private static final AmplitudeLog logger = AmplitudeLog.getLogger();
    private static final String CERTIFICATE_1 = "MIIGCDCCA/CgAwIBAgIQKy5u6tl1NmwUim7bo3yMBzANBgkqhkiG9w0BAQwFADCBhTELMAkGA1UEBhMCR0IxGzAZBgNVBAgTEkdyZWF0ZXIgTWFuY2hlc3RlcjEQMA4GA1UEBxMHU2FsZm9yZDEaMBgGA1UEChMRQ09NT0RPIENBIExpbWl0ZWQxKzApBgNVBAMTIkNPTU9ETyBSU0EgQ2VydGlmaWNhdGlvbiBBdXRob3JpdHkwHhcNMTQwMjEyMDAwMDAwWhcNMjkwMjExMjM1OTU5WjCBkDELMAkGA1UEBhMCR0IxGzAZBgNVBAgTEkdyZWF0ZXIgTWFuY2hlc3RlcjEQMA4GA1UEBxMHU2FsZm9yZDEaMBgGA1UEChMRQ09NT0RPIENBIExpbWl0ZWQxNjA0BgNVBAMTLUNPTU9ETyBSU0EgRG9tYWluIFZhbGlkYXRpb24gU2VjdXJlIFNlcnZlciBDQTCCASIwDQYJKoZIhvcNAQEBBQADggEPADCCAQoCggEBAI7CAhnhoFmk6zg1jSz9AdDTScBkxwtiBUUWOqigwAwCfx3M28ShbXcDow+G+eMGnD4LgYqbSRutA776S9uMIO3Vzl5ljj4Nr0zCsLdFXlIvNN5IJGS0Qa4Al/e+Z96e0HqnU4A7fK31llVvl0cKfIWLIpeNs4TgllfQcBhglo/uLQeTnaG6ytHNe+nEKpooIZFNb5JPJaXyejXdJtxGpdCsWTWM/06RQ1A/WZMebFEh7lgUq/51UHg+TLAchhP6a5i84DuUHoVS3AOTJBhuyydRReZw3iVDpA3hSqXttn7IzW3uLh0nc13cRTCAquOyQQuvvUSH2rnlG51/ruWFgqUCAwEAAaOCAWUwggFhMB8GA1UdIwQYMBaAFLuvfgI9+qbxPISOre44mOzZMjLUMB0GA1UdDgQWBBSQr2o6lFoL2JDqElZz30O0Oija5zAOBgNVHQ8BAf8EBAMCAYYwEgYDVR0TAQH/BAgwBgEB/wIBADAdBgNVHSUEFjAUBggrBgEFBQcDAQYIKwYBBQUHAwIwGwYDVR0gBBQwEjAGBgRVHSAAMAgGBmeBDAECATBMBgNVHR8ERTBDMEGgP6A9hjtodHRwOi8vY3JsLmNvbW9kb2NhLmNvbS9DT01PRE9SU0FDZXJ0aWZpY2F0aW9uQXV0aG9yaXR5LmNybDBxBggrBgEFBQcBAQRlMGMwOwYIKwYBBQUHMAKGL2h0dHA6Ly9jcnQuY29tb2RvY2EuY29tL0NPTU9ET1JTQUFkZFRydXN0Q0EuY3J0MCQGCCsGAQUFBzABhhhodHRwOi8vb2NzcC5jb21vZG9jYS5jb20wDQYJKoZIhvcNAQEMBQADggIBAE4rdk+SHGI2ibp3wScF9BzWRJ2pmj6q1WZmAT7qSeaiNbz69t2Vjpk1mA42GHWx3d1Qcnyu3HeIzg/3kCDKo2cuH1Z/e+FE6kKVxF0NAVBGFfKBiVlsit2M8RKhjTpCipj4SzR7JzsItG8kO3KdY3RYPBpsP0/HEZrIqPW1N+8QRcZs2eBelSaz662jue5/DJpmNXMyYE7l3YphLG5SEXdoltMYdVEVABt0iN3hxzgEQyjpFv3ZBdRdRydg1vs4O2xyopT4Qhrf7W8GjEXCBgCq5Ojc2bXhc3js9iPc0d1sjhqPpepUfJa3w/5Vjo1JXvxku88+vZbrac2/4EjxYoIQ5QxGV/Iz2tDIY+3GH5QFlkoakdH368+PUq4NCNk+qKBR6cGHdNXJ93SrLlP7u3r7l+L4HyaPs9Kg4DdbKDsx5Q5XLVq4rXmsXiBmGqW5prU5wfWYQ//u+aen/e7KJD2AFsQXj4rBYKEMrltDR5FL1ZoXX/nUh8HCjLfn4g8wGTeGrODcQgPmlKidrv0PJFGUzpII0fxQ8ANAe4hZ7Q7drNJ3gjTcBpUC2JD5Leo31Rpg0Gcg19hCC0Wvgmje3WYkN5AplBlGGSW4gNfL1IYoakRwJiNiqZ+Gb7+6kHDSVneFeO/qJakXzlByjAA6quPbYzSf+AZxAeKCINT+b72x";
    protected static final SSLContextBuilder SSL_CONTEXT_API_AMPLITUDE_COM = new SSLContextBuilder().addCertificate(CERTIFICATE_1);
    static Map<String, PinnedAmplitudeClient> instances = new HashMap();

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes4.dex */
    public static class SSLContextBuilder {
        private final List<String> certificateBase64s = new ArrayList();

        protected SSLContextBuilder() {
        }

        public SSLContextBuilder addCertificate(String str) {
            this.certificateBase64s.add(str);
            return this;
        }

        public SSLContext build() {
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
                keyStore.load(null, null);
                int i = 1;
                for (String str : this.certificateBase64s) {
                    int i2 = i + 1;
                    keyStore.setCertificateEntry(Integer.toString(i), (X509Certificate) certificateFactory.generateCertificate(new Buffer().write(ByteString.decodeBase64(str)).inputStream()));
                    i = i2;
                }
                trustManagerFactory.init(keyStore);
                SSLContext sSLContext = SSLContext.getInstance("TLS");
                sSLContext.init(null, trustManagerFactory.getTrustManagers(), null);
                return sSLContext;
            } catch (IOException e) {
                PinnedAmplitudeClient.logger.e(PinnedAmplitudeClient.TAG, e.getMessage(), e);
                return null;
            } catch (GeneralSecurityException e2) {
                PinnedAmplitudeClient.logger.e(PinnedAmplitudeClient.TAG, e2.getMessage(), e2);
                return null;
            }
        }
    }

    public static PinnedAmplitudeClient getInstance() {
        return getInstance(null);
    }

    public static synchronized PinnedAmplitudeClient getInstance(String str) {
        PinnedAmplitudeClient pinnedAmplitudeClient;
        synchronized (PinnedAmplitudeClient.class) {
            String normalizeInstanceName = Utils.normalizeInstanceName(str);
            pinnedAmplitudeClient = instances.get(normalizeInstanceName);
            if (pinnedAmplitudeClient == null) {
                pinnedAmplitudeClient = new PinnedAmplitudeClient(normalizeInstanceName);
                instances.put(normalizeInstanceName, pinnedAmplitudeClient);
            }
        }
        return pinnedAmplitudeClient;
    }

    public PinnedAmplitudeClient(String str) {
        super(str);
        this.initializedSSLSocketFactory = false;
    }

    public synchronized AmplitudeClient initializeInternal(Context context, String str, String str2, Provider<OkHttpClient> provider) {
        super.initialize(context, str, str2);
        runOnLogThread(new AnonymousClass1(this, provider));
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.amplitude.api.PinnedAmplitudeClient$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ PinnedAmplitudeClient val$client;
        final /* synthetic */ Provider val$clientProvider;

        AnonymousClass1(PinnedAmplitudeClient pinnedAmplitudeClient, Provider provider) {
            this.val$client = pinnedAmplitudeClient;
            this.val$clientProvider = provider;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.val$client.initializedSSLSocketFactory) {
                return;
            }
            final SSLSocketFactory pinnedCertSslSocketFactory = PinnedAmplitudeClient.this.getPinnedCertSslSocketFactory();
            if (pinnedCertSslSocketFactory == null) {
                PinnedAmplitudeClient.logger.e(PinnedAmplitudeClient.TAG, "Unable to pin SSL as requested. Will send data without SSL pinning.");
            } else {
                try {
                    CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                    TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                    KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
                    keyStore.load(null, null);
                    ArrayList<String> arrayList = new ArrayList();
                    arrayList.add(PinnedAmplitudeClient.CERTIFICATE_1);
                    int i = 1;
                    for (String str : arrayList) {
                        keyStore.setCertificateEntry(Integer.toString(i), (X509Certificate) certificateFactory.generateCertificate(new Buffer().write(ByteString.decodeBase64(str)).inputStream()));
                        i++;
                    }
                    trustManagerFactory.init(keyStore);
                    TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
                    if (trustManagers.length == 1) {
                        TrustManager trustManager = trustManagers[0];
                        if (trustManager instanceof X509TrustManager) {
                            final X509TrustManager x509TrustManager = (X509TrustManager) trustManager;
                            final Provider provider = this.val$clientProvider;
                            final Provider provider2 = DoubleCheck.provider(new Provider() { // from class: com.amplitude.api.PinnedAmplitudeClient$1$$ExternalSyntheticLambda0
                                @Override // com.amplitude.util.Provider
                                public final Object get() {
                                    return PinnedAmplitudeClient.AnonymousClass1.lambda$run$0(Provider.this, pinnedCertSslSocketFactory, x509TrustManager);
                                }
                            });
                            this.val$client.callFactory = new Call.Factory() { // from class: com.amplitude.api.PinnedAmplitudeClient$1$$ExternalSyntheticLambda1
                                @Override // okhttp3.Call.Factory
                                public final Call newCall(Request request) {
                                    Call newCall;
                                    newCall = ((OkHttpClient) Provider.this.get()).newCall(request);
                                    return newCall;
                                }
                            };
                        }
                    }
                    throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
                } catch (IOException e) {
                    PinnedAmplitudeClient.logger.e(PinnedAmplitudeClient.TAG, e.getMessage(), e);
                } catch (GeneralSecurityException e2) {
                    PinnedAmplitudeClient.logger.e(PinnedAmplitudeClient.TAG, e2.getMessage(), e2);
                }
            }
            this.val$client.initializedSSLSocketFactory = true;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ OkHttpClient lambda$run$0(Provider provider, SSLSocketFactory sSLSocketFactory, X509TrustManager x509TrustManager) {
            OkHttpClient.Builder builder;
            if (provider != null) {
                builder = ((OkHttpClient) provider.get()).newBuilder();
            } else {
                builder = new OkHttpClient.Builder();
            }
            return builder.sslSocketFactory(sSLSocketFactory, x509TrustManager).build();
        }
    }

    @Override // com.amplitude.api.AmplitudeClient
    public synchronized AmplitudeClient initialize(Context context, String str, String str2) {
        return initializeInternal(context, str, str2, null);
    }

    public synchronized AmplitudeClient initialize(Context context, String str, String str2, Provider<OkHttpClient> provider) {
        return initializeInternal(context, str, str2, provider);
    }

    protected SSLSocketFactory getPinnedCertSslSocketFactory() {
        return getPinnedCertSslSocketFactory(SSL_CONTEXT_API_AMPLITUDE_COM);
    }

    protected SSLSocketFactory getPinnedCertSslSocketFactory(SSLContextBuilder sSLContextBuilder) {
        if (sSLContextBuilder == null) {
            return null;
        }
        if (this.sslSocketFactory == null) {
            try {
                this.sslSocketFactory = sSLContextBuilder.build().getSocketFactory();
                logger.i(TAG, "Pinning SSL session using Comodo CA Cert");
            } catch (Exception e) {
                logger.e(TAG, e.getMessage(), e);
            }
        }
        return this.sslSocketFactory;
    }
}
