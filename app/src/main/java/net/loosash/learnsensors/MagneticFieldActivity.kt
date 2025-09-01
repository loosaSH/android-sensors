package net.loosash.learnsensors

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.ArrayAdapter
import android.widget.Toast
import net.loosash.learnsensors.databinding.ActivityAccelerationBinding
import java.lang.Exception


class MagneticFieldActivity : AppCompatActivity(), SensorEventListener {

    companion object {
        const val TYPE:Int = Sensor.TYPE_MAGNETIC_FIELD
    }

    private lateinit var sensorManager: SensorManager
    private var magneticFieldData: ArrayList<String> = ArrayList()
    private lateinit var adapter: ArrayAdapter<String>

    private var oldX: Float = 0f
    private var oldY: Float = 0f
    private var oldZ: Float = 0f

    private var referenceValue: Float = 0.5f
    private lateinit var binding: ActivityAccelerationBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAccelerationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnConfirm.setOnClickListener {
            try {
                referenceValue = binding.etReferenceValue.text.toString().toFloat()
                magneticFieldData.clear()
                adapter.notifyDataSetChanged()
            } catch (e: Exception) {
                Toast.makeText(this@MagneticFieldActivity, "请输入数值", Toast.LENGTH_SHORT).show()
            }
        }


        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, android.R.id.text1, magneticFieldData)
        binding.lvAcceleration.adapter = adapter

        sensorManager = getSystemService(Context.SENSOR_SERVICE) as SensorManager
        sensorManager.registerListener(
            this,
            sensorManager.getDefaultSensor(TYPE),
            SensorManager.SENSOR_DELAY_NORMAL
        )
    }


    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {
        Log.e("xx", "onAccuracyChanged")
    }

    override fun onSensorChanged(event: SensorEvent) {
        if (event.sensor?.type == TYPE
            && event.values != null
            && event.values.size >= 3
        ) {
            val xGravity = event.values[0]
            val yGravity = event.values[1]
            val zGravity = event.values[2]

            if (Math.abs(xGravity - oldX) > referenceValue
                || Math.abs(yGravity - oldY) > referenceValue
                || Math.abs(zGravity - oldZ) > referenceValue
            ) {
                oldX = xGravity
                oldY = yGravity
                oldZ = zGravity

                magneticFieldData.add(0,"x轴磁场强度:$xGravity μT \ny轴磁场强度:$yGravity μT\nz轴磁场强度:$zGravity μT")
                adapter.notifyDataSetChanged()
            }


//            Log.e("xx", "xGravity:$xGravity \nyGravity:$yGravity   \nzGravity:$zGravity")
        }
    }


    override fun onResume() {
        super.onResume() 
        sensorManager.registerListener(
            this, sensorManager.getDefaultSensor(TYPE),
            SensorManager.SENSOR_DELAY_NORMAL
        )
    }

    override fun onPause() {
        super.onPause() 
        sensorManager.unregisterListener(this)
    }


}

