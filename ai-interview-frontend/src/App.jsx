import { useState } from "react";
import Interview from "./pages/Interview";
import Result from "./pages/Result";

function App() {

    const [completed, setCompleted] = useState(false);

    return (
        <div>

            <h1>AI Interview Arena</h1>

            {
                completed
                    ? <Result />
                    : <Interview setCompleted={setCompleted} />
            }

        </div>
    );
}

export default App;