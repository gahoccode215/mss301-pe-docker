import { useState, useEffect } from 'react';
import { createBlindBox, updateBlindBox } from '../services/api';

function BlindBoxForm({ editingBox, onSuccess, onCancel }) {
    const [formData, setFormData] = useState({
        categoryId: '',
        brandId: '',
        name: '',
        rarity: '',
        price: '',
        stock: '',
    });

    useEffect(() => {
        if (editingBox) {
            setFormData({
                categoryId: editingBox.categoryId,
                brandId: editingBox.brandId,
                name: editingBox.name,
                rarity: editingBox.rarity,
                price: editingBox.price,
                stock: editingBox.stock,
            });
        }
    }, [editingBox]);

    const handleSubmit = async (e) => {
        e.preventDefault();
        try {
            if (editingBox) {
                await updateBlindBox(editingBox.blindBoxId, formData);
            } else {
                await createBlindBox(formData);
            }
            onSuccess();
        } catch (error) {
            alert('Error: ' + (error.response?.data?.message || 'Failed to save'));
        }
    };

    return (
        <div className="form-container">
            <h2>{editingBox ? 'Edit BlindBox' : 'Create New BlindBox'}</h2>
            <form onSubmit={handleSubmit}>
                <div className="form-group">
                    <label>Category ID</label>
                    <input
                        type="number"
                        placeholder="Enter category ID"
                        value={formData.categoryId}
                        onChange={(e) => setFormData({ ...formData, categoryId: e.target.value })}
                        required
                    />
                </div>
                <div className="form-group">
                    <label>Brand ID</label>
                    <input
                        type="number"
                        placeholder="Enter brand ID"
                        value={formData.brandId}
                        onChange={(e) => setFormData({ ...formData, brandId: e.target.value })}
                        required
                    />
                </div>
                <div className="form-group">
                    <label>Name</label>
                    <input
                        type="text"
                        placeholder="Enter name (min 11 characters)"
                        value={formData.name}
                        onChange={(e) => setFormData({ ...formData, name: e.target.value })}
                        required
                    />
                </div>
                <div className="form-group">
                    <label>Rarity</label>
                    <input
                        type="text"
                        placeholder="Enter rarity"
                        value={formData.rarity}
                        onChange={(e) => setFormData({ ...formData, rarity: e.target.value })}
                        required
                    />
                </div>
                <div className="form-group">
                    <label>Price</label>
                    <input
                        type="number"
                        step="0.01"
                        placeholder="Enter price"
                        value={formData.price}
                        onChange={(e) => setFormData({ ...formData, price: e.target.value })}
                        required
                    />
                </div>
                <div className="form-group">
                    <label>Stock</label>
                    <input
                        type="number"
                        placeholder="Enter stock (1-100)"
                        value={formData.stock}
                        onChange={(e) => setFormData({ ...formData, stock: e.target.value })}
                        required
                    />
                </div>
                <div className="form-actions">
                    <button type="submit" className="btn-submit">
                        {editingBox ? 'Update' : 'Create'}
                    </button>
                    <button type="button" className="btn-cancel" onClick={onCancel}>
                        Cancel
                    </button>
                </div>
            </form>
        </div>
    );
}

export default BlindBoxForm;
