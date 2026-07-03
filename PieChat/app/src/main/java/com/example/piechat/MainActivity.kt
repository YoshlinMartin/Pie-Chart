package com.example.piechat


import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

// Handle window insets for proper spacing
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

// MPAndroidChart imports
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry
class MainActivity : AppCompatActivity() {

    //global variables
    private lateinit var pieChart: PieChart
    private lateinit var labelInput: EditText
    private lateinit var valueInput: EditText
    private lateinit var addPieButton: Button

    // Stores all pie chart entries
    private val pieEntries = ArrayList<PieEntry>()

    // Called when the activity is first created
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Enables drawing behind system bars
        enableEdgeToEdge()

        // Sets the layout file for this activity
        setContentView(R.layout.activity_main)

        // Initialize views from XML
        pieChart = findViewById(R.id.pieChart)
        labelInput = findViewById(R.id.labelInput)
        valueInput = findViewById(R.id.valueInput)
        addPieButton = findViewById(R.id.addPieButton)

        // Configure the initial pie chart settings
        setupPieChart()

        // Button click listener
        addPieButton.setOnClickListener {

            // Get label text entered by the user
            val label = labelInput.text.toString().trim()

            // Get value text entered by the user
            val valueText = valueInput.text.toString().trim()

            // Check that both fields are not empty
            if (label.isNotEmpty() && valueText.isNotEmpty()) {

                try {

                    // Convert value input into a float number
                    val value = valueText.toFloat()

                    // Add a new slice to the chart
                    pieEntries.add(PieEntry(value, label))

                    // Refresh and redraw the chart
                    updatePieChart()

                    // Clear input fields after adding data
                    labelInput.text.clear()
                    valueInput.text.clear()

                } catch (e: NumberFormatException) {

                    // Show error if input is invalid
                    valueInput.error = "Enter a valid number"
                }
            } else {

                // Show error if fields are empty
                if (label.isEmpty()) {
                    labelInput.error = "Enter a label"
                }

                if (valueText.isEmpty()) {
                    valueInput.error = "Enter a value"
                }
            }
        }

        // Adjust layout padding for system bars
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    // Configure pie chart appearance and animation
    private fun setupPieChart() {

        // Disable chart description text
        pieChart.description.isEnabled = false

        // Set text displayed in the center of the chart
        pieChart.centerText = "Sales"

        // Set center text size
        pieChart.setCenterTextSize(22f)

        // Enable percentage values
        pieChart.setUsePercentValues(true)

        // Animate chart when first displayed
        pieChart.animateY(1000)
    }

    // Updates the chart with current pie entries
    private fun updatePieChart() {

        // Create dataset from pie entries
        val dataSet = PieDataSet(pieEntries, "Categories")

        // Set custom colors for chart slices
        dataSet.colors = listOf(
            Color.RED,
            Color.BLUE,
            Color.GREEN,
            Color.YELLOW,
            Color.MAGENTA,
            Color.CYAN
        )

        // Set value text size
        dataSet.valueTextSize = 16f

        // Set value text color
        dataSet.valueTextColor = Color.BLACK

        // Create PieData object from dataset
        val data = PieData(dataSet)

        // Attach data to the chart
        pieChart.data = data

        // Refresh chart display
        pieChart.invalidate()

        // Animate chart updates
        pieChart.animateXY(1500, 1500)
    }
}