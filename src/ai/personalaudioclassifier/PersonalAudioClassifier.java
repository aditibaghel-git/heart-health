package ai.personalaudioclassifier;

import android.app.Activity;
import android.os.Build;
import android.util.Log;
import android.webkit.JavascriptInterface;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesAssets;
import com.google.appinventor.components.annotations.UsesPermissions;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.runtime.AndroidNonvisibleComponent;
import com.google.appinventor.components.runtime.Component;
import com.google.appinventor.components.runtime.EventDispatcher;
import com.google.appinventor.components.runtime.Form;
import com.google.appinventor.components.runtime.PermissionResultHandler;
import com.google.appinventor.components.runtime.ReplForm;
import com.google.appinventor.components.runtime.WebViewer;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.JsonUtil;
import com.google.appinventor.components.runtime.util.MediaUtil;
import com.google.appinventor.components.runtime.util.NanoHTTPD;
import com.google.appinventor.components.runtime.util.SdkLevel;
import com.google.appinventor.components.runtime.util.YailList;
import gnu.kawa.servlet.HttpRequestContext;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import org.json.JSONArray;
import org.json.JSONException;

@DesignerComponent(category = ComponentCategory.EXTENSION, description = "Component that classifies audio clips using a user trained model from the personal audio classifier", iconName = "images/extension.png", nonVisible = true, version = 20200904)
@SimpleObject(external = true)
@UsesAssets(fileNames = "tfjs-1.5.2.js, recorder1.js, chroma.js, spectrogram.js, personal_audio_classifier.html, personal_audio_classifier1.js, mobilenet_group1-shard1of1, mobilenet_group10-shard1of1, mobilenet_group11-shard1of1, mobilenet_group12-shard1of1, mobilenet_group13-shard1of1, mobilenet_group14-shard1of1, mobilenet_group15-shard1of1, mobilenet_group16-shard1of1, mobilenet_group17-shard1of1, mobilenet_group18-shard1of1, mobilenet_group19-shard1of1, mobilenet_group2-shard1of1, mobilenet_group20-shard1of1, mobilenet_group21-shard1of1, mobilenet_group22-shard1of1, mobilenet_group23-shard1of1, mobilenet_group24-shard1of1, mobilenet_group25-shard1of1, mobilenet_group26-shard1of1, mobilenet_group27-shard1of1, mobilenet_group28-shard1of1, mobilenet_group29-shard1of1, mobilenet_group3-shard1of1, mobilenet_group30-shard1of1, mobilenet_group31-shard1of1, mobilenet_group32-shard1of1, mobilenet_group33-shard1of1, mobilenet_group34-shard1of1, mobilenet_group35-shard1of1, mobilenet_group36-shard1of1, mobilenet_group37-shard1of1, mobilenet_group38-shard1of1, mobilenet_group39-shard1of1, mobilenet_group4-shard1of1, mobilenet_group40-shard1of1, mobilenet_group41-shard1of1, mobilenet_group42-shard1of1, mobilenet_group43-shard1of1, mobilenet_group44-shard1of1, mobilenet_group45-shard1of1, mobilenet_group46-shard1of1, mobilenet_group47-shard1of1, mobilenet_group48-shard1of1, mobilenet_group49-shard1of1, mobilenet_group5-shard1of1, mobilenet_group50-shard1of1, mobilenet_group51-shard1of1, mobilenet_group52-shard1of1, mobilenet_group53-shard1of1, mobilenet_group54-shard1of1, mobilenet_group55-shard1of1, mobilenet_group6-shard1of1, mobilenet_group7-shard1of1, mobilenet_group8-shard1of1, mobilenet_group9-shard1of1, mobilenet_model.json")
@UsesPermissions(permissionNames = "android.permission.INTERNET, android.permission.CAMERA, android.permission.RECORD_AUDIO, android.permission.MODIFY_AUDIO_SETTINGS")
public final class PersonalAudioClassifier extends AndroidNonvisibleComponent implements Component {
    private static final int ERROR_CLASSIFICATION_FAILED = -2;
    private static final int ERROR_CLASSIFICATION_NOT_SUPPORTED = -1;
    private static final int ERROR_INVALID_MODEL_FILE = -8;
    private static final int ERROR_MODEL_REQUIRED = -9;
    private static final String ERROR_WEBVIEWER_NOT_SET = "You must specify a WebViewer using the WebViewer designer property before you can call %1s";
    private static final int ERROR_WEBVIEWER_REQUIRED = -7;
    private static final int IMAGE_QUALITY = 100;
    private static final int IMAGE_WIDTH = 500;
    /* access modifiers changed from: private */
    public static final String LOG_TAG = PersonalAudioClassifier.class.getSimpleName();
    private static final String MODEL_PATH_SUFFIX = ".mdl";
    private static final String PERSONAL_MODEL_PREFIX = "https://appinventor.mit.edu/personal-audio-classifier/personal/";
    private static final String TRANSFER_MODEL_PREFIX = "https://appinventor.mit.edu/personal-audio-classifier/transfer/";
    /* access modifiers changed from: private */
    public String modelPath = null;
    /* access modifiers changed from: private */
    public WebView webview = null;

