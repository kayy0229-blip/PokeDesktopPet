package com.example.pokepet

import android.content.Context
import java.util.concurrent.TimeUnit

class PetPrefs(context: Context) {
    private val prefs = context.getSharedPreferences("poke_pet_prefs", Context.MODE_PRIVATE)

    var selectedPokemonId: String
        get() = prefs.getString("selected_id", "mew") ?: "mew"
        set(value) = prefs.edit().putString("selected_id", value).apply()

    var petSizeDp: Int
        get() = prefs.getInt("pet_size_dp", 140)
        set(value) = prefs.edit().putInt("pet_size_dp", value).apply()

    var horizontalRangePercent: Int
        get() = prefs.getInt("horizontal_range", 75)
        set(value) = prefs.edit().putInt("horizontal_range", value).apply()

    var idleSleepMinutes: Int
        get() = prefs.getInt("idle_sleep_min", 3)
        set(value) = prefs.edit().putInt("idle_sleep_min", value).apply()

    var freeRoamEnabled: Boolean
        get() = prefs.getBoolean("free_roam", true)
        set(value) = prefs.edit().putBoolean("free_roam", value).apply()

    // 記錄首次領養時間，自動計算陪伴天數
    fun getCompanionDays(pokemonId: String): Int {
        val key = "adopt_time_$pokemonId"
        var start = prefs.getLong(key, 0L)
        if (start == 0L) {
            start = System.currentTimeMillis()
            prefs.edit().putLong(key, start).apply()
        }
        val bonusDays = prefs.getInt("bonus_days_$pokemonId", 0)
        val realDays = TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis() - start).toInt()
        return realDays + bonusDays
    }

    // 測試用或餵食加速：增加陪伴天數觸發進化
    fun addBonusDay(pokemonId: String, days: Int = 1) {
        val current = prefs.getInt("bonus_days_$pokemonId", 0)
        prefs.edit().putInt("bonus_days_$pokemonId", current + days).apply()
    }

    fun resetDays(pokemonId: String) {
        prefs.edit()
            .putLong("adopt_time_$pokemonId", System.currentTimeMillis())
            .putInt("bonus_days_$pokemonId", 0)
            .apply()
    }

    // 自訂透明背景圖片 URI（針對特定寶可夢的特定階段）
    fun setCustomImagePath(pokemonId: String, stageIndex: Int, path: String?) {
        val key = "custom_img_${pokemonId}_$stageIndex"
        if (path == null) prefs.edit().remove(key).apply()
        else prefs.edit().putString(key, path).apply()
    }

    fun getCustomImagePath(pokemonId: String, stageIndex: Int): String? {
        return prefs.getString("custom_img_${pokemonId}_$stageIndex", null)
    }

    fun getCurrentStageIndex(line: PokemonLine): Int {
        val days = getCompanionDays(line.id)
        var stageIdx = 0
        line.stages.forEachIndexed { index, stage ->
            if (days >= stage.requiredDays) stageIdx = index
        }
        return stageIdx
    }
}
