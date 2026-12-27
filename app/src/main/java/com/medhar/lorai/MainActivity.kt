package com.medhar.lorai

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.util.Base64
import android.view.Gravity
import android.view.View
import android.webkit.JavascriptInterface
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Button
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import com.google.android.gms.ads.AdListener
import com.google.android.gms.ads.AdLoader
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.nativead.NativeAd
import com.google.android.gms.ads.nativead.NativeAdView
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback
import org.json.JSONObject

class MainActivity : Activity() {
    // BUILD: activate centralized update-check rollout 3.3.4

    private lateinit var webView: WebView
    private lateinit var rootLayout: LinearLayout
    private lateinit var adContainer: FrameLayout
    private var bannerAdView: AdView? = null
    private var nativeAdView: NativeAdView? = null
    private var nativeAd: NativeAd? = null
    private var interstitialAd: InterstitialAd? = null
    private var backupBytes: ByteArray? = null

    companion object {
        private const val REQUEST_SAVE_BACKUP = 4101
        private const val REQUEST_OPEN_BACKUP = 4102

        // Show the SJP Entertainment house ad in reserved ad placements until AdMob approval.
        // Switch off only after the live AdMob account/app is approved and QA is complete.
        // SJP Entertainment download actions are part of this native house-ad card.
        private const val USE_HOUSE_ADS = true
        private const val USE_TEST_AD_UNITS = true
        private const val TEST_BANNER_ID = "ca-app-pub-3940256099942544/9214589741"
        private const val TEST_INTERSTITIAL_ID = "ca-app-pub-3940256099942544/1033173712"
        private const val TEST_NATIVE_ID = "ca-app-pub-3940256099942544/2247696110"

        // Production IDs supplied by the app owner; do not enable before approval and QA.
        @Suppress("unused")
        private const val LIVE_BANNER_HOME = "ca-app-pub-1476862328082201/9898257389"
        @Suppress("unused")
        private const val LIVE_BANNER_RESULT = "ca-app-pub-1476862328082201/7273248993"
        @Suppress("unused")
        private const val LIVE_INTERSTITIAL = "ca-app-pub-1476862328082201/7085546732"
        @Suppress("unused")
        private const val LIVE_NATIVE = "ca-app-pub-1476862328082201/1298033437"
    }

