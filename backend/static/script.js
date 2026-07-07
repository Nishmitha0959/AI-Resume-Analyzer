document.getElementById("resumeForm").addEventListener("submit", async function(e) {
  e.preventDefault();
  const resumeText = document.getElementById("resumeText").value;

  try {
    const response = await fetch("http://localhost:8080/analyze", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ resumeText: resumeText })
    });

    if (!response.ok) {
      throw new Error("Server error: " + response.status);
    }

    const data = await response.json();
    document.getElementById("result").textContent = JSON.stringify(data, null, 2);
  } catch (error) {
    document.getElementById("result").textContent = "❌ Error: " + error.message;
  }
});
