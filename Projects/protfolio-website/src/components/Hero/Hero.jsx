import React from 'react'
import './Hero.css'
const Hero = () => {
  return (
   <section className="hero-container">
    <div className="hero-content">
        <h2>Building Digital Experience That Inspire</h2>
        <p>Passionate Android developer| Transforming ideas into seamies and visually stunning App solutions Lorem ipsum dolor sit amet consectetur adipisicing elit. Id veritatis hic mollitia tenetur placeat deserunt, asperiores earum aliquid voluptate quo odit, porro tempora, ratione facilis sequi ipsa totam sed eius.</p>
        </div>

        <div className="hero-image">
            <div>
                <div className='tech-icon ' id='react-img'>
                    <img className='' src='./assets/images/react-icon.png' alt='react-img' />
                </div>
               
                    <img className='profile-img' src='./assets/images/profile-img.jpg' alt='Profile-img' />
                </div>

            <div>
                <div className='tech-icon'>
                    <img src='./assets/images/html-icon.png' alt='html-img' />
                </div>
                <div className='tech-icon'>
                    <img src='./assets/images/java-icon.png' alt='java-img' />
                    </div>
                
                <div className='tech-icon'>
                    <img src='./assets/images/androidDev_icon.png'    alt='js-img' />
                </div>
            </div>
            </div>
    </section>
  )
}

export default Hero
