async function analyzePage() {

    const url = document.getElementById("url").value;

    const resultDiv = document.getElementById("result");

    resultDiv.innerHTML = `
    <div class="card">
        <h3>⏳ Analyzing website...</h3>
    </div>
`;

    try {

        console.log("Analyze button clicked");
        const response = await fetch("/api/analyze", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                url: url
            })
        });
        console.log(response);

        const data = await response.json();

        if (!response.ok) {
            resultDiv.innerHTML = `
                <div class="card">
                    <p><strong>Error:</strong> ${data.error}</p>
                </div>
            `;
            return;
        }

        resultDiv.innerHTML = `
    <div class="card">
        <h2>📊 Analysis Report</h2>
        <hr><br>

        <p>🟢 <strong>HTTP Status:</strong> ${data.httpStatus}</p>

        <p>⚡ <strong>Response Time:</strong> ${data.responseTime} ms</p>

        <p>📄 <strong>Page Title:</strong> ${data.pageTitle || "N/A"}</p>

        <p>📝 <strong>Meta Description:</strong> ${data.metaDescription || "Not Available"}</p>

        <p>🔠 <strong>H1 Count:</strong> ${data.h1Count}</p>

        <p>🖼️ <strong>Images Without Alt:</strong> ${data.imagesWithoutAlt}</p>

        <p>📚 <strong>Word Count:</strong> ${data.wordCount}</p>
    </div>
`;

    } catch (error) {

            resultDiv.innerHTML = `
                <div class="card">
                    <h3>❌ Error</h3>
                    <p>${data.error}</p>
                </div>
            `;
    }
}