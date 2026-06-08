import { useState } from "react";

function Interview({ setCompleted }) {

    const [questions] = useState([
        "What is JVM?",
        "Difference between JDK and JRE?",
        "What is Dependency Injection?"
    ]);
    const [currentQuestion, setCurrentQuestion] = useState(0);

    const nextQuestion = () => {

        if(currentQuestion < questions.length - 1) {
            setCurrentQuestion(currentQuestion + 1);
        } else {
            setCompleted(true);
        }

    };

    return (
        <div>

            <h2>Interview Round</h2>

            <h3>
                Question {currentQuestion + 1}
            </h3>

            <p>
                {questions[currentQuestion]}
            </p>

            <textarea
                rows="5"
                cols="50"
                placeholder="Type your answer..."
            />

            <br /><br />

            <button onClick={nextQuestion}>
                {
                    currentQuestion === questions.length - 1
                    ? "Finish Interview"
                    : "Next Question"}
            </button>

        </div>
    );
}

export default Interview;