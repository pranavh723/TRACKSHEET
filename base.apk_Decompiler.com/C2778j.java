package w2;

import io.flutter.plugins.googlemobileads.usermessagingplatform.a;

/* renamed from: w2.j  reason: case insensitive filesystem */
public final /* synthetic */ class C2778j implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f22218r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ a f22219s;

    public /* synthetic */ C2778j(a aVar, int i6) {
        this.f22218r = i6;
        this.f22219s = aVar;
    }

    public final void run() {
        switch (this.f22218r) {
            case 0:
                this.f22219s.onConsentFormDismissed(new L(1, "No consentInformation.").a());
                return;
            case 1:
                this.f22219s.onConsentFormDismissed(new L(3, "No valid response received yet.").a());
                return;
            case 2:
                this.f22219s.onConsentFormDismissed(new L(3, "Privacy options form is not required.").a());
                return;
            default:
                this.f22219s.onConsentFormDismissed(new L(3, "Privacy options form is being loading. Please try again later.").a());
                return;
        }
    }
}
