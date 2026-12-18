import { useEffect } from "react";
import { searchByName } from "./services/recipeService";

import './App.css'

function App() {

  useEffect(() => {
    searchByName("couscous").then(console.log).catch(console.error);
  }, []);


  return <h1>Recipe Finder</h1>;

  // return (
    
  //   <>
      
  //   </>

  // )
}

export default App
