package st.ottla.calculator

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var etNumber1: EditText
    private lateinit var etNumber2: EditText
    private lateinit var tvResult: TextView
    private lateinit var btnCalculate: Button

    private val calculateLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            handleResult(result.data, result.resultCode)
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        initViews()
        setButtonListener()
    }

    private fun initViews() {
        etNumber1 = findViewById(R.id.etNumber1)
        etNumber2 = findViewById(R.id.etNumber2)
        tvResult = findViewById(R.id.tvResult)
        btnCalculate = findViewById(R.id.btnCalculate)
    }

    private fun setButtonListener() {
        btnCalculate.setOnClickListener {
            launchSecondActivity()
        }
    }

    private fun launchSecondActivity() {
        val num1 = etNumber1.text.toString().toDoubleOrNull() ?: 0.0
        val num2 = etNumber2.text.toString().toDoubleOrNull() ?: 0.0

        val intent = Intent(this, SecondActivity::class.java).apply {
            putExtra("num1", num1)
            putExtra("num2", num2)
        }
        calculateLauncher.launch(intent)
    }

    private fun handleResult(data: Intent?, resultCode: Int) {
        if (resultCode == RESULT_OK) {
            val calcResult = data?.getDoubleExtra("result", 0.0) ?: 0.0
            tvResult.text = "Результат: ${formatResult(calcResult)}"
        }
    }

    private fun formatResult(value: Double): String {
        return if (value % 1.0 == 0.0) {
            value.toInt().toString()
        } else {
            value.toString()
        }
    }

}
