package io.flutter.plugins.imagepicker;

import a0.d;
import a0.e;
import a0.f;
import a0.h;
import android.util.Log;
import android.util.Pair;
import androidx.fragment.app.C0564w;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.regex.Matcher;

class ExifDataCopier {
    private static void setIfNotNull(h hVar, h hVar2, String str) {
        boolean z3;
        int i6;
        e eVar;
        String str2;
        boolean z6;
        char c2;
        d dVar;
        String str3;
        f fVar;
        long j;
        long j5;
        long j6;
        h hVar3 = hVar;
        h hVar4 = hVar2;
        String str4 = str;
        if (hVar3.b(str4) != null) {
            String b6 = hVar3.b(str4);
            hVar4.getClass();
            boolean equals = "ISOSpeedRatings".equals(str4);
            boolean z7 = h.f7202t;
            if (equals) {
                if (z7) {
                    Log.d("ExifInterface", "setAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
                }
                str4 = "PhotographicSensitivity";
            }
            if (b6 != null) {
                String str5 = " : ";
                if (!h.f7194X.contains(str4) || b6.contains("/")) {
                    z3 = z7;
                    String str6 = str5;
                    if (str4.equals("GPSTimeStamp")) {
                        Matcher matcher = h.f7199c0.matcher(b6);
                        if (!matcher.find()) {
                            Log.w("ExifInterface", "Invalid value for " + str4 + str6 + b6);
                            return;
                        }
                        b6 = Integer.parseInt(matcher.group(1)) + "/1," + Integer.parseInt(matcher.group(2)) + "/1," + Integer.parseInt(matcher.group(3)) + "/1";
                    } else if ("DateTime".equals(str4) || "DateTimeOriginal".equals(str4) || "DateTimeDigitized".equals(str4)) {
                        boolean find = h.f7200d0.matcher(b6).find();
                        boolean find2 = h.f7201e0.matcher(b6).find();
                        if (b6.length() != 19 || (!find && !find2)) {
                            Log.w("ExifInterface", "Invalid value for " + str4 + str6 + b6);
                            return;
                        } else if (find2) {
                            b6 = b6.replaceAll("-", ":");
                        }
                    }
                } else {
                    try {
                        double parseDouble = Double.parseDouble(b6);
                        long j7 = 1;
                        if (parseDouble >= 9.223372036854776E18d || parseDouble <= -9.223372036854776E18d) {
                            z3 = z7;
                            String str7 = str5;
                            if (parseDouble > 0.0d) {
                                j = Long.MAX_VALUE;
                            } else {
                                j = Long.MIN_VALUE;
                            }
                            fVar = new f(j, 1);
                        } else {
                            double abs = Math.abs(parseDouble);
                            long j8 = 0;
                            long j9 = 1;
                            double d6 = abs;
                            long j10 = 0;
                            while (true) {
                                double d7 = d6 % 1.0d;
                                z3 = z7;
                                long j11 = (long) (d6 - d7);
                                j5 = (j11 * j7) + j10;
                                j6 = (j11 * j8) + j9;
                                d6 = 1.0d / d7;
                                str3 = str5;
                                try {
                                    if (Math.abs(abs - (((double) j5) / ((double) j6))) <= 1.0E-8d * abs) {
                                        break;
                                    }
                                    j10 = j7;
                                    str5 = str3;
                                    j7 = j5;
                                    j9 = j8;
                                    j8 = j6;
                                    z7 = z3;
                                } catch (NumberFormatException unused) {
                                    Log.w("ExifInterface", "Invalid value for " + str4 + str3 + b6);
                                    return;
                                }
                            }
                            if (parseDouble < 0.0d) {
                                j5 = -j5;
                            }
                            fVar = new f(j5, j6);
                        }
                        b6 = fVar.toString();
                    } catch (NumberFormatException unused2) {
                        str3 = str5;
                        Log.w("ExifInterface", "Invalid value for " + str4 + str3 + b6);
                        return;
                    }
                }
            } else {
                z3 = z7;
            }
            boolean equals2 = "Xmp".equals(str4);
            HashMap[] hashMapArr = hVar4.f7212d;
            int i7 = 12;
            int i8 = 9;
            int i9 = 4;
            int i10 = 0;
            if (equals2) {
                if (hashMapArr[0].containsKey("Xmp") || hashMapArr[5].containsKey("Xmp")) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                int i11 = hVar4.f7211c;
                if (i11 == 4) {
                    c2 = 3;
                } else if (i11 == 9 || i11 == 15 || i11 == 12 || i11 == 13) {
                    c2 = 2;
                } else {
                    c2 = 1;
                }
                if ((c2 == 2 && (hVar4.f7225r != null || !z6)) || (c2 == 3 && !z6)) {
                    if (b6 != null) {
                        dVar = d.a(b6);
                    } else {
                        dVar = null;
                    }
                    hVar4.f7225r = dVar;
                    return;
                }
            }
            int i12 = 0;
            while (i12 < h.f7191T.length) {
                if ((i12 != i9 || hVar4.f7215g) && (eVar = (e) h.f7193W[i12].get(str4)) != null) {
                    if (b6 == null) {
                        hashMapArr[i12].remove(str4);
                    } else {
                        Pair m6 = h.m(b6);
                        int intValue = ((Integer) m6.first).intValue();
                        int i13 = -1;
                        int i14 = eVar.f7170c;
                        if (!(i14 == intValue || i14 == ((Integer) m6.second).intValue())) {
                            int i15 = eVar.f7171d;
                            if (i15 != -1 && (i15 == ((Integer) m6.first).intValue() || i15 == ((Integer) m6.second).intValue())) {
                                i14 = i15;
                            } else if (!(i14 == 1 || i14 == 7 || i14 == 2)) {
                                if (z3) {
                                    i6 = i10;
                                    StringBuilder n6 = C0564w.n("Given tag (", str4, ") value didn't match with one of expected formats: ");
                                    String[] strArr = h.f7187P;
                                    n6.append(strArr[i14]);
                                    String str8 = "";
                                    if (i15 == -1) {
                                        str2 = str8;
                                    } else {
                                        str2 = ", " + strArr[i15];
                                    }
                                    n6.append(str2);
                                    n6.append(" (guess: ");
                                    n6.append(strArr[((Integer) m6.first).intValue()]);
                                    if (((Integer) m6.second).intValue() != -1) {
                                        str8 = ", " + strArr[((Integer) m6.second).intValue()];
                                    }
                                    n6.append(str8);
                                    n6.append(")");
                                    Log.d("ExifInterface", n6.toString());
                                    i12++;
                                    i10 = i6;
                                    i7 = 12;
                                    i8 = 9;
                                    i9 = 4;
                                }
                            }
                        }
                        i6 = i10;
                        int[] iArr = h.f7188Q;
                        switch (i14) {
                            case 1:
                                hashMapArr[i12].put(str4, d.a(b6));
                                continue;
                            case 2:
                            case 7:
                                hashMapArr[i12].put(str4, d.b(b6));
                                continue;
                            case 3:
                                String[] split = b6.split(",", -1);
                                int[] iArr2 = new int[split.length];
                                for (int i16 = i6; i16 < split.length; i16++) {
                                    iArr2[i16] = Integer.parseInt(split[i16]);
                                }
                                hashMapArr[i12].put(str4, d.g(iArr2, hVar4.f7214f));
                                continue;
                            case 4:
                                String[] split2 = b6.split(",", -1);
                                long[] jArr = new long[split2.length];
                                for (int i17 = i6; i17 < split2.length; i17++) {
                                    jArr[i17] = Long.parseLong(split2[i17]);
                                }
                                hashMapArr[i12].put(str4, d.d(jArr, hVar4.f7214f));
                                continue;
                            case 5:
                                int i18 = i8;
                                int i19 = -1;
                                String[] split3 = b6.split(",", -1);
                                f[] fVarArr = new f[split3.length];
                                int i20 = i6;
                                while (i20 < split3.length) {
                                    String[] split4 = split3[i20].split("/", i19);
                                    fVarArr[i20] = new f((long) Double.parseDouble(split4[i6]), (long) Double.parseDouble(split4[1]));
                                    i20++;
                                    i19 = -1;
                                }
                                hashMapArr[i12].put(str4, d.e(fVarArr, hVar4.f7214f));
                                continue;
                            case 9:
                                int i21 = i8;
                                String[] split5 = b6.split(",", -1);
                                int length = split5.length;
                                int[] iArr3 = new int[length];
                                for (int i22 = i6; i22 < split5.length; i22++) {
                                    iArr3[i22] = Integer.parseInt(split5[i22]);
                                }
                                HashMap hashMap = hashMapArr[i12];
                                ByteOrder byteOrder = hVar4.f7214f;
                                ByteBuffer wrap = ByteBuffer.wrap(new byte[(iArr[i21] * length)]);
                                wrap.order(byteOrder);
                                for (int i23 = i6; i23 < length; i23++) {
                                    wrap.putInt(iArr3[i23]);
                                }
                                hashMap.put(str4, new d(wrap.array(), i21, length));
                                break;
                            case 10:
                                String[] split6 = b6.split(",", -1);
                                int length2 = split6.length;
                                f[] fVarArr2 = new f[length2];
                                int i24 = i6;
                                while (i24 < split6.length) {
                                    String[] split7 = split6[i24].split("/", i13);
                                    fVarArr2[i24] = new f((long) Double.parseDouble(split7[i6]), (long) Double.parseDouble(split7[1]));
                                    i24++;
                                    i8 = i8;
                                    length2 = length2;
                                    i13 = -1;
                                }
                                int i25 = i8;
                                int i26 = length2;
                                HashMap hashMap2 = hashMapArr[i12];
                                ByteOrder byteOrder2 = hVar4.f7214f;
                                ByteBuffer wrap2 = ByteBuffer.wrap(new byte[(iArr[10] * i26)]);
                                wrap2.order(byteOrder2);
                                int i27 = i26;
                                for (int i28 = i6; i28 < i27; i28++) {
                                    f fVar2 = fVarArr2[i28];
                                    wrap2.putInt((int) fVar2.f7172a);
                                    wrap2.putInt((int) fVar2.f7173b);
                                }
                                hashMap2.put(str4, new d(wrap2.array(), 10, i27));
                                break;
                            case 12:
                                String[] split8 = b6.split(",", -1);
                                int length3 = split8.length;
                                double[] dArr = new double[length3];
                                for (int i29 = i6; i29 < split8.length; i29++) {
                                    dArr[i29] = Double.parseDouble(split8[i29]);
                                }
                                HashMap hashMap3 = hashMapArr[i12];
                                ByteOrder byteOrder3 = hVar4.f7214f;
                                ByteBuffer wrap3 = ByteBuffer.wrap(new byte[(iArr[i7] * length3)]);
                                wrap3.order(byteOrder3);
                                for (int i30 = i6; i30 < length3; i30++) {
                                    wrap3.putDouble(dArr[i30]);
                                }
                                hashMap3.put(str4, new d(wrap3.array(), i7, length3));
                                break;
                            default:
                                if (z3) {
                                    Log.d("ExifInterface", "Data format isn't one of expected formats: " + i14);
                                    break;
                                }
                                break;
                        }
                        i12++;
                        i10 = i6;
                        i7 = 12;
                        i8 = 9;
                        i9 = 4;
                    }
                }
                i6 = i10;
                i12++;
                i10 = i6;
                i7 = 12;
                i8 = 9;
                i9 = 4;
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v3, resolved type: java.io.FileInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v4, resolved type: java.io.FileInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v5, resolved type: java.io.FileInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v6, resolved type: java.io.BufferedOutputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v6, resolved type: java.io.FileInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v7, resolved type: java.io.FileInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v8, resolved type: java.io.BufferedInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v8, resolved type: java.io.BufferedOutputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v10, resolved type: java.io.BufferedOutputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v9, resolved type: java.io.FileInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v11, resolved type: java.io.FileInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v12, resolved type: java.io.FileInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v13, resolved type: java.io.FileInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v14, resolved type: java.io.FileInputStream} */
    /* JADX WARNING: type inference failed for: r11v9, types: [java.io.OutputStream, java.io.Closeable, java.io.FileOutputStream] */
    /* JADX WARNING: type inference failed for: r14v1, types: [java.io.Closeable] */
    /* JADX WARNING: type inference failed for: r14v2 */
    /* JADX WARNING: type inference failed for: r14v3 */
    /* JADX WARNING: type inference failed for: r14v4 */
    /* JADX WARNING: type inference failed for: r14v5 */
    /* JADX WARNING: type inference failed for: r14v7 */
    /* JADX WARNING: type inference failed for: r14v9 */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x0248, code lost:
        r6.delete();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0191, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0192, code lost:
        r14 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x01e0, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x01e1, code lost:
        r13 = null;
        r11 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x01e3, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x01e4, code lost:
        r12 = null;
        r13 = null;
        r14 = null;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x0248  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0191 A[Catch:{ Exception -> 0x0195, all -> 0x0191 }, ExcHandler: all (th java.lang.Throwable), Splitter:B:46:0x017f] */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x01f0 A[Catch:{ Exception -> 0x01fc, all -> 0x01f9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x01ff A[Catch:{ Exception -> 0x01fc, all -> 0x01f9 }] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void copyExif(a0.h r108, a0.h r109) {
        /*
            r107 = this;
            r1 = r109
            java.lang.String r103 = "GPSDifferential"
            java.lang.String r104 = "GPSHPositioningError"
            java.lang.String r2 = "ImageDescription"
            java.lang.String r3 = "Make"
            java.lang.String r4 = "Model"
            java.lang.String r5 = "Software"
            java.lang.String r6 = "DateTime"
            java.lang.String r7 = "Artist"
            java.lang.String r8 = "Copyright"
            java.lang.String r9 = "ExposureTime"
            java.lang.String r10 = "FNumber"
            java.lang.String r11 = "ExposureProgram"
            java.lang.String r12 = "SpectralSensitivity"
            java.lang.String r13 = "PhotographicSensitivity"
            java.lang.String r14 = "ISOSpeedRatings"
            java.lang.String r15 = "OECF"
            java.lang.String r16 = "SensitivityType"
            java.lang.String r17 = "StandardOutputSensitivity"
            java.lang.String r18 = "RecommendedExposureIndex"
            java.lang.String r19 = "ISOSpeed"
            java.lang.String r20 = "ISOSpeedLatitudeyyy"
            java.lang.String r21 = "ISOSpeedLatitudezzz"
            java.lang.String r22 = "ExifVersion"
            java.lang.String r23 = "DateTimeOriginal"
            java.lang.String r24 = "DateTimeDigitized"
            java.lang.String r25 = "OffsetTime"
            java.lang.String r26 = "OffsetTimeOriginal"
            java.lang.String r27 = "OffsetTimeDigitized"
            java.lang.String r28 = "ShutterSpeedValue"
            java.lang.String r29 = "ApertureValue"
            java.lang.String r30 = "BrightnessValue"
            java.lang.String r31 = "ExposureBiasValue"
            java.lang.String r32 = "MaxApertureValue"
            java.lang.String r33 = "SubjectDistance"
            java.lang.String r34 = "MeteringMode"
            java.lang.String r35 = "LightSource"
            java.lang.String r36 = "Flash"
            java.lang.String r37 = "FocalLength"
            java.lang.String r38 = "MakerNote"
            java.lang.String r39 = "UserComment"
            java.lang.String r40 = "SubSecTime"
            java.lang.String r41 = "SubSecTimeOriginal"
            java.lang.String r42 = "SubSecTimeDigitized"
            java.lang.String r43 = "FlashpixVersion"
            java.lang.String r44 = "FlashEnergy"
            java.lang.String r45 = "SpatialFrequencyResponse"
            java.lang.String r46 = "FocalPlaneXResolution"
            java.lang.String r47 = "FocalPlaneYResolution"
            java.lang.String r48 = "FocalPlaneResolutionUnit"
            java.lang.String r49 = "ExposureIndex"
            java.lang.String r50 = "SensingMethod"
            java.lang.String r51 = "FileSource"
            java.lang.String r52 = "SceneType"
            java.lang.String r53 = "CFAPattern"
            java.lang.String r54 = "CustomRendered"
            java.lang.String r55 = "ExposureMode"
            java.lang.String r56 = "WhiteBalance"
            java.lang.String r57 = "DigitalZoomRatio"
            java.lang.String r58 = "FocalLengthIn35mmFilm"
            java.lang.String r59 = "SceneCaptureType"
            java.lang.String r60 = "GainControl"
            java.lang.String r61 = "Contrast"
            java.lang.String r62 = "Saturation"
            java.lang.String r63 = "Sharpness"
            java.lang.String r64 = "DeviceSettingDescription"
            java.lang.String r65 = "SubjectDistanceRange"
            java.lang.String r66 = "ImageUniqueID"
            java.lang.String r67 = "CameraOwnerName"
            java.lang.String r68 = "BodySerialNumber"
            java.lang.String r69 = "LensSpecification"
            java.lang.String r70 = "LensMake"
            java.lang.String r71 = "LensModel"
            java.lang.String r72 = "LensSerialNumber"
            java.lang.String r73 = "GPSVersionID"
            java.lang.String r74 = "GPSLatitudeRef"
            java.lang.String r75 = "GPSLatitude"
            java.lang.String r76 = "GPSLongitudeRef"
            java.lang.String r77 = "GPSLongitude"
            java.lang.String r78 = "GPSAltitudeRef"
            java.lang.String r79 = "GPSAltitude"
            java.lang.String r80 = "GPSTimeStamp"
            java.lang.String r81 = "GPSSatellites"
            java.lang.String r82 = "GPSStatus"
            java.lang.String r83 = "GPSMeasureMode"
            java.lang.String r84 = "GPSDOP"
            java.lang.String r85 = "GPSSpeedRef"
            java.lang.String r86 = "GPSSpeed"
            java.lang.String r87 = "GPSTrackRef"
            java.lang.String r88 = "GPSTrack"
            java.lang.String r89 = "GPSImgDirectionRef"
            java.lang.String r90 = "GPSImgDirection"
            java.lang.String r91 = "GPSMapDatum"
            java.lang.String r92 = "GPSDestLatitudeRef"
            java.lang.String r93 = "GPSDestLatitude"
            java.lang.String r94 = "GPSDestLongitudeRef"
            java.lang.String r95 = "GPSDestLongitude"
            java.lang.String r96 = "GPSDestBearingRef"
            java.lang.String r97 = "GPSDestBearing"
            java.lang.String r98 = "GPSDestDistanceRef"
            java.lang.String r99 = "GPSDestDistance"
            java.lang.String r100 = "GPSProcessingMethod"
            java.lang.String r101 = "GPSAreaInformation"
            java.lang.String r102 = "GPSDateStamp"
            java.lang.String r105 = "InteroperabilityIndex"
            java.lang.String r106 = "Orientation"
            java.lang.String[] r0 = new java.lang.String[]{r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77, r78, r79, r80, r81, r82, r83, r84, r85, r86, r87, r88, r89, r90, r91, r92, r93, r94, r95, r96, r97, r98, r99, r100, r101, r102, r103, r104, r105, r106}
            java.util.List r0 = java.util.Arrays.asList(r0)
            java.util.Iterator r0 = r0.iterator()
        L_0x00e0:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x00f2
            java.lang.Object r2 = r0.next()
            java.lang.String r2 = (java.lang.String) r2
            r3 = r108
            setIfNotNull(r3, r1, r2)
            goto L_0x00e0
        L_0x00f2:
            java.lang.String r2 = "Failed to save new file. Original file is stored in "
            int r0 = r1.f7211c
            r3 = 14
            r4 = 13
            r5 = 4
            if (r0 == r5) goto L_0x010a
            if (r0 == r4) goto L_0x010a
            if (r0 != r3) goto L_0x0102
            goto L_0x010a
        L_0x0102:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "ExifInterface only supports saving attributes for JPEG, PNG, and WebP formats."
            r0.<init>(r1)
            throw r0
        L_0x010a:
            java.io.FileDescriptor r0 = r1.f7210b
            if (r0 != 0) goto L_0x011b
            java.lang.String r0 = r1.f7209a
            if (r0 == 0) goto L_0x0113
            goto L_0x011b
        L_0x0113:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "ExifInterface does not support saving attributes for the current input."
            r0.<init>(r1)
            throw r0
        L_0x011b:
            boolean r0 = r1.f7215g
            if (r0 == 0) goto L_0x0130
            boolean r0 = r1.f7216h
            if (r0 == 0) goto L_0x0130
            boolean r0 = r1.f7217i
            if (r0 == 0) goto L_0x0128
            goto L_0x0130
        L_0x0128:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "ExifInterface does not support saving attributes when the image file has non-consecutive thumbnail strips"
            r0.<init>(r1)
            throw r0
        L_0x0130:
            int r0 = r1.f7220m
            r6 = 6
            r7 = 0
            if (r0 == r6) goto L_0x013c
            r6 = 7
            if (r0 != r6) goto L_0x013a
            goto L_0x013c
        L_0x013a:
            r0 = r7
            goto L_0x0140
        L_0x013c:
            byte[] r0 = r1.k()
        L_0x0140:
            r1.f7219l = r0
            java.lang.String r0 = "temp"
            java.lang.String r6 = "tmp"
            java.io.File r6 = java.io.File.createTempFile(r0, r6)     // Catch:{ Exception -> 0x015d, all -> 0x0159 }
            java.lang.String r0 = r1.f7209a     // Catch:{ Exception -> 0x015d, all -> 0x0159 }
            r8 = 0
            if (r0 == 0) goto L_0x0161
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch:{ Exception -> 0x015d, all -> 0x0159 }
            java.lang.String r10 = r1.f7209a     // Catch:{ Exception -> 0x015d, all -> 0x0159 }
            r0.<init>(r10)     // Catch:{ Exception -> 0x015d, all -> 0x0159 }
        L_0x0157:
            r10 = r0
            goto L_0x0170
        L_0x0159:
            r0 = move-exception
            r11 = r7
            goto L_0x0261
        L_0x015d:
            r0 = move-exception
            r11 = r7
            goto L_0x0258
        L_0x0161:
            java.io.FileDescriptor r0 = r1.f7210b     // Catch:{ Exception -> 0x015d, all -> 0x0159 }
            int r10 = android.system.OsConstants.SEEK_SET     // Catch:{ Exception -> 0x015d, all -> 0x0159 }
            android.system.Os.lseek(r0, r8, r10)     // Catch:{ Exception -> 0x015d, all -> 0x0159 }
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch:{ Exception -> 0x015d, all -> 0x0159 }
            java.io.FileDescriptor r10 = r1.f7210b     // Catch:{ Exception -> 0x015d, all -> 0x0159 }
            r0.<init>(r10)     // Catch:{ Exception -> 0x015d, all -> 0x0159 }
            goto L_0x0157
        L_0x0170:
            java.io.FileOutputStream r11 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x0255, all -> 0x0252 }
            r11.<init>(r6)     // Catch:{ Exception -> 0x0255, all -> 0x0252 }
            com.google.android.gms.internal.measurement.M1.h(r10, r11)     // Catch:{ Exception -> 0x024f, all -> 0x024c }
            com.google.android.gms.internal.measurement.M1.e(r10)
            com.google.android.gms.internal.measurement.M1.e(r11)
            r10 = 0
            java.io.FileInputStream r11 = new java.io.FileInputStream     // Catch:{ Exception -> 0x01e3, all -> 0x0191 }
            r11.<init>(r6)     // Catch:{ Exception -> 0x01e3, all -> 0x0191 }
            java.lang.String r0 = r1.f7209a     // Catch:{ Exception -> 0x0195, all -> 0x0191 }
            if (r0 == 0) goto L_0x019b
            java.io.FileOutputStream r0 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x0195, all -> 0x0191 }
            java.lang.String r12 = r1.f7209a     // Catch:{ Exception -> 0x0195, all -> 0x0191 }
            r0.<init>(r12)     // Catch:{ Exception -> 0x0195, all -> 0x0191 }
        L_0x018f:
            r12 = r0
            goto L_0x01aa
        L_0x0191:
            r0 = move-exception
            r14 = r7
            goto L_0x0240
        L_0x0195:
            r0 = move-exception
            r12 = r7
            r13 = r12
        L_0x0198:
            r14 = r13
        L_0x0199:
            r7 = r11
            goto L_0x01e7
        L_0x019b:
            java.io.FileDescriptor r0 = r1.f7210b     // Catch:{ Exception -> 0x0195, all -> 0x0191 }
            int r12 = android.system.OsConstants.SEEK_SET     // Catch:{ Exception -> 0x0195, all -> 0x0191 }
            android.system.Os.lseek(r0, r8, r12)     // Catch:{ Exception -> 0x0195, all -> 0x0191 }
            java.io.FileOutputStream r0 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x0195, all -> 0x0191 }
            java.io.FileDescriptor r12 = r1.f7210b     // Catch:{ Exception -> 0x0195, all -> 0x0191 }
            r0.<init>(r12)     // Catch:{ Exception -> 0x0195, all -> 0x0191 }
            goto L_0x018f
        L_0x01aa:
            java.io.BufferedInputStream r13 = new java.io.BufferedInputStream     // Catch:{ Exception -> 0x01e0, all -> 0x0191 }
            r13.<init>(r11)     // Catch:{ Exception -> 0x01e0, all -> 0x0191 }
            java.io.BufferedOutputStream r14 = new java.io.BufferedOutputStream     // Catch:{ Exception -> 0x01dd, all -> 0x01da }
            r14.<init>(r12)     // Catch:{ Exception -> 0x01dd, all -> 0x01da }
            int r0 = r1.f7211c     // Catch:{ Exception -> 0x01d8 }
            if (r0 != r5) goto L_0x01bf
            r1.x(r13, r14)     // Catch:{ Exception -> 0x01d8 }
            goto L_0x01ca
        L_0x01bc:
            r7 = r13
            goto L_0x0240
        L_0x01bf:
            if (r0 != r4) goto L_0x01c5
            r1.y(r13, r14)     // Catch:{ Exception -> 0x01d8 }
            goto L_0x01ca
        L_0x01c5:
            if (r0 != r3) goto L_0x01ca
            r1.z(r13, r14)     // Catch:{ Exception -> 0x01d8 }
        L_0x01ca:
            com.google.android.gms.internal.measurement.M1.e(r13)
            com.google.android.gms.internal.measurement.M1.e(r14)
            r6.delete()
            r1.f7219l = r7
            return
        L_0x01d6:
            r0 = move-exception
            goto L_0x01bc
        L_0x01d8:
            r0 = move-exception
            goto L_0x0199
        L_0x01da:
            r0 = move-exception
            r14 = r7
            goto L_0x01bc
        L_0x01dd:
            r0 = move-exception
            r14 = r7
            goto L_0x0199
        L_0x01e0:
            r0 = move-exception
            r13 = r7
            goto L_0x0198
        L_0x01e3:
            r0 = move-exception
            r12 = r7
            r13 = r12
            r14 = r13
        L_0x01e7:
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch:{ Exception -> 0x0221 }
            r3.<init>(r6)     // Catch:{ Exception -> 0x0221 }
            java.lang.String r4 = r1.f7209a     // Catch:{ Exception -> 0x01fc, all -> 0x01f9 }
            if (r4 == 0) goto L_0x01ff
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x01fc, all -> 0x01f9 }
            java.lang.String r1 = r1.f7209a     // Catch:{ Exception -> 0x01fc, all -> 0x01f9 }
            r4.<init>(r1)     // Catch:{ Exception -> 0x01fc, all -> 0x01f9 }
        L_0x01f7:
            r12 = r4
            goto L_0x020e
        L_0x01f9:
            r0 = move-exception
            r7 = r3
            goto L_0x0239
        L_0x01fc:
            r0 = move-exception
            r7 = r3
            goto L_0x0222
        L_0x01ff:
            java.io.FileDescriptor r4 = r1.f7210b     // Catch:{ Exception -> 0x01fc, all -> 0x01f9 }
            int r5 = android.system.OsConstants.SEEK_SET     // Catch:{ Exception -> 0x01fc, all -> 0x01f9 }
            android.system.Os.lseek(r4, r8, r5)     // Catch:{ Exception -> 0x01fc, all -> 0x01f9 }
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x01fc, all -> 0x01f9 }
            java.io.FileDescriptor r1 = r1.f7210b     // Catch:{ Exception -> 0x01fc, all -> 0x01f9 }
            r4.<init>(r1)     // Catch:{ Exception -> 0x01fc, all -> 0x01f9 }
            goto L_0x01f7
        L_0x020e:
            com.google.android.gms.internal.measurement.M1.h(r3, r12)     // Catch:{ Exception -> 0x01fc, all -> 0x01f9 }
            com.google.android.gms.internal.measurement.M1.e(r3)     // Catch:{ all -> 0x01d6 }
            com.google.android.gms.internal.measurement.M1.e(r12)     // Catch:{ all -> 0x01d6 }
            java.io.IOException r1 = new java.io.IOException     // Catch:{ all -> 0x01d6 }
            java.lang.String r2 = "Failed to save new file"
            r1.<init>(r2, r0)     // Catch:{ all -> 0x01d6 }
            throw r1     // Catch:{ all -> 0x01d6 }
        L_0x021f:
            r0 = move-exception
            goto L_0x0239
        L_0x0221:
            r0 = move-exception
        L_0x0222:
            r10 = 1
            java.io.IOException r1 = new java.io.IOException     // Catch:{ all -> 0x021f }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x021f }
            r3.<init>(r2)     // Catch:{ all -> 0x021f }
            java.lang.String r2 = r6.getAbsolutePath()     // Catch:{ all -> 0x021f }
            r3.append(r2)     // Catch:{ all -> 0x021f }
            java.lang.String r2 = r3.toString()     // Catch:{ all -> 0x021f }
            r1.<init>(r2, r0)     // Catch:{ all -> 0x021f }
            throw r1     // Catch:{ all -> 0x021f }
        L_0x0239:
            com.google.android.gms.internal.measurement.M1.e(r7)     // Catch:{ all -> 0x01d6 }
            com.google.android.gms.internal.measurement.M1.e(r12)     // Catch:{ all -> 0x01d6 }
            throw r0     // Catch:{ all -> 0x01d6 }
        L_0x0240:
            com.google.android.gms.internal.measurement.M1.e(r7)
            com.google.android.gms.internal.measurement.M1.e(r14)
            if (r10 != 0) goto L_0x024b
            r6.delete()
        L_0x024b:
            throw r0
        L_0x024c:
            r0 = move-exception
        L_0x024d:
            r7 = r10
            goto L_0x0261
        L_0x024f:
            r0 = move-exception
        L_0x0250:
            r7 = r10
            goto L_0x0258
        L_0x0252:
            r0 = move-exception
            r11 = r7
            goto L_0x024d
        L_0x0255:
            r0 = move-exception
            r11 = r7
            goto L_0x0250
        L_0x0258:
            java.io.IOException r1 = new java.io.IOException     // Catch:{ all -> 0x0260 }
            java.lang.String r2 = "Failed to copy original file to temp file"
            r1.<init>(r2, r0)     // Catch:{ all -> 0x0260 }
            throw r1     // Catch:{ all -> 0x0260 }
        L_0x0260:
            r0 = move-exception
        L_0x0261:
            com.google.android.gms.internal.measurement.M1.e(r7)
            com.google.android.gms.internal.measurement.M1.e(r11)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.imagepicker.ExifDataCopier.copyExif(a0.h, a0.h):void");
    }
}
