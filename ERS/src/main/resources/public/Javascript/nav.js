console.log(typeof getUser());
async function loadPartial(selector, url) {
    const element = document.querySelector(selector);
    let filename=document.documentURI.toString();


    try {
        const response = await fetch(url);

        const user = await getUser();

        if (!response.ok) {
            throw new Error(`HTTP ${response.status}: ${url}`);

        }
        let path = filename.split("/").pop();


        if((path === "index.html" && user !== null )|| path === "login.html" ||path=== "register.html" ) {

            element.innerHTML = await response.text();
        }else{
            loadAlt(".nav","partials/navLoggedIn.html")
            async function loadAlt(selector,url){

                try{
                    const response = await fetch(url);
                    if (!response.ok) {
                        throw new Error(`HTTP ${response.status}: ${url}`);

                    }
                    element.innerHTML = await response.text();
                }catch(error){

                }
            }
        }

    } catch (error) {
        console.error("Failed to load partial:", error);
    }
}

document.addEventListener("DOMContentLoaded", async () => {

    await loadPartial(".nav", "partials/nav.html");

});
