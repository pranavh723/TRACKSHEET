package io.flutter.embedding.engine.plugins.service;

import android.app.Service;
import androidx.lifecycle.C0608p;

public interface ServiceControlSurface {
    void attachToService(Service service, C0608p pVar, boolean z3);

    void detachFromService();

    void onMoveToBackground();

    void onMoveToForeground();
}
