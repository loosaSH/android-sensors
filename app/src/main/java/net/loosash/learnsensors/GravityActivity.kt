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

class GravityActivity : AppCompatActivity(), SensorEventListener {


    companion object {
        const val TYPE:Int = Sensor.TYPE_GRAVITY
    }

    private lateinit var sensorManager: SensorManager
    private var gravityData: ArrayList<String> = ArrayList()
    private lateinit var adapter: ArrayAdapter<String>

    private var oldXGravity: Float = 0f
    private var oldYGravity: Float = 0f
    private var oldZGravity: Float = 0f

    private var referenceValue: Float = 0.5f
    private lateinit var binding: ActivityAccelerationBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAccelerationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnConfirm.setOnClickListener {
            try {
                referenceValue = binding.etReferenceValue.text.toString().toFloat()
                gravityData.clear()
                adapter.notifyDataSetChanged()
            } catch (e: Exception) {
                Toast.makeText(this@GravityActivity, "请输入数值", Toast.LENGTH_SHORT).show()
            }
        }


        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, android.R.id.text1, gravityData)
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

            if (Math.abs(xGravity - oldXGravity) > referenceValue
                || Math.abs(yGravity - oldYGravity) > referenceValue
                || Math.abs(zGravity - oldZGravity) > referenceValue
            ) {
                oldXGravity = xGravity
                oldYGravity = yGravity
                oldZGravity = zGravity

                gravityData.add(0,"x方向重力加速度:$xGravity m/s2\ny方向重力加速度:$yGravity m/s2  \nz方向重力加速度:$zGravity m/s2")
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

