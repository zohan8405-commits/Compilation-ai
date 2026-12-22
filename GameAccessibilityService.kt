package com.catpilot.ai

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo
import android.util.Log

/**
 * Starter only: observes visible accessibility nodes.
 * It deliberately does not click ads, retry ad requests, or claim ad rewards.
 */
class GameAccessibilityService : AccessibilityService() {
    private val gamePackage = "com.silentgujranwala.mergecats"

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (event == null || event.packageName?.toString() != gamePackage) return

        // Read only the current game's visible accessibility tree.
        // Many games render their board as a canvas, so nodes may not expose cat data.
        val root = rootInActiveWindow ?: return
        logVisibleText(root)
    }

    private fun logVisibleText(node: AccessibilityNodeInfo) {
        node.text?.toString()?.takeIf { it.isNotBlank() }?.let {
            Log.d("CatPilot", "Visible game text: $it")
        }
        for (i in 0 until node.childCount) {
            node.getChild(i)?.let(::logVisibleText)
        }
    }

    override fun onInterrupt() {
        Log.i("CatPilot", "Accessibility interrupted")
    }
}
