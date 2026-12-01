import androidx.biometric.BiometricPrompt

class LoginFragment : Fragment() {
    private lateinit var biometricPrompt: BiometricPrompt

    fun unlockUiOnly(info: BiometricPrompt.PromptInfo) {
        val prompt = BiometricPrompt(this, executor, callback)
        // ruleid: kotlin-android-biometricprompt-without-cryptoobject
        prompt.authenticate(info)
    }

    fun unlockField(info: BiometricPrompt.PromptInfo) {
        // ruleid: kotlin-android-biometricprompt-without-cryptoobject
        biometricPrompt.authenticate(info)
    }

    fun unlockWithKey(info: BiometricPrompt.PromptInfo, cipher: Cipher) {
        val prompt = BiometricPrompt(this, executor, callback)
        // ok: kotlin-android-biometricprompt-without-cryptoobject
        prompt.authenticate(info, BiometricPrompt.CryptoObject(cipher))
    }

    fun unrelated(client: AuthClient, creds: Credentials) {
        // ok: kotlin-android-biometricprompt-without-cryptoobject
        client.authenticate(creds)
    }
}
