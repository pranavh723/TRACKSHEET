package n;

import android.graphics.Typeface;
import android.os.Bundle;
import android.widget.TextView;
import r.f;

/* renamed from: n.t  reason: case insensitive filesystem */
public final class C2479t implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f20784r = 1;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ int f20785s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ Object f20786t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ Object f20787u;

    public C2479t(TextView textView, Typeface typeface, int i6) {
        this.f20786t = textView;
        this.f20787u = typeface;
        this.f20785s = i6;
    }

    public final void run() {
        switch (this.f20784r) {
            case 0:
                int i6 = this.f20785s;
                ((TextView) this.f20786t).setTypeface((Typeface) this.f20787u, i6);
                return;
            default:
                ((f) this.f20787u).f21234s.e(this.f20785s, (Bundle) this.f20786t);
                return;
        }
    }

    public C2479t(int i6, Bundle bundle, f fVar) {
        this.f20787u = fVar;
        this.f20785s = i6;
        this.f20786t = bundle;
    }
}
