package com.example.calculadoraanimales

import android.os.Bundle
import android.widget.ImageButton
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.slider.Slider
import kotlin.math.roundToInt

class MainActivity : AppCompatActivity() {

    lateinit var cvGato : CardView
    lateinit var cvPerro : CardView
    lateinit var btnPlus : FloatingActionButton
    lateinit var btnMinus : FloatingActionButton
    lateinit var tvPeso : TextView
    lateinit var tvEdad : TextView
    lateinit var tvComida : TextView
    lateinit var sliderPeso : Slider
    var tipoAnimal : String = ""
    var pesoNuevo : Int = 0
    var newEdad : Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        initComponents()
        initListeners()
    }

    fun initComponents(){
        cvGato = findViewById(R.id.cvGato)
        cvPerro = findViewById(R.id.cvPerro)
        btnPlus = findViewById(R.id.btnPlus)
        btnMinus = findViewById(R.id.btnMinus)
        tvPeso = findViewById(R.id.tvPeso)
        tvComida = findViewById(R.id.tvComida)
        tvEdad = findViewById(R.id.tvEdad)
        sliderPeso = findViewById(R.id.sliderPeso)
    }

    fun initListeners(){
        btnMinus.setOnClickListener {
            updateEdad("-")
        }
        btnPlus.setOnClickListener {
            updateEdad("+")
        }
        cvPerro.setOnClickListener {
            cvPerro.setBackgroundColor(ContextCompat.getColor(cvPerro.context, R.color.CalculatorBackgroundSelected))
            cvGato.setBackgroundColor(ContextCompat.getColor(cvGato.context, R.color.CalculatorBackgroundLight))
            tipoAnimal = "Perro"
            changeFood()
        }
        cvGato.setOnClickListener {
            cvPerro.setBackgroundColor(ContextCompat.getColor(cvPerro.context, R.color.CalculatorBackgroundLight))
            cvGato.setBackgroundColor(ContextCompat.getColor(cvGato.context, R.color.CalculatorBackgroundSelected))
            tipoAnimal = "Gato"
            changeFood()
        }
        sliderPeso.addOnChangeListener { slider, value, fromUser ->
            updatePeso()
        }
    }

    fun updatePeso(){
        pesoNuevo = sliderPeso.value.roundToInt()
        tvPeso.text = pesoNuevo.toString()
        changeFood()
    }

    fun updateEdad(sign : String){
        when(sign){
            "+"->{
                newEdad = tvEdad.text.toString().toInt() + 1
                tvEdad.text = newEdad.toString()
            }
            "-"->{
                newEdad = tvEdad.text.toString().toInt() - 1
                if(newEdad<=0){
                    newEdad = 0
                }
                tvEdad.text = newEdad.toString()
            }
            else -> {}
        }
        changeFood()
    }

    fun changeFood(){
        val comidaFinal : Int
        when(tipoAnimal){
            "Perro"->{
                when{
                    newEdad >= 0 && newEdad <= 3 -> {
                        comidaFinal = ((newEdad + pesoNuevo)*0.3).toInt()
                    }
                    newEdad >= 4 && newEdad <= 8 -> {
                        comidaFinal = ((newEdad + pesoNuevo)*0.8).toInt()
                    }
                    else -> {
                        comidaFinal = (newEdad + pesoNuevo)
                    }
                }
            }
            "Gato"->{
                when{
                    newEdad >= 0 && newEdad <= 3 -> {
                        comidaFinal = ((newEdad + pesoNuevo)*0.1).toInt()
                    }
                    newEdad >= 4 && newEdad <= 8 -> {
                        comidaFinal = ((newEdad + pesoNuevo)*0.4).toInt()
                    }
                    else -> {
                        comidaFinal = ((newEdad + pesoNuevo)*0.8).toInt()
                    }
                }
            }
            else -> comidaFinal = 0
        }
        tvComida.text = comidaFinal.toString()
    }
}