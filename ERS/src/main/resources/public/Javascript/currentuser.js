console.log("Loaded");
async function getUser() {
    // try {
    //     const response = await fetch("/currentuser",
    //         {
    //             credentials: "include"
    //         });
    //     if(!response.ok)
    //     {
    //         throw new Error("Message");
    //     }
    //     return await response.json();
    //
    // }catch(error){
    //     alert("Error in username getting");
    // }
    const response = await fetch("/currentuser",
        {
            credentials: "include"
        });

    if(!response.ok)
    {
        throw new Error("Message");
    }
    return await response.json();

}

