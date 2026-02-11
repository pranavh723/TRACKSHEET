package androidx.core.graphics.drawable;

import a.C0491a;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import io.flutter.embedding.engine.renderer.FlutterRenderer;

public class IconCompat extends CustomVersionedParcelable {

    /* renamed from: k  reason: collision with root package name */
    public static final PorterDuff.Mode f7571k = PorterDuff.Mode.SRC_IN;

    /* renamed from: a  reason: collision with root package name */
    public int f7572a;

    /* renamed from: b  reason: collision with root package name */
    public Object f7573b;

    /* renamed from: c  reason: collision with root package name */
    public byte[] f7574c;

    /* renamed from: d  reason: collision with root package name */
    public Parcelable f7575d;

    /* renamed from: e  reason: collision with root package name */
    public int f7576e;

    /* renamed from: f  reason: collision with root package name */
    public int f7577f;

    /* renamed from: g  reason: collision with root package name */
    public ColorStateList f7578g;

    /* renamed from: h  reason: collision with root package name */
    public PorterDuff.Mode f7579h;

    /* renamed from: i  reason: collision with root package name */
    public String f7580i;
    public String j;

    public IconCompat() {
        this.f7572a = -1;
        this.f7574c = null;
        this.f7575d = null;
        this.f7576e = 0;
        this.f7577f = 0;
        this.f7578g = null;
        this.f7579h = f7571k;
        this.f7580i = null;
    }

    public static IconCompat a(Bundle bundle) {
        int i6 = bundle.getInt("type");
        IconCompat iconCompat = new IconCompat(i6);
        iconCompat.f7576e = bundle.getInt("int1");
        iconCompat.f7577f = bundle.getInt("int2");
        iconCompat.j = bundle.getString("string1");
        if (bundle.containsKey("tint_list")) {
            iconCompat.f7578g = (ColorStateList) bundle.getParcelable("tint_list");
        }
        if (bundle.containsKey("tint_mode")) {
            iconCompat.f7579h = PorterDuff.Mode.valueOf(bundle.getString("tint_mode"));
        }
        switch (i6) {
            case FlutterRenderer.ViewportMetrics.unsetValue /*-1*/:
            case 1:
            case 5:
                iconCompat.f7573b = bundle.getParcelable("obj");
                return iconCompat;
            case 2:
            case 4:
            case 6:
                iconCompat.f7573b = bundle.getString("obj");
                return iconCompat;
            case 3:
                iconCompat.f7573b = bundle.getByteArray("obj");
                return iconCompat;
            default:
                Log.w("IconCompat", "Unknown type " + i6);
                return null;
        }
    }

    public static IconCompat b(Icon icon) {
        icon.getClass();
        int r6 = C0491a.r(icon);
        if (r6 == 2) {
            return e((Resources) null, C0491a.q(icon), C0491a.p(icon));
        }
        if (r6 == 4) {
            Uri s6 = C0491a.s(icon);
            s6.getClass();
            String uri = s6.toString();
            uri.getClass();
            IconCompat iconCompat = new IconCompat(4);
            iconCompat.f7573b = uri;
            return iconCompat;
        } else if (r6 != 6) {
            IconCompat iconCompat2 = new IconCompat(-1);
            iconCompat2.f7573b = icon;
            return iconCompat2;
        } else {
            Uri s7 = C0491a.s(icon);
            s7.getClass();
            String uri2 = s7.toString();
            uri2.getClass();
            IconCompat iconCompat3 = new IconCompat(6);
            iconCompat3.f7573b = uri2;
            return iconCompat3;
        }
    }

