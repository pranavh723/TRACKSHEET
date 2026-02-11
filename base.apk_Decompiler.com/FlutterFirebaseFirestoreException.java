package io.flutter.plugins.firebase.firestore;

public class FlutterFirebaseFirestoreException extends Exception {
    private static final String ERROR_ABORTED = "The operation was aborted, typically due to a concurrency issue like transaction aborts, etc.";
    private static final String ERROR_ALREADY_EXISTS = "Some document that we attempted to create already exists.";
    private static final String ERROR_CANCELLED = "The operation was cancelled (typically by the caller).";
    private static final String ERROR_DATA_LOSS = "Unrecoverable data loss or corruption.";
    private static final String ERROR_DEADLINE_EXCEEDED = "Deadline expired before operation could complete. For operations that change the state of the system, this error may be returned even if the operation has completed successfully. For example, a successful response from a server could have been delayed long enough for the deadline to expire.";
    private static final String ERROR_FAILED_PRECONDITION = "Operation was rejected because the system is not in a state required for the operation's execution. If performing a query, ensure it has been indexed via the Firebase console.";
    private static final String ERROR_INTERNAL = "Internal errors. Means some invariants expected by underlying system has been broken. If you see one of these errors, something is very broken.";
    private static final String ERROR_INVALID_ARGUMENT = "Client specified an invalid argument. Note that this differs from failed-precondition. invalid-argument indicates arguments that are problematic regardless of the state of the system (e.g., an invalid field name).";
    private static final String ERROR_NOT_FOUND = "Some requested document was not found.";
    private static final String ERROR_OUT_OF_RANGE = "Operation was attempted past the valid range.";
    private static final String ERROR_PERMISSION_DENIED = "The caller does not have permission to execute the specified operation.";
    private static final String ERROR_RESOURCE_EXHAUSTED = "Some resource has been exhausted, perhaps a per-user quota, or perhaps the entire file system is out of space.";
    private static final String ERROR_UNAUTHENTICATED = "The request does not have valid authentication credentials for the operation.";
    private static final String ERROR_UNAVAILABLE = "The service is currently unavailable. This is a most likely a transient condition and may be corrected by retrying with a backoff.";
    private static final String ERROR_UNIMPLEMENTED = "Operation is not implemented or not supported/enabled.";
    private static final String ERROR_UNKNOWN = "Operation is not implemented or not supported/enabled.";
    private final String code;
    private final String message;

