package w2;

import M4.p0;
import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.Base64;
import java.io.ByteArrayOutputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: w2.m  reason: case insensitive filesystem */
public final /* synthetic */ class C2781m implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f22226r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C2770b f22227s;

    public /* synthetic */ C2781m(C2770b bVar, int i6) {
        this.f22226r = i6;
        this.f22227s = bVar;
    }

    public final void run() {
        String str;
        switch (this.f22226r) {
            case 0:
                C2770b bVar = this.f22227s;
                bVar.getClass();
                ((p0) bVar.f22184u).execute(new C2781m(bVar, 1));
                return;
            default:
                JSONObject jSONObject = new JSONObject();
                C2770b bVar2 = this.f22227s;
                Application application = (Application) bVar2.f22181r;
                try {
                    jSONObject.put("app_name", application.getPackageManager().getApplicationLabel(application.getApplicationInfo()).toString());
                    Drawable applicationIcon = application.getPackageManager().getApplicationIcon(application.getApplicationInfo());
                    if (applicationIcon == null) {
                        str = null;
                    } else {
                        Bitmap createBitmap = Bitmap.createBitmap(applicationIcon.getIntrinsicWidth(), applicationIcon.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        applicationIcon.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                        applicationIcon.draw(canvas);
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        createBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                        str = "data:image/png;base64,".concat(String.valueOf(Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2)));
                    }
                    jSONObject.put("app_icon", str);
                    JSONObject jSONObject2 = new JSONObject();
                    C2773e eVar = (C2773e) bVar2.f22188y;
                    for (String str2 : eVar.a().keySet()) {
                        jSONObject2.put(str2, eVar.a().get(str2));
                    }
                    jSONObject.put("stored_infos_map", jSONObject2);
                } catch (JSONException unused) {
                }
                ((C2777i) bVar2.f22187x).f22213g.a("UMP_configureFormWithAppAssets", jSONObject.toString());
                return;
        }
    }
}
