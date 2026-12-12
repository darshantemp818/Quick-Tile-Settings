package com.rbn.qtsettings.services

import android.provider.Settings
import android.service.quicksettings.Tile
import android.service.quicksettings.TileService

class AnimationScaleTileService : TileService() {

    override fun onStartListening() {
        super.onStartListening()
        updateTile()
    }

    override fun onClick() {
        super.onClick()
        val current = getCurrentScale()
        val next = when {
            current == 0f -> 0.5f
            current <= 0.5f -> 1.0f
            else -> 0f
        }
        setScale(next)
        updateTile()
    }

    private fun getCurrentScale(): Float {
        return try {
            Settings.Global.getFloat(contentResolver, Settings.Global.ANIMATOR_DURATION_SCALE, 1.0f)
        } catch (e: Exception) {
            1.0f
        }
    }

    private fun setScale(scale: Float) {
        try {
            Settings.Global.putFloat(contentResolver, Settings.Global.WINDOW_ANIMATION_SCALE, scale)
            Settings.Global.putFloat(contentResolver, Settings.Global.TRANSITION_ANIMATION_SCALE, scale)
            Settings.Global.putFloat(contentResolver, Settings.Global.ANIMATOR_DURATION_SCALE, scale)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun updateTile() {
        val tile = qsTile ?: return
        val scale = getCurrentScale()
        tile.label = "Animation"
        tile.subtitle = "${scale}x"
        tile.state = if (scale == 0f) Tile.STATE_INACTIVE else Tile.STATE_ACTIVE
        tile.updateTile()
    }
}
