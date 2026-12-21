override fun onConsoleMessage(consoleMessage: android.webkit.ConsoleMessage?): Boolean {
    if (consoleMessage?.messageLevel() == android.webkit.ConsoleMessage.MessageLevel.ERROR) {
        android.widget.Toast.makeText(
            this@MainActivity,
            "JS: ${consoleMessage.message()} (linha ${consoleMessage.lineNumber()})",
            android.widget.Toast.LENGTH_LONG
        ).show()
    }
    return true
}