    public PersonalAudioClassifier(Form form) {
        super(form);
        requestHardwareAcceleration(form);
        WebView.setWebContentsDebuggingEnabled(true);
        Log.d(LOG_TAG, "Created PersonalAudioClassifier component");
    }

    /* access modifiers changed from: private */
    public void configureWebView(WebView webview2) {
        this.webview = webview2;
        webview2.getSettings().setJavaScriptEnabled(true);
        webview2.getSettings().setMediaPlaybackRequiresUserGesture(false);
        webview2.addJavascriptInterface(new JsObject(), "PersonalAudioClassifier");
        webview2.setWebViewClient(new WebViewClient() {
            public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                String charSet;
                String contentType;
                int size;
                int read;
                String str = url;
                Log.d(PersonalAudioClassifier.LOG_TAG, "shouldInterceptRequest called");
                InputStream file = null;
                if (str.endsWith(".json")) {
                    contentType = "application/json";
                    charSet = "UTF-8";
                } else {
                    contentType = NanoHTTPD.MIME_DEFAULT_BINARY;
                    charSet = "binary";
                }
                int size2 = 0;
                try {
                    if (str.contains(PersonalAudioClassifier.TRANSFER_MODEL_PREFIX)) {
                        Log.d(PersonalAudioClassifier.LOG_TAG, "overriding " + str);
                        file = PersonalAudioClassifier.this.form.openAssetForExtension(PersonalAudioClassifier.this, str.substring(PersonalAudioClassifier.TRANSFER_MODEL_PREFIX.length()));
                        size = 0;
                    } else if (str.contains(PersonalAudioClassifier.PERSONAL_MODEL_PREFIX)) {
                        Log.d(PersonalAudioClassifier.LOG_TAG, "overriding " + str);
                        String fileName = str.substring(PersonalAudioClassifier.PERSONAL_MODEL_PREFIX.length());
                        ZipInputStream zipInputStream = new ZipInputStream(MediaUtil.openMedia(PersonalAudioClassifier.this.form, PersonalAudioClassifier.this.modelPath));
                        while (true) {
                            ZipEntry nextEntry = zipInputStream.getNextEntry();
                            ZipEntry zipEntry = nextEntry;
                            if (nextEntry == null) {
                                break;
                            } else if (zipEntry.getName().equals(fileName)) {
                                int zipEntrySize = (int) zipEntry.getSize();
                                byte[] fileBytes = new byte[zipEntrySize];
                                Log.d(PersonalAudioClassifier.LOG_TAG, "(length) zipEntrySize: " + zipEntrySize);
                                int start = 0;
                                while (true) {
                                    int read2 = zipInputStream.read(fileBytes, start, zipEntrySize);
                                    read = read2;
                                    if (read2 <= 0) {
                                        break;
                                    }
                                    Log.d(PersonalAudioClassifier.LOG_TAG, "(in loop) start: " + start);
                                    Log.d(PersonalAudioClassifier.LOG_TAG, "(in loop) read: " + read);
                                    start += read;
                                    zipEntrySize -= read;
                                }
                                Log.d(PersonalAudioClassifier.LOG_TAG, "(end) start: " + start);
                                Log.d(PersonalAudioClassifier.LOG_TAG, "(end) read: " + read);
                                file = new ByteArrayInputStream(fileBytes);
                                size2 = fileBytes.length;
                            }
                        }
                        zipInputStream.close();
                        size = size2;
                    } else {
                        size = 0;
                    }
                    if (file == null) {
                        Log.d(PersonalAudioClassifier.LOG_TAG, str);
                        return super.shouldInterceptRequest(view, url);
                    } else if (SdkLevel.getLevel() < 21) {
                        return new WebResourceResponse(contentType, charSet, file);
                    } else {
                        Map<String, String> responseHeaders = new HashMap<>();
                        responseHeaders.put("Access-Control-Allow-Origin", "*");
                        responseHeaders.put("Content-Length", "" + size);
                        return new WebResourceResponse(contentType, charSet, HttpRequestContext.HTTP_OK, "OK", responseHeaders, file);
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                    return super.shouldInterceptRequest(view, url);
                }
            }
        });
        webview2.setWebChromeClient(new WebChromeClient() {
            public void onPermissionRequest(PermissionRequest request) {
                Log.d(PersonalAudioClassifier.LOG_TAG, "onPermissionRequest called");
                for (String r : request.getResources()) {
                    Log.d(PersonalAudioClassifier.LOG_TAG, r);
                    Log.d(PersonalAudioClassifier.LOG_TAG, "android.webkit.resource.AUDIO_CAPTURE");
                    Log.d(PersonalAudioClassifier.LOG_TAG, r.equals("android.webkit.resource.AUDIO_CAPTURE") ? "equal" : "not equal");
                    if (r.equals("android.webkit.resource.AUDIO_CAPTURE")) {
                        request.grant(new String[]{"android.webkit.resource.AUDIO_CAPTURE"});
                        Log.d(PersonalAudioClassifier.LOG_TAG, "Permission granted");
                    }
                }
            }

            public void onConsoleMessage(String message, int lineNumber, String sourceID) {
                Log.d(PersonalAudioClassifier.LOG_TAG, "(JS) " + message + " -- From line " + lineNumber + " of " + sourceID);
            }
        });
        WebView.setWebContentsDebuggingEnabled(true);
    }

