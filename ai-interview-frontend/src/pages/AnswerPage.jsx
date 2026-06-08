import { useState } from "react";
import api from "../services/api";

function AnswerPage() {

    const [question] = useState("What is JVM?");
    const [answer, setAnswer] = useState("");
    const [score, setScore] = useState(null);

    const submitAnswer = async () => {

        try {

            const response = await api.post(
                "/answers/submit",
                {
                    sessionId: 1,
                    question: question,
                    answer: answer
                }
            );

            const answerId = response.data.id;

            const scoreResponse = await api.post(
                `/answers/evaluate/${answerId}`
            );

            setScore(scoreResponse.data);

        } catch (error) {

            console.error(error);
            alert("Submission Failed");
        }
    };

    return (
        <div>

            <h2>Interview Question</h2>

            <h3>{question}</h3>

            <textarea
                rows="5"
                cols="50"
                value={answer}
                onChange={(e) =>
                    setAnswer(e.target.value)
                }
            />

            <br /><br />

            <button onClick={submitAnswer}>
                Submit Answer
            </button>

            {score && (
                <h3>{score}</h3>
            )}

        </div>
    );
}

export default AnswerPage;