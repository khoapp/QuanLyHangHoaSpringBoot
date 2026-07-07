import { useEffect, useMemo, useState } from 'react';
import { ArrowRightLeft, Pencil, Plus, RefreshCcw, Search, Save, Trash2 } from 'lucide-react';
import { api } from './api';

const MODES = [
  { key: 'all', label: 'Tat ca', apiType: null },
  { key: 'sanh-su', label: 'Sanh su', apiType: 'sanh-su', loaiHang: 'SANH_SU' },
  { key: 'thuc-pham', label: 'Thuc pham', apiType: 'thuc-pham', loaiHang: 'THUC_PHAM' },
  { key: 'dien-may', label: 'Dien may', apiType: 'dien-may', loaiHang: 'DIEN_MAY' }
];

const EMPTY_FORM = {
  maHang: '',
  tenHang: '',
  soLuongTon: '',
  donGia: '',
  nhaSanXuat: '',
  ngayNhapKho: '',
  ngaySanXuat: '',
  ngayHetHan: '',
  nhaCungCap: '',
  thoiGianBaoHanh: '',
  congSuat: ''
};

function modeFromLoaiHang(loaiHang) {
  return MODES.find((item) => item.loaiHang === loaiHang)?.key || 'all';
}

function toFormFromRow(row) {
  return {
    maHang: row.maHang || '',
    tenHang: row.tenHang || '',
    soLuongTon: row.soLuongTon ?? '',
    donGia: row.donGia ?? '',
    nhaSanXuat: row.nhaSanXuat || '',
    ngayNhapKho: row.ngayNhapKho || '',
    ngaySanXuat: row.ngaySanXuat || '',
    ngayHetHan: row.ngayHetHan || '',
    nhaCungCap: row.nhaCungCap || '',
    thoiGianBaoHanh: row.thoiGianBaoHanh ?? '',
    congSuat: row.congSuat ?? ''
  };
}

function formatMoney(value) {
  return new Intl.NumberFormat('vi-VN').format(Number(value || 0));
}

function typeLabel(loaiHang) {
  return MODES.find((item) => item.loaiHang === loaiHang)?.label || loaiHang || '-';
}

