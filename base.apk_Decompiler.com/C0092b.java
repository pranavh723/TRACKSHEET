package C;

import D.c;
import android.app.Activity;
import android.os.Build;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.HashSet;
import n.C2477s;

/* renamed from: C.b  reason: case insensitive filesystem */
public abstract class C0092b extends c {
    public static void d(Activity activity, String[] strArr, int i6) {
        String[] strArr2;
        HashSet hashSet = new HashSet();
        int i7 = 0;
        while (i7 < strArr.length) {
            if (!TextUtils.isEmpty(strArr[i7])) {
                if (Build.VERSION.SDK_INT < 33 && TextUtils.equals(strArr[i7], "android.permission.POST_NOTIFICATIONS")) {
                    hashSet.add(Integer.valueOf(i7));
                }
                i7++;
            } else {
                throw new IllegalArgumentException(C2477s.h(new StringBuilder("Permission request for permissions "), Arrays.toString(strArr), " must not contain null or empty values"));
            }
        }
        int size = hashSet.size();
        if (size > 0) {
            strArr2 = new String[(strArr.length - size)];
        } else {
            strArr2 = strArr;
        }
        if (size > 0) {
            if (size != strArr.length) {
                int i8 = 0;
                for (int i9 = 0; i9 < strArr.length; i9++) {
                    if (!hashSet.contains(Integer.valueOf(i9))) {
                        strArr2[i8] = strArr[i9];
                        i8++;
                    }
                }
            } else {
                return;
            }
        }
        if (activity instanceof C0091a) {
            ((C0091a) activity).validateRequestPermissionsRequestCode(i6);
        }
        activity.requestPermissions(strArr, i6);
    }
}
