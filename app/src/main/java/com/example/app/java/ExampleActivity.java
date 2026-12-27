/**
 * @author Bodenberg
 * GIT: https://github.com/bodenberg/appdimens-sdps.git
 *
 * EN Java ExampleActivity — Comprehensive demo of all AppDimens SDP code features from Java.
 * PT Java ExampleActivity — Demonstração completa de todos os recursos do AppDimens SDP via Java.
 */
package com.example.app.java;

import android.os.Bundle;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;

import com.appdimens.sdps.code.DimenPhysicalUnits;
import com.appdimens.sdps.code.DimenSdp;
import com.appdimens.sdps.code.DimenSsp;
import com.appdimens.sdps.code.DimenScaled;
import com.appdimens.sdps.common.DpQualifier;
import com.appdimens.sdps.common.Orientation;
import com.appdimens.sdps.common.UiModeType;
import com.example.app.databinding.ActivitySdpBinding;

public class ExampleActivity extends AppCompatActivity {

    private static final String TAG = "AppDimensJavaExample";

    private ActivitySdpBinding binding;

    // EN Shows each result on the screen and in Logcat.
    // PT Mostra cada resultado na tela e no Logcat.
    private void show(String line) {
        Log.d(TAG, line);
        binding.results.append(line + "\n");
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // EN Data Binding Setup
        // PT Configuração do Data Binding
        binding = ActivitySdpBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // ╔══════════════════════════════════════════════════════════════╗
        // ║ 1. CORE FUNCTIONS — getDimensionInPx / getResourceId       ║
        // ╚══════════════════════════════════════════════════════════════╝

        // EN Get dimension value in pixels using different qualifiers.
        // PT Obtém o valor da dimensão em pixels usando diferentes qualificadores.
        float sdp25px = DimenSdp.getDimensionInPx(this, DpQualifier.SMALL_WIDTH, 25);
        float hdp25px = DimenSdp.getDimensionInPx(this, DpQualifier.HEIGHT, 25);
        float wdp25px = DimenSdp.getDimensionInPx(this, DpQualifier.WIDTH, 25);
        show("1. Core — 25.sdp=" + sdp25px + "px, 25.hdp=" + hdp25px + "px, 25.wdp=" + wdp25px + "px");

        // EN Get resource IDs (useful for Views, TextViews, etc.)
        // PT Obtém IDs de recurso (útil para Views, TextViews, etc.)
        int sdp25Res = DimenSdp.getResourceId(this, DpQualifier.SMALL_WIDTH, 25);
        int hdp25Res = DimenSdp.getResourceId(this, DpQualifier.HEIGHT, 25);
        int wdp25Res = DimenSdp.getResourceId(this, DpQualifier.WIDTH, 25);
        show("1. Core Res — sdpRes=" + sdp25Res + ", hdpRes=" + hdp25Res + ", wdpRes=" + wdp25Res);

        // ╔══════════════════════════════════════════════════════════════╗
        // ║ 2. SHORTCUT FUNCTIONS — sdp / hdp / wdp                    ║
        // ╚══════════════════════════════════════════════════════════════╝

        // EN Quick shortcuts — equivalent to getDimensionInPx but shorter syntax.
        // PT Atalhos rápidos — equivalentes ao getDimensionInPx mas com sintaxe mais curta.
        float sdp16 = DimenSdp.sdp(this, 16);   // EN Smallest Width based / PT Baseado na menor largura
        float hdp32 = DimenSdp.hdp(this, 32);   // EN Height based / PT Baseado na altura
        float wdp100 = DimenSdp.wdp(this, 100); // EN Width based / PT Baseado na largura
        show("2. Shortcuts — sdp(16)=" + sdp16 + "px, hdp(32)=" + hdp32 + "px, wdp(100)=" + wdp100 + "px");

        // EN Resource ID shortcuts
        // PT Atalhos de ID de recurso
        int sdp16Res = DimenSdp.sdpRes(this, 16);
        int hdp32Res = DimenSdp.hdpRes(this, 32);
        int wdp100Res = DimenSdp.wdpRes(this, 100);
        show("2. Shortcuts Res — sdpRes(16)=" + sdp16Res + ", hdpRes(32)=" + hdp32Res + ", wdpRes(100)=" + wdp100Res);

        // ╔══════════════════════════════════════════════════════════════╗
        // ║ 3. INVERTER SHORTCUTS — sdpPh / sdpLw / hdpLw / wdpLh     ║
        // ╚══════════════════════════════════════════════════════════════╝

        // EN Inverter shortcuts: orientation-aware dimension switching.
        // PT Atalhos inversores: troca de dimensão com base na orientação.

        // EN sdpPh: Smallest Width by default, but in Portrait → Height (hDP)
        // PT sdpPh: Menor largura por padrão, mas em Retrato → Altura (hDP)
        float sdpPh30 = DimenSdp.sdpPh(this, 30);
        show("3. Inverter — sdpPh(30)=" + sdpPh30 + "px");

        // EN sdpLw: Smallest Width by default, but in Landscape → Width (wDP)
        // PT sdpLw: Menor largura por padrão, mas em Paisagem → Largura (wDP)
        float sdpLw30 = DimenSdp.sdpLw(this, 30);
        show("3. Inverter — sdpLw(30)=" + sdpLw30 + "px");

        // EN hdpLw: Height by default, but in Landscape → Width (wDP)
        // PT hdpLw: Altura por padrão, mas em Paisagem → Largura (wDP)
        float hdpLw50 = DimenSdp.hdpLw(this, 50);
        show("3. Inverter — hdpLw(50)=" + hdpLw50 + "px");

        // EN wdpLh: Width by default, but in Landscape → Height (hDP)
        // PT wdpLh: Largura por padrão, mas em Paisagem → Altura (hDP)
        float wdpLh50 = DimenSdp.wdpLh(this, 50);
        show("3. Inverter — wdpLh(50)=" + wdpLh50 + "px");

        // EN Inverter resource ID variants (Res)
        // PT Variantes de ID de recurso para inversores (Res)
        int sdpPhRes30 = DimenSdp.sdpPhRes(this, 30);
        int sdpLwRes30 = DimenSdp.sdpLwRes(this, 30);
        show("3. Inverter Res — sdpPhRes(30)=" + sdpPhRes30 + ", sdpLwRes(30)=" + sdpLwRes30);

        // ╔══════════════════════════════════════════════════════════════╗
        // ║ 4. FACILITATORS — sdpRotate / sdpMode / sdpQualifier       ║
        // ╚══════════════════════════════════════════════════════════════╝

        // EN sdpRotate: Use a different value when the device is in a specific orientation.
        // PT sdpRotate: Usa um valor diferente quando o dispositivo está em uma orientação específica.
        // EN Example: 30.sdp normally, but 45.sdp (via SW) when LANDSCAPE.
        // PT Exemplo: 30.sdp normalmente, mas 45.sdp (via SW) quando PAISAGEM.
        float rotateVal = DimenSdp.sdpRotate(this, 30, 45);
        show("4. Rotate — sdpRotate(30, 45)=" + rotateVal + "px");

        // EN sdpRotate with custom qualifier and orientation:
        // PT sdpRotate com qualificador e orientação customizados:
        // EN 60.sdp default, 40 resolved as HEIGHT in PORTRAIT.
        // PT 60.sdp padrão, 40 resolvido como ALTURA em RETRATO.
        float rotateCustom = DimenSdp.sdpRotate(this, 60, 40, DpQualifier.HEIGHT, Orientation.PORTRAIT);
        show("4. Rotate Custom — sdpRotate(60, 40, HEIGHT, PORTRAIT)=" + rotateCustom + "px");

        // EN sdpRotatePlain: pre-resolved px only — no lookup inside the facilitator
        // PT sdpRotatePlain: apenas px já resolvidos — sem busca dentro do facilitador
        float rotatePlainPx = DimenSdp.sdpRotatePlain(
                this,
                DimenSdp.sdp(this, 30),
                DimenSdp.sdp(this, 20)
        );
        show("4. Rotate Plain — sdpRotatePlain(sdp(30), sdp(20))=" + rotatePlainPx + "px");

        // EN sdpMode: Use a different value based on UiModeType (TV, Car, Watch, etc.)
        // PT sdpMode: Usa um valor diferente baseado no UiModeType (TV, Carro, Relógio, etc.)
        float modeVal = DimenSdp.sdpMode(this, 30, 200, UiModeType.TELEVISION);
        show("4. Mode — sdpMode(30, 200, TV)=" + modeVal + "px (30 default, 200 on TV)");

        // EN sdpQualifier: Use a different value when a screen metric meets a threshold.
        // PT sdpQualifier: Usa um valor diferente quando uma métrica da tela atinge um limite.
        // EN 30.sdp default, but 80.sdp when smallestScreenWidthDp >= 600
        // PT 30.sdp padrão, mas 80.sdp quando smallestScreenWidthDp >= 600
        float qualifierVal = DimenSdp.sdpQualifier(this, 30, 80, DpQualifier.SMALL_WIDTH, 600);
        show("4. Qualifier — sdpQualifier(30, 80, SW, 600)=" + qualifierVal + "px");

        // EN sdpScreen: Combined UiModeType + DpQualifier condition.
        // PT sdpScreen: Condição combinada UiModeType + DpQualifier.
        // EN 30.sdp default, but 150.sdp on TV with sw >= 600
        // PT 30.sdp padrão, mas 150.sdp na TV com sw >= 600
        float screenVal = DimenSdp.sdpScreen(this, 30, 150, UiModeType.TELEVISION, DpQualifier.SMALL_WIDTH, 600);
        show("4. Screen — sdpScreen(30, 150, TV, SW, 600)=" + screenVal + "px");

        // ╔══════════════════════════════════════════════════════════════╗
        // ║ 5. DimenScaled BUILDER — Complex Conditional Chains        ║
        // ╚══════════════════════════════════════════════════════════════╝

        // EN The DimenScaled builder: define a base value and multiple conditional overrides.
        // PT O builder DimenScaled: define um valor base e múltiplas substituições condicionais.
        DimenScaled scaled = DimenSdp.scaled(100)
            // EN Priority 1: TV with smallest width >= 600 → use 250
            // PT Prioridade 1: TV com menor largura >= 600 → usar 250
            .screen(UiModeType.TELEVISION, DpQualifier.SMALL_WIDTH, 600, 250)
            // EN Priority 2: Any TV → use 500
            // PT Prioridade 2: Qualquer TV → usar 500
            .screen(UiModeType.TELEVISION, 500)
            // EN Priority 2: Foldable open → use 200
            // PT Prioridade 2: Dobrável aberto → usar 200
            .screen(UiModeType.FOLD_OPEN, 200)
            // EN Priority 3: Any device with smallest width >= 600 → use 150
            // PT Prioridade 3: Qualquer dispositivo com menor largura >= 600 → usar 150
            .screen(DpQualifier.SMALL_WIDTH, 600, 150)
            // EN Priority 4: Landscape orientation → use 120
            // PT Prioridade 4: Orientação paisagem → usar 120
            .screen(Orientation.LANDSCAPE, 120);

        // EN Resolve the final value using different qualifiers
        // PT Resolve o valor final usando diferentes qualificadores
        float scaledSdp = scaled.sdp(this);     // EN Resolves using smallest width / PT Resolve usando menor largura
        float scaledHdp = scaled.hdp(this);     // EN Resolves using height / PT Resolve usando altura
        float scaledWdp = scaled.wdp(this);     // EN Resolves using width / PT Resolve usando largura
        show("5. DimenScaled — sdp=" + scaledSdp + "px, hdp=" + scaledHdp + "px, wdp=" + scaledWdp + "px");

        // EN Can also get resource IDs from DimenScaled
        // PT Também pode obter IDs de recurso do DimenScaled
        int scaledSdpRes = scaled.sdpRes(this);
        show("5. DimenScaled Res — sdpRes=" + scaledSdpRes);

        // ╔══════════════════════════════════════════════════════════════╗
        // ║ 6. PHYSICAL UNITS — DimenPhysicalUnits                     ║
        // ╚══════════════════════════════════════════════════════════════╝

        // EN Convert physical units (cm, mm, inches) to dp.
        // PT Converte unidades físicas (cm, mm, polegadas) para dp.
        float dpFromCm = DimenPhysicalUnits.toDpFromCm(2.5f, getResources());
        float dpFromMm = DimenPhysicalUnits.toDpFromMm(25f, getResources());
        float dpFromIn = DimenPhysicalUnits.toDpFromInch(1f, getResources());
        show("6. Physical — 2.5cm=" + dpFromCm + "dp, 25mm=" + dpFromMm + "dp, 1in=" + dpFromIn + "dp");

        // ╔══════════════════════════════════════════════════════════════╗
        // ║ 7. TEXT — ssp follows the user's font scale, sem does not   ║
        // ╚══════════════════════════════════════════════════════════════╝

        // EN Change the font size in the system settings and open this screen again.
        // PT Mude o tamanho da fonte nas configurações do sistema e abra esta tela de novo.
        show("7. Text — ssp(16)=" + DimenSsp.ssp(this, 16) + "px, sem(16)=" + DimenSsp.sem(this, 16) + "px, fontScale=" + getResources().getConfiguration().fontScale);

        // ╔══════════════════════════════════════════════════════════════╗
        // ║ 8. XML RESOURCE USAGE — Using dimens directly in XML       ║
        // ╚══════════════════════════════════════════════════════════════╝

        // EN In XML layouts, you can use dimension resources directly:
        // PT Em layouts XML, você pode usar recursos de dimensão diretamente:
        //
        // android:layout_width="@dimen/_50sdp"   ← Smallest Width based
        // android:layout_height="@dimen/_50hdp"   ← Height based
        // android:padding="@dimen/_16wdp"         ← Width based
        // android:textSize="@dimen/_14ssp"        ← Scalable SP (font)
        //
        // EN See activity_sdp.xml for a complete XML example.
        // PT Veja activity_sdp.xml para um exemplo completo em XML.
    }
}