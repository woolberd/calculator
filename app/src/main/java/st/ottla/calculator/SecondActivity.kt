package st.ottla.calculator

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SecondActivity : AppCompatActivity() {

    private var num1: Double = 0.0
    private var num2: Double = 0.0

    private lateinit var btnAdd: Button
    private lateinit var btnSubtract: Button
    private lateinit var btnMultiply: Button
    private lateinit var btnDivide: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.second)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        getNumbersFromIntent()
        initButtons()
        setButtonListeners()
    }

    private fun getNumbersFromIntent() {
        num1 = intent.getDoubleExtra("num1", 0.0)
        num2 = intent.getDoubleExtra("num2", 0.0)
    }

    private fun initButtons() {
        btnAdd = findViewById(R.id.btnAdd)
        btnSubtract = findViewById(R.id.btnSubtract)
        btnMultiply = findViewById(R.id.btnMultiply)
        btnDivide = findViewById(R.id.btnDivide)
    }

    private fun setButtonListeners() {
        btnAdd.setOnClickListener { handleOperation(Operation.ADD) }
        btnSubtract.setOnClickListener { handleOperation(Operation.SUBTRACT) }
        btnMultiply.setOnClickListener { handleOperation(Operation.MULTIPLY) }
        btnDivide.setOnClickListener { handleOperation(Operation.DIVIDE) }
    }

    private fun handleOperation(op: Operation) {
        val result = when (op) {
            Operation.ADD -> num1 + num2
            Operation.SUBTRACT -> num1 - num2
            Operation.MULTIPLY -> num1 * num2
            Operation.DIVIDE -> if (num2 != 0.0) num1 / num2 else Double.NaN
        }
        returnResult(result)
    }

    private fun returnResult(result: Double) {
        val intent = intent
        intent.putExtra("result", result)
        setResult(Activity.RESULT_OK, intent)
        finish()
    }

    private enum class Operation {
        ADD, SUBTRACT, MULTIPLY, DIVIDE
    }
}
