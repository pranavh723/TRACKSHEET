package s0;

import android.content.pm.PackageInfo;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Map;
import java.util.TreeMap;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;
import n.C2477s;
import q2.C2602g;
import v.C2717e;

/* renamed from: s0.c  reason: case insensitive filesystem */
public abstract class C2634c {

    /* renamed from: a  reason: collision with root package name */
    public static final C2602g f21319a = new C2602g(2);

    /* renamed from: b  reason: collision with root package name */
    public static final byte[] f21320b = {112, 114, 111, 0};

    /* renamed from: c  reason: collision with root package name */
    public static final byte[] f21321c = {112, 114, 109, 0};

    /* renamed from: d  reason: collision with root package name */
    public static final byte[] f21322d = {48, 49, 53, 0};

    /* renamed from: e  reason: collision with root package name */
    public static final byte[] f21323e = {48, 49, 48, 0};

    /* renamed from: f  reason: collision with root package name */
    public static final byte[] f21324f = {48, 48, 57, 0};

    /* renamed from: g  reason: collision with root package name */
    public static final byte[] f21325g = {48, 48, 53, 0};

    /* renamed from: h  reason: collision with root package name */
    public static final byte[] f21326h = {48, 48, 49, 0};

    /* renamed from: i  reason: collision with root package name */
    public static final byte[] f21327i = {48, 48, 49, 0};
    public static final byte[] j = {48, 48, 50, 0};

