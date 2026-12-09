
let result=document.getElementById("o")
let iE=document.getElementById("i")

let api="http://127.0.0.1:5050/api/sum"
async function submit(){
    let v=iE.value;
    console.log("\n\t value : "+v)
    let req=await fetch(`${api}/?n=${v}`,{
        method:"GET"
    })
    let res=await req.json();
    console.log("\n\t data "+JSON.stringify(res));
    // result.textContent=res
}