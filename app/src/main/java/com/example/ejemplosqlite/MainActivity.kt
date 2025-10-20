package com.example.ejemplosqlite

import android.content.ContentValues
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.toString

class MainActivity : AppCompatActivity() {
    lateinit var edt1: EditText
    lateinit var edt2: EditText
    lateinit var btn1: Button
    lateinit var btn2: Button
    lateinit var datosArray: Array<String?>
    //Componentes del SQL
    var adminSQLite: AdminSQLite?=null
    var conector: SQLiteDatabase?=null
    var datos: ContentValues?=null
    var fila: Cursor?=null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        edt1=findViewById(R.id.edtext1)
        edt2=findViewById(R.id.edtext2)
        btn1=findViewById(R.id.btn1)
        btn2=findViewById(R.id.btn2)
        btn1.setOnClickListener {
            adminSQLite = AdminSQLite(this@MainActivity, "escuela", 1)
            conector = adminSQLite?.writableDatabase

            //DataSet
            datos = ContentValues()
            //Sacar datos
            datos?.put("matricula", edt1.text.toString())
            datos?.put("nombre", edt2.text.toString())
            //conectar a la bd
            conector?.insert("alumnos",null,datos)
            conector?.close()
        }

        btn2.setOnClickListener {
            adminSQLite = AdminSQLite(this@MainActivity, "escuela", 1)
            conector = adminSQLite?.readableDatabase

            fila = conector?.rawQuery("select * from alumnos",null)
            datosArray = arrayOfNulls(fila!!.count)
            var i:Int=0
            while (fila!!.moveToNext()){
                datosArray[i]=fila?.getString(1).toString()
                i++
            }
            var builder = AlertDialog.Builder(this@MainActivity)
            builder.setTitle("Alumnos inscritos")
                .setItems(datosArray){dialog, pos ->
                    Toast.makeText(this@MainActivity, datosArray[pos].toString(), Toast.LENGTH_SHORT).show()

                }
            builder.create().show()

        }
    }
}