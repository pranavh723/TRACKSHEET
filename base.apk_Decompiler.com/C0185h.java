package M4;

import J2.c;
import O4.C0258b1;
import O4.C0311t1;
import P4.i;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.security.cert.Certificate;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* renamed from: M4.h  reason: case insensitive filesystem */
public final class C0185h implements C0186i, Y, i0, V {

    /* renamed from: s  reason: collision with root package name */
    public static final C0185h f3139s = new C0185h(0);

    /* renamed from: t  reason: collision with root package name */
    public static final byte[] f3140t = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70};

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f3141r;

    public /* synthetic */ C0185h(int i6) {
        this.f3141r = i6;
    }

    public String a(Object obj) {
        return (String) obj;
    }

    public InputStream b(C0311t1 t1Var) {
        switch (this.f3141r) {
            case 0:
                return t1Var;
            default:
                return new GZIPInputStream(t1Var);
        }
    }

    public Object c(byte[] bArr) {
        int i6;
        byte b6;
        switch (this.f3141r) {
            case 1:
                for (int i7 = 0; i7 < bArr.length; i7++) {
                    byte b7 = bArr[i7];
                    if (b7 < 32 || b7 >= 126 || (b7 == 37 && i7 + 2 < bArr.length)) {
                        ByteBuffer allocate = ByteBuffer.allocate(bArr.length);
                        int i8 = 0;
                        while (i8 < bArr.length) {
                            if (bArr[i8] == 37 && i8 + 2 < bArr.length) {
                                try {
                                    allocate.put((byte) Integer.parseInt(new String(bArr, i8 + 1, 2, c.f2502a), 16));
                                    i8 += 3;
                                } catch (NumberFormatException unused) {
                                }
                            }
                            allocate.put(bArr[i8]);
                            i8++;
                        }
                        return new String(allocate.array(), 0, allocate.position(), c.f2503b);
                    }
                }
                return new String(bArr, 0);
            default:
                char c2 = 0;
                if (bArr.length == 1 && bArr[0] == 48) {
                    return k0.f3171e;
                }
                int length = bArr.length;
                if (length != 1) {
                    if (length == 2 && (b6 = bArr[0]) >= 48 && b6 <= 57) {
                        i6 = (b6 - 48) * 10;
                        c2 = 1;
                    }
                    return k0.f3173g.g("Unknown code ".concat(new String(bArr, c.f2502a)));
                }
                i6 = 0;
                byte b8 = bArr[c2];
                if (b8 >= 48 && b8 <= 57) {
                    int i9 = (b8 - 48) + i6;
                    List list = k0.f3170d;
                    if (i9 < list.size()) {
                        return (k0) list.get(i9);
                    }
                }
                return k0.f3173g.g("Unknown code ".concat(new String(bArr, c.f2502a)));
        }
    }

    public boolean d(Object obj) {
        switch (this.f3141r) {
            case 6:
                ((N) obj).getClass();
                return true;
            case 7:
                ((Q) obj).getClass();
                return true;
            default:
                ((e0) obj).getClass();
                return true;
        }
    }

    public int e(Object obj) {
        switch (this.f3141r) {
            case 6:
                ((N) obj).getClass();
                return 5;
            case 7:
                ((i) ((Q) obj)).getClass();
                try {
                    Class.forName("android.app.Application", false, i.class.getClassLoader());
                    return 8;
                } catch (Exception unused) {
                    return 3;
                }
            default:
                ((e0) obj).getClass();
                return 5;
        }
    }

    public String f() {
        switch (this.f3141r) {
            case 0:
                return "identity";
            default:
                return "gzip";
        }
    }

    public OutputStream g(C0258b1 b1Var) {
        switch (this.f3141r) {
            case 0:
                return b1Var;
            default:
                return new GZIPOutputStream(b1Var);
        }
    }

    public String toString() {
        switch (this.f3141r) {
            case 5:
                return "internal:health-check-consumer-listener";
            default:
                return super.toString();
        }
    }

    public C0185h(SSLSession sSLSession) {
        this.f3141r = 4;
        sSLSession.getCipherSuite();
        Certificate[] localCertificates = sSLSession.getLocalCertificates();
        if (localCertificates != null) {
            Certificate certificate = localCertificates[0];
        }
        try {
            Certificate[] peerCertificates = sSLSession.getPeerCertificates();
            if (peerCertificates != null) {
                Certificate certificate2 = peerCertificates[0];
            }
        } catch (SSLPeerUnverifiedException e4) {
            Logger logger = A.f3048d;
            Level level = Level.FINE;
            String peerHost = sSLSession.getPeerHost();
            logger.log(level, "Peer cert not available for peerHost=" + peerHost, e4);
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public byte[] m0a(Object obj) {
        switch (this.f3141r) {
            case 1:
                byte[] bytes = ((String) obj).getBytes(c.f2503b);
                int i6 = 0;
                while (i6 < bytes.length) {
                    byte b6 = bytes[i6];
                    if (b6 < 32 || b6 >= 126 || b6 == 37) {
                        byte[] bArr = new byte[(((bytes.length - i6) * 3) + i6)];
                        if (i6 != 0) {
                            System.arraycopy(bytes, 0, bArr, 0, i6);
                        }
                        int i7 = i6;
                        while (i6 < bytes.length) {
                            byte b7 = bytes[i6];
                            if (b7 < 32 || b7 >= 126 || b7 == 37) {
                                bArr[i7] = 37;
                                byte[] bArr2 = f3140t;
                                bArr[i7 + 1] = bArr2[(b7 >> 4) & 15];
                                bArr[i7 + 2] = bArr2[b7 & 15];
                                i7 += 3;
                            } else {
                                bArr[i7] = b7;
                                i7++;
                            }
                            i6++;
                        }
                        return Arrays.copyOf(bArr, i7);
                    }
                    i6++;
                }
                return bytes;
            default:
                return ((k0) obj).f3182a.f3163s;
        }
    }

    public Object h(String str) {
        return str;
    }
}
