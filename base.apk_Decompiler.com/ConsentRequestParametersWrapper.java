package io.flutter.plugins.googlemobileads.usermessagingplatform;

import H2.i;
import android.content.Context;
import java.util.Objects;

class ConsentRequestParametersWrapper {
    private final ConsentDebugSettingsWrapper debugSettings;
    private final Boolean tfuac;

    public ConsentRequestParametersWrapper(Boolean bool, ConsentDebugSettingsWrapper consentDebugSettingsWrapper) {
        this.tfuac = bool;
        this.debugSettings = consentDebugSettingsWrapper;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConsentRequestParametersWrapper)) {
            return false;
        }
        ConsentRequestParametersWrapper consentRequestParametersWrapper = (ConsentRequestParametersWrapper) obj;
        if (!Objects.equals(this.tfuac, consentRequestParametersWrapper.getTfuac()) || !Objects.equals(this.debugSettings, consentRequestParametersWrapper.getDebugSettings())) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [H2.h, java.lang.Object] */
    public i getAsConsentRequestParameters(Context context) {
        ? obj = new Object();
        Boolean bool = this.tfuac;
        if (bool != null) {
            obj.f2156r = bool.booleanValue();
        }
        ConsentDebugSettingsWrapper consentDebugSettingsWrapper = this.debugSettings;
        if (consentDebugSettingsWrapper != null) {
            obj.f2157s = consentDebugSettingsWrapper.getAsConsentDebugSettings(context);
        }
        return new i(obj);
    }

    public ConsentDebugSettingsWrapper getDebugSettings() {
        return this.debugSettings;
    }

    public Boolean getTfuac() {
        return this.tfuac;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.tfuac, this.debugSettings});
    }
}
