/* DESTINATION DATA */

let destinations = [
{
name: "Goa",
price: 5000,
image: "https://images.unsplash.com/photo-1512343879784-a960bf40e7f2"
},
{
name: "Kerala",
price: 3500,
image: "https://images.unsplash.com/photo-1593693411515-c20261bcad6e"
},
{
name: "Ooty",
price: 3000,
image: "https://images.unsplash.com/photo-1582979512210-99b6a53386f9"
},
{
name: "Hyderabad",
price: 2000,
image: "https://images.unsplash.com/photo-1599661046289-e31897846e41"
}
];


/* HASH MAP */

let destinationMap = {};

destinations.forEach(d => {
destinationMap[d.name] = d;
});


/* DISPLAY DESTINATIONS */

function displayDestinations(list){

let container = document.getElementById("destinationList");

if(!container) return;

container.innerHTML = "";

list.forEach(d => {

container.innerHTML += `

<div class="card">

<img src="${d.image}">

<div class="card-content">

<h3>${d.name}</h3>
<p>₹${d.price}</p>

<button onclick="addFavorite('${d.name}')">Favorite</button>

</div>

</div>

`;

});

}

displayDestinations(destinations);



/* SEARCH USING HASH MAP */

function searchPlace(){

let key = document.getElementById("searchInput").value;

if(destinationMap[key]){

displayDestinations([destinationMap[key]]);

}else{

alert("Destination not found");

}

}



/* BUBBLE SORT */

function sortPlaces(){

for(let i=0;i<destinations.length;i++){

for(let j=0;j<destinations.length-i-1;j++){

if(destinations[j].price > destinations[j+1].price){

let temp = destinations[j];
destinations[j] = destinations[j+1];
destinations[j+1] = temp;

}

}

}

displayDestinations(destinations);

}



/* QUEUE BOOKING SYSTEM */

let bookingQueue = [];

function bookTour(){

let name = document.getElementById("userName").value;

if(name === ""){
alert("Enter your name");
return;
}

bookingQueue.push(name);

document.getElementById("status").innerText =
"Added to booking queue";

}



function processBooking(){

if(bookingQueue.length === 0){
document.getElementById("status").innerText = "No bookings in queue";
return;
}

let person = bookingQueue.shift();

document.getElementById("status").innerText =
"Processing booking for " + person;

}



/* STACK FAVORITES */

let favorites = [];

function addFavorite(place){

favorites.push(place);

document.getElementById("status").innerText =
place + " added to favorites";

}



function undoFav(){

if(favorites.length === 0){
document.getElementById("status").innerText = "No favorites to remove";
return;
}

let removed = favorites.pop();

document.getElementById("status").innerText =
"Removed " + removed;

}



/* HERO IMAGE SLIDER */

let slides = document.querySelectorAll(".slide");
let index = 0;

setInterval(()=>{

if(slides.length > 0){

slides[index].classList.remove("active");

index = (index + 1) % slides.length;

slides[index].classList.add("active");

}

},4000);



/* DARK MODE */

function toggleDark(){

document.body.classList.toggle("dark");

}



/* SCROLL ANIMATION */

let observer = new IntersectionObserver(entries => {

entries.forEach(entry => {

if(entry.isIntersecting){

entry.target.classList.add("show");

}

});

});

document.querySelectorAll(".hidden").forEach(el => observer.observe(el));