function idoFormazasa(dateString) {
  return new Date(dateString).toLocaleTimeString("en-GB", {
    hour: "2-digit",
    minute: "2-digit"
  });
}
function datumFormazasa(dateString) {return new Date(dateString).toLocaleDateString("en-GB", {

    day: "2-digit",
    month: "short",
    year: "numeric"}
).toUpperCase()
   
}
function setHeart(btn){
    const bekapcsolva= btn.classList.toggle('active');
    btn.textContent =bekapcsolva ? '♥':'♡';
    
}
    
const API ="http://192.168.11.158:8080";
let events = [];
   async function esemenyekBetoltese() {
    try {
        const response = await fetch(`${API}/api/events`);
        if (!response.ok) {
            throw new Error(`Sikertelen eseménybetöltés: ${response.status}`);
        }
        const data = await response.json();
        events = data.map(adat => ({
            id: adat.id,
            title: adat.name,
            description: adat.description,
            genre: adat.category,
            date: adat.startTime ?? adat.eventDate,
            location: adat.location,
            price: Number(adat.price),
            image: adat.imgUrl ??
adat.img_url ?? adat.imagUrl,        }));
eventkiir(events);
genrebuttonskiir(events);
haromeventskiir(events);
forgoeventskiir(events);
        
    } catch (error) {
        console.error("Error fetching events:", error);
        if (eventList) {
        eventList.innerHTML ="<p>Hiba történt az események betöltése során. Kérlek, próbáld újra később.</p>";
    }
    }
    
}


const eventList = document.getElementById("event-list");

function eventkiir(eventArray){
    if(!eventList)return;
    if(eventArray.length === 0){
        eventList.innerHTML="<p>No events Found.</p>"
        return;
    }
    

   


 eventList.innerHTML=eventArray.map(event =>{
    const date = new Date(event.date);
    const formatteddate = date.toLocaleDateString("en-GB",{
            day:"2-digit",
            month: "short",
            year:"numeric"

    }).toUpperCase();
    const day = String(date.getDate()).padStart(2,"0");
    const time = date.toLocaleTimeString("en-gb",{
        hour:"2-digit",
        minute:"2-digit"
    });
        return `
    <div class="col-12 col-md-6 col-lg-4">
<section class="card" style="max-width: 320px" data-event-id="${event.id}">
  <div class="d-flex row">
 <div class="datecard ms-3 mt-3"><p class="ho">Jun</p><p class="nap">14</p></div>
 <button type="button" class="heartcard" onclick="setHeart(this)" >♡</button>

</div>
  <div class="img-box"><img src="${event.image}" class="card-img-top" alt="${event.title}"></div>
  <div class="card-body">
    <h4 class="card-title">${event.title}</h4>
    <p class="goldtext">${event.description}</p>
    <p class="datetext">${formatteddate} ${time} ${event.location}</p>
    <p class="style">${event.genre}</p>  
    <hr class="opacity-50">
    <div class="d-flex gap-3">
    <p class="ar mt-2">From ${event.price}ft</p>
   <button class="addtobutton ms-auto"> Add to cart</button>
   </div>
  </div>
</section>
</div> `    ;
    
 }).join("");
}
eventkiir(events);

    eventList?.addEventListener("click", (e) => {
        if (e.target.closest(".heartcard" )) return;
        if (e.target.closest(".addtobutton")) return;
  const card = e.target.closest(".card[data-event-id]");
  if (!card) return;
    const selectedEvenet = events.find(item => item.id == Number(card.dataset.eventId));
  
  if (selectedEvenet) reszletekMegnyit(selectedEvenet);

});


const haromevents =document.getElementById("events")

function haromeventskiir (eventArray){
    if(!haromevents)return;
    if(eventArray.length === 0){
        haromevents.innerHTML="<p>No events Found.</p>"
        return;
    }
    haromevents.innerHTML=eventArray.slice(0,3).map(event =>{
    const date = new Date(event.date);
    const month = date.toLocaleString("en-GB",{
            month: "short"

    }).toUpperCase();
    const day = String(date.getDate()).padStart(2,"0");
    const time = date.toLocaleTimeString("en-gb",{
        hour:"2-digit",
        minute:"2-digit"
    });
        return `
       

    <div class="event-row">
      <div class="date">JUN<span class="day">14</span></div>
      <div class="info">
        <h4>${event.title}</h4>
        <div class="sub">${time} — ${event.location}</div>
        <span class="tag">${event.genre}</span>
      </div>
      <div class="action">
        <div class="price">from ${event.price} Ft</div>
        <button class="heart" data-event-id="1">♡</button>
      </div>
    </div>
  
        `

}
    ).join("");
 }haromeventskiir(events);
   
