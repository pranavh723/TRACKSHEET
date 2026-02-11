package h;

import W5.b;
import Z4.t;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.ext.SdkExtensions;
import android.provider.MediaStore;
import androidx.fragment.app.M;
import g.C2292k;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import n5.h;

/* renamed from: h.c  reason: case insensitive filesystem */
public final class C2317c extends C2316b {

    /* renamed from: a  reason: collision with root package name */
    public final int f19638a;

    public C2317c(int i6) {
        this.f19638a = i6;
        if (i6 <= 1) {
            throw new IllegalArgumentException("Max items must be higher than 1");
        }
    }

    public final C2315a b(M m6, Object obj) {
        h.e("input", (C2292k) obj);
        return null;
    }

    public final Object c(int i6, Intent intent) {
        if (i6 != -1) {
            intent = null;
        }
        t tVar = t.f7150r;
        if (intent == null) {
            return tVar;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Uri data = intent.getData();
        if (data != null) {
            linkedHashSet.add(data);
        }
        ClipData clipData = intent.getClipData();
        if (clipData == null && linkedHashSet.isEmpty()) {
            return tVar;
        }
        if (clipData != null) {
            int itemCount = clipData.getItemCount();
            for (int i7 = 0; i7 < itemCount; i7++) {
                Uri uri = clipData.getItemAt(i7).getUri();
                if (uri != null) {
                    linkedHashSet.add(uri);
                }
            }
        }
        return new ArrayList(linkedHashSet);
    }

    /* renamed from: d */
    public final Intent a(Context context, C2292k kVar) {
        boolean z3;
        h.e("context", context);
        h.e("input", kVar);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 < 33 && (i6 < 30 || SdkExtensions.getExtensionVersion(30) < 2)) {
            z3 = false;
        } else {
            z3 = true;
        }
        int i7 = this.f19638a;
        if (z3) {
            Intent intent = new Intent("android.provider.action.PICK_IMAGES");
            intent.setType(b.r(kVar.f19517a));
            int min = Math.min(i7, kVar.f19518b);
            if (min <= 1 || min > MediaStore.getPickImagesMaxLimit()) {
                throw new IllegalArgumentException("Max items must be greater than 1 and lesser than or equal to MediaStore.getPickImagesMaxLimit()");
            }
            intent.putExtra("android.provider.extra.PICK_IMAGES_MAX", min);
            kVar.f19519c.getClass();
            intent.putExtra("android.provider.extra.PICK_IMAGES_LAUNCH_TAB", 1);
            intent.putExtra("android.provider.extra.PICK_IMAGES_IN_ORDER", false);
            return intent;
        } else if (b.q(context) != null) {
            ResolveInfo q6 = b.q(context);
            if (q6 != null) {
                ActivityInfo activityInfo = q6.activityInfo;
                Intent intent2 = new Intent("androidx.activity.result.contract.action.PICK_IMAGES");
                intent2.setClassName(activityInfo.applicationInfo.packageName, activityInfo.name);
                intent2.setType(b.r(kVar.f19517a));
                int min2 = Math.min(i7, kVar.f19518b);
                if (min2 > 1) {
                    intent2.putExtra("androidx.activity.result.contract.extra.PICK_IMAGES_MAX", min2);
                    kVar.f19519c.getClass();
                    intent2.putExtra("androidx.activity.result.contract.extra.PICK_IMAGES_LAUNCH_TAB", 1);
                    intent2.putExtra("androidx.activity.result.contract.extra.PICK_IMAGES_IN_ORDER", false);
                    return intent2;
                }
                throw new IllegalArgumentException("Max items must be greater than 1");
            }
            throw new IllegalStateException("Required value was null.");
        } else {
            Intent intent3 = new Intent("android.intent.action.OPEN_DOCUMENT");
            intent3.setType(b.r(kVar.f19517a));
            intent3.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            if (intent3.getType() == null) {
                intent3.setType("*/*");
                intent3.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*"});
            }
            return intent3;
        }
    }
}