    public static Bitmap c(Bitmap bitmap, boolean z3) {
        int min = (int) (((float) Math.min(bitmap.getWidth(), bitmap.getHeight())) * 0.6666667f);
        Bitmap createBitmap = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(3);
        float f6 = (float) min;
        float f7 = 0.5f * f6;
        float f8 = 0.9166667f * f7;
        if (z3) {
            float f9 = 0.010416667f * f6;
            paint.setColor(0);
            paint.setShadowLayer(f9, 0.0f, f6 * 0.020833334f, 1023410176);
            canvas.drawCircle(f7, f7, f8, paint);
            paint.setShadowLayer(f9, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f7, f7, f8, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(-16777216);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate(((float) (-(bitmap.getWidth() - min))) / 2.0f, ((float) (-(bitmap.getHeight() - min))) / 2.0f);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f7, f7, f8, paint);
        canvas.setBitmap((Bitmap) null);
        return createBitmap;
    }

    public static IconCompat d(Bitmap bitmap) {
        bitmap.getClass();
        IconCompat iconCompat = new IconCompat(1);
        iconCompat.f7573b = bitmap;
        return iconCompat;
    }

    public static IconCompat e(Resources resources, String str, int i6) {
        str.getClass();
        if (i6 != 0) {
            IconCompat iconCompat = new IconCompat(2);
            iconCompat.f7576e = i6;
            if (resources != null) {
                try {
                    iconCompat.f7573b = resources.getResourceName(i6);
                } catch (Resources.NotFoundException unused) {
                    throw new IllegalArgumentException("Icon resource cannot be found");
                }
            } else {
                iconCompat.f7573b = str;
            }
            iconCompat.j = str;
            return iconCompat;
        }
        throw new IllegalArgumentException("Drawable resource ID must not be 0");
    }

    public final int f() {
        int i6 = this.f7572a;
        if (i6 == -1) {
            return C0491a.p(this.f7573b);
        }
        if (i6 == 2) {
            return this.f7576e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    public final Uri g() {
        int i6 = this.f7572a;
        if (i6 == -1) {
            return C0491a.s(this.f7573b);
        }
        if (i6 == 4 || i6 == 6) {
            return Uri.parse((String) this.f7573b);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x007d  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0097  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.drawable.Icon h(android.content.Context r8) {
        /*
            r7 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            int r1 = r7.f7572a
            r2 = 0
            r3 = 26
            switch(r1) {
                case -1: goto L_0x0154;
                case 0: goto L_0x000a;
                case 1: goto L_0x013b;
                case 2: goto L_0x00f6;
                case 3: goto L_0x00e9;
                case 4: goto L_0x00e0;
                case 5: goto L_0x00c7;
                case 6: goto L_0x0012;
                default: goto L_0x000a;
            }
        L_0x000a:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Unknown type"
            r8.<init>(r0)
            throw r8
        L_0x0012:
            r1 = 30
            if (r0 < r1) goto L_0x0020
            android.net.Uri r8 = r7.g()
            android.graphics.drawable.Icon r8 = H.a.a(r8)
            goto L_0x0143
        L_0x0020:
            if (r8 == 0) goto L_0x00af
            android.net.Uri r1 = r7.g()
            java.lang.String r4 = r1.getScheme()
            java.lang.String r5 = "content"
            boolean r5 = r5.equals(r4)
            java.lang.String r6 = "IconCompat"
            if (r5 != 0) goto L_0x005f
            java.lang.String r5 = "file"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L_0x003d
            goto L_0x005f
        L_0x003d:
            java.io.FileInputStream r8 = new java.io.FileInputStream     // Catch:{ FileNotFoundException -> 0x004c }
            java.io.File r4 = new java.io.File     // Catch:{ FileNotFoundException -> 0x004c }
            java.lang.Object r5 = r7.f7573b     // Catch:{ FileNotFoundException -> 0x004c }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ FileNotFoundException -> 0x004c }
            r4.<init>(r5)     // Catch:{ FileNotFoundException -> 0x004c }
            r8.<init>(r4)     // Catch:{ FileNotFoundException -> 0x004c }
            goto L_0x007b
        L_0x004c:
            r8 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Unable to load image from path: "
            r4.<init>(r5)
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            android.util.Log.w(r6, r1, r8)
            goto L_0x007a
        L_0x005f:
            android.content.ContentResolver r8 = r8.getContentResolver()     // Catch:{ Exception -> 0x0068 }
            java.io.InputStream r8 = r8.openInputStream(r1)     // Catch:{ Exception -> 0x0068 }
            goto L_0x007b
        L_0x0068:
            r8 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Unable to load image from URI: "
            r4.<init>(r5)
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            android.util.Log.w(r6, r1, r8)
        L_0x007a:
            r8 = 0
        L_0x007b:
            if (r8 == 0) goto L_0x0097
            if (r0 < r3) goto L_0x0089
            android.graphics.Bitmap r8 = android.graphics.BitmapFactory.decodeStream(r8)
            android.graphics.drawable.Icon r8 = C.J.b(r8)
            goto L_0x0143
        L_0x0089:
            android.graphics.Bitmap r8 = android.graphics.BitmapFactory.decodeStream(r8)
            android.graphics.Bitmap r8 = c(r8, r2)
            android.graphics.drawable.Icon r8 = android.graphics.drawable.Icon.createWithBitmap(r8)
            goto L_0x0143
        L_0x0097:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Cannot load adaptive icon from uri: "
            r0.<init>(r1)
            android.net.Uri r1 = r7.g()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r8.<init>(r0)
            throw r8
        L_0x00af:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Context is required to resolve the file uri of the icon: "
            r0.<init>(r1)
            android.net.Uri r1 = r7.g()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r8.<init>(r0)
            throw r8
        L_0x00c7:
            if (r0 < r3) goto L_0x00d3
            java.lang.Object r8 = r7.f7573b
            android.graphics.Bitmap r8 = (android.graphics.Bitmap) r8
            android.graphics.drawable.Icon r8 = C.J.b(r8)
            goto L_0x0143
        L_0x00d3:
            java.lang.Object r8 = r7.f7573b
            android.graphics.Bitmap r8 = (android.graphics.Bitmap) r8
            android.graphics.Bitmap r8 = c(r8, r2)
            android.graphics.drawable.Icon r8 = android.graphics.drawable.Icon.createWithBitmap(r8)
            goto L_0x0143
        L_0x00e0:
            java.lang.Object r8 = r7.f7573b
            java.lang.String r8 = (java.lang.String) r8
            android.graphics.drawable.Icon r8 = android.graphics.drawable.Icon.createWithContentUri(r8)
            goto L_0x0143
        L_0x00e9:
            java.lang.Object r8 = r7.f7573b
            byte[] r8 = (byte[]) r8
            int r0 = r7.f7576e
            int r1 = r7.f7577f
            android.graphics.drawable.Icon r8 = android.graphics.drawable.Icon.createWithData(r8, r0, r1)
            goto L_0x0143
        L_0x00f6:
            int r8 = r7.f7572a
            r0 = -1
            if (r8 != r0) goto L_0x0102
            java.lang.Object r8 = r7.f7573b
            java.lang.String r8 = a.C0491a.q(r8)
            goto L_0x0120
        L_0x0102:
            r1 = 2
            if (r8 != r1) goto L_0x0127
            java.lang.String r8 = r7.j
            if (r8 == 0) goto L_0x0113
            boolean r8 = android.text.TextUtils.isEmpty(r8)
            if (r8 == 0) goto L_0x0110
            goto L_0x0113
        L_0x0110:
            java.lang.String r8 = r7.j
            goto L_0x0120
        L_0x0113:
            java.lang.Object r8 = r7.f7573b
            java.lang.String r8 = (java.lang.String) r8
            java.lang.String r1 = ":"
            java.lang.String[] r8 = r8.split(r1, r0)
            r0 = 0
            r8 = r8[r0]
        L_0x0120:
            int r0 = r7.f7576e
            android.graphics.drawable.Icon r8 = android.graphics.drawable.Icon.createWithResource(r8, r0)
            goto L_0x0143
        L_0x0127:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "called getResPackage() on "
            r0.<init>(r1)
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            r8.<init>(r0)
            throw r8
        L_0x013b:
            java.lang.Object r8 = r7.f7573b
            android.graphics.Bitmap r8 = (android.graphics.Bitmap) r8
            android.graphics.drawable.Icon r8 = android.graphics.drawable.Icon.createWithBitmap(r8)
        L_0x0143:
            android.content.res.ColorStateList r0 = r7.f7578g
            if (r0 == 0) goto L_0x014a
            r8.setTintList(r0)
        L_0x014a:
            android.graphics.PorterDuff$Mode r0 = r7.f7579h
            android.graphics.PorterDuff$Mode r1 = f7571k
            if (r0 == r1) goto L_0x0153
            r8.setTintMode(r0)
        L_0x0153:
            return r8
        L_0x0154:
            java.lang.Object r8 = r7.f7573b
            android.graphics.drawable.Icon r8 = (android.graphics.drawable.Icon) r8
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.drawable.IconCompat.h(android.content.Context):android.graphics.drawable.Icon");
    }

    public final String toString() {
        String str;
        if (this.f7572a == -1) {
            return String.valueOf(this.f7573b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        switch (this.f7572a) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case 3:
                str = "DATA";
                break;
            case 4:
                str = "URI";
                break;
            case 5:
                str = "BITMAP_MASKABLE";
                break;
            case 6:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb.append(str);
        switch (this.f7572a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f7573b).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.f7573b).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.j);
                sb.append(" id=");
                sb.append(String.format("0x%08x", new Object[]{Integer.valueOf(f())}));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f7576e);
                if (this.f7577f != 0) {
                    sb.append(" off=");
                    sb.append(this.f7577f);
                    break;
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.f7573b);
                break;
        }
        if (this.f7578g != null) {
            sb.append(" tint=");
            sb.append(this.f7578g);
        }
        if (this.f7579h != f7571k) {
            sb.append(" mode=");
            sb.append(this.f7579h);
        }
        sb.append(")");
        return sb.toString();
    }

    public IconCompat(int i6) {
        this.f7574c = null;
        this.f7575d = null;
        this.f7576e = 0;
        this.f7577f = 0;
        this.f7578g = null;
        this.f7579h = f7571k;
        this.f7580i = null;
        this.f7572a = i6;
    }
}