    public void Initialize() {
        String str = LOG_TAG;
        Log.d(str, "webview = " + this.webview);
        if (this.webview == null) {
            this.form.dispatchErrorOccurredEvent(this, "WebViewer", ErrorMessages.ERROR_EXTENSION_ERROR, -7, str, "You must specify a WebViewer component in the WebViewer property.");
        }
        Log.d(str, "modelPath = " + this.modelPath);
        if (this.modelPath == null) {
            this.form.dispatchErrorOccurredEvent(this, "Model", ErrorMessages.ERROR_EXTENSION_ERROR, -9, str, "You must provide a model file in the Model property");
        }
    }

    @DesignerProperty(editorType = "component:com.google.appinventor.runtime.components.WebViewer")
    @SimpleProperty(userVisible = false)
    public void WebViewer(final WebViewer webviewer) {
        Runnable next = new Runnable() {
            public void run() {
                WebViewer webViewer = webviewer;
                if (webViewer != null) {
                    PersonalAudioClassifier.this.configureWebView((WebView) webViewer.getView());
                    PersonalAudioClassifier.this.webview.requestLayout();
                    try {
                        Log.d(PersonalAudioClassifier.LOG_TAG, "isHardwareAccelerated? " + PersonalAudioClassifier.this.webview.isHardwareAccelerated());
                        PersonalAudioClassifier.this.webview.loadUrl(PersonalAudioClassifier.this.form.getAssetPathForExtension(PersonalAudioClassifier.this, "personal_audio_classifier.html"));
                    } catch (FileNotFoundException e) {
                        Log.d(PersonalAudioClassifier.LOG_TAG, e.getMessage());
                        e.printStackTrace();
                    }
                }
            }
        };
        if (shouldAskForPermission(this.form)) {
            Log.d(LOG_TAG, "Asking for permissions...");
            askForPermission(this, next);
            return;
        }
        next.run();
    }

