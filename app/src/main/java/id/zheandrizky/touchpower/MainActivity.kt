package id.zheandrizky.touchpower

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val screen = TextView(this).apply {
            text = "TouchPower\nProject berhasil dibuat."
            textSize = 22f
            gravity = Gravity.CENTER
        }

        setContentView(screen)
    }
}
