package u3;

import java.io.File;
import x3.C2854B;

/* renamed from: u3.a  reason: case insensitive filesystem */
public final class C2686a {

    /* renamed from: a  reason: collision with root package name */
    public final C2854B f21720a;

    /* renamed from: b  reason: collision with root package name */
    public final String f21721b;

    /* renamed from: c  reason: collision with root package name */
    public final File f21722c;

    public C2686a(C2854B b6, String str, File file) {
        this.f21720a = b6;
        if (str != null) {
            this.f21721b = str;
            this.f21722c = file;
            return;
        }
        throw new NullPointerException("Null sessionId");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2686a)) {
            return false;
        }
        C2686a aVar = (C2686a) obj;
        if (!this.f21720a.equals(aVar.f21720a) || !this.f21721b.equals(aVar.f21721b) || !this.f21722c.equals(aVar.f21722c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((((this.f21720a.hashCode() ^ 1000003) * 1000003) ^ this.f21721b.hashCode()) * 1000003) ^ this.f21722c.hashCode();
    }

    public final String toString() {
        return "CrashlyticsReportWithSessionId{report=" + this.f21720a + ", sessionId=" + this.f21721b + ", reportFile=" + this.f21722c + "}";
    }
}
