import { Link } from 'react-router-dom';

function Home() {
    return (
        <div className="home-container">
            <h1>Welcome to BlindBox Store</h1>
            <p>Discover amazing collectibles and mystery boxes</p>
            <div className="home-buttons">
                <Link to="/blindboxes" className="btn-large btn-light">
                    Browse BlindBoxes
                </Link>
                <Link to="/login" className="btn-large btn-outline">
                    Admin Login
                </Link>
            </div>
        </div>
    );
}

export default Home;
