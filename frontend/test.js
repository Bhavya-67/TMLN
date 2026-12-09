let api="http://127.0.0.1:5050/api"
async function submit(){
    let v=50;
    console.log("\n\t value : "+v)
    let req=await fetch(`${api}/?n=${v}`)
    let res=await req.json();
    console.log("\n\t data "+JSON.stringify(res));
    // result.textContent=res
}

submit();