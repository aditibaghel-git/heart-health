package ai.personalimageclassifier;

import android.os.Build;
import com.google.appinventor.components.runtime.Form;
import com.google.appinventor.components.runtime.PermissionResultHandler;

class SDK26Helper {
    SDK26Helper() {
    }

    static boolean shouldAskForPermission(Form form) {
        return form.getApplicationInfo().targetSdkVersion >= 23 && Build.VERSION.SDK_INT >= 23;
    }

    static void askForPermission(final PersonalImageClassifier personalImageClassifier, final Runnable next) {
        personalImageClassifier.getForm().askPermission("android.permission.CAMERA", new PermissionResultHandler() {
            public void HandlePermissionResponse(String permission, boolean granted) {
                if (granted) {
                    next.run();
                } else {
                    personalImageClassifier.getForm().PermissionDenied(personalImageClassifier, "WebViewer", permission);
                }
            }
        });
    }
}
