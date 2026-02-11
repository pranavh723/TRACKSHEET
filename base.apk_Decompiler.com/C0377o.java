package Q3;

import G2.j;
import O3.c;
import P5.d;
import W5.b;
import Y0.C;
import Y0.G;
import android.content.Context;
import android.os.Trace;
import android.webkit.HttpAuthHandler;
import android.webkit.WebView;
import androidx.lifecycle.E;
import io.flutter.plugins.firebase.firestore.FlutterFirebaseFirestorePlugin;
import io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore;
import io.flutter.plugins.webviewflutter.WebViewClientProxyApi;
import java.util.concurrent.ExecutionException;
import m5.C2402a;
import u.h;

/* renamed from: Q3.o  reason: case insensitive filesystem */
public final /* synthetic */ class C0377o implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f5241r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Object f5242s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ Object f5243t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ Object f5244u;

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ Object f5245v;

    /* renamed from: w  reason: collision with root package name */
    public final /* synthetic */ Object f5246w;

    public /* synthetic */ C0377o(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i6) {
        this.f5241r = i6;
        this.f5242s = obj;
        this.f5243t = obj2;
        this.f5244u = obj3;
        this.f5245v = obj4;
        this.f5246w = obj5;
    }

    public final void run() {
        switch (this.f5241r) {
            case 0:
                j jVar = (j) this.f5243t;
                Context context = (Context) this.f5244u;
                B b6 = (B) this.f5245v;
                W3.j jVar2 = (W3.j) this.f5246w;
                u uVar = (u) this.f5242s;
                uVar.getClass();
                try {
                    uVar.a(context, (c) b.e(jVar.f2110a), b6, jVar2);
                    return;
                } catch (InterruptedException | ExecutionException e4) {
                    throw new RuntimeException(e4);
                }
            case 1:
                String str = (String) this.f5243t;
                C2402a aVar = (C2402a) this.f5244u;
                E e6 = (E) this.f5245v;
                h hVar = (h) this.f5246w;
                ((C) this.f5242s).getClass();
                boolean v6 = d.v();
                if (v6) {
                    try {
                        n5.h.e("label", str);
                        Trace.beginSection(d.F(str));
                    } catch (Throwable th) {
                        if (v6) {
                            Trace.endSection();
                        }
                        throw th;
                    }
                }
                aVar.a();
                G g6 = C.f6757b;
                e6.postValue(g6);
                hVar.a(g6);
                if (v6) {
                    Trace.endSection();
                    return;
                }
                return;
            case 2:
                ((FlutterFirebaseFirestorePlugin) this.f5242s).lambda$transactionGet$12((GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp) this.f5243t, (String) this.f5244u, (String) this.f5245v, (GeneratedAndroidFirebaseFirestore.Result) this.f5246w);
                return;
            case 3:
                ((WebViewClientProxyApi.WebViewClientImpl) this.f5242s).lambda$onReceivedLoginRequest$23((WebView) this.f5243t, (String) this.f5244u, (String) this.f5245v, (String) this.f5246w);
                return;
            default:
                ((WebViewClientProxyApi.WebViewClientImpl) this.f5242s).lambda$onReceivedHttpAuthRequest$13((WebView) this.f5243t, (HttpAuthHandler) this.f5244u, (String) this.f5245v, (String) this.f5246w);
                return;
        }
    }
}
