package com.example.myassigment2

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.HapticFeedbackConstantsCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import org.jetbrains.annotations.TestOnly

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        data class Questions(
            val id: Int,
            val questionText: String,
            val correctAnswer: Boolean,
            val subject: String = "General",
            )

        object QuizDataSource {
            fun getQuestions():
                    List<Question> {
            return listOf(
                Question(1, "Kotlin was developed by JetBrains", true,
                        "Programming"),
                Question(2, "Android uses Java as its primary language",
                          false, "Programming"),
                Question(3, "Paris is the capital of France", true,
                           "Geography"),
                Question(4, "The sun is a planet", false,
                    "Science")
                Question(5, "Water at zero degrees is i solid form, true,
                          "Science")
                )

            )}
        }
        }
    class WelcomeActivity :
            AppCompactActivity({
                ovverride fun
                    oCreate(savedInstanceState: Bundle?) {

                super.onCreate(savedInstanceState)

                setContentView(R.layout.activity_welcome)

                val btnStart =
                    findViewById<Button>(R.id.btnStart)

                btStart.setOnClickListener
                {
                    val intent =
                        Intent(
                            this,
                            QuestionActivity::class.java
                        )
                    startActivity(intent)

                }
            }
            }

class QuestionActivity :
AppCompactActivity() {

    private lateinit var
            tvQuestion: TextView
    private lateinit var
            tvQuestionNumber: TextView
    private lateinit var
            tvSubject: TextView
    private lateinit var
            btnTrue: Button
    private lateinit var
            btnFalse: Button
    private lateinit var
            btnNext: Button

    private val questions =
        QuizDataSource.getQuestions()
        private var
        currentQuestionIOndex = 0
        private var score = 0
        private var userAnswers =
    mutableListOf<Pair<Question,
    Boolean?>>()

        override fun
                onCreate(savedInstanceState:
                Bundle?) {

            super.onCreate(savedInstanceState)

            setContentView(R.layout.activity_question)

            initializeViews()
            setupClickListeners()
            displayQuestion()
        }

        private fun iitialViews() {
            tvQuestion =
                findViewById(R.id.tvQuestion)
            tvQuestionNumber =
                findViewById(R.id.tvQuestionNumber)
            tvSubject =
                findViewById(R.Id.tvSubject)
            tvFeedback =
                findViewById(R.id.tvFeedback)
            btnTrue =
                findViewById(R.id.btnTrue)
            btnFalse =
                findViewById(R.id.btnFalse)
            btnNext =
                findViewById(R.id.btnNext)

            private fun
                    setupClickListeners() {
                btnTrue.setOnClickListeer
                { checkAnswer(true) }
                btnFalse.setOnClickListener
                { checkAnswer(false) }

                btnNext.setOnClickListener
                {
                    currentQuestionIndex++
                    if
                            (currentQuestionIndex <
                        question.size
                    ) {
                        displayQuestion()
                    } else {

                        navigateToScoreScreen()
                    }
                }
            }

            private fun displayQuestion() {
                val currentQuestion =
                    question[currentQuestionIndex]

                tvQuestion.text =
                    currentQuestion.questionText
                tvQuestionNumber.text =
                    "Question ${
                        currentQuestionIndex +
                                1
                    }/$questions.size}"
                tvSubject.text = "Subject:${currentQuestion.subject}"

                //Reset UI state
                tvFeedback.visibility =
                    View.GONE
                btnTrue.isEnabled = true
                btnFalse.isEnabled = true
                btnNext.isEnabled = false
            }

            private fun
                    checkAnswer(userAnswer: Boolean) {
                val currentQuestion =
                    questions[currentQuestionIndex]
                val isCorrect = userAnswer
                == currentQuestion.correctAnswer

                // Store user answer

                userAnswers.add(Pair(CurrentQuestion, userAnswer))

                // Update score
                if (isCorrect) {
                    score++
                    tvFeedback.text =
                        "Correct!"

                    tvFeedback.setTextColor(ContextCompat.getColour(this, R.colour.green))
                } else {
                    tvFeedback.visibility =
                        View.VISIBLE
                    btnTrue.isEnabled = false
                    btnFalse.isEnabled = false
                    btnNext.isEnabled = false
                }

                private fun
                        navigateToScoreScreen() {
                    val intent = Intent(
                        this,
                        ScoreActivity::class.java
                    ).apply {
                        putExtra(
                            "Score",
                            score
                        )

                        putExtra(
                            "TOTAL_QUESTIONS",
                            questions.size
                        )
                        //Pass user answers for review

                        putExtra(
                            "USER_ANSWERS",
                            ArrayList(userAnswers)
                        )
                    }
                    startActivity(intent)
                    finish()
                }
            }
        }

        Class ScoreActivity :
                AppCompactActivity() {

                    override fun
                            onCreate(
                        savedInstaceState:
                        Bundle?
                    ) {
                        super.onCreate(savedInstanceState)

                        setContentView(R.layout.activity_score)

                        val score =
                            intent.getIntExtra("Score", 0)
                        val totalQuestions =
                            intent.getIntExtra("TOTAL_QUESTIONS", 0)
                        val userAnswers =
                            intent.getSerializableExtra("USER_ANSWERS") as? ArrayList<*>

                        displayScore(score, totalQuestions)
                        setupClickListeners(
                            score,
                            TotalQuestions, userAnswers
                        )
                    }

                    private fun displayScore(
                        score:
                        Int, totalQuestions: Int
                    ) {
                        val tvScore =
                            findViewById<TextView>(R.id.tvScore)
                        val tvFeedback =
                            findViewById<TextView>(R.id.tvFeedback)
                        tvScore.text = "Score:
                        $score/$totalQuestions""

                        //provide personalised feedback
                        val percentage =
                            (score.toDouble() / totalQuestions)
                        *100
                        val feedback = when {
                            percentage >= 80 ->
                                "Excellent work!"

                            percentage >= 60 ->
                                "Good job "

                            percentage >= 40 ->
                                "Not bad!"

                            else -> "Keep
                            practising!
                                
                                "
                        }
                        tvFeedBack.text = Feedback
                    }

                    private fun setupClickListener(
                        score: Int,
                        totalQuestions: Int, userAnswers:
                        ArrayList<*>?
                    ) {
                        val btnReview =
                            findViewById<Button>(R.id.btnReview)
                        val btnRestart =
                            findViewById<Button>(R.id.btnRestart)

                        btnReview.setOnClickListener {
                            //Navigate to review screen

                            val intent =
                                Intent(
                                    this,
                                    ReviewActivity::class.java
                                ).apply {

                                    putExtra(
                                        "USER_ANSWER",
                                        userAnswers
                                    )
                                }
                            startActivity(intent)
                        }

                        btnRestart.setOnClickListener {
                            val itet =
                                Intent(
                                    this
                                            WelcomeActivity ::class.java
                                )
                            startActivity(intent)
                            finish()
                        }
                    }
                }
        class RevireActivity :
                AppCompactActivity( {

                    override fun onCreate(savedInstanceState:
                    Budle?) {

                        super.onCreate(savedInstanceState)

                        setContentView(R.layout.activity_review)

                        val userAnswers =
                            intent.getSerializableExtra("USER_ANSWERS" as? ArrayList<*>

                                setupRecycleView(userAnswers)
                                setupClickListeners()
                    }
                    private fun
                            setupRecycleView(UserAnswers:
                    ArrayList<*>) {
                        val recyclerView =
                            findViewById<RecyclerView>(R.id.rvQuestions)
                        recyclerView.layoutManager
                        =LinearLayoutManager(this)

                        val adapter =
                            ReviewAdapter(userAnswers?.filterIsInstance<Pair<Question, Boolean?>> > ()?
                        :emptyList())
                        recycleView.adapter =
                            adapter
                    }
                    private fun
                            setupClickListeners() {
                        findViewById<Button>(R.id.btnBack).setOnClickListener {
                            finish()

                        }
                    }
                }
        class ReviewAdapter(private val userAnswers: List<Pair<Question,Boolean?>>>) :

        RecyclerView.Adapter<ReviewAdapter.
                ReviewViewHolder>() {

            class
            ReviewViewHolder(itemView: View) :
                RecyclerView.ViewHolder(itemView) {
                val tvQuestion: TextView =
                    itemView.findViewById(R.id.tvQuestion)
                val tvCorrectAnswer:
                        TextView =
                    itemView.findViewById(R.id.tvCorrectAnswer)
            }

            override fun
                    onCreateViewHolder(
                parent:
                ViewGroup, viewType: Int
            ):
                    ReviewViewHolder {
                val view =
                    LayoutInflater.from(parent.context)
                        .inflate(R.layout.item_review, parent, false)
                return
                ReviewViewHolder(view)
            }

            override fun
                    onBindViewHolder(
                holder:
                ReviewHolder, positio: Int
            ) {
                val (question, userAnswer)
                        = userAnswers[position]
                holder.tvQuestion.text = "${position + 1}. $" +
                        { question.questionText }"
                holder.tvYourAnswer.text =
                    "Your answer: $" +
                            { userAnswer?.toString() ?: "Not answered" }""
                //colour coding
                val isCorrect = userAnswer
                == question.correctAnswer
                val textColour = if
                                         (isCorrect) Colour.GREEn else
                    Colour.RED

                holder.tvYourAnswer.setTextColour(textColour)
            }

            override fun getItemCount() =
                userAnswers.size
        }

        (
                        import org . junit . Test
                        import org . junit . Assert

                class ExampleUnitTest {
                    @TestOnly
                    fu addition_isCorrect()
                    assertEquals(4, 2+2)
                }

                @TestOnly
                fun testQuestioCreation() {
                    val qusetion = Question(
                        1,
                        "test question", true
                    )
                    assertEquals("Test question, questio.questionText")
                    assertTrue(question.correctAnswer)
                }
        @TestOnly
        fun testQuizdataSource() {
            val questions =
                QuizDataSource.getQuestions()

            assertTrue(questions.isNotEmpty())
            assertEquals(5,questions.siza)
                }


                )





                    }
                }







                }
            }

            }
            })