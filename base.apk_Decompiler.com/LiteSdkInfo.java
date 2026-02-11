package com.google.android.gms.ads.internal.client;

import M1.L0;
import M1.Y;
import android.content.Context;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.C0742Ha;
import com.google.android.gms.internal.ads.C0756Ja;

public class LiteSdkInfo extends Y {
    public LiteSdkInfo(Context context) {
        super("com.google.android.gms.ads.internal.client.ILiteSdkInfo");
    }

    public C0756Ja getAdapterCreator() {
        return new C0742Ha();
    }

    public L0 getLiteSdkVersion() {
        return new L0(ModuleDescriptor.MODULE_VERSION, "24.1.0", 250930000);
    }
}
