package F1;

import M1.A0;
import android.os.Bundle;
import com.google.ads.mediation.admob.AdMobAdapter;
import java.util.HashSet;

/* renamed from: F1.a  reason: case insensitive filesystem */
public abstract class C0116a {

    /* renamed from: a  reason: collision with root package name */
    public final A0 f1912a;

    public C0116a() {
        A0 a02 = new A0();
        this.f1912a = a02;
        ((HashSet) a02.f2850e).add("B3EEABB8EE11C2BE770B684D95219ECB");
    }

    public final C0116a a(Bundle bundle, Class cls) {
        A0 a02 = this.f1912a;
        a02.getClass();
        ((Bundle) a02.f2852g).putBundle(cls.getName(), bundle);
        if (cls.equals(AdMobAdapter.class) && bundle.getBoolean("_emulatorLiveAds")) {
            ((HashSet) a02.f2850e).remove("B3EEABB8EE11C2BE770B684D95219ECB");
        }
        return b();
    }

    public abstract C0116a b();
}
