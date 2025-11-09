import { useState, useEffect } from 'react';
import { getAllBlindBoxes } from '../services/api';

function PublicBlindBoxList() {
    const [blindBoxes, setBlindBoxes] = useState([]);
    const [loading, setLoading] = useState(true);

    useEffect(() => {
        fetchBlindBoxes();
    }, []);

    const fetchBlindBoxes = async () => {
        try {
            const response = await getAllBlindBoxes();
            setBlindBoxes(response.data);
        } catch (error) {
            console.error('Error fetching blind boxes:', error);
        } finally {
            setLoading(false);
        }
    };

    const getRarityClass = (rarity) => {
        const rarityLower = rarity.toLowerCase();
        if (rarityLower.includes('legendary')) return 'rarity-legendary';
        if (rarityLower.includes('ultra')) return 'rarity-ultra';
        if (rarityLower.includes('epic')) return 'rarity-epic';
        if (rarityLower.includes('rare')) return 'rarity-rare';
        return 'rarity-common';
    };

    if (loading) return <div className="loading">Loading BlindBoxes...</div>;

    return (
        <div className="public-list-container">
            <div className="public-list-header">
                <h1>Available BlindBoxes</h1>
                <p>Explore our collection of mystery boxes and collectibles</p>
            </div>
            <div className="blindbox-grid">
                {blindBoxes.map((box) => (
                    <div key={box.blindBoxId} className="blindbox-card">
                        <h3>{box.name}</h3>
                        <div className="card-info">
                            <div className="info-row">
                                <span className="info-label">Category:</span>
                                <span className="info-value">{box.categoryName}</span>
                            </div>
                            <div className="info-row">
                                <span className="info-label">Rarity:</span>
                                <span className={`rarity-badge ${getRarityClass(box.rarity)}`}>
                                    {box.rarity}
                                </span>
                            </div>
                            <div className="info-row">
                                <span className="info-label">Price:</span>
                                <span className="info-value price">${box.price}</span>
                            </div>
                            <div className="info-row">
                                <span className="info-label">In Stock:</span>
                                <span className="info-value">{box.stock} units</span>
                            </div>
                        </div>
                    </div>
                ))}
            </div>
        </div>
    );
}

export default PublicBlindBoxList;
