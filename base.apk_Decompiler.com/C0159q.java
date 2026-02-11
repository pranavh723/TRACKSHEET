package M1;

import Q1.a;
import Q1.e;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Random;
import java.util.UUID;

/* renamed from: M1.q  reason: case insensitive filesystem */
public final class C0159q {

    /* renamed from: f  reason: collision with root package name */
    public static final C0159q f3029f = new C0159q();

    /* renamed from: a  reason: collision with root package name */
    public final e f3030a;

    /* renamed from: b  reason: collision with root package name */
    public final C0153n f3031b;

    /* renamed from: c  reason: collision with root package name */
    public final String f3032c;

    /* renamed from: d  reason: collision with root package name */
    public final a f3033d;

    /* renamed from: e  reason: collision with root package name */
    public final Random f3034e;

    /* JADX WARNING: type inference failed for: r0v0, types: [Q1.e, java.lang.Object] */
    public C0159q() {
        ? obj = new Object();
        obj.f5028a = -1.0f;
        C0153n nVar = new C0153n(new M0("com.google.android.gms.ads.AdManagerCreatorImpl", 2), new M0("com.google.android.gms.ads.AdLoaderBuilderCreatorImpl", 1), new M0("com.google.android.gms.ads.MobileAdsSettingManagerCreatorImpl", 0), new M0("com.google.android.gms.ads.NativeAdViewDelegateCreatorImpl", 3), new M0("com.google.android.gms.ads.AdOverlayCreatorImpl", 4), 0);
        UUID randomUUID = UUID.randomUUID();
        byte[] byteArray = BigInteger.valueOf(randomUUID.getLeastSignificantBits()).toByteArray();
        byte[] byteArray2 = BigInteger.valueOf(randomUUID.getMostSignificantBits()).toByteArray();
        String bigInteger = new BigInteger(1, byteArray).toString();
        for (int i6 = 0; i6 < 2; i6++) {
            try {
                MessageDigest instance = MessageDigest.getInstance("MD5");
                instance.update(byteArray);
                instance.update(byteArray2);
                byte[] bArr = new byte[8];
                System.arraycopy(instance.digest(), 0, bArr, 0, 8);
                bigInteger = new BigInteger(1, bArr).toString();
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        a aVar = new a(0, 250930000, true, false);
        Random random = new Random();
        this.f3030a = obj;
        this.f3031b = nVar;
        this.f3032c = bigInteger;
        this.f3033d = aVar;
        this.f3034e = random;
    }
}
