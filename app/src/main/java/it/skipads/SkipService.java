package it.skipads;

import android.accessibilityservice.AccessibilityService;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.List;

public class SkipService extends AccessibilityService {
    private static final String TAG = "SkipAds";
    private long lastClick = 0;
    private boolean mutedByUs = false;
    private final Handler h = new Handler(Looper.getMainLooper());
    private final Runnable unmute = this::unmuteIfNeeded;

    @Override public void onAccessibilityEvent(AccessibilityEvent e) {
        long now = System.currentTimeMillis();
        AccessibilityNodeInfo root = getRootInActiveWindow();
        if (root == null) return;
        try {
            boolean skip = false;
            if (now - lastClick > 500) {
                skip = click(root.findAccessibilityNodeInfosByViewId("com.google.android.youtube:id/skip_ad_button"))
                    || click(root.findAccessibilityNodeInfosByText("Salta annuncio"))
                    || click(root.findAccessibilityNodeInfosByText("Salta"))
                    || click(root.findAccessibilityNodeInfosByText("Skip ad"))
                    || click(root.findAccessibilityNodeInfosByText("Skip"));
                if (skip) lastClick = now;
            }
            if (!skip && isAd(root)) {
                muteIfNeeded();
                h.removeCallbacks(unmute);
                h.postDelayed(unmute, 2000);
            }
        } finally { root.recycle(); }
    }

    private boolean isAd(AccessibilityNodeInfo root) {
        return has(root.findAccessibilityNodeInfosByViewId("com.google.android.youtube:id/ad_progress_text"))
            || has(root.findAccessibilityNodeInfosByViewId("com.google.android.youtube:id/ad_countdown"))
            || has(root.findAccessibilityNodeInfosByText("Annuncio \u00b7"))
            || has(root.findAccessibilityNodeInfosByText("Ad \u00b7"))
            || has(root.findAccessibilityNodeInfosByText("Visita l'inserzionista"))
            || has(root.findAccessibilityNodeInfosByText("Visit advertiser"));
    }

    private boolean has(List<AccessibilityNodeInfo> l) { return l != null && !l.isEmpty(); }

    private void muteIfNeeded() {
        AudioManager am = (AudioManager) getSystemService(AUDIO_SERVICE);
        if (!mutedByUs && !am.isStreamMute(AudioManager.STREAM_MUSIC)) {
            am.adjustStreamVolume(AudioManager.STREAM_MUSIC, AudioManager.ADJUST_MUTE, 0);
            mutedByUs = true;
            Log.d(TAG, "annuncio rilevato: audio silenziato");
        }
    }

    private void unmuteIfNeeded() {
        if (!mutedByUs) return;
        AudioManager am = (AudioManager) getSystemService(AUDIO_SERVICE);
        am.adjustStreamVolume(AudioManager.STREAM_MUSIC, AudioManager.ADJUST_UNMUTE, 0);
        mutedByUs = false;
        Log.d(TAG, "annuncio finito: audio riattivato");
    }

    private boolean click(List<AccessibilityNodeInfo> nodes) {
        if (nodes == null) return false;
        for (AccessibilityNodeInfo n : nodes) {
            AccessibilityNodeInfo t = n;
            while (t != null && !t.isClickable()) t = t.getParent();
            boolean ok = t != null && t.performAction(AccessibilityNodeInfo.ACTION_CLICK);
            Log.d(TAG, "trovato pulsante skip, click=" + ok);
            if (ok) return true;
        }
        return false;
    }

    @Override public void onInterrupt() { unmuteIfNeeded(); }
    @Override public boolean onUnbind(android.content.Intent i) { unmuteIfNeeded(); return super.onUnbind(i); }
}
