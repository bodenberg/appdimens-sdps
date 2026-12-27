# AppDimens SDP, HDP, WDP
<img referrerpolicy="no-referrer-when-downgrade" src="https://static.scarf.sh/a.png?x-pxid=7346c012-9a2e-4576-b2ed-ee4813779b50" />

![AppDimens Banner](IMAGES/banner_top.png)

**AppDimens** is the most complete responsive dimension library for Android. It provides thousands of pre-calculated `@dimen` resources ready to use — plus dynamic Compose extensions, code-level APIs, conditional builders, orientation-aware inverters, and physical unit converters — all in a single, zero-configuration dependency.

---

## 💡 Which AppDimens Library Should You Use?

AppDimens SDP, HDP, WDP is a **pure Android** library (XML + Jetpack Compose + Kotlin/Java code). Depending on your project's stack, the other AppDimens libraries may be a better fit:

| Your project | Recommended library |
| ------------ | ------------------- |
| **Jetpack Compose** (Android-only) | [**AppDimens Dynamic**](https://github.com/bodenberg/appdimens-dynamic) |
| **Kotlin Multiplatform** (KMP / Compose Multiplatform) | [**AppDimens KMP**](https://github.com/bodenberg/appdimens-kmp) |
| **Android XML / Views / Code / Compose** (this library) | [**AppDimens SDP, HDP, WDP**](https://github.com/bodenberg/appdimens-sdps) |

- **Compose-only projects** → prefer [**appdimens-dynamic**](https://github.com/bodenberg/appdimens-dynamic), built specifically for Jetpack Compose.
- **KMP projects** → prefer [**appdimens-kmp**](https://github.com/bodenberg/appdimens-kmp) for multiplatform support (Android, iOS, Desktop, …).
- **XML layouts or Kotlin/Java code** → this library covers XML, Compose, and code in a single dependency.

---

## 🛠️ Installation

```kotlin
dependencies {
    implementation("io.github.bodenberg:appdimens-sdps:3.3.0")
}
```

**Requirements:** Min SDK 24 · Compile SDK 36 · Kotlin & Java · XML & Jetpack Compose

**R8 / ProGuard / shrink resources:** The AAR ships `consumer-rules.pro` and `res/raw/keep.xml` so consuming apps can use `minifyEnabled`, R8 full mode (`android.enableR8.fullMode=true`), and `shrinkResources` without adding extra keep rules for this library’s dimens or Java-facing APIs.

### Sample app (`:app`)

The sample app opens on the Compose screen, which has buttons for the other two. Every screen shows its values on the device.

| Screen | What it demonstrates |
| -------- | -------------------- |
| **`com.example.app.compose.ExampleActivity`** | Jetpack Compose: `.sdp` / `.hdp` / `.wdp`, aspect ratio (`.sdpa`…), inverters, facilitators, the `scaledDp()` builder, text that follows (`.ssp`) or ignores (`.sem`) the system font size, and physical units. |
| **`com.example.app.kotlin.ExampleActivity`** | The same features from Kotlin code, with an XML layout that uses `@dimen/_16sdp` and the like. |
| **`com.example.app.java.ExampleActivity`** | The same from Java. |

Run `:app` on a device or emulator, then rotate it, split the window or change the system font size to see the values follow. `ExampleScreensTest` opens the three screens on a phone, in landscape and on a tablet, and checks the values.

---

## 💻 Usage Examples

### 1. Jetpack Compose

**Basic — Auto-Scaling Extensions:**
```kotlin
import com.appdimens.sdps.compose.sdp
import com.appdimens.sdps.compose.hdp
import com.appdimens.sdps.compose.wdp

Box(
    modifier = Modifier
        .width(100.wdp)    // Scales relative to the device's width
        .height(100.hdp)   // Scales relative to the device's height
        .padding(16.sdp)   // Scales relative to the smallest width
) {
    Text("Hello World", fontSize = 14.sdp.value.sp) // Manual conversion
    Text("Scalable Text", fontSize = 16.ssp)       // Direct TextUnit extension
}
```

**Scalable Fonts (TextUnit) — Auto-Scaling Extensions:**
```kotlin
import com.appdimens.sdps.compose.ssp // Smallest Width
import com.appdimens.sdps.compose.hsp // Height
import com.appdimens.sdps.compose.wsp // Width
import com.appdimens.sdps.compose.sem // Without font scale (Smallest Width)

Text("Scalable", fontSize = 16.ssp)
Text("Height based", fontSize = 20.hsp)
Text("No font scale", fontSize = 16.sem)
```

**Inverter Shortcuts — Orientation-Aware Scaling:**
```kotlin
import com.appdimens.sdps.compose.sdpPh
import com.appdimens.sdps.compose.sdpLw
import com.appdimens.sdps.compose.hdpLw
import com.appdimens.sdps.compose.wdpLh

// .sdpPh → uses Smallest Width by default; in Portrait → switches to Height
val adaptiveVert = 32.sdpPh

// .sdpLw → uses Smallest Width by default; in Landscape → switches to Width
val adaptiveHorz = 32.sdpLw

// .hdpLw → uses Height by default; in Landscape → switches to Width
val heightToWidth = 50.hdpLw

// .wdpLh → uses Width by default; in Landscape → switches to Height
val widthToHeight = 50.wdpLh
```

**Aspect-ratio aware (`sdpa`, `sspa`):** Applies an aspect-ratio adjustment on top of the XML-resolved `@dimen` value (`finalPx = resourcePx × arAdjustment`), using the same default model as [`appdimens-dynamic`](https://github.com/bodenberg/appdimens).

```kotlin
// Compose
Box(modifier = Modifier.size(16.sdpa))
Text("Scaled", fontSize = 16.sspa)

// Code
val padPx = DimenSdp.sdpa(context, 16)
val textPx = DimenSsp.sspa(context, 16)
```

Available on SDP / HDP / WDP / SSP (Compose and code), including inverter variants (`sdpPha`, `hdpLwa`, …). The `*ia` aliases (`sdpia`, `sspia`, …) match the corresponding `*a` APIs in this library. Factors refresh when `smallestScreenWidthDp`, `screenWidthDp`, `screenHeightDp`, or `densityDpi` changes. Optional warm-up: `DimenSdp.warmupSdpsFactors(context)`.

**Facilitators — Quick Conditional Overrides:**
```kotlin
import com.appdimens.sdps.compose.sdpRotate
import com.appdimens.sdps.compose.sdpRotatePlain
import com.appdimens.sdps.compose.sdpMode
import com.appdimens.sdps.compose.sdpQualifier
import com.appdimens.sdps.compose.sdpScreen

// 1. Int Extension: Scales by default (80.sdp default, 50.sdp in Landscape)
val rotInt = 80.sdpRotate(50)

// 2. Dp Extension (Always Scales): 30.dp scaled by swDP by default
val rotDp = 30.dp.sdpRotate(50)

// 3. Dp Extension (Plain - Raw Fallback): Returns 30.sdp in Portrait, scales 50 in Landscape
val rotPlain = 30.sdp.sdpRotatePlain(50)

// 4. Plain with both sizes already resolved (no resource lookup — orientation branch only)
val rotPlainBothDp = 30.sdp.sdpRotatePlain(20.sdp)
val rotPlainBothDpEx = 30.sdp.sdpRotatePlain(20.sdp, Orientation.LANDSCAPE)

// Mode, Qualifier, Screen examples (All support Int, Dp, and Plain variants)
val modeVal = 30.sdpMode(200, UiModeType.TELEVISION)
val qualVal = 60.sdpQualifier(120, DpQualifier.SMALL_WIDTH, 600)
val scrVal = 70.sdpScreen(150, UiModeType.TELEVISION, DpQualifier.SMALL_WIDTH, 600)

// Sp Facilitators (Returns TextUnit)
// Supports: .sspRotate, .sspRotatePlain, .sspMode, etc.
val fontRot = 16.sspRotate(24)
val fontPlain = 16.ssp.sspRotatePlain(24)
val fontPlainBothSp = 16.ssp.sspRotatePlain(14.ssp)
val fontTV = 16.sspMode(40, UiModeType.TELEVISION)
```

**Nesting facilitators vs `.screen` on `scaledDp` / `scaledSp`:**

You can chain facilitator extensions; each step uses the `Dp` or `TextUnit` from the previous call, so **order follows the call chain** (not a separate priority list). For nested chains, prefer **Plain** helpers: the `Int`-based Plain keeps the non-matching branch raw, or use **Plain with two `Dp` / `TextUnit` arguments** so neither side is re-scaled inside that facilitator.

On **`scaledDp` / `scaledSp`**, multiple `.screen(...)` rules are applied using the library’s **priority order**. That is different from chaining standalone extensions, where evaluation is strictly sequential.

**DimenScaled Builder — Complex Multi-Condition Chains:**
```kotlin
import com.appdimens.sdps.compose.scaledDp

val dynamicPadding = 16.scaledDp()
    // Priority 1: TV + sw ≥ 600 → 40
    .screen(UiModeType.TELEVISION, DpQualifier.SMALL_WIDTH, 600, 40)
    // Priority 2: Any TV → 32
    .screen(UiModeType.TELEVISION, 32)
    // Priority 2: Watch → 8
    .screen(UiModeType.WATCH, 8)
    // Priority 2: Foldable open → 24
    .screen(UiModeType.FOLD_OPEN, 24)
    // Priority 3: Any device with sw ≥ 600 → 20
    .screen(DpQualifier.SMALL_WIDTH, 600, 20)
    // Priority 4: Landscape → 12
    .screen(Orientation.LANDSCAPE, 12)
    .sdp // Resolve with Smallest Width adaptation

// ScaledSp Builder — Complex Font Chains (Returns TextUnit)
import com.appdimens.sdps.compose.scaledSp

val dynamicText = 16.scaledSp()
    .screen(UiModeType.TELEVISION, 40)
    .screen(Orientation.LANDSCAPE, 20)
    .ssp // Resolve to TextUnit

Box(modifier = Modifier.padding(dynamicPadding))
```

**Dynamic Inverters in DimenScaled:**
```kotlin
val adaptiveWidth = 300.scaledDp()
    .screen(
        type = DpQualifier.WIDTH, value = 600,
        orientation = Orientation.LANDSCAPE,
        customValue = 400.dp,
        inverter = Inverter.PW_TO_LH  // Width → Height on rotation
    )
    .wdp
```

### 2. XML Layouts

Use dimension resources directly — all values from `-300` to `600` are pre-generated:

```xml
<LinearLayout
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:padding="@dimen/_16sdp">

    <!-- SDP: Scales based on smallest width -->
    <TextView
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="@dimen/_14sdp"
        android:layout_marginBottom="@dimen/_8sdp" />

    <!-- WDP: Scales based on screen width -->
    <View
        android:layout_width="@dimen/_200wdp"
        android:layout_height="@dimen/_50wdp" />

    <!-- HDP: Scales based on screen height -->
    <View
        android:layout_width="@dimen/_100hdp"
        android:layout_height="@dimen/_100hdp" />

    <!-- Text that follows the user's font size: use _16ssp from appdimens-ssps -->
    <TextView
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="@dimen/_16sdp" />
</LinearLayout>
```

### 3. Kotlin (Code Level)

```kotlin
// Core — Pixel values
val paddingPx = DimenSdp.sdp(context, 16)     // Smallest Width
val paddingArPx = DimenSdp.sdpa(context, 16)  // Smallest Width + aspect ratio
val heightPx  = DimenSdp.hdp(context, 32)     // Height
val widthPx   = DimenSdp.wdp(context, 100)    // Width

// Scalable Sp - Pixel values
val fontSizePx = DimenSsp.ssp(context, 16)    // With font scaling
val fontArPx   = DimenSsp.sspa(context, 16)   // With font scaling + aspect ratio
val fixedSpPx  = DimenSsp.sem(context, 16)    // Without font scaling

// Kotlin Extensions for Sp
import com.appdimens.sdps.code.ssp
import com.appdimens.sdps.code.hsp
import com.appdimens.sdps.code.scaledSp

val size = 16.ssp(context)
val adaptiveFont = 16.hsp(context)
val builderSp = 16.scaledSp().screen(UiModeType.TELEVISION, 40).ssp(context)

// Core — Resource IDs (for setTextSize, ViewGroup.LayoutParams, etc.)
val resId = DimenSdp.sdpRes(context, 16)

// Inverter shortcuts
val adaptive = DimenSdp.hdpLw(context, 50)    // Height → Width in Landscape

// Facilitators
val rotated = DimenSdp.sdpRotate(context, 30, 45)
val rotatedPlainPx = DimenSdp.sdpRotatePlain(context, DimenSdp.sdp(context, 30), DimenSdp.sdp(context, 20))
// Or: val rotatedPlainPx = DimenSdp.sdp(context, 30).sdpRotatePlain(context, DimenSdp.sdp(context, 20))
val rotatedPlainSp = DimenSsp.sspRotatePlain(context, DimenSsp.ssp(context, 16), DimenSsp.ssp(context, 14))
val modeVal = DimenSdp.sdpMode(context, 30, 200, UiModeType.TELEVISION)
val qualVal = DimenSdp.sdpQualifier(context, 30, 80, DpQualifier.SMALL_WIDTH, 600)

// DimenScaled builder
val dynamicPx = DimenSdp.scaled(16)
    .screen(UiModeType.TELEVISION, 32)
    .screen(DpQualifier.SMALL_WIDTH, 600, 24)
    .screen(Orientation.LANDSCAPE, 12)
    .sdp(context)

// Physical units
val dpFromCm = DimenPhysicalUnits.toDpFromCm(2.5f, resources)
```

### 4. Java (Code Level)

```java
// Core
float paddingPx = DimenSdp.sdp(context, 16);
float paddingArPx = DimenSdp.sdpa(context, 16);
int resId = DimenSdp.sdpRes(context, 16);

// Scalable Sp
float fontSizePx = DimenSsp.ssp(context, 16);
float fontArPx = DimenSsp.sspa(context, 16);
int fontResId = DimenSsp.sspRes(context, 16);

// Inverter shortcuts
float adaptive = DimenSdp.hdpLw(context, 50);

// Plain rotation (pre-resolved px, no resource lookup inside the facilitator)
float rotatedPlain = DimenSdp.sdpRotatePlain(context, DimenSdp.sdp(context, 30), DimenSdp.sdp(context, 20));

// DimenScaled builder (uses @JvmStatic + @JvmOverloads)
DimenScaled scaled = DimenSdp.scaled(16)
    .screen(UiModeType.TELEVISION, 32)
    .screen(DpQualifier.SMALL_WIDTH, 600, 24)
    .screen(Orientation.LANDSCAPE, 12);

float result = scaled.sdp(context);
int resResult = scaled.sdpRes(context);
```

### 5. Physical Units

```kotlin
// Compose extensions
val widthMm = 10.mm       // 10mm → Dp
val widthCm = 2.5f.cm     // 2.5cm → Dp
val widthIn = 1.inch       // 1 inch → Dp

// Code level
DimenPhysicalUnits.toDpFromMm(25f, resources)
DimenPhysicalUnits.toDpFromCm(2.5f, resources)
DimenPhysicalUnits.toDpFromInch(1f, resources)
```

<br/>
<p align="center">
  <img src="IMAGES/screenshot.png" alt="Layout example" width="25%" />
</p>
<br/>

---

## ✨ What's New in Version 3.3.0

| Feature | Description |
|---------|-------------|
| **Text without font scale (Compose)** | `sem`, `hem` and `wem` cancel the font scale exactly on Android 14 and later, where the system scales large text less than small text |
| **Example app** | Kotlin and Java screens for every feature |

---

## ✨ What's New in Version 3.2.0

| Feature | Description |
|---------|-------------|
| **Compose version compatibility** | Compose is now `compileOnly` — the library no longer pins a Compose version, so it works with any Compose BOM the app chooses and removes `class/function not found` errors |

---

## ✨ What's New in Version 3.1.7

| Feature | Description |
|---------|-------------|
| **Aspect-ratio APIs (`*a`)** | Compose and code: `.sdpa` / `.hdpa` / `.wdpa` / `.sspa` (and `DimenSdp` / `DimenSsp` equivalents) apply aspect-ratio adjustment on top of the scaled `@dimen` value |
| **Physical units (code)** | `DimenPhysicalUnits` converts mm / cm / inch to Dp, Px, and Sp correctly |
| **Sample app** | Compose and Kotlin samples compare baseline vs aspect-ratio scaling |
| **Code-Level API** | Full `DimenSdp` / `DimenSsp` for Java & Kotlin outside XML and Compose |
| **Inverter Shortcuts** | `.sdpPh`, `.sdpLw`, `.hdpLw`, `.wdpLh`, and related orientation-aware switches |
| **Facilitators** | `sdpRotate`, `sdpMode`, `sdpQualifier`, `sdpScreen` (+ hdp/wdp/ssp variants) |
| **DimenScaled Builder** | Priority-based chains with `UiModeType`, `DpQualifier`, `Orientation`, and `Inverter` |
| **Foldable Detection** | `FoldingFeature` via Jetpack WindowManager |
| **UiModeType** | `NORMAL`, `TELEVISION`, `CAR`, `WATCH`, `FOLD_OPEN`, `FOLD_HALF`, `FLIP_OPEN`, `FLIP_HALF` |
| **Sp & TextUnit** | Scalable Sp in Compose and code, with or without system font scale |

---

## 🧮 Why Pre-Calculated Scales?

Most responsive Android solutions use runtime calculations to convert dimensions — multiplying density, screen metrics, or ratios on every frame or measure pass. **AppDimens takes a fundamentally different approach:**

### The Problem with Runtime Calculations

```kotlin
// ❌ Runtime calculation approach (common in other libraries)
fun scaledDp(value: Int): Float {
    val screenWidth = resources.displayMetrics.widthPixels
    val baseWidth = 360f // arbitrary "design" base
    return value * (screenWidth / baseWidth) // calculated EVERY call
}
```

This has several issues:
- **Calculated on every call** — no caching guarantee, wasted CPU cycles
- **Arbitrary base width** — the "360dp design base" is a guess that doesn't match all devices
- **Mixed units** — `widthPixels` is in pixels and the base is in dp, so the result also depends on the screen density
- **No qualifier awareness** — ignores Android's built-in resource qualifier system (`values-sw600dp`, `values-h800dp`, etc.)

### The AppDimens Solution: Pre-Calculated + Qualifier-Aware

AppDimens provides **thousands of `@dimen` resources** calculated ahead of time, one set for each qualifier step:

```
res/
├── values/           → Reference: a 300dp-wide window, `_16sdp` = 16
├── values-sw360dp/   → Phones, `_16sdp` = 19.2
├── values-sw600dp/   → 7" tablets, `_16sdp` = 32
├── values-sw720dp/   → 10" tablets, `_16sdp` = 38.4
├── values-sw1080dp/  → TVs and large screens, `_16sdp` = 57.6
├── values-hNdp/      → The same steps for the window height (`_16hdp`)
├── values-wNdp/      → The same steps for the window width (`_16wdp`)
└── ...               → 358 directories for each of sw, h and w
```

Each value is `token × N / 300`, where `N` is the size in the directory name: the same linear formula as `sdp` in every AppDimens library. The steps are at most 15dp apart, and Android picks the largest one that is not greater than the window, so a value is never larger than the exact result and stays within one step of it.

For curves that grow more slowly on large screens (auto, power, logarithmic, fluid and others), use [`appdimens-dynamic`](https://github.com/bodenberg/appdimens-dynamic).

### Why This Matters

| Aspect | Ad-hoc Runtime Calculation | AppDimens Pre-Calculated |
|--------|-------------------|-------------------------|
| **CPU Cost** | Calculated every call | Calculated before the build; at runtime Android only looks the resource up |
| **Scaling** | Depends on each implementation | Linear on a fixed 300dp reference, in steps of at most 15dp |
| **Android Integration** | Bypasses the resource system | Uses native `@dimen` resources and qualifiers |
| **Caching** | Depends on implementation | Natively cached by Android Framework |
| **Orientation Handling** | Manual code required | `hdp` and `wdp` follow the window by themselves; inverters (`sdpPh`, `sdpLw`, …) swap the axis |
| **Predictability** | Any value in between | One known value per step, readable in the XML |

---

## ⚡ Performance

### XML
`@dimen/_16sdp` (and hdp/wdp) values are selected by the Android resource system. Layout inflation cost matches any other `@dimen` reference.

### Compose
`.sdp` / `.hdp` / `.wdp` / `.ssp` resolve through `dimensionResource()` with cached resource IDs. Default paths avoid observing unrelated configuration fields; inverter and aspect-ratio variants observe only the metrics they need. Returning equal `Dp` / `TextUnit` values avoids downstream recomposition when nothing dimension-related changed.

### Code
`DimenSdp.sdp(context, value)` and `DimenSsp.ssp(context, value)` resolve via cached `getIdentifier` plus `getDimension`. Aspect-ratio factors are memoized per `(smallestScreenWidthDp, screenWidthDp, screenHeightDp, densityDpi)`.

---

## 📖 How It Works

### Three Scaling Axes

| Qualifier | Extension | Resource | Based On |
|-----------|-----------|----------|----------|
| **SDP** | `.sdp` | `@dimen/_16sdp` | `smallestScreenWidthDp` — the smaller of width/height, independent of orientation |
| **HDP** | `.hdp` | `@dimen/_16hdp` | `screenHeightDp` — the current screen height in dp |
| **WDP** | `.wdp` | `@dimen/_16wdp` | `screenWidthDp` — the current screen width in dp |

### Resource Naming Convention

```
_[minus]{value}{qualifier}dp

Examples:
  _16sdp      →  16dp scaled by Smallest Width
  _100wdp     →  100dp scaled by Width
  _50hdp      →  50dp scaled by Height
  _minus8sdp  →  -8dp (negative value)
```

Range: **-300 to 600** for all qualifiers.

### Conditional Dimension Resolution

The **DimenScaled** builder uses a priority system:

| Priority | Condition | Example |
|----------|-----------|---------|
| **1** (most specific) | `UiModeType` + `DpQualifier` + `Orientation` | TV with sw≥600 in Landscape |
| **2** | `UiModeType` + `Orientation` | Any TV device |
| **3** | `DpQualifier` + `Orientation` | sw≥600 regardless of device type |
| **4** (least specific) | `Orientation` only | Landscape orientation |

Higher-priority rules are checked first. Within the same priority, larger qualifier values are checked before smaller ones (e.g., sw720 before sw600).

### Inverter System

Inverters solve the problem of dimension semantics changing with rotation:

| Inverter | Behavior |
|----------|----------|
| `PH_TO_LW` | Portrait Height → Landscape Width |
| `PW_TO_LH` | Portrait Width → Landscape Height |
| `LH_TO_PW` | Landscape Height → Portrait Width |
| `LW_TO_PH` | Landscape Width → Portrait Height |
| `SW_TO_LH` | Smallest Width → Landscape Height |
| `SW_TO_LW` | Smallest Width → Landscape Width |
| `SW_TO_PH` | Smallest Width → Portrait Height |
| `SW_TO_PW` | Smallest Width → Portrait Width |

### UiModeType Detection

AppDimens detects the device form factor using Android's `Configuration.uiMode` combined with Jetpack WindowManager's `FoldingFeature`:

| Type | Detection |
|------|-----------|
| `NORMAL` | Standard phones and tablets |
| `TELEVISION` | Android TV / Leanback devices |
| `CAR` | Android Auto |
| `WATCH` | Wear OS |
| `FOLD_OPEN` | Foldable fully open (via `FoldingFeature.state == FLAT`) |
| `FOLD_HALF` | Foldable half-opened (via `FoldingFeature.state == HALF_OPENED`, horizontal hinge) |
| `FLIP_OPEN` | Flip phone fully open (via `FoldingFeature.state == FLAT`, vertical hinge) |
| `FLIP_HALF` | Flip phone half-opened (via `FoldingFeature.state == HALF_OPENED`, vertical hinge) |

---

## 🏆 Why AppDimens is More Complete

| Feature | AppDimens | intuit-sdp | sdp-android |
|---------|-----------|------------|-------------|
| SDP (Smallest Width) | ✅ | ✅ | ✅ |
| HDP (Height) | ✅ | ❌ | ❌ |
| WDP (Width) | ✅ | ❌ | ❌ |
| SSP | ✅ | ❌ | ❌ |
| Range | -300 to 600 | -60 to 600 | 1 to 600 |
| Negative values | ✅ | ✅ | ❌ |
| Compose extensions | ✅ `.sdp`, `.hdp`, `.wdp` | ❌ | ❌ |
| Code-level API (Kotlin/Java) | ✅ `DimenSdp/DimenSsp` object | ❌ | ❌ |
| Orientation inverters | ✅ 8 inverter types | ❌ | ❌ |
| Conditional builder | ✅ `DimenScaled/DimenSspScaled` | ❌ | ❌ |
| UiModeType detection | ✅ TV, Car, Watch, Foldable | ❌ | ❌ |
| Foldable device support | ✅ Fold/Flip + Half-Open | ❌ | ❌ |
| Physical units | ✅ mm, cm, inches | ❌ | ❌ |
| Facilitator functions | ✅ rotate, mode, qualifier, screen | ❌ | ❌ |
| Qualifier directories | 1,074 (358 per axis) | ~10 | ~10 |

---

## 🚀 Advantages

1. **Zero Configuration** — Works out of the box. No setup, no initialization, no base resolution to configure.
2. **Accelerated Development** — Eliminates the need to create massive manual `dimens.xml` files for every screen category.
3. **Triple Axis Scaling** — SDP + HDP + WDP cover every layout scenario, unlike single-axis alternatives.
4. **Hybrid Integration** — Works identically in XML, Jetpack Compose, and programmatic Kotlin/Java code.
5. **Device-Aware** — Built-in detection for TV, Car, Watch, Foldable, and Flip devices with automatic dimension adaptation.
6. **Predictable Values** — Every value is `token × step / 300`, written in the XML and easy to check.
7. **Low Runtime Cost** — Values are calculated before the build; at runtime Android only looks the resource up.
8. **Full Range** — `-300` to `600` with negative value support for margins, offsets, and animations.

![Extra demonstration](IMAGES/image.png)

---

## 📏 Physical Units (DimenPhysicalUnits)

Beyond relative screen scaling, AppDimens provides direct conversion of **real physical measurement units** — ensuring absolute size regardless of device density.

| Method | Input | Output | Usage |
|--------|-------|--------|-------|
| `toDpFromMm` | Millimeters | Dp | `DimenPhysicalUnits.toDpFromMm(25f, resources)` |
| `toDpFromCm` | Centimeters | Dp | `DimenPhysicalUnits.toDpFromCm(2.5f, resources)` |
| `toDpFromInch` | Inches | Dp | `DimenPhysicalUnits.toDpFromInch(1f, resources)` |

Compose extensions: `10.mm`, `2.5f.cm`, `1.inch` → `Dp` values directly.

---

> [!IMPORTANT]
> **Recommended: Export as AAB (Android App Bundle)**
> Since AppDimens generates thousands of pre-calculated `@dimen` resources to cover every screen variation, your APK size might increase. By exporting your app as an **AAB**, Google Play will automatically strip out all dimension resources that aren't specific to the user's device, ensuring the final download is as small as possible.

*Created with the best responsive layout practices for the Android ecosystem.*

<!-- appdimens-family:begin (maintained in bodenberg/appdimens tools/family_block.py) -->
## 🌍 AppDimens family

Same token names and the same math on every platform — [hub](https://github.com/bodenberg/appdimens) · [AI agent skills](https://github.com/bodenberg/appdimens-skills) · [custom strategies](https://github.com/bodenberg/appdimens/blob/main/DOCS/CUSTOM.md) (one JSON for every platform).

| Platform | Library | Scaled `16` |
|---|---|---|
| Android — Jetpack Compose, Views, Java | [appdimens-dynamic](https://github.com/bodenberg/appdimens-dynamic) | `16.sdp` · `16.sdp(context)` |
| Android — XML resources | **appdimens-sdps** (this repository) | `@dimen/_16sdp` |
| Android — XML text sizes | [appdimens-ssps](https://github.com/bodenberg/appdimens-ssps) | `@dimen/_16ssp` |
| Kotlin / Compose Multiplatform | [appdimens-kmp](https://github.com/bodenberg/appdimens-kmp) | `16.sdp` |
| iOS · macOS — SwiftUI, UIKit, AppKit, Metal | [appdimens-ios](https://github.com/bodenberg/appdimens-ios) | `16.sdp` |
| Flutter | [appdimens-flutter](https://github.com/bodenberg/appdimens-flutter) | `16.sdp` |
| React Native / Expo | [appdimens-react-native](https://github.com/bodenberg/appdimens-react-native) | `sdp(16)` |
| Web — HTML/CSS, React, Vue, Svelte, Angular | [appdimens-web](https://github.com/bodenberg/appdimens-web) | `sdp(16)` · `16sdp` |
| .NET — MAUI, WPF, WinForms, WinUI, Android | [appdimens-net-binding](https://github.com/bodenberg/appdimens-net-binding) | `16.Sdp()` · `{sdp:16}` |
| Qt 5/6 — QML, Widgets | [appdimens-qt](https://github.com/bodenberg/appdimens-qt) | `AppDimens.sdp(16)` · `16_sdp` |
| GTK 3/4 and portable C99 | [appdimens-gtk](https://github.com/bodenberg/appdimens-gtk) | `16sdp` (CSS) · `ad_sdp(&m, 16)` |
| LVGL 8/9 — MCUs, embedded Linux | [appdimens-lvgl](https://github.com/bodenberg/appdimens-lvgl) | `lv_ad_sdp(16)` |
| Roku — BrightScript / SceneGraph | [appdimens-roku](https://github.com/bodenberg/appdimens-roku) | `sdp(16)` · `ad.sdp(16)` |
| Python — Tkinter, Qt, Kivy, pygame, Blender | [appdimens-py](https://github.com/bodenberg/appdimens-py) | `ad.sdp(16)` |
| PHP — Laravel, Symfony, WordPress | [appdimens-php](https://github.com/bodenberg/appdimens-php) | `$d->sdp(16)` · `16sdp` |
| Rust — egui, iced, Slint, Bevy, embedded | [appdimens-rust](https://github.com/bodenberg/appdimens-rust) | `d.sdp(16.0)` |
| HarmonyOS — ArkTS, ArkUI | [appdimens-harmonyos](https://github.com/bodenberg/appdimens-harmonyos) | `sdp(16)` |
| Go — Fyne, Gio, Ebitengine | [appdimens-go](https://github.com/bodenberg/appdimens-go) | `d.Sdp(16)` |
| Games — Unity, Unreal, Godot, C/C++, .NET, Android | [appdimens-games](https://github.com/bodenberg/appdimens-games) | `64f.ASdp()` · `AppDimens.asdp(64)` · `appdimens::asdp(64)` |

<!-- appdimens-family:end -->
