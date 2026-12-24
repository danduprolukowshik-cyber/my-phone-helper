package com.me.helper;

import android.accessibilityservice.AccessibilityService;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;

public class HelperService extends AccessibilityService {
    static HelperService running;

    @Override
    protected void onServiceConnected() {
        running = this;
    }

    @Override
    public void onDestroy() {
        running = null;
        super.onDestroy();
    }

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {}

    @Override
    public void onInterrupt() {}

    void tap(String words) {
        AccessibilityNodeInfo screen = getRootInActiveWindow();
        if (screen == null) return;
        for (AccessibilityNodeInfo item : screen.findAccessibilityNodeInfosByText(words)) {
            if (item.performAction(AccessibilityNodeInfo.ACTION_CLICK)) return;
        }
    }
}