    /* renamed from: io.flutter.plugins.firebase.firestore.FlutterFirebaseFirestoreException$1  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$firebase$firestore$FirebaseFirestoreException$Code;

        /* JADX WARNING: Can't wrap try/catch for region: R(36:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|(2:21|22)|23|(2:25|26)|27|29|30|31|32|33|35|36|(2:37|38)|39|41|42|43|45|46|47|48|49|50|51|52|54) */
        /* JADX WARNING: Can't wrap try/catch for region: R(39:0|(2:1|2)|3|(2:5|6)|7|9|10|11|(2:13|14)|15|(2:17|18)|19|(2:21|22)|23|25|26|27|29|30|31|32|33|35|36|37|38|39|41|42|43|45|46|47|48|49|50|51|52|54) */
        /* JADX WARNING: Can't wrap try/catch for region: R(41:0|(2:1|2)|3|5|6|7|9|10|11|(2:13|14)|15|(2:17|18)|19|21|22|23|25|26|27|29|30|31|32|33|35|36|37|38|39|41|42|43|45|46|47|48|49|50|51|52|54) */
        /* JADX WARNING: Can't wrap try/catch for region: R(43:0|1|2|3|5|6|7|9|10|11|(2:13|14)|15|17|18|19|21|22|23|25|26|27|29|30|31|32|33|35|36|37|38|39|41|42|43|45|46|47|48|49|50|51|52|54) */
        /* JADX WARNING: Code restructure failed: missing block: B:55:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x0048 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:37:0x0056 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:47:0x006c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:49:0x0074 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:51:0x007a */
        static {
            /*
                N3.I[] r0 = N3.I.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$com$google$firebase$firestore$FirebaseFirestoreException$Code = r0
                r1 = 1
                r2 = 10
                N3.I r3 = N3.I.OK     // Catch:{ NoSuchFieldError -> 0x0010 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                r0 = 2
                r3 = 6
                int[] r4 = $SwitchMap$com$google$firebase$firestore$FirebaseFirestoreException$Code     // Catch:{ NoSuchFieldError -> 0x0018 }
                N3.I r5 = N3.I.OK     // Catch:{ NoSuchFieldError -> 0x0018 }
                r4[r3] = r0     // Catch:{ NoSuchFieldError -> 0x0018 }
            L_0x0018:
                r4 = 3
                int[] r5 = $SwitchMap$com$google$firebase$firestore$FirebaseFirestoreException$Code     // Catch:{ NoSuchFieldError -> 0x001f }
                N3.I r6 = N3.I.OK     // Catch:{ NoSuchFieldError -> 0x001f }
                r5[r1] = r4     // Catch:{ NoSuchFieldError -> 0x001f }
            L_0x001f:
                r1 = 4
                r5 = 15
                int[] r6 = $SwitchMap$com$google$firebase$firestore$FirebaseFirestoreException$Code     // Catch:{ NoSuchFieldError -> 0x0028 }
                N3.I r7 = N3.I.OK     // Catch:{ NoSuchFieldError -> 0x0028 }
                r6[r5] = r1     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                r6 = 5
                int[] r7 = $SwitchMap$com$google$firebase$firestore$FirebaseFirestoreException$Code     // Catch:{ NoSuchFieldError -> 0x002f }
                N3.I r8 = N3.I.OK     // Catch:{ NoSuchFieldError -> 0x002f }
                r7[r1] = r6     // Catch:{ NoSuchFieldError -> 0x002f }
            L_0x002f:
                r1 = 9
                int[] r7 = $SwitchMap$com$google$firebase$firestore$FirebaseFirestoreException$Code     // Catch:{ NoSuchFieldError -> 0x0037 }
                N3.I r8 = N3.I.OK     // Catch:{ NoSuchFieldError -> 0x0037 }
                r7[r1] = r3     // Catch:{ NoSuchFieldError -> 0x0037 }
            L_0x0037:
                r3 = 7
                r7 = 13
                int[] r8 = $SwitchMap$com$google$firebase$firestore$FirebaseFirestoreException$Code     // Catch:{ NoSuchFieldError -> 0x0040 }
                N3.I r9 = N3.I.OK     // Catch:{ NoSuchFieldError -> 0x0040 }
                r8[r7] = r3     // Catch:{ NoSuchFieldError -> 0x0040 }
            L_0x0040:
                r8 = 8
                int[] r9 = $SwitchMap$com$google$firebase$firestore$FirebaseFirestoreException$Code     // Catch:{ NoSuchFieldError -> 0x0048 }
                N3.I r10 = N3.I.OK     // Catch:{ NoSuchFieldError -> 0x0048 }
                r9[r4] = r8     // Catch:{ NoSuchFieldError -> 0x0048 }
            L_0x0048:
                int[] r4 = $SwitchMap$com$google$firebase$firestore$FirebaseFirestoreException$Code     // Catch:{ NoSuchFieldError -> 0x004e }
                N3.I r9 = N3.I.OK     // Catch:{ NoSuchFieldError -> 0x004e }
                r4[r6] = r1     // Catch:{ NoSuchFieldError -> 0x004e }
            L_0x004e:
                r1 = 11
                int[] r4 = $SwitchMap$com$google$firebase$firestore$FirebaseFirestoreException$Code     // Catch:{ NoSuchFieldError -> 0x0056 }
                N3.I r6 = N3.I.OK     // Catch:{ NoSuchFieldError -> 0x0056 }
                r4[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0056 }
            L_0x0056:
                int[] r2 = $SwitchMap$com$google$firebase$firestore$FirebaseFirestoreException$Code     // Catch:{ NoSuchFieldError -> 0x005c }
                N3.I r4 = N3.I.OK     // Catch:{ NoSuchFieldError -> 0x005c }
                r2[r3] = r1     // Catch:{ NoSuchFieldError -> 0x005c }
            L_0x005c:
                r1 = 12
                int[] r2 = $SwitchMap$com$google$firebase$firestore$FirebaseFirestoreException$Code     // Catch:{ NoSuchFieldError -> 0x0064 }
                N3.I r3 = N3.I.OK     // Catch:{ NoSuchFieldError -> 0x0064 }
                r2[r8] = r1     // Catch:{ NoSuchFieldError -> 0x0064 }
            L_0x0064:
                r2 = 16
                int[] r3 = $SwitchMap$com$google$firebase$firestore$FirebaseFirestoreException$Code     // Catch:{ NoSuchFieldError -> 0x006c }
                N3.I r4 = N3.I.OK     // Catch:{ NoSuchFieldError -> 0x006c }
                r3[r2] = r7     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r3 = $SwitchMap$com$google$firebase$firestore$FirebaseFirestoreException$Code     // Catch:{ NoSuchFieldError -> 0x0074 }
                N3.I r4 = N3.I.OK     // Catch:{ NoSuchFieldError -> 0x0074 }
                r4 = 14
                r3[r4] = r4     // Catch:{ NoSuchFieldError -> 0x0074 }
            L_0x0074:
                int[] r3 = $SwitchMap$com$google$firebase$firestore$FirebaseFirestoreException$Code     // Catch:{ NoSuchFieldError -> 0x007a }
                N3.I r4 = N3.I.OK     // Catch:{ NoSuchFieldError -> 0x007a }
                r3[r1] = r5     // Catch:{ NoSuchFieldError -> 0x007a }
            L_0x007a:
                int[] r1 = $SwitchMap$com$google$firebase$firestore$FirebaseFirestoreException$Code     // Catch:{ NoSuchFieldError -> 0x0080 }
                N3.I r3 = N3.I.OK     // Catch:{ NoSuchFieldError -> 0x0080 }
                r1[r0] = r2     // Catch:{ NoSuchFieldError -> 0x0080 }
            L_0x0080:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.firebase.firestore.FlutterFirebaseFirestoreException.AnonymousClass1.<clinit>():void");
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x0166, code lost:
        r13 = "Operation is not implemented or not supported/enabled.";
     */
    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public FlutterFirebaseFirestoreException(N3.J r39, java.lang.Throwable r40) {
        /*
            r38 = this;
            r0 = r38
            r1 = r39
            r2 = r40
            java.lang.String r3 = "Unrecoverable data loss or corruption."
            java.lang.String r4 = "data-loss"
            java.lang.String r5 = "Client specified an invalid argument. Note that this differs from failed-precondition. invalid-argument indicates arguments that are problematic regardless of the state of the system (e.g., an invalid field name)."
            java.lang.String r6 = "invalid-argument"
            java.lang.String r7 = "The caller does not have permission to execute the specified operation."
            java.lang.String r8 = "permission-denied"
            java.lang.String r9 = "The operation was cancelled (typically by the caller)."
            java.lang.String r10 = "cancelled"
            java.lang.String r11 = "Some resource has been exhausted, perhaps a per-user quota, or perhaps the entire file system is out of space."
            java.lang.String r12 = "resource-exhausted"
            if (r1 == 0) goto L_0x0021
            java.lang.String r15 = r1.getMessage()
            goto L_0x0023
        L_0x0021:
            java.lang.String r15 = ""
        L_0x0023:
            r0.<init>(r15, r2)
            java.lang.String r15 = "The request does not have valid authentication credentials for the operation."
            java.lang.String r16 = "unauthenticated"
            java.lang.String r17 = "The operation was aborted, typically due to a concurrency issue like transaction aborts, etc."
            java.lang.String r18 = "aborted"
            java.lang.String r19 = "Deadline expired before operation could complete. For operations that change the state of the system, this error may be returned even if the operation has completed successfully. For example, a successful response from a server could have been delayed long enough for the deadline to expire."
            java.lang.String r20 = "deadline-exceeded"
            java.lang.String r21 = "Operation was attempted past the valid range."
            java.lang.String r22 = "out-of-range"
            java.lang.String r23 = "Operation was rejected because the system is not in a state required for the operation's execution. If performing a query, ensure it has been indexed via the Firebase console."
            java.lang.String r24 = "failed-precondition"
            java.lang.String r25 = "Some requested document was not found."
            java.lang.String r26 = "not-found"
            java.lang.String r27 = "Internal errors. Means some invariants expected by underlying system has been broken. If you see one of these errors, something is very broken."
            java.lang.String r28 = "internal"
            java.lang.String r29 = "The service is currently unavailable. This is a most likely a transient condition and may be corrected by retrying with a backoff."
            java.lang.String r30 = "unavailable"
            java.lang.String r31 = "Some document that we attempted to create already exists."
            java.lang.String r32 = "already-exists"
            java.lang.String r33 = "unimplemented"
            java.lang.String r34 = "unknown"
            java.lang.String r35 = "Operation is not implemented or not supported/enabled."
            if (r2 == 0) goto L_0x01b4
            java.lang.String r36 = r2.getMessage()
            if (r36 == 0) goto L_0x01b4
            java.lang.String r13 = r2.getMessage()
            java.lang.String r14 = ":"
            boolean r13 = r13.contains(r14)
            if (r13 == 0) goto L_0x01b4
            java.lang.String r2 = r2.getMessage()
            java.lang.String r13 = "([A-Z_]{3,25}):\\s(.*)"
            java.util.regex.Pattern r13 = java.util.regex.Pattern.compile(r13)
            java.util.regex.Matcher r2 = r13.matcher(r2)
            boolean r13 = r2.find()
            if (r13 == 0) goto L_0x01b4
            r13 = 1
            java.lang.String r14 = r2.group(r13)
            java.lang.String r14 = r14.trim()
            r13 = 2
            java.lang.String r2 = r2.group(r13)
            java.lang.String r2 = r2.trim()
            r14.getClass()
            r36 = -1
            int r37 = r14.hashCode()
            switch(r37) {
                case -1842427240: goto L_0x0154;
                case -1711692763: goto L_0x0148;
                case -1416305653: goto L_0x013c;
                case -1031784143: goto L_0x0130;
                case -1025686472: goto L_0x0124;
                case -849706474: goto L_0x0118;
                case -476794961: goto L_0x010d;
                case -376214182: goto L_0x0102;
                case 433141802: goto L_0x00f5;
                case 695165606: goto L_0x00e8;
                case 979228314: goto L_0x00db;
                case 1023286998: goto L_0x00ce;
                case 1353037501: goto L_0x00c1;
                case 1487498288: goto L_0x00b4;
                case 1661336131: goto L_0x00a7;
                case 1854913705: goto L_0x009a;
                default: goto L_0x0096;
            }
        L_0x0096:
            r13 = r36
            goto L_0x015f
        L_0x009a:
            java.lang.String r13 = "UNIMPLEMENTED"
            boolean r13 = r14.equals(r13)
            if (r13 != 0) goto L_0x00a3
            goto L_0x0096
        L_0x00a3:
            r13 = 15
            goto L_0x015f
        L_0x00a7:
            java.lang.String r13 = "ALREADY_EXISTS"
            boolean r13 = r14.equals(r13)
            if (r13 != 0) goto L_0x00b0
            goto L_0x0096
        L_0x00b0:
            r13 = 14
            goto L_0x015f
        L_0x00b4:
            java.lang.String r13 = "UNAVAILABLE"
            boolean r13 = r14.equals(r13)
            if (r13 != 0) goto L_0x00bd
            goto L_0x0096
        L_0x00bd:
            r13 = 13
            goto L_0x015f
        L_0x00c1:
            java.lang.String r13 = "INTERNAL"
            boolean r13 = r14.equals(r13)
            if (r13 != 0) goto L_0x00ca
            goto L_0x0096
        L_0x00ca:
            r13 = 12
            goto L_0x015f
        L_0x00ce:
            java.lang.String r13 = "NOT_FOUND"
            boolean r13 = r14.equals(r13)
            if (r13 != 0) goto L_0x00d7
            goto L_0x0096
        L_0x00d7:
            r13 = 11
            goto L_0x015f
        L_0x00db:
            java.lang.String r13 = "FAILED_PRECONDITION"
            boolean r13 = r14.equals(r13)
            if (r13 != 0) goto L_0x00e4
            goto L_0x0096
        L_0x00e4:
            r13 = 10
            goto L_0x015f
        L_0x00e8:
            java.lang.String r13 = "OUT_OF_RANGE"
            boolean r13 = r14.equals(r13)
            if (r13 != 0) goto L_0x00f1
            goto L_0x0096
        L_0x00f1:
            r13 = 9
            goto L_0x015f
        L_0x00f5:
            java.lang.String r13 = "UNKNOWN"
            boolean r13 = r14.equals(r13)
            if (r13 != 0) goto L_0x00fe
            goto L_0x0096
        L_0x00fe:
            r13 = 8
            goto L_0x015f
        L_0x0102:
            java.lang.String r13 = "DEADLINE_EXCEEDED"
            boolean r13 = r14.equals(r13)
            if (r13 != 0) goto L_0x010b
            goto L_0x0096
        L_0x010b:
            r13 = 7
            goto L_0x015f
        L_0x010d:
            java.lang.String r13 = "ABORTED"
            boolean r13 = r14.equals(r13)
            if (r13 != 0) goto L_0x0116
            goto L_0x0096
        L_0x0116:
            r13 = 6
            goto L_0x015f
        L_0x0118:
            java.lang.String r13 = "UNAUTHENTICATED"
            boolean r13 = r14.equals(r13)
            if (r13 != 0) goto L_0x0122
            goto L_0x0096
        L_0x0122:
            r13 = 5
            goto L_0x015f
        L_0x0124:
            java.lang.String r13 = "RESOURCE_EXHAUSTED"
            boolean r13 = r14.equals(r13)
            if (r13 != 0) goto L_0x012e
            goto L_0x0096
        L_0x012e:
            r13 = 4
            goto L_0x015f
        L_0x0130:
            java.lang.String r13 = "CANCELLED"
            boolean r13 = r14.equals(r13)
            if (r13 != 0) goto L_0x013a
            goto L_0x0096
        L_0x013a:
            r13 = 3
            goto L_0x015f
        L_0x013c:
            java.lang.String r13 = "PERMISSION_DENIED"
            boolean r13 = r14.equals(r13)
            if (r13 != 0) goto L_0x0146
            goto L_0x0096
        L_0x0146:
            r13 = 2
            goto L_0x015f
        L_0x0148:
            java.lang.String r13 = "INVALID_ARGUMENT"
            boolean r13 = r14.equals(r13)
            if (r13 != 0) goto L_0x0152
            goto L_0x0096
        L_0x0152:
            r13 = 1
            goto L_0x015f
        L_0x0154:
            java.lang.String r13 = "DATA_LOSS"
            boolean r13 = r14.equals(r13)
            if (r13 != 0) goto L_0x015e
            goto L_0x0096
        L_0x015e:
            r13 = 0
        L_0x015f:
            switch(r13) {
                case 0: goto L_0x01b1;
                case 1: goto L_0x01ae;
                case 2: goto L_0x01ab;
                case 3: goto L_0x01a8;
                case 4: goto L_0x01a5;
                case 5: goto L_0x01a1;
                case 6: goto L_0x019c;
                case 7: goto L_0x0197;
                case 8: goto L_0x0194;
                case 9: goto L_0x018f;
                case 10: goto L_0x0180;
                case 11: goto L_0x017b;
                case 12: goto L_0x0176;
                case 13: goto L_0x0170;
                case 14: goto L_0x016a;
                case 15: goto L_0x0164;
                default: goto L_0x0162;
            }
        L_0x0162:
            goto L_0x01b4
        L_0x0164:
            r2 = r33
        L_0x0166:
            r13 = r35
            goto L_0x01b6
        L_0x016a:
            r13 = r31
            r2 = r32
            goto L_0x01b6
        L_0x0170:
            r13 = r29
            r2 = r30
            goto L_0x01b6
        L_0x0176:
            r13 = r27
            r2 = r28
            goto L_0x01b6
        L_0x017b:
            r13 = r25
            r2 = r26
            goto L_0x01b6
        L_0x0180:
            java.lang.String r13 = "index"
            boolean r13 = r2.contains(r13)
            if (r13 == 0) goto L_0x018c
            r13 = r2
        L_0x0189:
            r2 = r24
            goto L_0x01b6
        L_0x018c:
            r13 = r23
            goto L_0x0189
        L_0x018f:
            r13 = r21
            r2 = r22
            goto L_0x01b6
        L_0x0194:
            r2 = r34
            goto L_0x0166
        L_0x0197:
            r13 = r19
            r2 = r20
            goto L_0x01b6
        L_0x019c:
            r13 = r17
            r2 = r18
            goto L_0x01b6
        L_0x01a1:
            r13 = r15
            r2 = r16
            goto L_0x01b6
        L_0x01a5:
            r13 = r11
            r2 = r12
            goto L_0x01b6
        L_0x01a8:
            r13 = r9
            r2 = r10
            goto L_0x01b6
        L_0x01ab:
            r13 = r7
            r2 = r8
            goto L_0x01b6
        L_0x01ae:
            r13 = r5
            r2 = r6
            goto L_0x01b6
        L_0x01b1:
            r13 = r3
            r2 = r4
            goto L_0x01b6
        L_0x01b4:
            r2 = 0
            r13 = r2
        L_0x01b6:
            if (r2 != 0) goto L_0x0235
            if (r1 == 0) goto L_0x0235
            int[] r2 = io.flutter.plugins.firebase.firestore.FlutterFirebaseFirestoreException.AnonymousClass1.$SwitchMap$com$google$firebase$firestore$FirebaseFirestoreException$Code
            N3.I r13 = r1.f3407r
            int r13 = r13.ordinal()
            r2 = r2[r13]
            switch(r2) {
                case 1: goto L_0x0230;
                case 2: goto L_0x022b;
                case 3: goto L_0x0228;
                case 4: goto L_0x0237;
                case 5: goto L_0x0223;
                case 6: goto L_0x01fb;
                case 7: goto L_0x01f6;
                case 8: goto L_0x01f3;
                case 9: goto L_0x01ee;
                case 10: goto L_0x01e9;
                case 11: goto L_0x01e5;
                case 12: goto L_0x01e1;
                case 13: goto L_0x01dc;
                case 14: goto L_0x01d6;
                case 15: goto L_0x01d0;
                case 16: goto L_0x01cd;
                default: goto L_0x01c7;
            }
        L_0x01c7:
            java.lang.String r3 = "An unknown error occurred"
        L_0x01c9:
            r4 = r34
            goto L_0x0237
        L_0x01cd:
            java.lang.String r3 = "Unknown error or an error from a different error domain."
            goto L_0x01c9
        L_0x01d0:
            r4 = r33
            r3 = r35
            goto L_0x0237
        L_0x01d6:
            r3 = r29
            r4 = r30
            goto L_0x0237
        L_0x01dc:
            r3 = r15
            r4 = r16
            goto L_0x0237
        L_0x01e1:
            r3 = r11
            r4 = r12
            goto L_0x0237
        L_0x01e5:
            r3 = r7
            r4 = r8
            goto L_0x0237
        L_0x01e9:
            r3 = r21
            r4 = r22
            goto L_0x0237
        L_0x01ee:
            r3 = r25
            r4 = r26
            goto L_0x0237
        L_0x01f3:
            r3 = r5
            r4 = r6
            goto L_0x0237
        L_0x01f6:
            r3 = r27
            r4 = r28
            goto L_0x0237
        L_0x01fb:
            java.lang.String r2 = r1.getMessage()
            if (r2 == 0) goto L_0x020d
            java.lang.String r2 = r1.getMessage()
            java.lang.String r3 = "query requires an index"
            boolean r2 = r2.contains(r3)
            if (r2 != 0) goto L_0x0219
        L_0x020d:
            java.lang.String r2 = r1.getMessage()
            java.lang.String r3 = "ensure it has been indexed"
            boolean r2 = r2.contains(r3)
            if (r2 == 0) goto L_0x0220
        L_0x0219:
            java.lang.String r3 = r1.getMessage()
        L_0x021d:
            r4 = r24
            goto L_0x0237
        L_0x0220:
            r3 = r23
            goto L_0x021d
        L_0x0223:
            r3 = r19
            r4 = r20
            goto L_0x0237
        L_0x0228:
            r3 = r9
            r4 = r10
            goto L_0x0237
        L_0x022b:
            r3 = r31
            r4 = r32
            goto L_0x0237
        L_0x0230:
            r3 = r17
            r4 = r18
            goto L_0x0237
        L_0x0235:
            r4 = r2
            r3 = r13
        L_0x0237:
            r0.code = r4
            r0.message = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.firebase.firestore.FlutterFirebaseFirestoreException.<init>(N3.J, java.lang.Throwable):void");
    }

    public String getCode() {
        return this.code;
    }

    public String getMessage() {
        return this.message;
    }
}
