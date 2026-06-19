import { useEffect, useState } from "react";
import "./App.css";

function App() {

  const [produtos, setProdutos] = useState([]);
  const [nome, setNome] = useState("");
  const [quantidade, setQuantidade] = useState("");
  const [produtosAcabando, setProdutosAcabando] = useState([]);
  const [produtosVencendo, setProdutosVencendo] = useState([]);
  const [dataValidade, setDataValidade] = useState("");
  const [idEditando, setIdEditando] = useState(null);
  const [busca, setBusca] = useState("");
  const [darkMode, setDarkMode] = useState(false);
  const [movimentacoes, setMovimentacoes] = useState([]);

  const carregarProdutos = () => {

    fetch("http://localhost:8080/produtos")
      .then(res => res.json())
      .then(data => setProdutos(data));

    fetch("http://localhost:8080/produtos/acabando")
      .then(res => res.json())
      .then(data => setProdutosAcabando(data));

    fetch("http://localhost:8080/produtos/vencendo")
      .then(res => res.json())
      .then(data => setProdutosVencendo(data));

    fetch("http://localhost:8080/movimentacoes")
      .then(res => res.json())
      .then(data => setMovimentacoes(data));
  };

  useEffect(() => {
    carregarProdutos();
  }, []);

  // CADASTRAR OU EDITAR
  const cadastrarProduto = (e) => {
    e.preventDefault();

    const produto = {
      nome,
      quantidade,
      dataValidade
    };

    const url = idEditando
      ? `http://localhost:8080/produtos/${idEditando}`
      : "http://localhost:8080/produtos";

    const metodo = idEditando ? "PUT" : "POST";

    fetch(url, {
      method: metodo,
      headers: {
        "Content-Type": "application/json"
      },
      body: JSON.stringify(produto)
    })
    .then(() => {
      setNome("");
      setQuantidade("");
      setDataValidade("");
      setIdEditando(null);
      carregarProdutos();
    });
  };

  const editarProduto = (produto) => {
    setNome(produto.nome);
    setQuantidade(produto.quantidade);
    setDataValidade(produto.dataValidade || "");
    setIdEditando(produto.id);
  };

  const deletarProduto = (id) => {
    fetch(`http://localhost:8080/produtos/${id}`, {
      method: "DELETE"
    })
    .then(() => carregarProdutos());
  };

  const consumirProduto = (id) => {
    fetch(`http://localhost:8080/produtos/consumir/${id}?quantidade=1`, {
      method: "PUT"
    })
    .then(() => carregarProdutos());
  };

  const totalProdutos = produtos.length;
  const totalAcabando = produtosAcabando.length;
  const totalVencendo = produtosVencendo.length;

  return (
    <div className={darkMode ? "container dark" : "container"}>

      <h1>📦 Sistema de Estoque</h1>

      <button onClick={() => setDarkMode(!darkMode)}>
        {darkMode ? " Claro" : " Escuro"}
      </button>

      {/* DASHBOARD */}
      <div className="dashboard">

        <div className="card">
          <h3>Total</h3>
          <p>{totalProdutos}</p>
        </div>

        <div className="card">
          <h3 style={{ color: "red" }}>Acabando</h3>
          <p>{totalAcabando}</p>
        </div>

        <div className="card">
          <h3 style={{ color: "orange" }}>Vencendo</h3>
          <p>{totalVencendo}</p>
        </div>

      </div>

      {/* FORM */}
      <div className="card">

        <h2>Cadastrar Produto</h2>

        <form onSubmit={cadastrarProduto}>

          <input
            className="input"
            placeholder="Nome"
            value={nome}
            onChange={(e) => setNome(e.target.value)}
          />

          <input
            className="input"
            type="number"
            placeholder="Quantidade"
            value={quantidade}
            onChange={(e) => setQuantidade(e.target.value)}
          />

          <input
            className="input"
            type="date"
            value={dataValidade}
            onChange={(e) => setDataValidade(e.target.value)}
          />

          <button className="botao" type="submit">
            {idEditando ? "Atualizar" : "Salvar"}
          </button>

        </form>

      </div>

      {/* LISTA */}
      <div className="card">

        <h2>📋 Produtos</h2>

        <input
          className="input"
          type="text"
          placeholder="🔍 Buscar produto..."
          value={busca}
          onChange={(e) => setBusca(e.target.value)}
        />

        <ul>

          {produtos
            .filter(p =>
              p.nome.toLowerCase().includes(busca.toLowerCase())
            )
            .map(p => (

              <li key={p.id} className="item">

                <span>{p.nome} - {p.quantidade}</span>

                <div>

                  <button onClick={() => consumirProduto(p.id)}>
                    ➖
                  </button>

                  <button onClick={() => deletarProduto(p.id)}>
                    🗑
                  </button>

                  <button onClick={() => editarProduto(p)}>
                    ✏️
                  </button>

                </div>

              </li>

            ))}

        </ul>

      </div>

      {/* ALERTAS */}
      <div className="card">

        <h2>⚠️ Produtos acabando</h2>

        {produtosAcabando.map(p => (
          <p key={p.id} style={{ color: "red" }}>
            {p.nome} - {p.quantidade}
          </p>
        ))}

      </div>

      <div className="card">

        <h2>⏰ Produtos vencendo</h2>

        {produtosVencendo.map(p => (
          <p key={p.id} style={{ color: "orange" }}>
            {p.nome} - {p.dataValidade}
          </p>
        ))}

      </div>

      {/* HISTÓRICO */}
      <div className="card">

        <h2>📊 Histórico</h2>

        {movimentacoes
          .slice()
          .sort((a, b) => new Date(b.data) - new Date(a.data))
          .map(m => (

            <p
              key={m.id}
              style={{
                color: m.tipo === "SAIDA" ? "red" : "green"
              }}
            >
              {m.produtoNome} - {m.quantidade} - {m.tipo} - {m.data}
            </p>

          ))}

      </div>

    </div>
  );
}

export default App;