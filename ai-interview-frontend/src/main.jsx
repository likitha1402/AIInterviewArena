import React from "react";
import ReactDOM from "react-dom/client";
import App from "./App.jsx";
import { QuestionsProvider }
    from "./context/QuestionsContext";

ReactDOM.createRoot(
    document.getElementById("root")
).render(
    <React.StrictMode>
        <QuestionsProvider>
            <App />
        </QuestionsProvider>
    </React.StrictMode>
);