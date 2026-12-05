#include <HijelHID_BLEKeyboard.h>

#define btn_azul 13
#define btn_vermelho 12

#define AZUL KEY_F
#define VERMELHO KEY_G

HijelHID_BLEKeyboard bleKeyboard("ESP32 Nicolas", "Fabricante", 100);

bool azul = false, vermelho = false;
bool wasReady = false;

void updateKey(bool want, bool &state, uint8_t key, const char *name) {
  if (want == state) return;

  if (want) {
    bleKeyboard.press(key);
    Serial.printf("%s pressionado\n", name);
  } else {
    bleKeyboard.release(key);
    Serial.printf("%s solto\n", name);
  }
  state = want;
}

void setup() {
  Serial.begin(115200);
  pinMode(btn_azul, INPUT_PULLUP);
  pinMode(btn_vermelho, INPUT_PULLUP);

  bleKeyboard.setLogLevel(HIDLogLevel::Normal); // mostra conexão/pareamento no Serial
  bleKeyboard.begin();
  Serial.println("Esp32 ligado.");
}

void loop() {
  bool ready = bleKeyboard.isPaired();

  if (!ready) {
    if (wasReady) Serial.println("Desconectado.");
    wasReady = false;
    azul = vermelho = false;
    delay(10);
    return;
  }

  if (!wasReady) {
    Serial.println("Conectado e pareado.");
    bleKeyboard.releaseAll();   // começa limpo
    wasReady = true;
  }

  updateKey(digitalRead(btn_azul) == LOW,     azul,     AZUL,     "Azul");
  updateKey(digitalRead(btn_vermelho) == LOW, vermelho, VERMELHO, "Vermelho");

  delay(10);
}
