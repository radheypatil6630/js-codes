import React from 'react'
import './Navbar.css'
import MenuIcon from '@mui/icons-material/Menu';
import CloseIcon from '@mui/icons-material/Close';
import MobileNav from './MobileNav/MobileNav';

const Navbar = () => {


  const [openMenu, setOpenMenu] = React.useState(false);

  const toggleMenu = () => {
    setOpenMenu(!openMenu)
  }

  return (
    <>

      <MobileNav isOpen={openMenu} toggleMenu={toggleMenu} />

      <nav className="nav-wrapper">
        <div className="nav-content">
          <img className='logo' src="./assets/images/logo.png" alt="logo" />

          <ul>
            <li>
              <a className='menu-item'>Home</a>
            </li>
            <li>
              <a className='menu-item'>Skills</a>
            </li>
            <li>
              <a className='menu-item'>Experience</a>
            </li>
            <li>
              <a className='menu-item'>Contact Me</a>
            </li>
            <a href="/radhey-patil-resume.pdf" download="Radhey_Patil_Resume.pdf" >
              <button className='Download-CV-btn' onClick={() => { }}>Download CV</button>
            </a>
          </ul>

          <button className="menu-btn" onClick={toggleMenu}>
            {openMenu ? (
              <CloseIcon style={{ fontSize: '1.8rem', color: '#fff' }} />
            ) : (
              <MenuIcon style={{ fontSize: '1.8rem', color: '#fff' }} />
            )}
          </button>
        </div>
      </nav>
    </>
  )
}

export default Navbar
