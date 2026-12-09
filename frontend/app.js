let result = document.getElementById("o");
let iE = document.getElementById("i");

let api = "http://127.0.0.1:5050/api/sum";

async function submit() {
    let v = iE.value.trim();
    if (!v) {
        result.textContent = "Please enter a number.";
        return;
    }

    let num = parseInt(v, 10);
    if (isNaN(num)) {
        result.textContent = "Please enter a valid number.";
        return;
    }

    console.log("\n\t value : " + num);

    // No trailing slash before the query string — Spring maps /api/sum, not /api/sum/
    let url = `${api}?n=${num}`;

    try {
        let req = await fetch(url, {
            method: "GET",
        });

        if (!req.ok) {
            let errText = await req.text();
            throw new Error(`Server responded ${req.status}: ${errText}`);
        }

        let res = await req.json();
        console.log("\n\t data " + JSON.stringify(res));

        // Show the computed result in the output element
        result.textContent = `Sum of 1 to ${num} = ${res.result}`;
    } catch (err) {
        console.error("Fetch error:", err);
        result.textContent = "Error: " + err.message;
    }
}