const forgoevents = document.getElementById("forgokep");
function forgoeventskiir (eventArray){
if (!forgoevents) return;
if (eventArray.length===0){
  forgoevents.innerHTML="<p>Nincs Aktiv event</p>"
  return;
}
forgoevents.innerHTML=eventArray.map((event,index) =>{

  return`
   <div class="carousel-item ${index === 0 ? "active" : ""}">
        <div class="featured"
             style="background-image:url('${event.image}');">
        </div>
      </div>
    
            ` ;}
             ).join("");



}forgoeventskiir(events);
const sortselect = document.getElementById("sortSelect");
let selectedGenre = "all";
function listaszures(eventArray) {
    let lista = selectedGenre === "all" 
    ? [...eventArray] 
    : eventArray.filter(event => event.genre === selectedGenre);
    switch(sortselect.value){
        case "date-asc":
            lista.sort((a,b) => new Date(a.date) - new Date(b.date));
            break;
        case "date-desc":
            lista.sort((a,b) => new Date(b.date) - new Date(a.date));
            break;
        case "price-asc":
            lista.sort((a,b) => a.price - b.price);
            break;
        case "price-desc":
            lista.sort((a,b) => b.price - a.price);
            break;
    }
    

}















const genrebuttons = document.getElementById("genregomb")
function genrebuttonskiir (eventArray){
    if(!genrebuttons)return;
    if(eventArray.length===0){
        genrebuttons.innerHTML="<p>Nincs aktív events</p>"
        return;
    }
    const genres = [...new Set(eventArray.map(event => event.genre))];

    genrebuttons.innerHTML =`
    
    <input 
            type="radio" 
            name="genre" 
            id="all" 
            value="all" 
            checked
        >
        <label for="all">All</label>

        ${genres.map(genre => `
            <input 
                type="radio" 
                name="genre" 
                id="${genre}" 
                value="${genre}"
            >
            <label for="${genre}">${genre}</label>
        `).join("")}
    `;
genrebuttons.onchange = (e) => {
        if (e.target.name !== "genre") return;

        selectedGenre = e.target.value;
    listaszures(eventArray);

        
    };
}







sortselect?.addEventListener("change", () => {
    listaszures(events);
});

const modalElement = document.getElementById("eventModal");

function reszletekMegnyit(event) {
let mennyiseg = 1;


document.getElementById("eventModalTitle").textContent = event.title;
document.getElementById("eventModalImage").src = event.image; 
document.getElementById("eventModalStyle").textContent = event.genre;
  document.getElementById("eventModalTitle").textContent = event.title;
     
    
   


  document.getElementById("eventModalBody").innerHTML = `
    
    <p>📅 ${datumFormazasa(event.date)}</p>
    <p>🕗 ${idoFormazasa(event.date)}</p>
    <p>📍 ${event.location}</p>
    <p><strong>Jegyár:</strong> ${event.price} Ft</p>
         
    <p>${event.description ?? ""}</p>
    <p class="sub">Ticket</p>
    
    <div class="ticketbutton">
         <div class="qty" data-max="10">
  <button type="button" class="qty-btn" data-change="-1" aria-label="Kevesebb" id="minusz">−</button>
  <span class="qty-value">${mennyiseg}</span>
  <button type="button" class="qty-btn" data-change="1" aria-label="Több" id="plusz">+</button>

</div>

    
            <button type="button" class="modalbutton" onclick="foglalaskuldes(${event.id}, ${mennyiseg})">Add to Cart ${event.price}</button>
            
            </div>
  `;
  const mennyisegElem = document.querySelector(".qty-value");
modalElement.querySelectorAll(".qty-btn").forEach((gomb) =>{
    gomb.addEventListener("click", () => {
        mennyiseg += Number(gomb.dataset.change);
        mennyiseg = Math.max(1, Math.min(mennyiseg, 10));
        mennyisegElem.textContent = mennyiseg;
    })
})

 bootstrap.Modal.getOrCreateInstance(modalElement).show();
}

async function foglalaskuldes(eventId, mennyiseg) {
    const response = await fetch("/api/foglalasok",{
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({ eventId, mennyiseg })
    });
    const eredmeny = await response.json();
    if (!response.ok) {
        throw new Error(eredmeny.message || "Hiba történt a foglalás során.");
    }
    return eredmeny;
}
async function getcartCount() {
    const userId = localStorage.getItem("userId");
    const badge = document.getElementById("cartBadge");
    if (!userId || !badge) {
        return;
    }

     try {
        const response = await fetch(
            `${API}/api/cart/user/${userId}?reserved=false`
        );

        if (!response.ok) {
            throw new Error(
                `Hiba történt a kosár lekérése során: ${response.status}`
            );
        }

        const cartItems = await response.json();

        const count = cartItems.reduce(
            (sum, item) => sum + Number(item.quantity || 0),
            0
        );
      

          badge.textContent = count;
badge.classList.toggle("zero", count === 0);
    } catch (error) {
        console.error("Kosárlekérési hiba:", error);
        badge.textContent = "0";
    }



}
getcartCount();
esemenyekBetoltese();