plugins {
  alias(libs.plugins.android.application)
  alias(libs.plugins.compose.compiler)
}

// El plugin de Google Services lee app/google-services.json (lo descargas de la consola de Firebase).
// Solo se aplica si el archivo existe, para que el proyecto compile antes de conectarlo.
if (file("google-services.json").exists()) {
  apply(plugin = libs.plugins.google.services.get().pluginId)
}

android {
  namespace = "pe.tecsup.androidai"
  compileSdk = 37
  defaultConfig {
    applicationId = "pe.tecsup.androidai"
    minSdk = 24
    targetSdk = 37
    versionCode = 1
    versionName = "1.0"
  }

  buildTypes {
    release {
      isMinifyEnabled = false
      proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
    }
  }
  compileOptions {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
  }
  buildFeatures {
    compose = true
    aidl = false
    buildConfig = false
    shaders = false
  }

  packaging {
    resources {
      excludes += "/META-INF/{AL2.0,LGPL2.1}"
    }
  }
}

kotlin {
  jvmToolchain(17)
}

dependencies {
  val composeBom = platform(libs.androidx.compose.bom)
  implementation(composeBom)

  // Core Android dependencies
  implementation(libs.androidx.core.ktx)
  implementation(libs.androidx.lifecycle.runtime.ktx)
  implementation(libs.androidx.activity.compose)

  // Arch Components
  implementation(libs.androidx.lifecycle.runtime.compose)
  implementation(libs.androidx.lifecycle.viewmodel.compose)

  // Compose
  implementation(libs.androidx.compose.ui)
  implementation(libs.androidx.compose.ui.tooling.preview)
  implementation(libs.androidx.compose.material3)
  // Tooling
  debugImplementation(libs.androidx.compose.ui.tooling)


  // Firebase AI Logic (Gemini). La API key vive en Firebase, nunca en la app.
  implementation(platform(libs.firebase.bom))
  implementation(libs.firebase.ai)
}
