package s1;

import a.C0491a;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;
import r1.c;

/* renamed from: s1.a  reason: case insensitive filesystem */
public final class C2641a {

    /* renamed from: c  reason: collision with root package name */
    public static final String f21342c;

    /* renamed from: d  reason: collision with root package name */
    public static final Set f21343d = Collections.unmodifiableSet(new HashSet(Arrays.asList(new c[]{new c("proto"), new c("json")})));

    /* renamed from: e  reason: collision with root package name */
    public static final C2641a f21344e;

    /* renamed from: f  reason: collision with root package name */
    public static final C2641a f21345f;

    /* renamed from: a  reason: collision with root package name */
    public final String f21346a;

    /* renamed from: b  reason: collision with root package name */
    public final String f21347b;

    static {
        String t4 = C0491a.t("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        f21342c = t4;
        String t6 = C0491a.t("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        String t7 = C0491a.t("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        f21344e = new C2641a(t4, (String) null);
        f21345f = new C2641a(t6, t7);
    }

    public C2641a(String str, String str2) {
        this.f21346a = str;
        this.f21347b = str2;
    }

    public static C2641a a(byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (str.startsWith("1$")) {
            String[] split = str.substring(2).split(Pattern.quote("\\"), 2);
            if (split.length == 2) {
                String str2 = split[0];
                if (!str2.isEmpty()) {
                    String str3 = split[1];
                    if (str3.isEmpty()) {
                        str3 = null;
                    }
                    return new C2641a(str2, str3);
                }
                throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
            }
            throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
        }
        throw new IllegalArgumentException("Version marker missing from extras");
    }
}