export default function App() {
  const [mode, setMode] = useState('all');
  const [rows, setRows] = useState([]);
  const [query, setQuery] = useState({ maHang: '', ngayNhapKho: '' });
  const [form, setForm] = useState(EMPTY_FORM);
  const [draftType, setDraftType] = useState('sanh-su');
  const [editingMaHang, setEditingMaHang] = useState('');
  const [stockTarget, setStockTarget] = useState(null);
  const [stockDelta, setStockDelta] = useState('');
  const [stockReason, setStockReason] = useState('');
  const [loading, setLoading] = useState(false);
  const [message, setMessage] = useState(null);
  const [error, setError] = useState(null);

  const currentMode = MODES.find((item) => item.key === mode) || MODES[0];

  async function loadByMode(nextMode = mode) {
    const selected = MODES.find((item) => item.key === nextMode) || MODES[0];
    setLoading(true);
    setError(null);
    try {
      if (selected.apiType) {
        const json = await api.listByType(selected.apiType);
        setRows(json.data || []);
      } else {
        const json = await api.listAll();
        setRows(json.data || []);
      }
    } catch (e) {
      setError(e.message);
    } finally {
      setLoading(false);
    }
  }

  async function reloadVisibleRows() {
    if (query.maHang || query.ngayNhapKho) {
      const payload = await api.search(query);
      setRows(payload.data || []);
      return;
    }

    await loadByMode(mode);
  }

  async function refresh() {
    setQuery({ maHang: '', ngayNhapKho: '' });
    await loadByMode(mode);
  }

  useEffect(() => {
    setQuery({ maHang: '', ngayNhapKho: '' });
    loadByMode(mode);
    setForm(EMPTY_FORM);
    setDraftType(mode === 'all' ? 'sanh-su' : mode);
    setEditingMaHang('');
    setStockTarget(null);
    setStockDelta('');
    setStockReason('');
  }, [mode]);

  const stats = useMemo(() => {
    const total = rows.length;
    const totalStock = rows.reduce((sum, row) => sum + Number(row.soLuongTon || 0), 0);
    const totalValue = rows.reduce((sum, row) => sum + Number(row.soLuongTon || 0) * Number(row.donGia || 0), 0);
    return { total, totalStock, totalValue };
  }, [rows]);

  function updateField(name, value) {
    setForm((prev) => ({ ...prev, [name]: value }));
  }

  function beginCreate() {
    setEditingMaHang('');
    setForm(EMPTY_FORM);
    setDraftType(mode === 'all' ? 'sanh-su' : mode);
    setStockTarget(null);
    setMessage(null);
    setError(null);
  }

  function beginEdit(row) {
    setEditingMaHang(row.maHang);
    setForm(toFormFromRow(row));
    setDraftType(modeFromLoaiHang(row.loaiHang));
    setStockTarget(null);
    setMessage(null);
    setError(null);
  }

  async function submitForm(event) {
    event.preventDefault();
    const apiType = MODES.find((item) => item.key === draftType)?.apiType;
    if (!apiType) {
      setError('Chon loai hang truoc khi luu.');
      return;
    }

    const body = {
      maHang: form.maHang.trim(),
      tenHang: form.tenHang.trim(),
      soLuongTon: Number(form.soLuongTon),
      donGia: Number(form.donGia)
    };

    if (apiType === 'sanh-su') {
      Object.assign(body, {
        nhaSanXuat: form.nhaSanXuat.trim(),
        ngayNhapKho: form.ngayNhapKho
      });
    }
    if (apiType === 'thuc-pham') {
      Object.assign(body, {
        ngaySanXuat: form.ngaySanXuat,
        ngayHetHan: form.ngayHetHan,
        nhaCungCap: form.nhaCungCap.trim()
      });
    }
    if (apiType === 'dien-may') {
      Object.assign(body, {
        thoiGianBaoHanh: Number(form.thoiGianBaoHanh),
        congSuat: Number(form.congSuat)
      });
    }

    setLoading(true);
    setError(null);
    try {
      if (editingMaHang) {
        await api.update(apiType, editingMaHang, body);
        setMessage('Cap nhat thanh cong.');
      } else {
        await api.create(apiType, body);
        setMessage('Tao moi thanh cong.');
      }
      setForm(EMPTY_FORM);
      setEditingMaHang('');
      await reloadVisibleRows();
    } catch (e) {
      setError(e.message);
    } finally {
      setLoading(false);
    }
  }

  async function removeRow(row) {
    const apiType = MODES.find((item) => item.loaiHang === row.loaiHang)?.apiType;
    if (!apiType) return;
    setLoading(true);
    setError(null);
    try {
      await api.remove(apiType, row.maHang);
      setMessage(`Da xoa ${row.maHang}.`);
      await reloadVisibleRows();
    } catch (e) {
      setError(e.message);
    } finally {
      setLoading(false);
    }
  }

  async function searchRows(event) {
    event.preventDefault();
    setLoading(true);
    setError(null);
    try {
      const payload = await api.search(query);
      setRows(payload.data || []);
    } catch (e) {
      setError(e.message);
    } finally {
      setLoading(false);
    }
  }

  async function applyStockChange(event) {
    event.preventDefault();
    if (!stockTarget) return;
    setLoading(true);
    setError(null);
    try {
      await api.updateStock(stockTarget.maHang, Number(stockDelta), stockReason.trim());
      setMessage('Da cap nhat ton kho.');
      setStockDelta('');
      setStockReason('');
      setStockTarget(null);
      await reloadVisibleRows();
    } catch (e) {
      setError(e.message);
    } finally {
      setLoading(false);
    }
  }

  function renderExtraFields() {
    if (draftType === 'sanh-su') {
      return (
        <>
          <label>
            Nha san xuat
            <input value={form.nhaSanXuat} onChange={(e) => updateField('nhaSanXuat', e.target.value)} />
          </label>
          <label>
            Ngay nhap kho
            <input type="date" value={form.ngayNhapKho} onChange={(e) => updateField('ngayNhapKho', e.target.value)} />
          </label>
        </>
      );
    }
    if (draftType === 'thuc-pham') {
      return (
        <>
          <label>
            Ngay san xuat
            <input type="date" value={form.ngaySanXuat} onChange={(e) => updateField('ngaySanXuat', e.target.value)} />
          </label>
          <label>
            Ngay het han
            <input type="date" value={form.ngayHetHan} onChange={(e) => updateField('ngayHetHan', e.target.value)} />
          </label>
          <label>
            Nha cung cap
            <input value={form.nhaCungCap} onChange={(e) => updateField('nhaCungCap', e.target.value)} />
          </label>
        </>
      );
    }
    if (draftType === 'dien-may') {
      return (
        <>
          <label>
            Thoi gian bao hanh
            <input type="number" min="1" value={form.thoiGianBaoHanh} onChange={(e) => updateField('thoiGianBaoHanh', e.target.value)} />
          </label>
          <label>
            Cong suat
            <input type="number" min="1" step="0.01" value={form.congSuat} onChange={(e) => updateField('congSuat', e.target.value)} />
          </label>
        </>
      );
    }
    return null;
  }

  const visibleRows = rows;

  return (
    <div className="shell">
      <header className="topbar">
        <div>
          <div className="eyebrow">Spring Boot + Oracle + React</div>
          <h1>Quan ly hang hoa</h1>
        </div>
        <div className="toolbar">
          <button type="button" className="btn ghost" onClick={refresh} title="Tai lai danh sach">
            <RefreshCcw size={16} />
            Lam moi
          </button>
          <button type="button" className="btn primary" onClick={beginCreate} title="Tao moi mat hang">
            <Plus size={16} />
            Tao moi
          </button>
        </div>
      </header>

      <section className="band">
        <form className="searchbar" onSubmit={searchRows}>
          <label>
            Ma hang
            <input value={query.maHang} onChange={(e) => setQuery((prev) => ({ ...prev, maHang: e.target.value }))} placeholder="VD: TP001" />
          </label>
          <label>
            Ngay nhap kho
            <input type="date" value={query.ngayNhapKho} onChange={(e) => setQuery((prev) => ({ ...prev, ngayNhapKho: e.target.value }))} />
          </label>
          <button className="btn primary" type="submit">
            <Search size={16} />
            Tim kiem
          </button>
          <button
            className="btn ghost"
            type="button"
            onClick={async () => {
              setQuery({ maHang: '', ngayNhapKho: '' });
              await loadByMode(mode);
            }}
          >
            Xoa loc
          </button>
        </form>
      </section>

      <section className="tabs">
        {MODES.map((item) => (
          <button key={item.key} type="button" className={item.key === mode ? 'tab active' : 'tab'} onClick={() => setMode(item.key)}>
            {item.label}
          </button>
        ))}
      </section>

      <section className="stats">
        <div><strong>{stats.total}</strong><span>Mat hang</span></div>
        <div><strong>{stats.totalStock}</strong><span>Ton kho</span></div>
        <div><strong>{formatMoney(stats.totalValue)}</strong><span>Gia tri</span></div>
      </section>

      {(message || error) && (
        <section className={error ? 'alert error' : 'alert ok'}>
          {error || message}
        </section>
      )}

      <main className="layout">
        <section className="panel list-panel">
          <div className="panel-head">
            <h2>Danh sach</h2>
            <span>{loading ? 'Dang tai...' : `${visibleRows.length} dong`}</span>
          </div>

          <div className="table-wrap">
            <table>
              <thead>
                <tr>
                  <th>Ma</th>
                  <th>Ten</th>
                  <th>Loai</th>
                  <th>Ton</th>
                  <th>Don gia</th>
                  <th>VAT</th>
                  <th>Danh gia</th>
                  <th>Thong tin</th>
                  <th>Hanh dong</th>
                </tr>
              </thead>
              <tbody>
                {visibleRows.map((row) => (
                  <tr key={row.maHang}>
                    <td className="mono">{row.maHang}</td>
                    <td>{row.tenHang}</td>
                    <td>{typeLabel(row.loaiHang)}</td>
                    <td>{row.soLuongTon}</td>
                    <td>{formatMoney(row.donGia)}</td>
                    <td>{formatMoney(row.VAT ?? row.vat)}</td>
                    <td>{row.danhGia}</td>
                    <td className="details">
                      {row.loaiHang === 'SANH_SU' && `${row.nhaSanXuat || '-'} | ${row.ngayNhapKho || '-'}`}
                      {row.loaiHang === 'THUC_PHAM' && `${row.ngaySanXuat || '-'} -> ${row.ngayHetHan || '-'} | ${row.nhaCungCap || '-'}`}
                      {row.loaiHang === 'DIEN_MAY' && `${row.thoiGianBaoHanh || '-'} thang | ${row.congSuat || '-'} W`}
                    </td>
                    <td>
                      <div className="row-actions">
                        <button type="button" className="icon-btn" onClick={() => beginEdit(row)} title="Sua">
                          <Pencil size={16} />
                        </button>
                        <button type="button" className="icon-btn" onClick={() => setStockTarget(row)} title="Cap nhat ton kho">
                          <ArrowRightLeft size={16} />
                        </button>
                        <button type="button" className="icon-btn danger" onClick={() => removeRow(row)} title="Xoa">
                          <Trash2 size={16} />
                        </button>
                      </div>
                    </td>
                  </tr>
                ))}
                {!visibleRows.length && (
                  <tr>
                    <td colSpan="9" className="empty">Khong co du lieu phu hop.</td>
                  </tr>
                )}
              </tbody>
            </table>
          </div>
        </section>

        <aside className="panel form-panel">
          <div className="panel-head">
            <h2>{editingMaHang ? `Sua ${editingMaHang}` : 'Tao moi'}</h2>
            <span>{mode === 'all' ? `Loai dang chinh sua: ${typeLabel(MODES.find((item) => item.key === draftType)?.loaiHang)}` : currentMode.label}</span>
          </div>

          <form className="form-grid" onSubmit={submitForm}>
            {mode === 'all' && (
              <label>
                Loai hang
                <select value={draftType} onChange={(e) => setDraftType(e.target.value)}>
                  {MODES.filter((item) => item.apiType).map((item) => (
                    <option key={item.key} value={item.key}>
                      {item.label}
                    </option>
                  ))}
                </select>
              </label>
            )}
            <label>
              Ma hang
              <input value={form.maHang} onChange={(e) => updateField('maHang', e.target.value)} disabled={Boolean(editingMaHang)} />
            </label>
            <label>
              Ten hang
              <input value={form.tenHang} onChange={(e) => updateField('tenHang', e.target.value)} />
            </label>
            <label>
              So luong ton
              <input type="number" min="0" value={form.soLuongTon} onChange={(e) => updateField('soLuongTon', e.target.value)} />
            </label>
            <label>
              Don gia
              <input type="number" min="1" step="0.01" value={form.donGia} onChange={(e) => updateField('donGia', e.target.value)} />
            </label>
            {renderExtraFields()}

            <button className="btn primary full" type="submit">
              <Save size={16} />
              {editingMaHang ? 'Cap nhat' : 'Luu'}
            </button>
            <button type="button" className="btn ghost full" onClick={beginCreate}>
              Huy
            </button>
          </form>

          <div className="subpanel">
            <h3>Cap nhat ton kho</h3>
            {stockTarget ? (
              <form className="form-grid" onSubmit={applyStockChange}>
                <div className="hint mono">{stockTarget.maHang} - {stockTarget.tenHang}</div>
                <label>
                  So luong thay doi
                  <input type="number" value={stockDelta} onChange={(e) => setStockDelta(e.target.value)} />
                </label>
                <label>
                  Ly do
                  <input value={stockReason} onChange={(e) => setStockReason(e.target.value)} />
                </label>
                <button className="btn primary full" type="submit">
                  <Save size={16} />
                  Cap nhat ton
                </button>
              </form>
            ) : (
              <p className="hint">Chon mot dong trong bang de cap nhat ton kho.</p>
            )}
          </div>
        </aside>
      </main>
    </div>
  );
}
