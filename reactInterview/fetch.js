fetch ("https://api.example.com/data") //url of the specific endpoint  
  .then ( response => {
    if (!response.ok){
        throw new Error ('Http error! Status: ${response.status}');
    }
    return response.json();
  })
  .then(data => console.log("API Response:",data))
  .catch(error => console.error("Error fetching data:",error));
  

  /*
  1. fetch () is a built-in javascript functuon used to make HTTP requests.
  2. this .then() block runs when the api responds. response is the object that contains info of the http
  3.  response in not ok ( return 404 , 504 , 500) it throws a new error with response code 
  4. response.json() converts the response body from JSON format to a JavaScript object.
  5.  Since .json() also returns a Promise, we need another .then() to handle the data.
  6. This .then() receives the parsed JSON data.
  7. console.log("API Response:", data) prints the API response to the console.
  8. .catch() handles any errors that occur during the request (network issues, API errors
  */