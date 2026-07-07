const BASE_URL = import.meta.env.VITE_API_BASE_URL || '';

async function request(path, options = {}) {
  const response = await fetch(`${BASE_URL}${path}`, {
    headers: {
      'Content-Type': 'application/json',
      ...(options.headers || {})
    },
    ...options
  });

  const payload = await response.json().catch(() => null);

  if (!response.ok) {
    const message = payload?.message || `Request failed with status ${response.status}`;
    throw new Error(message);
  }

  return payload;
}

export const api = {
  listAll: () => request('/api/hang-hoa'),
  listByType: (type) => request(`/api/${type}`),
  search: (params) => {
    const query = new URLSearchParams();
    if (params.maHang) query.set('maHang', params.maHang);
    if (params.ngayNhapKho) query.set('ngayNhapKho', params.ngayNhapKho);
    return request(`/api/hang-hoa/tim-kiem?${query.toString()}`);
  },
  create: (type, body) => request(`/api/${type}`, { method: 'POST', body: JSON.stringify(body) }),
  update: (type, maHang, body) => request(`/api/${type}/${encodeURIComponent(maHang)}`, { method: 'PUT', body: JSON.stringify(body) }),
  remove: (type, maHang) => request(`/api/${type}/${encodeURIComponent(maHang)}`, { method: 'DELETE' }),
  updateStock: (maHang, soLuongThayDoi, lyDo) =>
    request(`/api/hang-hoa/${encodeURIComponent(maHang)}/ton-kho`, {
      method: 'PATCH',
      body: JSON.stringify({ soLuongThayDoi, lyDo })
    })
};
