import { Link, useNavigate } from 'react-router-dom';

function Navbar() {
    const navigate = useNavigate();
    const isLoggedIn = !!localStorage.getItem('token');

    const handleLogout = () => {
        localStorage.removeItem('token');
        navigate('/login');
    };

    return (
        <nav className="navbar">
            <Link to="/" className="navbar-brand">BlindBox Store</Link>
            <div className="navbar-links">
                <Link to="/blindboxes" className="nav-link">Browse BlindBoxes</Link>
                {isLoggedIn ? (
                    <>
                        <Link to="/management" className="nav-link">Management</Link>
                        <button className="nav-link" onClick={handleLogout} style={{ border: 'none', background: 'transparent', cursor: 'pointer' }}>
                            Logout
                        </button>
                    </>
                ) : (
                    <Link to="/login" className="nav-link">Login</Link>
                )}
            </div>
        </nav>
    );
}

export default Navbar;