    public static byte[] a(byte[] bArr) {
        DeflaterOutputStream deflaterOutputStream;
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            deflaterOutputStream.write(bArr);
            deflaterOutputStream.close();
            deflater.end();
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            deflater.end();
            throw th;
        }
        throw th;
    }

    public static byte[] b(C2632a[] aVarArr, byte[] bArr) {
        int i6 = 0;
        int i7 = 0;
        for (C2632a aVar : aVarArr) {
            i7 += ((((aVar.f21316g * 2) + 7) & -8) / 8) + (aVar.f21314e * 2) + d(bArr, aVar.f21310a, aVar.f21311b).getBytes(StandardCharsets.UTF_8).length + 16 + aVar.f21315f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i7);
        if (Arrays.equals(bArr, f21324f)) {
            int length = aVarArr.length;
            while (i6 < length) {
                C2632a aVar2 = aVarArr[i6];
                q(byteArrayOutputStream, aVar2, d(bArr, aVar2.f21310a, aVar2.f21311b));
                p(byteArrayOutputStream, aVar2);
                i6++;
            }
        } else {
            for (C2632a aVar3 : aVarArr) {
                q(byteArrayOutputStream, aVar3, d(bArr, aVar3.f21310a, aVar3.f21311b));
            }
            int length2 = aVarArr.length;
            while (i6 < length2) {
                p(byteArrayOutputStream, aVarArr[i6]);
                i6++;
            }
        }
        if (byteArrayOutputStream.size() == i7) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + i7);
    }

    public static boolean c(File file) {
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                return false;
            }
            boolean z3 = true;
            for (File c2 : listFiles) {
                if (!c(c2) || !z3) {
                    z3 = false;
                } else {
                    z3 = true;
                }
            }
            return z3;
        }
        file.delete();
        return true;
    }

    public static String d(byte[] bArr, String str, String str2) {
        String str3;
        byte[] bArr2 = f21326h;
        boolean equals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = f21325g;
        String str4 = "!";
        if (!equals && !Arrays.equals(bArr, bArr3)) {
            str3 = str4;
        } else {
            str3 = ":";
        }
        if (str.length() <= 0) {
            if (str4.equals(str3)) {
                return str2.replace(":", str4);
            }
            if (":".equals(str3)) {
                return str2.replace(str4, ":");
            }
        } else if (str2.equals("classes.dex")) {
            return str;
        } else {
            if (str2.contains(str4) || str2.contains(":")) {
                if (str4.equals(str3)) {
                    return str2.replace(":", str4);
                }
                if (":".equals(str3)) {
                    return str2.replace(str4, ":");
                }
            } else if (!str2.endsWith(".apk")) {
                StringBuilder c2 = C2717e.c(str);
                if (Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) {
                    str4 = ":";
                }
                return C2477s.h(c2, str4, str2);
            }
        }
        return str2;
    }

    public static void e(PackageInfo packageInfo, File file) {
        DataOutputStream dataOutputStream;
        try {
            dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            dataOutputStream.writeLong(packageInfo.lastUpdateTime);
            dataOutputStream.close();
            return;
        } catch (IOException unused) {
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public static byte[] f(InputStream inputStream, int i6) {
        byte[] bArr = new byte[i6];
        int i7 = 0;
        while (i7 < i6) {
            int read = inputStream.read(bArr, i7, i6 - i7);
            if (read >= 0) {
                i7 += read;
            } else {
                throw new IllegalStateException(C2477s.c(i6, "Not enough bytes to read: "));
            }
        }
        return bArr;
    }

    public static int[] g(ByteArrayInputStream byteArrayInputStream, int i6) {
        int[] iArr = new int[i6];
        int i7 = 0;
        for (int i8 = 0; i8 < i6; i8++) {
            i7 += (int) m(byteArrayInputStream, 2);
            iArr[i8] = i7;
        }
        return iArr;
    }

    public static byte[] h(FileInputStream fileInputStream, int i6, int i7) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i7];
            byte[] bArr2 = new byte[2048];
            int i8 = 0;
            int i9 = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i8 < i6) {
                int read = fileInputStream.read(bArr2);
                if (read >= 0) {
                    inflater.setInput(bArr2, 0, read);
                    i9 += inflater.inflate(bArr, i9, i7 - i9);
                    i8 += read;
                } else {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i6 + " bytes");
                }
            }
            if (i8 != i6) {
                throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i6 + " actual=" + i8);
            } else if (inflater.finished()) {
                inflater.end();
                return bArr;
            } else {
                throw new IllegalStateException("Inflater did not finish");
            }
        } catch (DataFormatException e4) {
            throw new IllegalStateException(e4.getMessage());
        } catch (Throwable th) {
            inflater.end();
            throw th;
        }
    }

    public static C2632a[] i(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, C2632a[] aVarArr) {
        byte[] bArr3 = f21327i;
        if (Arrays.equals(bArr, bArr3)) {
            if (Arrays.equals(f21322d, bArr2)) {
                throw new IllegalStateException("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            } else if (Arrays.equals(bArr, bArr3)) {
                int m6 = (int) m(fileInputStream, 1);
                byte[] h6 = h(fileInputStream, (int) m(fileInputStream, 4), (int) m(fileInputStream, 4));
                if (fileInputStream.read() <= 0) {
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(h6);
                    try {
                        C2632a[] j5 = j(byteArrayInputStream, m6, aVarArr);
                        byteArrayInputStream.close();
                        return j5;
                    } catch (Throwable th) {
                        th.addSuppressed(th);
                    }
                } else {
                    throw new IllegalStateException("Content found after the end of file");
                }
            } else {
                throw new IllegalStateException("Unsupported meta version");
            }
        } else if (Arrays.equals(bArr, j)) {
            int m7 = (int) m(fileInputStream, 2);
            byte[] h7 = h(fileInputStream, (int) m(fileInputStream, 4), (int) m(fileInputStream, 4));
            if (fileInputStream.read() <= 0) {
                ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(h7);
                try {
                    C2632a[] k5 = k(byteArrayInputStream2, bArr2, m7, aVarArr);
                    byteArrayInputStream2.close();
                    return k5;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            } else {
                throw new IllegalStateException("Content found after the end of file");
            }
        } else {
            throw new IllegalStateException("Unsupported meta version");
        }
        throw th;
        throw th;
    }

    public static C2632a[] j(ByteArrayInputStream byteArrayInputStream, int i6, C2632a[] aVarArr) {
        int i7 = 0;
        if (byteArrayInputStream.available() == 0) {
            return new C2632a[0];
        }
        if (i6 == aVarArr.length) {
            String[] strArr = new String[i6];
            int[] iArr = new int[i6];
            for (int i8 = 0; i8 < i6; i8++) {
                iArr[i8] = (int) m(byteArrayInputStream, 2);
                strArr[i8] = new String(f(byteArrayInputStream, (int) m(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
            }
            while (i7 < i6) {
                C2632a aVar = aVarArr[i7];
                if (aVar.f21311b.equals(strArr[i7])) {
                    int i9 = iArr[i7];
                    aVar.f21314e = i9;
                    aVar.f21317h = g(byteArrayInputStream, i9);
                    i7++;
                } else {
                    throw new IllegalStateException("Order of dexfiles in metadata did not match baseline");
                }
            }
            return aVarArr;
        }
        throw new IllegalStateException("Mismatched number of dex files found in metadata");
    }

    public static C2632a[] k(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i6, C2632a[] aVarArr) {
        String str;
        if (byteArrayInputStream.available() == 0) {
            return new C2632a[0];
        }
        if (i6 == aVarArr.length) {
            int i7 = 0;
            while (i7 < i6) {
                m(byteArrayInputStream, 2);
                String str2 = new String(f(byteArrayInputStream, (int) m(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
                long m6 = m(byteArrayInputStream, 4);
                int m7 = (int) m(byteArrayInputStream, 2);
                C2632a aVar = null;
                if (aVarArr.length > 0) {
                    int indexOf = str2.indexOf("!");
                    if (indexOf < 0) {
                        indexOf = str2.indexOf(":");
                    }
                    if (indexOf > 0) {
                        str = str2.substring(indexOf + 1);
                    } else {
                        str = str2;
                    }
                    int i8 = 0;
                    while (true) {
                        if (i8 >= aVarArr.length) {
                            break;
                        } else if (aVarArr[i8].f21311b.equals(str)) {
                            aVar = aVarArr[i8];
                            break;
                        } else {
                            i8++;
                        }
                    }
                }
                if (aVar != null) {
                    aVar.f21313d = m6;
                    int[] g6 = g(byteArrayInputStream, m7);
                    if (Arrays.equals(bArr, f21326h)) {
                        aVar.f21314e = m7;
                        aVar.f21317h = g6;
                    }
                    i7++;
                } else {
                    throw new IllegalStateException("Missing profile key: ".concat(str2));
                }
            }
            return aVarArr;
        }
        throw new IllegalStateException("Mismatched number of dex files found in metadata");
    }

    public static C2632a[] l(FileInputStream fileInputStream, byte[] bArr, String str) {
        if (Arrays.equals(bArr, f21323e)) {
            int m6 = (int) m(fileInputStream, 1);
            byte[] h6 = h(fileInputStream, (int) m(fileInputStream, 4), (int) m(fileInputStream, 4));
            if (fileInputStream.read() <= 0) {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(h6);
                try {
                    C2632a[] n6 = n(byteArrayInputStream, str, m6);
                    byteArrayInputStream.close();
                    return n6;
                } catch (Throwable th) {
                    th.addSuppressed(th);
                }
            } else {
                throw new IllegalStateException("Content found after the end of file");
            }
        } else {
            throw new IllegalStateException("Unsupported version");
        }
        throw th;
    }

    public static long m(InputStream inputStream, int i6) {
        byte[] f6 = f(inputStream, i6);
        long j5 = 0;
        for (int i7 = 0; i7 < i6; i7++) {
            j5 += ((long) (f6[i7] & 255)) << (i7 * 8);
        }
        return j5;
    }

    public static C2632a[] n(ByteArrayInputStream byteArrayInputStream, String str, int i6) {
        TreeMap treeMap;
        int i7;
        ByteArrayInputStream byteArrayInputStream2 = byteArrayInputStream;
        int i8 = i6;
        if (byteArrayInputStream2.available() == 0) {
            return new C2632a[0];
        }
        C2632a[] aVarArr = new C2632a[i8];
        for (int i9 = 0; i9 < i8; i9++) {
            int m6 = (int) m(byteArrayInputStream2, 2);
            long m7 = m(byteArrayInputStream2, 4);
            String str2 = str;
            aVarArr[i9] = new C2632a(str2, new String(f(byteArrayInputStream2, (int) m(byteArrayInputStream2, 2)), StandardCharsets.UTF_8), m(byteArrayInputStream2, 4), m6, (int) m7, (int) m(byteArrayInputStream2, 4), new int[m6], new TreeMap());
        }
        int i10 = 0;
        while (i10 < i8) {
            C2632a aVar = aVarArr[i10];
            int available = byteArrayInputStream2.available() - aVar.f21315f;
            int i11 = 0;
            while (true) {
                int available2 = byteArrayInputStream2.available();
                treeMap = aVar.f21318i;
                if (available2 <= available) {
                    break;
                }
                i11 += (int) m(byteArrayInputStream2, 2);
                treeMap.put(Integer.valueOf(i11), 1);
                for (int m8 = (int) m(byteArrayInputStream2, 2); m8 > 0; m8--) {
                    m(byteArrayInputStream2, 2);
                    int m9 = (int) m(byteArrayInputStream2, 1);
                    if (!(m9 == 6 || m9 == 7)) {
                        while (m9 > 0) {
                            m(byteArrayInputStream2, 1);
                            for (int m10 = (int) m(byteArrayInputStream2, 1); m10 > 0; m10--) {
                                m(byteArrayInputStream2, 2);
                            }
                            m9--;
                        }
                    }
                }
            }
            if (byteArrayInputStream2.available() == available) {
                aVar.f21317h = g(byteArrayInputStream2, aVar.f21314e);
                int i12 = aVar.f21316g;
                BitSet valueOf = BitSet.valueOf(f(byteArrayInputStream2, (((i12 * 2) + 7) & -8) / 8));
                for (int i13 = 0; i13 < i12; i13++) {
                    if (valueOf.get(i13)) {
                        i7 = 2;
                    } else {
                        i7 = 0;
                    }
                    if (valueOf.get(i13 + i12)) {
                        i7 |= 4;
                    }
                    if (i7 != 0) {
                        Integer num = (Integer) treeMap.get(Integer.valueOf(i13));
                        if (num == null) {
                            num = 0;
                        }
                        treeMap.put(Integer.valueOf(i13), Integer.valueOf(i7 | num.intValue()));
                    }
                }
                i10++;
            } else {
                throw new IllegalStateException("Read too much data during profile line parse");
            }
        }
        return aVarArr;
    }

    public static boolean o(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, C2632a[] aVarArr) {
        Throwable th;
        Throwable th2;
        Throwable th3;
        long j5;
        ArrayList arrayList;
        int length;
        ByteArrayOutputStream byteArrayOutputStream2;
        Throwable th4;
        ByteArrayOutputStream byteArrayOutputStream3;
        Throwable th5;
        ByteArrayOutputStream byteArrayOutputStream4 = byteArrayOutputStream;
        byte[] bArr2 = bArr;
        C2632a[] aVarArr2 = aVarArr;
        byte[] bArr3 = f21322d;
        int i6 = 0;
        if (Arrays.equals(bArr2, bArr3)) {
            ArrayList arrayList2 = new ArrayList(3);
            ArrayList arrayList3 = new ArrayList(3);
            ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
            try {
                v(byteArrayOutputStream5, aVarArr2.length);
                int i7 = 2;
                int i8 = 2;
                for (C2632a aVar : aVarArr2) {
                    u(byteArrayOutputStream5, aVar.f21312c, 4);
                    u(byteArrayOutputStream5, aVar.f21313d, 4);
                    u(byteArrayOutputStream5, (long) aVar.f21316g, 4);
                    String d6 = d(bArr3, aVar.f21310a, aVar.f21311b);
                    Charset charset = StandardCharsets.UTF_8;
                    int length2 = d6.getBytes(charset).length;
                    v(byteArrayOutputStream5, length2);
                    i8 = i8 + 14 + length2;
                    byteArrayOutputStream5.write(d6.getBytes(charset));
                }
                byte[] byteArray = byteArrayOutputStream5.toByteArray();
                if (i8 == byteArray.length) {
                    C2640i iVar = new C2640i(1, false, byteArray);
                    byteArrayOutputStream5.close();
                    arrayList2.add(iVar);
                    ByteArrayOutputStream byteArrayOutputStream6 = new ByteArrayOutputStream();
                    int i9 = 0;
                    int i10 = 0;
                    while (i9 < aVarArr2.length) {
                        try {
                            C2632a aVar2 = aVarArr2[i9];
                            v(byteArrayOutputStream6, i9);
                            v(byteArrayOutputStream6, aVar2.f21314e);
                            i10 = i10 + 4 + (aVar2.f21314e * i7);
                            int[] iArr = aVar2.f21317h;
                            int length3 = iArr.length;
                            int i11 = i6;
                            int i12 = i7;
                            int i13 = i11;
                            while (i13 < length3) {
                                int i14 = iArr[i13];
                                v(byteArrayOutputStream6, i14 - i11);
                                i13++;
                                i11 = i14;
                            }
                            i9++;
                            i7 = i12;
                            i6 = 0;
                        } catch (Throwable th6) {
                            th2.addSuppressed(th6);
                        }
                    }
                    int i15 = i7;
                    byte[] byteArray2 = byteArrayOutputStream6.toByteArray();
                    if (i10 == byteArray2.length) {
                        C2640i iVar2 = new C2640i(3, true, byteArray2);
                        byteArrayOutputStream6.close();
                        arrayList2.add(iVar2);
                        ByteArrayOutputStream byteArrayOutputStream7 = new ByteArrayOutputStream();
                        int i16 = 0;
                        int i17 = 0;
                        while (i16 < aVarArr2.length) {
                            try {
                                C2632a aVar3 = aVarArr2[i16];
                                int i18 = 0;
                                for (Map.Entry value : aVar3.f21318i.entrySet()) {
                                    i18 |= ((Integer) value.getValue()).intValue();
                                }
                                byteArrayOutputStream2 = new ByteArrayOutputStream();
                                r(byteArrayOutputStream2, i18, aVar3);
                                byte[] byteArray3 = byteArrayOutputStream2.toByteArray();
                                byteArrayOutputStream2.close();
                                byteArrayOutputStream3 = new ByteArrayOutputStream();
                                s(byteArrayOutputStream3, aVar3);
                                byte[] byteArray4 = byteArrayOutputStream3.toByteArray();
                                byteArrayOutputStream3.close();
                                v(byteArrayOutputStream7, i16);
                                int length4 = byteArray3.length + 2 + byteArray4.length;
                                int i19 = i17 + 6;
                                ArrayList arrayList4 = arrayList3;
                                u(byteArrayOutputStream7, (long) length4, 4);
                                v(byteArrayOutputStream7, i18);
                                byteArrayOutputStream7.write(byteArray3);
                                byteArrayOutputStream7.write(byteArray4);
                                i17 = i19 + length4;
                                i16++;
                                arrayList3 = arrayList4;
                            } catch (Throwable th7) {
                                th3.addSuppressed(th7);
                            }
                        }
                        ArrayList arrayList5 = arrayList3;
                        byte[] byteArray5 = byteArrayOutputStream7.toByteArray();
                        if (i17 == byteArray5.length) {
                            C2640i iVar3 = new C2640i(4, true, byteArray5);
                            byteArrayOutputStream7.close();
                            arrayList2.add(iVar3);
                            long j6 = (long) 4;
                            long size = j6 + j6 + 4 + ((long) (arrayList2.size() * 16));
                            u(byteArrayOutputStream4, (long) arrayList2.size(), 4);
                            int i20 = 0;
                            while (i20 < arrayList2.size()) {
                                C2640i iVar4 = (C2640i) arrayList2.get(i20);
                                int i21 = iVar4.f21339a;
                                if (i21 == 1) {
                                    j5 = 0;
                                } else if (i21 == 2) {
                                    j5 = 1;
                                } else if (i21 == 3) {
                                    j5 = 2;
                                } else if (i21 == 4) {
                                    j5 = 3;
                                } else if (i21 == 5) {
                                    j5 = 4;
                                } else {
                                    throw null;
                                }
                                u(byteArrayOutputStream4, j5, 4);
                                u(byteArrayOutputStream4, size, 4);
                                byte[] bArr4 = iVar4.f21340b;
                                if (iVar4.f21341c) {
                                    long length5 = (long) bArr4.length;
                                    byte[] a6 = a(bArr4);
                                    arrayList = arrayList5;
                                    arrayList.add(a6);
                                    u(byteArrayOutputStream4, (long) a6.length, 4);
                                    u(byteArrayOutputStream4, length5, 4);
                                    length = a6.length;
                                } else {
                                    arrayList = arrayList5;
                                    arrayList.add(bArr4);
                                    u(byteArrayOutputStream4, (long) bArr4.length, 4);
                                    u(byteArrayOutputStream4, 0, 4);
                                    length = bArr4.length;
                                }
                                size += (long) length;
                                i20++;
                                arrayList5 = arrayList;
                            }
                            ArrayList arrayList6 = arrayList5;
                            for (int i22 = 0; i22 < arrayList6.size(); i22++) {
                                byteArrayOutputStream4.write((byte[]) arrayList6.get(i22));
                            }
                            return true;
                        }
                        throw new IllegalStateException("Expected size " + i17 + ", does not match actual size " + byteArray5.length);
                    }
                    throw new IllegalStateException("Expected size " + i10 + ", does not match actual size " + byteArray2.length);
                }
                throw new IllegalStateException("Expected size " + i8 + ", does not match actual size " + byteArray.length);
            } catch (Throwable th8) {
                th.addSuppressed(th8);
            }
        } else {
            byte[] bArr5 = f21323e;
            if (Arrays.equals(bArr2, bArr5)) {
                byte[] b6 = b(aVarArr2, bArr5);
                u(byteArrayOutputStream4, (long) aVarArr2.length, 1);
                u(byteArrayOutputStream4, (long) b6.length, 4);
                byte[] a7 = a(b6);
                u(byteArrayOutputStream4, (long) a7.length, 4);
                byteArrayOutputStream4.write(a7);
                return true;
            }
            byte[] bArr6 = f21325g;
            if (Arrays.equals(bArr2, bArr6)) {
                u(byteArrayOutputStream4, (long) aVarArr2.length, 1);
                for (C2632a aVar4 : aVarArr2) {
                    String d7 = d(bArr6, aVar4.f21310a, aVar4.f21311b);
                    Charset charset2 = StandardCharsets.UTF_8;
                    v(byteArrayOutputStream4, d7.getBytes(charset2).length);
                    v(byteArrayOutputStream4, aVar4.f21317h.length);
                    u(byteArrayOutputStream4, (long) (aVar4.f21318i.size() * 4), 4);
                    u(byteArrayOutputStream4, aVar4.f21312c, 4);
                    byteArrayOutputStream4.write(d7.getBytes(charset2));
                    for (Integer intValue : aVar4.f21318i.keySet()) {
                        v(byteArrayOutputStream4, intValue.intValue());
                        v(byteArrayOutputStream4, 0);
                    }
                    for (int v6 : aVar4.f21317h) {
                        v(byteArrayOutputStream4, v6);
                    }
                }
                return true;
            }
            byte[] bArr7 = f21324f;
            if (Arrays.equals(bArr2, bArr7)) {
                byte[] b7 = b(aVarArr2, bArr7);
                u(byteArrayOutputStream4, (long) aVarArr2.length, 1);
                u(byteArrayOutputStream4, (long) b7.length, 4);
                byte[] a8 = a(b7);
                u(byteArrayOutputStream4, (long) a8.length, 4);
                byteArrayOutputStream4.write(a8);
                return true;
            }
            byte[] bArr8 = f21326h;
            if (!Arrays.equals(bArr2, bArr8)) {
                return false;
            }
            v(byteArrayOutputStream4, aVarArr2.length);
            for (C2632a aVar5 : aVarArr2) {
                String d8 = d(bArr8, aVar5.f21310a, aVar5.f21311b);
                Charset charset3 = StandardCharsets.UTF_8;
                v(byteArrayOutputStream4, d8.getBytes(charset3).length);
                TreeMap treeMap = aVar5.f21318i;
                v(byteArrayOutputStream4, treeMap.size());
                v(byteArrayOutputStream4, aVar5.f21317h.length);
                u(byteArrayOutputStream4, aVar5.f21312c, 4);
                byteArrayOutputStream4.write(d8.getBytes(charset3));
                for (Integer intValue2 : treeMap.keySet()) {
                    v(byteArrayOutputStream4, intValue2.intValue());
                }
                for (int v7 : aVar5.f21317h) {
                    v(byteArrayOutputStream4, v7);
                }
            }
            return true;
        }
        throw th2;
        throw th5;
        throw th;
        throw th3;
        throw th4;
    }

    public static void p(ByteArrayOutputStream byteArrayOutputStream, C2632a aVar) {
        s(byteArrayOutputStream, aVar);
        int[] iArr = aVar.f21317h;
        int length = iArr.length;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length) {
            int i8 = iArr[i6];
            v(byteArrayOutputStream, i8 - i7);
            i6++;
            i7 = i8;
        }
        int i9 = aVar.f21316g;
        byte[] bArr = new byte[((((i9 * 2) + 7) & -8) / 8)];
        for (Map.Entry entry : aVar.f21318i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            int intValue2 = ((Integer) entry.getValue()).intValue();
            if ((intValue2 & 2) != 0) {
                int i10 = intValue / 8;
                bArr[i10] = (byte) (bArr[i10] | (1 << (intValue % 8)));
            }
            if ((intValue2 & 4) != 0) {
                int i11 = intValue + i9;
                int i12 = i11 / 8;
                bArr[i12] = (byte) ((1 << (i11 % 8)) | bArr[i12]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void q(ByteArrayOutputStream byteArrayOutputStream, C2632a aVar, String str) {
        Charset charset = StandardCharsets.UTF_8;
        v(byteArrayOutputStream, str.getBytes(charset).length);
        v(byteArrayOutputStream, aVar.f21314e);
        u(byteArrayOutputStream, (long) aVar.f21315f, 4);
        u(byteArrayOutputStream, aVar.f21312c, 4);
        u(byteArrayOutputStream, (long) aVar.f21316g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static void r(ByteArrayOutputStream byteArrayOutputStream, int i6, C2632a aVar) {
        int bitCount = Integer.bitCount(i6 & -2);
        int i7 = aVar.f21316g;
        byte[] bArr = new byte[((((bitCount * i7) + 7) & -8) / 8)];
        for (Map.Entry entry : aVar.f21318i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            int intValue2 = ((Integer) entry.getValue()).intValue();
            int i8 = 0;
            for (int i9 = 1; i9 <= 4; i9 <<= 1) {
                if (!(i9 == 1 || (i9 & i6) == 0)) {
                    if ((i9 & intValue2) == i9) {
                        int i10 = (i8 * i7) + intValue;
                        int i11 = i10 / 8;
                        bArr[i11] = (byte) ((1 << (i10 % 8)) | bArr[i11]);
                    }
                    i8++;
                }
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void s(ByteArrayOutputStream byteArrayOutputStream, C2632a aVar) {
        int i6 = 0;
        for (Map.Entry entry : aVar.f21318i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                v(byteArrayOutputStream, intValue - i6);
                v(byteArrayOutputStream, 0);
                i6 = intValue;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:201:0x0275, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:203:0x0278, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:205:0x027b, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:218:0x0294, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:220:?, code lost:
        r9.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:226:?, code lost:
        r5.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:227:0x02a2, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:229:?, code lost:
        r6.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:235:0x02ae, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:237:?, code lost:
        r5.addSuppressed(r0);
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:188:0x0258, B:216:0x0290] */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:190:0x025b, B:225:0x029e] */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:192:0x025e, B:233:0x02aa] */
    /* JADX WARNING: Removed duplicated region for block: B:102:0x0170 A[SYNTHETIC, Splitter:B:102:0x0170] */
    /* JADX WARNING: Removed duplicated region for block: B:123:0x01a3 A[Catch:{ all -> 0x0191, all -> 0x019e, FileNotFoundException -> 0x018f, IOException -> 0x018d, IllegalStateException -> 0x018b }] */
    /* JADX WARNING: Removed duplicated region for block: B:130:0x01bb  */
    /* JADX WARNING: Removed duplicated region for block: B:216:0x0290 A[SYNTHETIC, Splitter:B:216:0x0290] */
    /* JADX WARNING: Removed duplicated region for block: B:225:0x029e A[SYNTHETIC, Splitter:B:225:0x029e] */
    /* JADX WARNING: Removed duplicated region for block: B:258:0x02d4  */
    /* JADX WARNING: Removed duplicated region for block: B:267:0x02ea A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0107 A[SYNTHETIC, Splitter:B:58:0x0107] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void t(android.content.Context r18, java.util.concurrent.Executor r19, s0.C2633b r20, boolean r21) {
        /*
            r1 = r18
            r5 = r20
            android.content.Context r0 = r1.getApplicationContext()
            java.lang.String r2 = r0.getPackageName()
            android.content.pm.ApplicationInfo r3 = r0.getApplicationInfo()
            android.content.res.AssetManager r4 = r0.getAssets()
            java.io.File r0 = new java.io.File
            java.lang.String r3 = r3.sourceDir
            r0.<init>(r3)
            java.lang.String r6 = r0.getName()
            android.content.pm.PackageManager r0 = r1.getPackageManager()
            r8 = 7
            r9 = 0
            android.content.pm.PackageInfo r10 = r0.getPackageInfo(r2, r9)     // Catch:{ NameNotFoundException -> 0x02f3 }
            java.io.File r11 = r1.getFilesDir()
            java.lang.String r3 = "ProfileInstaller"
            r12 = 0
            if (r21 != 0) goto L_0x008c
            java.io.File r0 = new java.io.File
            java.lang.String r7 = "profileinstaller_profileWrittenFor_lastUpdateTime.dat"
            r0.<init>(r11, r7)
            boolean r7 = r0.exists()
            if (r7 != 0) goto L_0x0041
        L_0x003f:
            r0 = r9
            goto L_0x006f
        L_0x0041:
            java.io.DataInputStream r7 = new java.io.DataInputStream     // Catch:{ IOException -> 0x003f }
            java.io.FileInputStream r14 = new java.io.FileInputStream     // Catch:{ IOException -> 0x003f }
            r14.<init>(r0)     // Catch:{ IOException -> 0x003f }
            r7.<init>(r14)     // Catch:{ IOException -> 0x003f }
            long r14 = r7.readLong()     // Catch:{ all -> 0x0064 }
            r7.close()     // Catch:{ IOException -> 0x003f }
            r16 = r14
            long r13 = r10.lastUpdateTime
            int r0 = (r16 > r13 ? 1 : (r16 == r13 ? 0 : -1))
            if (r0 != 0) goto L_0x005c
            r0 = 1
            goto L_0x005d
        L_0x005c:
            r0 = r9
        L_0x005d:
            if (r0 == 0) goto L_0x006f
            r7 = 2
            r5.c(r7, r12)
            goto L_0x006f
        L_0x0064:
            r0 = move-exception
            r13 = r0
            r7.close()     // Catch:{ all -> 0x006a }
            goto L_0x006e
        L_0x006a:
            r0 = move-exception
            r13.addSuppressed(r0)     // Catch:{ IOException -> 0x003f }
        L_0x006e:
            throw r13     // Catch:{ IOException -> 0x003f }
        L_0x006f:
            if (r0 != 0) goto L_0x0072
            goto L_0x008c
        L_0x0072:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Skipping profile installation for "
            r0.<init>(r2)
            java.lang.String r2 = r1.getPackageName()
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            android.util.Log.d(r3, r0)
            s0.C2639h.c(r1, r9)
            goto L_0x02f2
        L_0x008c:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r7 = "Installing profile for "
            r0.<init>(r7)
            java.lang.String r7 = r1.getPackageName()
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            android.util.Log.d(r3, r0)
            java.io.File r7 = new java.io.File
            java.io.File r0 = new java.io.File
            java.lang.String r3 = "/data/misc/profiles/cur/0"
            r0.<init>(r3, r2)
            java.lang.String r2 = "primary.prof"
            r7.<init>(r0, r2)
            com.google.android.gms.internal.ads.g r2 = new com.google.android.gms.internal.ads.g
            java.lang.String r0 = "dexopt/baseline.prof"
            r3 = r4
            r4 = r19
            r2.<init>(r3, r4, r5, r6, r7)
            java.lang.Object r4 = r2.f14233d
            byte[] r4 = (byte[]) r4
            if (r4 != 0) goto L_0x00cc
            int r0 = android.os.Build.VERSION.SDK_INT
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r3 = 3
            r2.f(r3, r0)
        L_0x00c9:
            r7 = 1
            goto L_0x02e7
        L_0x00cc:
            boolean r6 = r7.exists()
            r13 = 4
            if (r6 == 0) goto L_0x00df
            boolean r6 = r7.canWrite()
            if (r6 != 0) goto L_0x00dd
            r2.f(r13, r12)
            goto L_0x00c9
        L_0x00dd:
            r6 = 1
            goto L_0x00ec
        L_0x00df:
            boolean r6 = r7.createNewFile()     // Catch:{ IOException -> 0x00e9 }
            if (r6 != 0) goto L_0x00dd
            r2.f(r13, r12)     // Catch:{ IOException -> 0x00e9 }
            goto L_0x00c9
        L_0x00e9:
            r7 = 1
            goto L_0x02e4
        L_0x00ec:
            r2.f14230a = r6
            byte[] r6 = f21320b
            r7 = 6
            java.io.FileInputStream r0 = r2.d(r3, r0)     // Catch:{ FileNotFoundException -> 0x00fc, IOException -> 0x00f7 }
            r14 = r0
            goto L_0x0101
        L_0x00f7:
            r0 = move-exception
            r5.c(r8, r0)
            goto L_0x0100
        L_0x00fc:
            r0 = move-exception
            r5.c(r7, r0)
        L_0x0100:
            r14 = r12
        L_0x0101:
            java.lang.String r15 = "Invalid magic"
            r7 = 8
            if (r14 == 0) goto L_0x0152
            byte[] r0 = f(r14, r13)     // Catch:{ IOException -> 0x012b, IllegalStateException -> 0x0129 }
            boolean r0 = java.util.Arrays.equals(r6, r0)     // Catch:{ IOException -> 0x012b, IllegalStateException -> 0x0129 }
            if (r0 == 0) goto L_0x012d
            byte[] r0 = f(r14, r13)     // Catch:{ IOException -> 0x012b, IllegalStateException -> 0x0129 }
            java.lang.Object r9 = r2.f14235f     // Catch:{ IOException -> 0x012b, IllegalStateException -> 0x0129 }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ IOException -> 0x012b, IllegalStateException -> 0x0129 }
            s0.a[] r9 = l(r14, r0, r9)     // Catch:{ IOException -> 0x012b, IllegalStateException -> 0x0129 }
            r14.close()     // Catch:{ IOException -> 0x0121 }
            goto L_0x0146
        L_0x0121:
            r0 = move-exception
            r5.c(r8, r0)
            goto L_0x0146
        L_0x0126:
            r0 = move-exception
            r1 = r0
            goto L_0x0149
        L_0x0129:
            r0 = move-exception
            goto L_0x0133
        L_0x012b:
            r0 = move-exception
            goto L_0x013f
        L_0x012d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ IOException -> 0x012b, IllegalStateException -> 0x0129 }
            r0.<init>(r15)     // Catch:{ IOException -> 0x012b, IllegalStateException -> 0x0129 }
            throw r0     // Catch:{ IOException -> 0x012b, IllegalStateException -> 0x0129 }
        L_0x0133:
            r5.c(r7, r0)     // Catch:{ all -> 0x0126 }
            r14.close()     // Catch:{ IOException -> 0x013a }
            goto L_0x0145
        L_0x013a:
            r0 = move-exception
            r5.c(r8, r0)
            goto L_0x0145
        L_0x013f:
            r5.c(r8, r0)     // Catch:{ all -> 0x0126 }
            r14.close()     // Catch:{ IOException -> 0x013a }
        L_0x0145:
            r9 = r12
        L_0x0146:
            r2.f14236g = r9
            goto L_0x0152
        L_0x0149:
            r14.close()     // Catch:{ IOException -> 0x014d }
            goto L_0x0151
        L_0x014d:
            r0 = move-exception
            r5.c(r8, r0)
        L_0x0151:
            throw r1
        L_0x0152:
            java.lang.Object r0 = r2.f14236g
            s0.a[] r0 = (s0.C2632a[]) r0
            if (r0 == 0) goto L_0x01bc
            int r9 = android.os.Build.VERSION.SDK_INT
            r14 = 31
            if (r9 < r14) goto L_0x015f
            goto L_0x0168
        L_0x015f:
            r14 = 24
            if (r9 == r14) goto L_0x0168
            r14 = 25
            if (r9 == r14) goto L_0x0168
            goto L_0x01bc
        L_0x0168:
            java.lang.String r9 = "dexopt/baseline.profm"
            java.io.FileInputStream r3 = r2.d(r3, r9)     // Catch:{ FileNotFoundException -> 0x018f, IOException -> 0x018d, IllegalStateException -> 0x018b }
            if (r3 == 0) goto L_0x01a3
            byte[] r9 = f21321c     // Catch:{ all -> 0x0191 }
            byte[] r14 = f(r3, r13)     // Catch:{ all -> 0x0191 }
            boolean r9 = java.util.Arrays.equals(r9, r14)     // Catch:{ all -> 0x0191 }
            if (r9 == 0) goto L_0x0194
            byte[] r9 = f(r3, r13)     // Catch:{ all -> 0x0191 }
            s0.a[] r0 = i(r3, r9, r4, r0)     // Catch:{ all -> 0x0191 }
            r2.f14236g = r0     // Catch:{ all -> 0x0191 }
            r3.close()     // Catch:{ FileNotFoundException -> 0x018f, IOException -> 0x018d, IllegalStateException -> 0x018b }
            r0 = r2
            goto L_0x01b9
        L_0x018b:
            r0 = move-exception
            goto L_0x01a9
        L_0x018d:
            r0 = move-exception
            goto L_0x01af
        L_0x018f:
            r0 = move-exception
            goto L_0x01b3
        L_0x0191:
            r0 = move-exception
            r4 = r0
            goto L_0x019a
        L_0x0194:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0191 }
            r0.<init>(r15)     // Catch:{ all -> 0x0191 }
            throw r0     // Catch:{ all -> 0x0191 }
        L_0x019a:
            r3.close()     // Catch:{ all -> 0x019e }
            goto L_0x01a2
        L_0x019e:
            r0 = move-exception
            r4.addSuppressed(r0)     // Catch:{ FileNotFoundException -> 0x018f, IOException -> 0x018d, IllegalStateException -> 0x018b }
        L_0x01a2:
            throw r4     // Catch:{ FileNotFoundException -> 0x018f, IOException -> 0x018d, IllegalStateException -> 0x018b }
        L_0x01a3:
            if (r3 == 0) goto L_0x01b8
            r3.close()     // Catch:{ FileNotFoundException -> 0x018f, IOException -> 0x018d, IllegalStateException -> 0x018b }
            goto L_0x01b8
        L_0x01a9:
            r2.f14236g = r12
            r5.c(r7, r0)
            goto L_0x01b8
        L_0x01af:
            r5.c(r8, r0)
            goto L_0x01b8
        L_0x01b3:
            r3 = 9
            r5.c(r3, r0)
        L_0x01b8:
            r0 = r12
        L_0x01b9:
            if (r0 == 0) goto L_0x01bc
            r2 = r0
        L_0x01bc:
            java.lang.Object r0 = r2.f14232c
            r3 = r0
            s0.b r3 = (s0.C2633b) r3
            java.lang.Object r0 = r2.f14236g
            s0.a[] r0 = (s0.C2632a[]) r0
            java.lang.String r4 = "This device doesn't support aot. Did you call deviceSupportsAotProfile()?"
            if (r0 == 0) goto L_0x0219
            java.lang.Object r5 = r2.f14233d
            byte[] r5 = (byte[]) r5
            if (r5 != 0) goto L_0x01d0
            goto L_0x0219
        L_0x01d0:
            boolean r9 = r2.f14230a
            if (r9 == 0) goto L_0x0213
            java.io.ByteArrayOutputStream r9 = new java.io.ByteArrayOutputStream     // Catch:{ IOException -> 0x01f1, IllegalStateException -> 0x01ef }
            r9.<init>()     // Catch:{ IOException -> 0x01f1, IllegalStateException -> 0x01ef }
            r9.write(r6)     // Catch:{ all -> 0x01f3 }
            r9.write(r5)     // Catch:{ all -> 0x01f3 }
            boolean r0 = o(r9, r5, r0)     // Catch:{ all -> 0x01f3 }
            if (r0 != 0) goto L_0x01f6
            r0 = 5
            r3.c(r0, r12)     // Catch:{ all -> 0x01f3 }
            r2.f14236g = r12     // Catch:{ all -> 0x01f3 }
            r9.close()     // Catch:{ IOException -> 0x01f1, IllegalStateException -> 0x01ef }
            goto L_0x0219
        L_0x01ef:
            r0 = move-exception
            goto L_0x0209
        L_0x01f1:
            r0 = move-exception
            goto L_0x020d
        L_0x01f3:
            r0 = move-exception
            r5 = r0
            goto L_0x0200
        L_0x01f6:
            byte[] r0 = r9.toByteArray()     // Catch:{ all -> 0x01f3 }
            r2.f14237h = r0     // Catch:{ all -> 0x01f3 }
            r9.close()     // Catch:{ IOException -> 0x01f1, IllegalStateException -> 0x01ef }
            goto L_0x0210
        L_0x0200:
            r9.close()     // Catch:{ all -> 0x0204 }
            goto L_0x0208
        L_0x0204:
            r0 = move-exception
            r5.addSuppressed(r0)     // Catch:{ IOException -> 0x01f1, IllegalStateException -> 0x01ef }
        L_0x0208:
            throw r5     // Catch:{ IOException -> 0x01f1, IllegalStateException -> 0x01ef }
        L_0x0209:
            r3.c(r7, r0)
            goto L_0x0210
        L_0x020d:
            r3.c(r8, r0)
        L_0x0210:
            r2.f14236g = r12
            goto L_0x0219
        L_0x0213:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r4)
            throw r0
        L_0x0219:
            java.lang.Object r0 = r2.f14237h
            byte[] r0 = (byte[]) r0
            if (r0 != 0) goto L_0x0223
            r6 = 0
            r7 = 1
            goto L_0x02d2
        L_0x0223:
            boolean r3 = r2.f14230a
            if (r3 == 0) goto L_0x02de
            java.io.ByteArrayInputStream r3 = new java.io.ByteArrayInputStream     // Catch:{ FileNotFoundException -> 0x02c2, IOException -> 0x02bf }
            r3.<init>(r0)     // Catch:{ FileNotFoundException -> 0x02c2, IOException -> 0x02bf }
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch:{ all -> 0x02b3 }
            java.lang.Object r0 = r2.f14234e     // Catch:{ all -> 0x02b3 }
            java.io.File r0 = (java.io.File) r0     // Catch:{ all -> 0x02b3 }
            r4.<init>(r0)     // Catch:{ all -> 0x02b3 }
            java.nio.channels.FileChannel r5 = r4.getChannel()     // Catch:{ all -> 0x02a7 }
            java.nio.channels.FileLock r6 = r5.tryLock()     // Catch:{ all -> 0x0299 }
            if (r6 == 0) goto L_0x0281
            boolean r0 = r6.isValid()     // Catch:{ all -> 0x0283 }
            if (r0 == 0) goto L_0x0281
            r0 = 512(0x200, float:7.175E-43)
            byte[] r0 = new byte[r0]     // Catch:{ all -> 0x0283 }
        L_0x0249:
            int r7 = r3.read(r0)     // Catch:{ all -> 0x0283 }
            if (r7 <= 0) goto L_0x0254
            r9 = 0
            r4.write(r0, r9, r7)     // Catch:{ all -> 0x0283 }
            goto L_0x0249
        L_0x0254:
            r7 = 1
            r2.f(r7, r12)     // Catch:{ all -> 0x027e }
            r6.close()     // Catch:{ all -> 0x027b }
            r5.close()     // Catch:{ all -> 0x0278 }
            r4.close()     // Catch:{ all -> 0x0275 }
            r3.close()     // Catch:{ FileNotFoundException -> 0x0271, IOException -> 0x026e }
            r2.f14237h = r12
            r2.f14236g = r12
            r6 = r7
            goto L_0x02d2
        L_0x026b:
            r0 = move-exception
            goto L_0x02d9
        L_0x026e:
            r0 = move-exception
            goto L_0x02c5
        L_0x0271:
            r0 = move-exception
        L_0x0272:
            r3 = 6
            goto L_0x02cd
        L_0x0275:
            r0 = move-exception
        L_0x0276:
            r4 = r0
            goto L_0x02b6
        L_0x0278:
            r0 = move-exception
        L_0x0279:
            r5 = r0
            goto L_0x02aa
        L_0x027b:
            r0 = move-exception
        L_0x027c:
            r6 = r0
            goto L_0x029c
        L_0x027e:
            r0 = move-exception
        L_0x027f:
            r9 = r0
            goto L_0x028e
        L_0x0281:
            r7 = 1
            goto L_0x0286
        L_0x0283:
            r0 = move-exception
            r7 = 1
            goto L_0x027f
        L_0x0286:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x027e }
            java.lang.String r9 = "Unable to acquire a lock on the underlying file channel."
            r0.<init>(r9)     // Catch:{ all -> 0x027e }
            throw r0     // Catch:{ all -> 0x027e }
        L_0x028e:
            if (r6 == 0) goto L_0x0298
            r6.close()     // Catch:{ all -> 0x0294 }
            goto L_0x0298
        L_0x0294:
            r0 = move-exception
            r9.addSuppressed(r0)     // Catch:{ all -> 0x027b }
        L_0x0298:
            throw r9     // Catch:{ all -> 0x027b }
        L_0x0299:
            r0 = move-exception
            r7 = 1
            goto L_0x027c
        L_0x029c:
            if (r5 == 0) goto L_0x02a6
            r5.close()     // Catch:{ all -> 0x02a2 }
            goto L_0x02a6
        L_0x02a2:
            r0 = move-exception
            r6.addSuppressed(r0)     // Catch:{ all -> 0x0278 }
        L_0x02a6:
            throw r6     // Catch:{ all -> 0x0278 }
        L_0x02a7:
            r0 = move-exception
            r7 = 1
            goto L_0x0279
        L_0x02aa:
            r4.close()     // Catch:{ all -> 0x02ae }
            goto L_0x02b2
        L_0x02ae:
            r0 = move-exception
            r5.addSuppressed(r0)     // Catch:{ all -> 0x0275 }
        L_0x02b2:
            throw r5     // Catch:{ all -> 0x0275 }
        L_0x02b3:
            r0 = move-exception
            r7 = 1
            goto L_0x0276
        L_0x02b6:
            r3.close()     // Catch:{ all -> 0x02ba }
            goto L_0x02be
        L_0x02ba:
            r0 = move-exception
            r4.addSuppressed(r0)     // Catch:{ FileNotFoundException -> 0x0271, IOException -> 0x026e }
        L_0x02be:
            throw r4     // Catch:{ FileNotFoundException -> 0x0271, IOException -> 0x026e }
        L_0x02bf:
            r0 = move-exception
            r7 = 1
            goto L_0x02c5
        L_0x02c2:
            r0 = move-exception
            r7 = 1
            goto L_0x0272
        L_0x02c5:
            r2.f(r8, r0)     // Catch:{ all -> 0x026b }
        L_0x02c8:
            r2.f14237h = r12
            r2.f14236g = r12
            goto L_0x02d1
        L_0x02cd:
            r2.f(r3, r0)     // Catch:{ all -> 0x026b }
            goto L_0x02c8
        L_0x02d1:
            r6 = 0
        L_0x02d2:
            if (r6 == 0) goto L_0x02d7
            e(r10, r11)
        L_0x02d7:
            r9 = r6
            goto L_0x02e8
        L_0x02d9:
            r2.f14237h = r12
            r2.f14236g = r12
            throw r0
        L_0x02de:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r4)
            throw r0
        L_0x02e4:
            r2.f(r13, r12)
        L_0x02e7:
            r9 = 0
        L_0x02e8:
            if (r9 == 0) goto L_0x02ee
            if (r21 == 0) goto L_0x02ee
            r9 = r7
            goto L_0x02ef
        L_0x02ee:
            r9 = 0
        L_0x02ef:
            s0.C2639h.c(r1, r9)
        L_0x02f2:
            return
        L_0x02f3:
            r0 = move-exception
            r5.c(r8, r0)
            r9 = 0
            s0.C2639h.c(r1, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s0.C2634c.t(android.content.Context, java.util.concurrent.Executor, s0.b, boolean):void");
    }

    public static void u(ByteArrayOutputStream byteArrayOutputStream, long j5, int i6) {
        byte[] bArr = new byte[i6];
        for (int i7 = 0; i7 < i6; i7++) {
            bArr[i7] = (byte) ((int) ((j5 >> (i7 * 8)) & 255));
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void v(ByteArrayOutputStream byteArrayOutputStream, int i6) {
        u(byteArrayOutputStream, (long) i6, 2);
    }
}
