let api = "http://127.0.0.1:5050/api/sum";

async function submit() {
    let r = 50;
    let v = parseInt(r, 10);
    console.log("\n\t value : " + v);

    // No trailing slash before the query string
    let url = `${api}?n=${v}`;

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
    } catch (err) {
        console.error("Fetch error:", err);
    }
}

submit();
