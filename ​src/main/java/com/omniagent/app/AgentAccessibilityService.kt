package com.omniagent.app

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent

class AgentAccessibilityService : AccessibilityService() {

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        // Handle UI events here when needed
    }

    override fun onInterrupt() {
        // Service interrupted
    }
}
