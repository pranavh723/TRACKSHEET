package p1;

import A1.l;
import B2.B;
import G2.j;
import H2.k;
import V4.i;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.internal.ads.C0920b;
import com.google.android.gms.internal.measurement.E1;
import com.google.firebase.components.ComponentRegistrar;
import h2.C2328h;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import o3.C2505b;
import o4.C2563z;
import q2.C2597b;
import q2.C2598c;
import r1.d;
import s.g;
import s0.C2633b;
import s2.C2643a;
import s2.b;
import s2.c;
import s2.f;
import w1.C2765b;
import w3.C2788d;

/* renamed from: p1.a  reason: case insensitive filesystem */
public final class C2570a implements C2598c, C2633b, C2328h, k, C2788d, C2765b {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f21124r;

    public /* synthetic */ C2570a(int i6) {
        this.f21124r = i6;
    }

    public static void f(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static i g(Context context, String[] strArr, String str, C2563z zVar) {
        String[] j = j(context);
        int length = j.length;
        int i6 = 0;
        while (true) {
            ZipFile zipFile = null;
            if (i6 >= length) {
                return null;
            }
            String str2 = j[i6];
            int i7 = 0;
            while (true) {
                int i8 = i7 + 1;
                if (i7 >= 5) {
                    break;
                }
                try {
                    zipFile = new ZipFile(new File(str2), 1);
                    break;
                } catch (IOException unused) {
                    i7 = i8;
                }
            }
            if (zipFile != null) {
                int i9 = 0;
                while (true) {
                    int i10 = i9 + 1;
                    if (i9 < 5) {
                        for (String append : strArr) {
                            StringBuilder sb = new StringBuilder("lib");
                            char c2 = File.separatorChar;
                            sb.append(c2);
                            sb.append(append);
                            sb.append(c2);
                            sb.append(str);
                            String sb2 = sb.toString();
                            zVar.d("Looking for %s in APK %s...", sb2, str2);
                            ZipEntry entry = zipFile.getEntry(sb2);
                            if (entry != null) {
                                i iVar = new i(24, false);
                                iVar.f6147s = zipFile;
                                iVar.f6148t = entry;
                                return iVar;
                            }
                        }
                        i9 = i10;
                    } else {
                        try {
                            zipFile.close();
                            break;
                        } catch (IOException unused2) {
                        }
                    }
                }
            }
            i6++;
        }
    }

    public static String[] h(Context context, String str) {
        StringBuilder sb = new StringBuilder("lib");
        char c2 = File.separatorChar;
        sb.append(c2);
        sb.append("([^\\");
        sb.append(c2);
        sb.append("]*)");
        sb.append(c2);
        sb.append(str);
        Pattern compile = Pattern.compile(sb.toString());
        HashSet hashSet = new HashSet();
        for (String file : j(context)) {
            try {
                Enumeration<? extends ZipEntry> entries = new ZipFile(new File(file), 1).entries();
                while (entries.hasMoreElements()) {
                    Matcher matcher = compile.matcher(((ZipEntry) entries.nextElement()).getName());
                    if (matcher.matches()) {
                        hashSet.add(matcher.group(1));
                    }
                }
            } catch (IOException unused) {
            }
        }
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    public static String[] j(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String[] strArr = applicationInfo.splitSourceDirs;
        if (strArr == null || strArr.length == 0) {
            return new String[]{applicationInfo.sourceDir};
        }
        String[] strArr2 = new String[(strArr.length + 1)];
        strArr2[0] = applicationInfo.sourceDir;
        System.arraycopy(strArr, 0, strArr2, 1, strArr.length);
        return strArr2;
    }

    public void A(Object obj, Object obj2) {
        c cVar = (c) ((b) obj).t();
        f fVar = new f((j) obj2);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.appset.internal.IAppSetService");
        int i6 = C2643a.f21355a;
        obtain.writeInt(1);
        E1.T(obtain, E1.R(obtain, 20293));
        obtain.writeStrongBinder(fVar);
        Parcel obtain2 = Parcel.obtain();
        try {
            cVar.f21356r.transact(1, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }

    public C0920b b(Context context, String str, C2597b bVar) {
        int i6;
        switch (this.f21124r) {
            case 1:
                C0920b bVar2 = new C0920b();
                int e4 = bVar.e(context, str, true);
                bVar2.f13334b = e4;
                if (e4 != 0) {
                    bVar2.f13335c = 1;
                } else {
                    int d6 = bVar.d(context, str);
                    bVar2.f13333a = d6;
                    if (d6 != 0) {
                        bVar2.f13335c = -1;
                    }
                }
                return bVar2;
            default:
                C0920b bVar3 = new C0920b();
                int d7 = bVar.d(context, str);
                bVar3.f13333a = d7;
                int i7 = 1;
                int i8 = 0;
                if (d7 != 0) {
                    i6 = bVar.e(context, str, false);
                    bVar3.f13334b = i6;
                } else {
                    i6 = bVar.e(context, str, true);
                    bVar3.f13334b = i6;
                }
                int i9 = bVar3.f13333a;
                if (i9 != 0) {
                    i8 = i9;
                } else if (i6 == 0) {
                    i7 = 0;
                    bVar3.f13335c = i7;
                    return bVar3;
                }
                if (i8 >= i6) {
                    i7 = -1;
                }
                bVar3.f13335c = i7;
                return bVar3;
        }
    }

    public void c(int i6, Serializable serializable) {
        String str;
        switch (i6) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
            default:
                str = "";
                break;
        }
        if (i6 == 6 || i6 == 7 || i6 == 8) {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        } else {
            Log.d("ProfileInstaller", str);
        }
    }

    public String d() {
        return null;
    }

    public Object get() {
        B b6 = new B(11);
        HashMap hashMap = new HashMap();
        d dVar = d.f21258r;
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            hashMap.put(dVar, new A1.c(30000, 86400000, set));
            d dVar2 = d.f21260t;
            if (set != null) {
                hashMap.put(dVar2, new A1.c(1000, 86400000, set));
                d dVar3 = d.f21259s;
                if (set != null) {
                    Set unmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(new A1.f[]{A1.f.f235s})));
                    if (unmodifiableSet != null) {
                        hashMap.put(dVar3, new A1.c(86400000, 86400000, unmodifiableSet));
                        if (hashMap.keySet().size() >= d.values().length) {
                            new HashMap();
                            return new A1.b(b6, hashMap);
                        }
                        throw new IllegalStateException("Not all priorities have been configured");
                    }
                    throw new NullPointerException("Null flags");
                }
                throw new NullPointerException("Null flags");
            }
            throw new NullPointerException("Null flags");
        }
        throw new NullPointerException("Null flags");
    }

    public List i(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (C2505b bVar : componentRegistrar.getComponents()) {
            String str = bVar.f20867a;
            if (str != null) {
                l lVar = new l(26, str, bVar);
                bVar = new C2505b(str, bVar.f20868b, bVar.f20869c, bVar.f20870d, bVar.f20871e, lVar, bVar.f20873g);
            }
            arrayList.add(bVar);
        }
        return arrayList;
    }

    public void l() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    public void onConsentFormLoadFailure(H2.j jVar) {
        Log.e("UserMessagingPlatform", "Failed to load and cache a form, error=".concat(String.valueOf(jVar.f2161b)));
    }

    public /* synthetic */ C2570a(int i6, Object obj) {
        this.f21124r = i6;
    }

    public C2570a() {
        this.f21124r = 7;
        new s.j(0);
        new g();
    }

    public void a() {
    }

    public void e(String str, long j) {
    }
}
