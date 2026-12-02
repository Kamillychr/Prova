import React, { useState, useEffect } from 'react';

function App() {
  const [bens, setBens] = useState([]);
  const [codigo, setCodigo] = useState(null); // ID do bem móvel
  const [descricao, setDescricao] = useState('');
  const [valor, setValor] = useState('');
  const [classificacao, setClassificacao] = useState('TANGIVEL');
  const [carregando, setCarregando] = useState(true);
  const [erro, setErro] = useState(null);

  const API_URL = 'http://localhost:8081/demo-api/bem-moveis';

  // 1. Buscar todos os bens móveis
  const carregarBens = () => {
    setCarregando(true);
    fetch(API_URL)
      .then((res) => {
        if (!res.ok) throw new Error(`Erro HTTP: ${res.status}`);
        return res.json();
      })
      .then((data) => {
        setBens(data);
        setCarregando(false);
        setErro(null);
      })
      .catch((err) => {
        setErro('Falha ao buscar dados: ' + err.message);
        setCarregando(false);
      });
  };

  useEffect(() => {
    carregarBens();
  }, []);

  // 2. Limpar formulário
  const limpar = () => {
    setCodigo(null);
    setDescricao('');
    setValor('');
    setClassificacao('TANGIVEL');
  };

  // 3. Salvar ou Atualizar
  const salvarOuAtualizar = (e) => {
    e.preventDefault();
    if (!descricao.trim() || !valor) return;

    const bemMovelDTO = { descricao, valor: Number(valor), classificacao };
    const metodo = codigo ? 'PUT' : 'POST';
    const url = codigo ? `${API_URL}/${codigo}` : API_URL;

    fetch(url, {
      method: metodo,
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(bemMovelDTO),
    })
      .then((res) => {
        if (!res.ok) throw new Error('Erro ao salvar/atualizar bem móvel');
        limpar();
        carregarBens();
      })
      .catch((err) => setErro(err.message));
  };

  // 4. Preparar para edição
  const prepararEdicao = (bem) => {
    setCodigo(bem.codigo);
    setDescricao(bem.descricao);
    setValor(bem.valor);
    setClassificacao(bem.classificacao);
  };

  // 5. Excluir bem móvel
  const excluir = (bemCodigo) => {
    if (!window.confirm('Tem certeza que deseja excluir este bem móvel?')) return;

    fetch(`${API_URL}/${bemCodigo}`, { method: 'DELETE' })
      .then((res) => {
        if (!res.ok) throw new Error('Erro ao excluir bem móvel');
        carregarBens();
      })
      .catch((err) => setErro(err.message));
  };

  return (
    <div style={styles.container}>
      <h1 style={styles.titulo}>Manutenção de Bens Móveis</h1>

      {/* Formulário de Cadastro / Edição */}
      <form onSubmit={salvarOuAtualizar} style={styles.form}>
        <div style={styles.inputGroup}>
          <input
            type="text"
            placeholder="Descrição do bem"
            value={descricao}
            onChange={(e) => setDescricao(e.target.value)}
            style={styles.input}
            required
          />
          <input
            type="number"
            step="0.01"
            placeholder="Valor"
            value={valor}
            onChange={(e) => setValor(e.target.value)}
            style={styles.input}
            required
          />
          <select
            value={classificacao}
            onChange={(e) => setClassificacao(e.target.value)}
            style={styles.input}
          >
            <option value="TANGIVEL">Tangível</option>
            <option value="INTANGIVEL">Intangível</option>
          </select>
        </div>
        <div style={styles.buttonGroup}>
          <button type="submit" style={styles.btnSalvar}>
            {codigo ? 'Atualizar' : 'Salvar'}
          </button>
          <button type="button" onClick={limpar} style={styles.btnLimpar}>
            Limpar
          </button>
        </div>
      </form>

      {erro && <div style={styles.erroBox}>{erro}</div>}

      {/* Tabela de Listagem */}
      <h2 style={styles.subtitulo}>Lista de Bens Móveis Cadastrados</h2>
      {carregando ? (
        <p>A carregar bens móveis...</p>
      ) : bens.length === 0 ? (
        <p>Nenhum bem móvel cadastrado.</p>
      ) : (
        <table style={styles.table}>
          <thead>
            <tr>
              <th style={styles.th}>Código</th>
              <th style={styles.th}>Descrição</th>
              <th style={styles.th}>Valor</th>
              <th style={styles.th}>Classificação</th>
              <th style={styles.th}>Ações</th>
            </tr>
          </thead>
          <tbody>
            {bens.map((bem) => (
              <tr key={bem.codigo}>
                <td style={styles.td}>{bem.codigo}</td>
                <td style={styles.td}>{bem.descricao}</td>
                <td style={styles.td}>R$ {bem.valor}</td>
                <td style={styles.td}>{bem.classificacao}</td>
                <td style={styles.td}>
                  <button
                    onClick={() => prepararEdicao(bem)}
                    style={styles.btnEditar}
                  >
                    Editar
                  </button>
                  <button
                    onClick={() => excluir(bem.codigo)}
                    style={styles.btnExcluir}
                  >
                    Excluir
                  </button>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      )}
    </div>
  );
}

const styles = {
  container: { maxWidth: '900px', margin: '40px auto', padding: '0 20px', fontFamily: 'Segoe UI, sans-serif' },
  titulo: { borderBottom: '2px solid #2563eb', paddingBottom: '8px', marginBottom: '20px', color: '#1e3a8a' },
  subtitulo: { fontSize: '1.2rem', marginBottom: '15px', color: '#374151' },
  form: { display: 'flex', flexDirection: 'column', gap: '12px', marginBottom: '30px', background: '#f8fafc', padding: '20px', borderRadius: '8px', border: '1px solid #e2e8f0' },
  inputGroup: { display: 'flex', gap: '12px' },
  input: { flex: 1, padding: '10px', borderRadius: '4px', border: '1px solid #cbd5e1', fontSize: '1rem' },
  buttonGroup: { display: 'flex', gap: '10px' },
  btnSalvar: { padding: '10px 20px', backgroundColor: '#2563eb', color: '#fff', border: 'none', borderRadius: '4px', cursor: 'pointer', fontWeight: '600' },
  btnLimpar: { padding: '10px 20px', backgroundColor: '#64748b', color: '#fff', border: 'none', borderRadius: '4px', cursor: 'pointer', fontWeight: '600' },
  btnEditar: { padding: '6px 12px', backgroundColor: '#0284c7', color: '#fff', border: 'none', borderRadius: '4px', cursor: 'pointer', marginRight: '6px' },
  btnExcluir: { padding: '6px 12px', backgroundColor: '#dc2626', color: '#fff', border: 'none', borderRadius: '4px', cursor: 'pointer' },
  erroBox: { backgroundColor: '#fee2e2', color: '#b91c1c', padding: '10px', borderRadius: '4px', marginBottom: '15px' },
  table: { width: '100%', borderCollapse: 'collapse', background: '#fff', boxShadow: '0 1px 3px rgba(0,0,0,0.1)' },
  th: { backgroundColor: '#2563eb', color: '#fff', padding: '12px', textAlign: 'left' },
  td: { padding: '12px', borderBottom: '1px solid #e2e8f0' },
};

export default App;