    @DesignerProperty(defaultValue = "", editorType = "asset")
    @SimpleProperty(userVisible = false)
    public void Model(String path) {
        String str = LOG_TAG;
        Log.d(str, "Personal model path: " + path);
        if (path.endsWith(MODEL_PATH_SUFFIX)) {
            this.modelPath = path;
            return;
        }
        this.form.dispatchErrorOccurredEvent(this, "Model", ErrorMessages.ERROR_EXTENSION_ERROR, -8, str, "Invalid model file format: files must be of format .mdl");
    }

    static boolean shouldAskForPermission(Form form) {
        return form.getApplicationInfo().targetSdkVersion >= 23 && Build.VERSION.SDK_INT >= 23;
    }

    /* access modifiers changed from: package-private */
    public void askForPermission(final PersonalAudioClassifier personalAudioClassifier, final Runnable next) {
        this.form.askPermission("android.permission.RECORD_AUDIO", new PermissionResultHandler() {
            public void HandlePermissionResponse(String permission, boolean granted) {
                if (granted) {
                    PersonalAudioClassifier.this.form.askPermission("android.permission.MODIFY_AUDIO_SETTINGS", new PermissionResultHandler() {
                        public void HandlePermissionResponse(String permission1, boolean granted1) {
                            if (granted1 || (PersonalAudioClassifier.this.form instanceof ReplForm)) {
                                Log.d(PersonalAudioClassifier.LOG_TAG, "Record audio + modify audio both granted...");
                                next.run();
                                return;
                            }
                            personalAudioClassifier.getForm().PermissionDenied(personalAudioClassifier, "WebViewer", permission1);
                        }
                    });
                } else {
                    personalAudioClassifier.getForm().PermissionDenied(personalAudioClassifier, "WebViewer", permission);
                }
            }
        });
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0025, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x002e, code lost:
        throw r3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String encodeFileToBase64(java.io.File r6) {
        /*
            java.lang.String r0 = ""
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch:{ FileNotFoundException -> 0x0049, IOException -> 0x002f }
            r1.<init>(r6)     // Catch:{ FileNotFoundException -> 0x0049, IOException -> 0x002f }
            long r2 = r6.length()     // Catch:{ all -> 0x0023 }
            int r3 = (int) r2     // Catch:{ all -> 0x0023 }
            byte[] r2 = new byte[r3]     // Catch:{ all -> 0x0023 }
            r1.read(r2)     // Catch:{ all -> 0x0023 }
            r3 = 0
            java.lang.String r3 = android.util.Base64.encodeToString(r2, r3)     // Catch:{ all -> 0x0023 }
            java.lang.String r4 = "\n"
            java.lang.String r5 = ""
            java.lang.String r3 = r3.replace(r4, r5)     // Catch:{ all -> 0x0023 }
            r0 = r3
            r1.close()     // Catch:{ FileNotFoundException -> 0x0049, IOException -> 0x002f }
            goto L_0x0062
        L_0x0023:
            r2 = move-exception
            throw r2     // Catch:{ all -> 0x0025 }
        L_0x0025:
            r3 = move-exception
            r1.close()     // Catch:{ all -> 0x002a }
            goto L_0x002e
        L_0x002a:
            r4 = move-exception
            edu.mit.appinventor.ai.personalaudioclassifier.PersonalAudioClassifier$$ExternalSyntheticBackport0.m(r2, r4)     // Catch:{ FileNotFoundException -> 0x0049, IOException -> 0x002f }
        L_0x002e:
            throw r3     // Catch:{ FileNotFoundException -> 0x0049, IOException -> 0x002f }
        L_0x002f:
            r1 = move-exception
            java.io.PrintStream r2 = java.lang.System.out
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Exception while reading the file "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r3 = r3.append(r1)
            java.lang.String r3 = r3.toString()
            r2.println(r3)
            goto L_0x0063
        L_0x0049:
            r1 = move-exception
            java.io.PrintStream r2 = java.lang.System.out
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "File not found"
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r3 = r3.append(r1)
            java.lang.String r3 = r3.toString()
            r2.println(r3)
        L_0x0062:
        L_0x0063:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: edu.mit.appinventor.ai.personalaudioclassifier.PersonalAudioClassifier.encodeFileToBase64(java.io.File):java.lang.String");
    }

    @SimpleFunction(description = "Performs classification on the image at the given path and triggers the GotClassification event when classification is finished successfully.")
    public void ClassifySoundData(String sound) {
        assertWebView("ClassifySoundData");
        String str = LOG_TAG;
        Log.d(str, "Entered Classify Sound Data");
        String soundPath = sound == null ? "" : sound;
        Log.d(str, "soundPath: " + soundPath);
        File soundFile = new File(soundPath);
        Log.d(str, "soundFile: " + soundFile);
        String encodedSound = encodeFileToBase64(soundFile);
        Log.d(str, "encodedSound: " + encodedSound);
        this.webview.evaluateJavascript("getSpectrogram(\"" + encodedSound + "\");", (ValueCallback) null);
        Log.d(str, "encodedSound sent to Javascript!");
    }

    @SimpleEvent(description = "Event indicating that the classifier is ready.")
    public void ClassifierReady() {
        EventDispatcher.dispatchEvent(this, "ClassifierReady", new Object[0]);
    }

    @SimpleEvent(description = "Event indicating that classification has finished successfully. Result is of the form [[class1, confidence1], [class2, confidence2], ..., [class10, confidence10]].")
    public void GotClassification(YailList result) {
        Log.d(LOG_TAG, "GOT CLASSIFICATION: " + result);
        EventDispatcher.dispatchEvent(this, "GotClassification", result);
    }

    @SimpleEvent(description = "Event indicating that an error has occurred.")
    public void Error(int errorCode, String errorMessage) {
        EventDispatcher.dispatchEvent(this, "Error", Integer.valueOf(errorCode), errorMessage);
    }

    /* access modifiers changed from: package-private */
    public Form getForm() {
        return this.form;
    }

    private static void requestHardwareAcceleration(Activity activity) {
        activity.getWindow().setFlags(16777216, 16777216);
    }

    private void assertWebView(String method) {
        if (this.webview == null) {
            throw new RuntimeException(String.format(ERROR_WEBVIEWER_NOT_SET, new Object[]{method}));
        }
    }

    private class JsObject {
        private JsObject() {
        }

        @JavascriptInterface
        public void ready() {
            Log.d(PersonalAudioClassifier.LOG_TAG, "Entered ready");
            PersonalAudioClassifier.this.form.runOnUiThread(new Runnable() {
                public void run() {
                    PersonalAudioClassifier.this.ClassifierReady();
                }
            });
        }

        @JavascriptInterface
        public void reportImage(String dataURL) {
            Log.d(PersonalAudioClassifier.LOG_TAG, "Entered reportImage: " + dataURL);
        }

        @JavascriptInterface
        public void reportResult(String result) {
            Log.d(PersonalAudioClassifier.LOG_TAG, "Entered reportResult: " + result);
            try {
                Log.d(PersonalAudioClassifier.LOG_TAG, "Entered try of reportResult");
                YailList intermediateList = YailList.makeList((List) JsonUtil.getListFromJsonArray(new JSONArray(result)));
                final List resultList = new ArrayList();
                for (int i = 0; i < intermediateList.size(); i++) {
                    resultList.add(YailList.makeList((List) intermediateList.getObject(i)));
                }
                PersonalAudioClassifier.this.form.runOnUiThread(new Runnable() {
                    public void run() {
                        PersonalAudioClassifier.this.GotClassification(YailList.makeList(resultList));
                    }
                });
            } catch (JSONException e) {
                Log.d(PersonalAudioClassifier.LOG_TAG, "Entered catch of reportResult");
                e.printStackTrace();
                PersonalAudioClassifier.this.Error(-2, e.toString());
            }
        }

        @JavascriptInterface
        public void error(final int errorCode, final String errorMessage) {
            Log.d(PersonalAudioClassifier.LOG_TAG, "Entered error: " + errorCode);
            PersonalAudioClassifier.this.form.runOnUiThread(new Runnable() {
                public void run() {
                    PersonalAudioClassifier.this.Error(errorCode, errorMessage);
                }
            });
        }
    }
}
