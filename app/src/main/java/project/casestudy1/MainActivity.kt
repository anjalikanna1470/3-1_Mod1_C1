package project.casestudy1

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.EditText
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    private lateinit var editText: EditText
    private lateinit var button: Button
    private lateinit var output: TextView
    private lateinit var agentStatus: TextView

    private lateinit var agent: AgentEngine

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        editText = findViewById(R.id.editMessage)
        button = findViewById(R.id.btnSend)
        output = findViewById(R.id.txtOutput)
        agentStatus = findViewById(R.id.txtAgentStatus)
        agent = AgentEngine(this)

        button.setOnClickListener {

            val input = editText.text.toString()

            if(input.isNotEmpty()){

                agentStatus.text = "🧠 Understanding your request..."

                val response = agent.process(input)

                output.text =
                    """
                    Intent : ${response.intent}

                    Response : ${response.message}
                    """.trimIndent()

                agentStatus.text =
                    """
                    🤖 AI Agent

                    ✔ Intent Detected :
                    ${response.intent}

                    ✔ Decision :
                    Selecting appropriate action...

                    ✔ Status :
                    Completed
                    """.trimIndent()

                editText.text.clear()

            }else{

            output.text = "Please enter a message."

            agentStatus.text = "🤖 Waiting for your command."

            }

        }

    }
}