import { useState, useEffect } from 'react';
import { getAllBlindBoxes, deleteBlindBox, createBlindBox, updateBlindBox } from '../services/api';
import { toast } from 'react-toastify';
import ConfirmModal from '../components/ConfirmModal';

function Management() {
    const [blindBoxes, setBlindBoxes] = useState([]);
    const [loading, setLoading] = useState(true);
    const [showForm, setShowForm] = useState(false);
    const [editingBox, setEditingBox] = useState(null);
    const [errors, setErrors] = useState({});
    const [showConfirm, setShowConfirm] = useState(false);
    const [deleteId, setDeleteId] = useState(null);
    const [formData, setFormData] = useState({
        categoryId: '',
        brandId: '',
        name: '',
        rarity: '',
        price: '',
        stock: '',
    });

    useEffect(() => {
        fetchBlindBoxes();
    }, []);

    const fetchBlindBoxes = async () => {
        try {
            const response = await getAllBlindBoxes();
            setBlindBoxes(response.data);
        } catch (error) {
            handleError(error, 'fetching blind boxes');
        } finally {
            setLoading(false);
        }
    };

    const handleError = (error, action) => {
        if (error.response?.status === 403) {
            toast.error('You do not have permission');
        } else if (error.response?.status === 401) {
            toast.error('You do not have permission');
            localStorage.removeItem('token');
            window.location.href = '/login';
        } else {
            const errorMessage = error.response?.data?.message || `Failed to ${action}`;
            toast.error(errorMessage);
        }
    };

    const handleDelete = (id) => {
        setDeleteId(id);
        setShowConfirm(true);
    };

    const confirmDelete = async () => {
        try {
            await deleteBlindBox(deleteId);
            toast.success('Blind box deleted successfully!');
            fetchBlindBoxes();
        } catch (error) {
            handleError(error, 'delete');
        } finally {
            setShowConfirm(false);
            setDeleteId(null);
        }
    };

    const cancelDelete = () => {
        setShowConfirm(false);
        setDeleteId(null);
    };

    const handleEdit = (box) => {
        setEditingBox(box);
        setFormData({
            categoryId: box.categoryId,
            brandId: box.brandId,
            name: box.name,
            rarity: box.rarity,
            price: box.price,
            stock: box.stock,
        });
        setErrors({});
        setShowForm(true);
    };

    const handleSubmit = async (e) => {
        e.preventDefault();
        setErrors({});

        try {
            if (editingBox) {
                await updateBlindBox(editingBox.blindBoxId, formData);
                toast.success('Blind box updated successfully!');
            } else {
                await createBlindBox(formData);
                toast.success('Blind box created successfully!');
            }
            setShowForm(false);
            setEditingBox(null);
            setFormData({ categoryId: '', brandId: '', name: '', rarity: '', price: '', stock: '' });
            fetchBlindBoxes();
        } catch (error) {
            if (error.response?.status === 400) {
                const errorData = error.response.data;
                if (typeof errorData === 'object' && !errorData.message) {
                    setErrors(errorData);
                    toast.error('Validation failed. Please check the form.');
                } else {
                    toast.error(errorData.message || 'Validation failed');
                }
            } else if (error.response?.status === 403 || error.response?.status === 401) {
                handleError(error, 'save');
            } else {
                toast.error(error.response?.data?.message || 'Failed to save');
            }
        }
    };

    if (loading) return <div className="loading">Loading...</div>;

    return (
        <div className="management-container">
            <ConfirmModal
                isOpen={showConfirm}
                title="Delete Blind Box"
                message="Are you sure you want to delete this blind box? This action cannot be undone."
                onConfirm={confirmDelete}
                onCancel={cancelDelete}
            />

            <div className="management-header">
                <h1>BlindBox Management</h1>
                <div className="header-buttons">
                    <button
                        className="btn btn-primary"
                        onClick={() => {
                            setShowForm(!showForm);
                            setEditingBox(null);
                            setFormData({ categoryId: '', brandId: '', name: '', rarity: '', price: '', stock: '' });
                            setErrors({});
                        }}
                    >
                        {showForm ? 'View List' : 'Create New'}
                    </button>
                </div>
            </div>

            {showForm ? (
                <div className="form-container">
                    <h2>{editingBox ? 'Edit BlindBox' : 'Create New BlindBox'}</h2>
                    <form onSubmit={handleSubmit}>
                        <div className="form-group">
                            <label>Category ID</label>
                            <input
                                type="number"
                                value={formData.categoryId}
                                onChange={(e) => setFormData({ ...formData, categoryId: e.target.value })}
                                required
                            />
                            {errors.categoryId && <span className="error-text">{errors.categoryId}</span>}
                        </div>

                        <div className="form-group">
                            <label>Brand ID</label>
                            <input
                                type="number"
                                value={formData.brandId}
                                onChange={(e) => setFormData({ ...formData, brandId: e.target.value })}
                                required
                            />
                            {errors.brandId && <span className="error-text">{errors.brandId}</span>}
                        </div>

                        <div className="form-group">
                            <label>Name (min 11 characters)</label>
                            <input
                                type="text"
                                value={formData.name}
                                onChange={(e) => setFormData({ ...formData, name: e.target.value })}
                                required
                            />
                            {errors.name && <span className="error-text">{errors.name}</span>}
                        </div>

                        <div className="form-group">
                            <label>Rarity</label>
                            <input
                                type="text"
                                value={formData.rarity}
                                onChange={(e) => setFormData({ ...formData, rarity: e.target.value })}
                                required
                            />
                            {errors.rarity && <span className="error-text">{errors.rarity}</span>}
                        </div>

                        <div className="form-group">
                            <label>Price (must be &gt; 0)</label>
                            <input
                                type="number"
                                step="0.01"
                                value={formData.price}
                                onChange={(e) => setFormData({ ...formData, price: e.target.value })}
                                required
                            />
                            {errors.price && <span className="error-text">{errors.price}</span>}
                        </div>

                        <div className="form-group">
                            <label>Stock (1-100)</label>
                            <input
                                type="number"
                                value={formData.stock}
                                onChange={(e) => setFormData({ ...formData, stock: e.target.value })}
                                required
                            />
                            {errors.stock && <span className="error-text">{errors.stock}</span>}
                        </div>

                        <div className="form-actions">
                            <button type="submit" className="btn-submit">
                                {editingBox ? 'Update' : 'Create'}
                            </button>
                            <button type="button" className="btn-cancel" onClick={() => setShowForm(false)}>
                                Cancel
                            </button>
                        </div>
                    </form>
                </div>
            ) : (
                <div className="table-container">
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
                                        <button className="btn-edit" onClick={() => handleEdit(box)}>Edit</button>
                                        <button className="btn-delete" onClick={() => handleDelete(box.blindBoxId)}>Delete</button>
                                    </td>
                                </tr>
                            ))}
                        </tbody>
                    </table>
                </div>
            )}
        </div>
    );
}

export default Management;