    @Suppress("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        configurePushNotifications()
        AppUpdateChecker.check(this, "medhar_lorai")

        rootLayout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.rgb(10, 20, 36))
        }
        webView = WebView(this)
        webView.settings.javaScriptEnabled = true
        webView.settings.domStorageEnabled = true
        webView.settings.allowFileAccess = true
        webView.settings.allowContentAccess = true
        webView.addJavascriptInterface(BackupBridge(), "AndroidBridge")
        webView.addJavascriptInterface(AdMobBridge(), "AdMobBridge")
        webView.webViewClient = object : WebViewClient() {
            override fun onPageFinished(view: WebView?, url: String?) {
                super.onPageFinished(view, url)
                showBanner("home")
            }
        }
        webView.webChromeClient = WebChromeClient()

        rootLayout.addView(
            webView,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f
            )
        )
        adContainer = FrameLayout(this).apply {
            visibility = View.GONE
            setBackgroundColor(Color.rgb(10, 20, 36))
        }
        rootLayout.addView(
            adContainer,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
        )
        setContentView(rootLayout)

        MobileAds.initialize(this) {
            runOnUiThread { loadInterstitial() }
        }

        if (savedInstanceState == null) {
            webView.loadUrl("file:///android_asset/index.html")
        } else {
            webView.restoreState(savedInstanceState)
        }
    }

    // FCM: each installed app variant subscribes only to its own notification topic.
    private fun configurePushNotifications() {
        val topic = "app_" + packageName.replace('.', '_')
        com.google.firebase.messaging.FirebaseMessaging.getInstance().subscribeToTopic(topic)
        if (android.os.Build.VERSION.SDK_INT >= 33 &&
            !packageName.contains(".tv.") &&
            checkSelfPermission(android.Manifest.permission.POST_NOTIFICATIONS) != android.content.pm.PackageManager.PERMISSION_GRANTED
        ) {
            requestPermissions(arrayOf(android.Manifest.permission.POST_NOTIFICATIONS), 9001)
        }
    }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()

    // House ad uses the same reserved banner/native placement, but is clearly labelled
    // as an SJP Technologies promotion and is not disguised as a Google ad.
    private fun showHouseAd(slot: String) {
        runOnUiThread {
            destroyAdViews()
            val card = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER_VERTICAL
                minimumHeight = dp(if (slot == "native") 104 else 82)
                setPadding(dp(12), dp(9), dp(12), dp(9))
                background = android.graphics.drawable.GradientDrawable(
                    android.graphics.drawable.GradientDrawable.Orientation.LEFT_RIGHT,
                    intArrayOf(Color.rgb(58, 17, 55), Color.rgb(137, 22, 83), Color.rgb(194, 29, 96))
                ).apply {
                    cornerRadius = dp(14).toFloat()
                    setStroke(dp(1), Color.rgb(238, 151, 185))
                }
            }

            val icon = TextView(this).apply {
                text = "▶"
                textSize = 24f
                gravity = Gravity.CENTER
                setTextColor(Color.WHITE)
                background = android.graphics.drawable.GradientDrawable().apply {
                    shape = android.graphics.drawable.GradientDrawable.OVAL
                    setColor(Color.rgb(205, 38, 105))
                    setStroke(dp(2), Color.rgb(255, 226, 239))
                }
            }
            card.addView(icon, LinearLayout.LayoutParams(dp(48), dp(48)))

            val copy = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(dp(10), 0, dp(8), 0)
            }
            val label = TextView(this).apply {
                text = "বিজ্ঞাপন · SJP TECHNOLOGIES"
                textSize = 9f
                setTextColor(Color.rgb(255, 224, 160))
            }
            val headline = TextView(this).apply {
                text = "SJP Entertainment — বিনোদন ও খেলাধুলা"
                textSize = 14f
                setTextColor(Color.WHITE)
                setTypeface(null, android.graphics.Typeface.BOLD)
                setPadding(0, dp(2), 0, dp(2))
            }
            val body = TextView(this).apply {
                text = "বিনোদন ও খেলাধুলা সব একই প্লাটফর্মে"
                textSize = 10f
                setTextColor(Color.rgb(255, 232, 242))
                maxLines = 2
            }
            copy.addView(label)
            copy.addView(headline)
            copy.addView(body)

            val openDownload: (String) -> Unit = { url ->
                try {
                    startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
                } catch (_: Exception) {
                    Toast.makeText(this, "ডাউনলোড লিংকটি খোলা যায়নি", Toast.LENGTH_SHORT).show()
                }
            }
            val mobileDownload = TextView(this).apply {
                text = "📱 Mobile APK ডাউনলোড"
                textSize = 9f
                setTextColor(Color.rgb(255, 224, 160))
                setPadding(0, dp(4), 0, dp(2))
                setOnClickListener { openDownload("https://github.com/sjpentertainment/sjpentertainment.github.io/releases/latest/download/sjp-entertainment-mobile.apk") }
            }
            val tvDownload = TextView(this).apply {
                text = "📺 Android TV APK ডাউনলোড"
                textSize = 9f
                setTextColor(Color.rgb(255, 224, 160))
                setPadding(0, dp(2), 0, dp(2))
                setOnClickListener { openDownload("https://github.com/sjpentertainment/sjpentertainment.github.io/releases/latest/download/sjp-entertainment-android-tv.apk") }
            }
            copy.addView(mobileDownload)
            copy.addView(tvDownload)
            card.addView(copy, LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f))

            val cta = Button(this).apply {
                text = "ওয়েবসাইট"
                textSize = 11f
                isAllCaps = false
                setTextColor(Color.rgb(105, 19, 62))
                background = android.graphics.drawable.GradientDrawable().apply {
                    cornerRadius = dp(9).toFloat()
                    setColor(Color.WHITE)
                }
                setPadding(dp(9), dp(4), dp(9), dp(4))
            }
            card.addView(cta, LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, dp(42)))

            val openPromo = {
                try {
                    startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://sjpentertainment.github.io/")))
                } catch (_: Exception) {
                    Toast.makeText(this, "লিংকটি খোলা যায়নি", Toast.LENGTH_SHORT).show()
                }
            }
            card.setOnClickListener { openPromo() }
            cta.setOnClickListener { openPromo() }

            adContainer.addView(
                card,
                FrameLayout.LayoutParams(
                    FrameLayout.LayoutParams.MATCH_PARENT,
                    FrameLayout.LayoutParams.WRAP_CONTENT
                )
            )
            adContainer.visibility = View.VISIBLE
        }
    }

    private fun bannerUnitId(screen: String): String =
        if (USE_TEST_AD_UNITS) TEST_BANNER_ID
        else if (screen == "result") LIVE_BANNER_RESULT else LIVE_BANNER_HOME

    private fun showBanner(screen: String) {
        runOnUiThread {
            destroyAdViews()
            if (screen != "home" && screen != "result") return@runOnUiThread
            if (USE_HOUSE_ADS) {
                showHouseAd(screen)
                return@runOnUiThread
            }

            val adView = AdView(this).apply {
                adUnitId = bannerUnitId(screen)
                setAdSize(AdSize.BANNER)
                adListener = object : AdListener() {
                    override fun onAdLoaded() {
                        adContainer.visibility = View.VISIBLE
                    }
                    override fun onAdFailedToLoad(error: LoadAdError) {
                        adContainer.visibility = View.GONE
                    }
                }
            }
            bannerAdView = adView
            adContainer.addView(
                adView,
                FrameLayout.LayoutParams(
                    FrameLayout.LayoutParams.MATCH_PARENT,
                    FrameLayout.LayoutParams.WRAP_CONTENT,
                    Gravity.CENTER
                )
            )
            adContainer.visibility = View.VISIBLE
            adView.loadAd(AdRequest.Builder().build())
        }
    }

    private fun hideAds() {
        runOnUiThread {
            destroyAdViews()
            adContainer.visibility = View.GONE
        }
    }

    private fun destroyAdViews() {
        bannerAdView?.destroy()
        bannerAdView = null
        nativeAdView?.destroy()
        nativeAdView = null
        nativeAd?.destroy()
        nativeAd = null
        adContainer.removeAllViews()
        adContainer.visibility = View.GONE
    }

    private fun loadInterstitial() {
        if (USE_HOUSE_ADS) return // No house interstitials; never interrupt a quiz with our own promotion.
        val unitId = if (USE_TEST_AD_UNITS) TEST_INTERSTITIAL_ID else LIVE_INTERSTITIAL
        InterstitialAd.load(
            this,
            unitId,
            AdRequest.Builder().build(),
            object : InterstitialAdLoadCallback() {
                override fun onAdLoaded(ad: InterstitialAd) {
                    interstitialAd = ad
                }
                override fun onAdFailedToLoad(error: LoadAdError) {
                    interstitialAd = null
                }
            }
        )
    }

    // Called only after a module's complete question level/test is finished.
    // Each module keeps its own completion counter; ads never interrupt questions.
    private fun onQuizLevelCompleted(moduleId: String) {
        if (USE_HOUSE_ADS) return
        val safeModule = moduleId.replace(Regex("[^A-Za-z0-9_-]"), "_")
        val prefs = getSharedPreferences("admob_frequency", MODE_PRIVATE)
        val key = "completed_levels_$safeModule"
        val completed = prefs.getInt(key, 0) + 1
        prefs.edit().putInt(key, completed).apply()

        runOnUiThread {
            val ad = interstitialAd ?: run {
                loadInterstitial()
                return@runOnUiThread
            }
            interstitialAd = null
            ad.fullScreenContentCallback = object :
                com.google.android.gms.ads.FullScreenContentCallback() {
                override fun onAdDismissedFullScreenContent() {
                    loadInterstitial()
                }
                override fun onAdFailedToShowFullScreenContent(error: com.google.android.gms.ads.AdError) {
                    loadInterstitial()
                }
            }
            ad.show(this)
        }
    }

    private fun showNativeAd() {
        if (USE_HOUSE_ADS) {
            showHouseAd("native")
            return
        }
        runOnUiThread {
            destroyAdViews()
            val unitId = if (USE_TEST_AD_UNITS) TEST_NATIVE_ID else LIVE_NATIVE
            AdLoader.Builder(this, unitId)
                .forNativeAd { ad ->
                    nativeAd?.destroy()
                    nativeAd = ad
                    val adView = NativeAdView(this)
                    val card = LinearLayout(this).apply {
                        orientation = LinearLayout.VERTICAL
                        setPadding(18, 12, 18, 12)
                        setBackgroundColor(Color.rgb(25, 41, 67))
                    }
                    val label = TextView(this).apply {
                        text = "বিজ্ঞাপন"
                        textSize = 10f
                        setTextColor(Color.LTGRAY)
                    }
                    val headline = TextView(this).apply {
                        textSize = 16f
                        setTextColor(Color.WHITE)
                        setPadding(0, 4, 0, 4)
                    }
                    val body = TextView(this).apply {
                        textSize = 13f
                        setTextColor(Color.LTGRAY)
                    }
                    val cta = Button(this).apply {
                        isAllCaps = false
                    }
                    card.addView(label)
                    card.addView(headline)
                    card.addView(body)
                    card.addView(cta)
                    adView.addView(card)
                    adView.headlineView = headline
                    adView.bodyView = body
                    adView.callToActionView = cta
                    headline.text = ad.headline
                    body.text = ad.body ?: ""
                    body.visibility = if (ad.body.isNullOrBlank()) View.GONE else View.VISIBLE
                    cta.text = ad.callToAction ?: "আরও জানুন"
                    adView.setNativeAd(ad)
                    nativeAdView = adView
                    adContainer.addView(
                        adView,
                        FrameLayout.LayoutParams(
                            FrameLayout.LayoutParams.MATCH_PARENT,
                            FrameLayout.LayoutParams.WRAP_CONTENT
                        )
                    )
                    adContainer.visibility = View.VISIBLE
                }
                .withAdListener(object : AdListener() {
                    override fun onAdFailedToLoad(error: LoadAdError) {
                        adContainer.visibility = View.GONE
                    }
                })
                .build()
                .loadAd(AdRequest.Builder().build())
        }
    }

    private inner class AdMobBridge {
        @JavascriptInterface
        fun onScreenChanged(screen: String) {
            when (screen) {
                "home", "result" -> showBanner(screen)
                else -> hideAds()
            }
        }

        @JavascriptInterface
        fun showNativeAd() {
            this@MainActivity.showNativeAd()
        }

        @JavascriptInterface
        fun onQuizLevelCompleted(moduleId: String) {
            this@MainActivity.onQuizLevelCompleted(moduleId)
        }
    }

    private inner class BackupBridge {
        @JavascriptInterface
        fun saveBackup(base64Data: String, fileName: String) {
            try {
                backupBytes = Base64.decode(base64Data, Base64.DEFAULT)
                runOnUiThread {
                    val intent = Intent(Intent.ACTION_CREATE_DOCUMENT).apply {
                        addCategory(Intent.CATEGORY_OPENABLE)
                        type = "application/json"
                        putExtra(Intent.EXTRA_TITLE, fileName.ifBlank { "medhar-lorai-backup.json" })
                    }
                    startActivityForResult(intent, REQUEST_SAVE_BACKUP)
                }
            } catch (e: Exception) {
                runOnUiThread {
                    Toast.makeText(this@MainActivity, "ব্যাকআপ তৈরি করা যায়নি", Toast.LENGTH_SHORT).show()
                }
            }
        }

        @JavascriptInterface
        fun pickBackup() {
            runOnUiThread {
                val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
                    addCategory(Intent.CATEGORY_OPENABLE)
                    type = "application/json"
                    addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                }
                startActivityForResult(intent, REQUEST_OPEN_BACKUP)
            }
        }
    }

    @Deprecated("Deprecated in Android")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (resultCode != RESULT_OK || data?.data == null) return
        val uri: Uri = data.data!!
        when (requestCode) {
            REQUEST_SAVE_BACKUP -> {
                try {
                    val bytes = backupBytes ?: return
                    contentResolver.openOutputStream(uri)?.use { it.write(bytes) }
                    Toast.makeText(this, "ব্যাকআপ সফলভাবে সংরক্ষিত হয়েছে", Toast.LENGTH_SHORT).show()
                } catch (e: Exception) {
                    Toast.makeText(this, "ব্যাকআপ সংরক্ষণ করা যায়নি", Toast.LENGTH_LONG).show()
                } finally {
                    backupBytes = null
                }
            }
            REQUEST_OPEN_BACKUP -> {
                try {
                    val json = contentResolver.openInputStream(uri)?.bufferedReader(Charsets.UTF_8)?.use { it.readText() }
                        ?: throw IllegalStateException("ফাইল পড়া যায়নি")
                    val quotedJson = JSONObject.quote(json)
                    webView.evaluateJavascript("window.importBackupJson($quotedJson);", null)
                } catch (e: Exception) {
                    Toast.makeText(this, "ব্যাকআপ ফাইলটি পড়া যায়নি", Toast.LENGTH_LONG).show()
                }
            }
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        webView.saveState(outState)
        super.onSaveInstanceState(outState)
    }

    override fun onDestroy() {
        bannerAdView?.destroy()
        nativeAdView?.destroy()
        nativeAd?.destroy()
        webView.destroy()
        super.onDestroy()
    }

    @Deprecated("Deprecated in Android")
    override fun onBackPressed() {
        if (::webView.isInitialized && webView.canGoBack()) webView.goBack()
        else super.onBackPressed()
    }
}

// Trigger signed 3.3.3 release after publisher workflow fix.
