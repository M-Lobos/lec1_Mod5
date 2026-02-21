package com.lobosmanuel.lec1_mod5

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.lobosmanuel.lec1_mod5.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var mbinding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Se infla la vista con metodo binding en lugar de findViewById
        mbinding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(mbinding.root)
        mbinding.genProfileBtn.setOnClickListener {
            genProfile()
        }
    }

    //no usamos metodos como en java, si no PPF
    private fun genProfile(){
        //val para declarar e instanciar la variable
        val name = mbinding.editName.text.toString().trim() //se trae el valor del campo editName (editText), lo convierte en string y elimina espacios
        val ageString =mbinding.editAge.text.toString().trim()


        //revisa que no esté vacio
        if (name.isEmpty() || ageString.isEmpty()){
            mbinding.textResult.text= "Por favor complete todos los campos"
            return
        }

        //valida edad
        val age = ageString.toIntOrNull()
        if(age == null || age <= 0) {
            mbinding.textResult.text = "Edad invalida"
        }

        //valida profesion
        val profesion = when (mbinding.profileRadioBtnGroup.checkedRadioButtonId) {
            R.id.radioButtonEst -> "Estudiante"
            R.id.radioBtnDev -> "Desarrollador/a"
            R.id.radioEditProf -> "Profesor/a"

            else -> "sin especificar"
        }

        //mensaje de salida en resultado
        val msg = when {

            age in 16 ..18 -> "Hola $name! Eres un/A Joven $profesion "
            age in 18 .. 25 ->"¡Hola $name! ✨ Un/a $profesion en plena formación"
            age in 26 ..40 -> "¡Hola $name! 💼 Profesional activo/a como $profesion"
            else -> "¡Hola $name! 🎓 Con experiencia como $profesion"
        }
        mbinding.textResult.text = msg
    }

}