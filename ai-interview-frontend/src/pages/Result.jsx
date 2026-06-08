import { useEffect, useState } from "react";
import api from "../services/api";

function Result() {

    const [result, setResult] = useState(null);

    useEffect(() => {

        api.get("/session/result/1")
            .then((response) => {
                setResult(response.data);
            })
            .catch((error) => {
                console.error(error);
            });

    }, []);

    if (!result) {
        return <h2>Loading Result...</h2>;
    }

    return (
        <div>

            <h2>Interview Result</h2>

            <h3>
                Session ID : {result.sessionId}
            </h3>

            <h3>
                Total Score : {result.totalScore}
            </h3>

            <h3>
                Result : {result.result}
            </h3>

        </div>
    );
}

export default Result;