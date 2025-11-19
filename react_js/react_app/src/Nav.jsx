import './navbar.css'
export default function Nav({naam}){
    return(
        <div id="nav" className='w-full h-200 bg-green-500'>
            {/* <ul id="container">
               <li>Home</li>
                <li>Edit</li>
                <li>Reference</li>
                <li>About</li> 

                   
            </ul> */}
            <h1>{naam}</h1>
        </div>
    );
}