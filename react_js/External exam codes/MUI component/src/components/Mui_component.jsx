import React  from 'react'
import { useState } from 'react'
import {FormControl,FormControlLabel,FormLabel,Rating,RadioGroup,Radio,Checkbox, Button,AppBar ,Input} from '@mui/material'


const Mui_component =()=>{

    // const [value, setValue] = React.useState('One')
    // const handleChange = (e) => setValue(e.target.value)
const [isSubmitted, setIsSubmitted] = useState(false);

const handleClick=()=>{
    console.log("data")
     setIsSubmitted(true);

  // Enable after 5 minutes
  setTimeout(() => {
    setIsSubmitted(false);
  }, 3000);
    
}
    return (
      <div onSubmit={handleClick}>
        <AppBar>hii</AppBar>

        <Checkbox disabled checked />
        <Input variant="default" />

       <FormControl>
  <FormLabel>Gender</FormLabel>

  <RadioGroup>
    <FormControlLabel value="male" control={<Radio />} label="Male" />
    <FormControlLabel value="female" control={<Radio />} label="Female" />
  </RadioGroup>
</FormControl>


            <Rating name="half-rating" defaultValue={2.5} precision={1.25   }/>
            {/* <Rating name="half-rating" defaultValue={2.5} precision={0.5} /> */}
    <Button 
        variant="contained" 
        disabled={isSubmitted}
        onClick={handleClick}
      >
        {isSubmitted ? "Submitted..." : "Submit"}
      </Button>
      </div>
    )
}
export default Mui_component

