package net.loosash.learnsensors

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import net.loosash.learnsensors.databinding.ActivityOrientationVectorBinding
import kotlin.math.atan2

class OrientationVectorActivity : AppCompatActivity(), SensorEventListener {
  companion object {
    const val TYPE: Int = Sensor.TYPE_ROTATION_VECTOR
  }

  private lateinit var binding: ActivityOrientationVectorBinding
  private val sensorManager: SensorManager by lazy {
    getSystemService(Context.SENSOR_SERVICE) as SensorManager
  }

  var rotationMatrix: FloatArray = FloatArray(9)


  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    binding = ActivityOrientationVectorBinding.inflate(layoutInflater)
    setContentView(binding.root)
    sensorManager.registerListener(
      this,
      sensorManager.getDefaultSensor(TYPE),
      SensorManager.SENSOR_DELAY_NORMAL
    )
  }

  override fun onSensorChanged(p0: SensorEvent?) {
    when( p0?.sensor?.type) {
      TYPE -> {
        SensorManager.getRotationMatrixFromVector(rotationMatrix,p0.values)
        updateView()
      }
    }
  }

  // 展示设备 - Z 轴的朝向，及手机后置摄像头的朝向。
  private fun updateView() {
    // 由 getRotationMatrixFromVector 生成的 rotationMatrix 是一个行主序 (row-major order) 的 3x3 矩阵，
    // 它的作用是将一个设备坐标系中的向量，转换成世界坐标系中的向量。
    // 如果我们想知道设备自身的 Z 轴 (0, 0, 1) 在世界坐标系中的指向，我们需要进行如下矩阵乘法：
    // [[0] [1] [2]       [0       [2       // 设备 Z 轴在世界坐标系东方向的分量
    //  [3] [4] [5]    *   0    =   5       // 设别 Z 轴在世界坐标系北方向的分量
    //  [6] [7] [8]]       1]       8]      // 设备 Z 轴在世界坐标系天方向的分量

    val eastComponent = -rotationMatrix[2]
    val northComponent = -rotationMatrix[5]
    // 计算与北方向的夹角
    val azimuthRadians = atan2(eastComponent, northComponent).toDouble()
    val azimuthDegrees = Math.toDegrees(azimuthRadians)
    val compassHeading = (azimuthDegrees + 360) % 360
    binding.text.text = compassHeading.toString()
  }

  override fun onAccuracyChanged(p0: Sensor?, p1: Int) {

  }

  override fun onDestroy() {
    super.onDestroy()
    sensorManager.unregisterListener(this)
  }
}