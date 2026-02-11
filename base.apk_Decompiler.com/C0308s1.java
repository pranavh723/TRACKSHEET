package O4;

import M4.C0200x;
import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import w4.C2801C;

/* renamed from: O4.s1  reason: case insensitive filesystem */
public final class C0308s1 {

    /* renamed from: d  reason: collision with root package name */
    public static final Logger f4262d = Logger.getLogger(C0308s1.class.getName());

    /* renamed from: e  reason: collision with root package name */
    public static final d2 f4263e = new d2(15);

    /* renamed from: f  reason: collision with root package name */
    public static final d2 f4264f = new d2(16);

    /* renamed from: a  reason: collision with root package name */
    public final d2 f4265a;

    /* renamed from: b  reason: collision with root package name */
    public final d2 f4266b;

    /* renamed from: c  reason: collision with root package name */
    public final InetSocketAddress f4267c;

    public C0308s1() {
        int i6;
        String str = System.getenv("GRPC_PROXY_EXP");
        d2 d2Var = f4264f;
        d2Var.getClass();
        this.f4265a = d2Var;
        d2 d2Var2 = f4263e;
        d2Var2.getClass();
        this.f4266b = d2Var2;
        if (str != null) {
            String[] split = str.split(":", 2);
            if (split.length > 1) {
                i6 = Integer.parseInt(split[1]);
            } else {
                i6 = 80;
            }
            f4262d.warning("Detected GRPC_PROXY_EXP and will honor it, but this feature will be removed in a future release. Use the JVM flags \"-Dhttps.proxyHost=HOST -Dhttps.proxyPort=PORT\" to set the https proxy for this JVM.");
            this.f4267c = new InetSocketAddress(split[0], i6);
            return;
        }
        this.f4267c = null;
    }

    public final C0200x a(InetSocketAddress inetSocketAddress) {
        URL url;
        C0200x xVar;
        String str = null;
        if (inetSocketAddress != null) {
            InetSocketAddress inetSocketAddress2 = this.f4267c;
            if (inetSocketAddress2 != null) {
                int i6 = C0200x.f3229v;
                C2801C.i("targetAddress", inetSocketAddress);
                return new C0200x(inetSocketAddress2, inetSocketAddress, (String) null, (String) null);
            }
            Logger logger = f4262d;
            try {
                try {
                    URI uri = new URI("https", (String) null, C0260c0.d(inetSocketAddress), inetSocketAddress.getPort(), (String) null, (String) null, (String) null);
                    this.f4265a.getClass();
                    ProxySelector proxySelector = ProxySelector.getDefault();
                    if (proxySelector == null) {
                        logger.log(Level.FINE, "proxy selector is null, so continuing without proxy lookup");
                        return null;
                    }
                    List<Proxy> select = proxySelector.select(uri);
                    if (select.size() > 1) {
                        logger.warning("More than 1 proxy detected, gRPC will select the first one");
                    }
                    Proxy proxy = select.get(0);
                    if (proxy.type() != Proxy.Type.DIRECT) {
                        InetSocketAddress inetSocketAddress3 = (InetSocketAddress) proxy.address();
                        String d6 = C0260c0.d(inetSocketAddress3);
                        InetAddress address = inetSocketAddress3.getAddress();
                        int port = inetSocketAddress3.getPort();
                        this.f4266b.getClass();
                        try {
                            url = new URL("https", d6, port, "");
                        } catch (MalformedURLException unused) {
                            logger.log(Level.WARNING, "failed to create URL for Authenticator: {0} {1}", new Object[]{"https", d6});
                            url = null;
                        }
                        PasswordAuthentication requestPasswordAuthentication = Authenticator.requestPasswordAuthentication(d6, address, port, "https", "", (String) null, url, Authenticator.RequestorType.PROXY);
                        if (inetSocketAddress3.isUnresolved()) {
                            inetSocketAddress3 = new InetSocketAddress(InetAddress.getByName(inetSocketAddress3.getHostName()), inetSocketAddress3.getPort());
                        }
                        int i7 = C0200x.f3229v;
                        if (requestPasswordAuthentication == null) {
                            xVar = new C0200x(inetSocketAddress3, inetSocketAddress, (String) null, (String) null);
                        } else {
                            String userName = requestPasswordAuthentication.getUserName();
                            if (requestPasswordAuthentication.getPassword() != null) {
                                str = new String(requestPasswordAuthentication.getPassword());
                            }
                            xVar = new C0200x(inetSocketAddress3, inetSocketAddress, userName, str);
                        }
                        return xVar;
                    }
                } catch (URISyntaxException e4) {
                    logger.log(Level.WARNING, "Failed to construct URI for proxy lookup, proceeding without proxy", e4);
                    return null;
                }
            } catch (Throwable th) {
                logger.log(Level.WARNING, "Failed to get host for proxy lookup, proceeding without proxy", th);
                return null;
            }
        }
        return null;
    }
}
