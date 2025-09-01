package net.loosash.learnsensors

import android.content.Intent
import android.hardware.Sensor
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import net.loosash.learnsensors.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {


    private var mSensor: Sensor? = null
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.btnAcceleration.setOnClickListener {
            startActivity(Intent(this, AccelerationActivity::class.java))
        }


        binding.btnGravity.setOnClickListener {
            startActivity(Intent(this, GravityActivity::class.java))
        }

        binding.btnLinearAcceleration.setOnClickListener {
            startActivity(Intent(this, LinearAccelerationActivity::class.java))
        }

        binding.btnGyroscope.setOnClickListener {
            startActivity(Intent(this, GyroscopeActivity::class.java))
        }

        binding.btnOrientation.setOnClickListener {
            startActivity(Intent(this, OrientationActivity::class.java))
        }

        binding.btnVectorOrientation.setOnClickListener {
            startActivity(Intent(this, OrientationVectorActivity::class.java))

        }

        binding.btnMagneticField.setOnClickListener {
            startActivity(Intent(this, MagneticFieldActivity::class.java))
        }

        binding.btnTemperature.setOnClickListener {
            startActivity(Intent(this, TemperatureActivity::class.java))
        }

        binding.btnLight.setOnClickListener {
            startActivity(Intent(this, LightActivity::class.java))
        }

        binding.btnPressure.setOnClickListener {
            startActivity(Intent(this, PressureActivity::class.java))
        }

        binding.btnProximity.setOnClickListener {
            startActivity(Intent(this, ProximityActivity::class.java))
        }

    }


}
