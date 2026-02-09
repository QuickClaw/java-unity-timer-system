package com.batu.game.ui;

import com.batu.game.storage.KeyValueStorage;
import com.batu.game.time.TimeFormatter;
import com.batu.game.ui.components.Icon;
import com.batu.game.ui.components.TextLabel;

public class MainMenuTimerService {

    private float levelTimer;

    // Kaydedilecek süre anahtarı
    private final String levelTimerKey;

    // Level adı (UI için)
    private final String levelName;

    // Tick (onay) ikonu
    private final Icon tickIcon;

    // Süre yazısını gösteren UI label
    private final TextLabel timerLabel;

    public MainMenuTimerService(
            String levelTimerKey,
            String levelName,
            Icon tickIcon,
            TextLabel timerLabel
    ) {
        this.levelTimerKey = levelTimerKey;
        this.levelName = levelName;
        this.tickIcon = tickIcon;
        this.timerLabel = timerLabel;
    }

    /**
     * Yeni süreyi kaydeder.
     * Eğer eski süre varsa sadece daha iyi (daha kısa) süre ise günceller.
     */
    public void saveLevelTime(float newTimeSeconds) {

        if (KeyValueStorage.hasKey(levelTimerKey)) {
            float oldTime = KeyValueStorage.getFloat(levelTimerKey);

            // Sadece yeni süre daha kısa ise güncelle
            if (newTimeSeconds < oldTime) {
                KeyValueStorage.setFloat(levelTimerKey, newTimeSeconds);
            }

        } else {
            // İlk kez kaydediliyorsa direkt yaz
            KeyValueStorage.setFloat(levelTimerKey, newTimeSeconds);
        }

        // Kalıcı hale getir
        KeyValueStorage.save();
    }

    /**
     * Menü ekranındaki süre bilgisini başlatır.
     */
    public void initialize() {

        // Eğer kayıt varsa tick ikonunu göster
        if (KeyValueStorage.hasKey(levelTimerKey)) {
            tickIcon.setVisible(true);
        } else {
            tickIcon.setVisible(false);
        }

        // Süreyi storage'tan al
        levelTimer = KeyValueStorage.getFloat(levelTimerKey);

        // Süreyi formatla
        String formattedTime = TimeFormatter.format(levelTimer);

        // UI text'ini ayarla
        timerLabel.setText(levelName + formattedTime);
    }
}
