plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false

    // === 添加这一行 ===
    alias(libs.plugins.ksp) apply false
}