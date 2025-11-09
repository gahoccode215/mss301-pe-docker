import { useState, useEffect } from 'react';
import { getAllBlindBoxes, deleteBlindBox } from '../services/api';

function BlindBoxList({ onEdit }) {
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

    const handleDelete = async (id) => {
        if (window.confirm('Are you sure you want to delete this blind box?')) {
            try {
                await deleteBlindBox(id);
                fetchBlindBoxes();
            } catch (error) {
                alert('Failed to delete: ' + error.response?.data?.message);
            }
        }
    };

    if (loading) return <div className="loading">Loading...</div>;

    return (
        <div className="table-container">
            <h2>BlindBox List</h2>
            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Name</th>
                        <th>Category</th>
                        <th>Rarity</th>
                        <th>Price</th>
                        <th>Stock</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    {blindBoxes.map((box) => (
                        <tr key={box.blindBoxId}>
                            <td>{box.blindBoxId}</td>
                            <td>{box.name}</td>
                            <td>{box.categoryName}</td>
                            <td>{box.rarity}</td>
                            <td>${box.price}</td>
                            <td>{box.stock}</td>
                            <td>
                                <button className="btn-edit" onClick={() => onEdit(box)}>Edit</button>
                                <button className="btn-delete" onClick={() => handleDelete(box.blindBoxId)}>Delete</button>
                            </td>
                        </tr>
                    ))}
                </tbody>
            </table>
        </div>
    );
}

export default BlindBoxList;
