import { useState } from "react";
import api from "../services/api";

function UploadResume() {

    const [file, setFile] = useState(null);
    const [questions, setQuestions] = useState([]);

    const uploadResume = async () => {

        if (!file) {
            alert("Please select a PDF");
            return;
        }

        const formData = new FormData();

        formData.append("file", file);

        try {

            const response = await api.post(
                "/resume/upload",
                formData
            );

            setQuestions(response.data);

        }catch (error) {
            console.log("ERROR OBJECT:", error);
            console.log("ERROR RESPONSE:", error.response);
            console.log("ERROR DATA:", error.response?.data);

            alert("Upload Failed - Check Console");
        }
    };

    return (
        <div>

            <h2>Upload Resume</h2>

            <input
                type="file"
                onChange={(e) =>
                    setFile(e.target.files[0])
                }
            />

            <br /><br />

            <button onClick={uploadResume}>
                Upload
            </button>

            <h3>Generated Questions</h3>

            <ul>
                {questions.map((q, index) => (
                    <li key={index}>{q}</li>
                ))}
            </ul>

        </div>
    );
}

export default UploadResume;