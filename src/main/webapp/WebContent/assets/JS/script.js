document.addEventListener("DOMContentLoaded", () => {
	if (window.location.pathname.includes("cartoesCliente.html")) {
		let contas = JSON.parse(localStorage.getItem("contas"));
		listarContas(contas);

	}
	if (window.location.pathname.includes("contaCliente.html")) {
		let conta = JSON.parse(localStorage.getItem("conta"));
		exibirConta(conta);
		
	}
})


function logar() {
	let login = document.getElementById("login");
	let senha = document.getElementById("senha");
	let msg = document.getElementById("mensagemErro")


	fetch("http://localhost:8080/gerenciadorCartoes/login", {
		method: "POST",
		headers: {
			"Content-Type": "application/json"
		},
		body: JSON.stringify({
			login: login.value,
			senha: senha.value
		})
	}).then(res => res.json())
		.then(data => {

			if (data.sucesso) {
				msg.style.visibility = "hidden";
				window.location.href = "templates/buscaCliente.html";
			}
			else {
				msg.style.visibility = "visible";
			}
		})
		.catch(err => {
			console.error("Erro na requisição: ", err);
			msg.style.visibility = "visible";
		})




	login.value = "";
	senha.value = "";

}


function buscarCliente() {
	let cpf = document.getElementById("cpf");



	fetch("http://localhost:8080/gerenciadorCartoes/buscaCliente", {
		method: "POST",
		headers: {
			"Content-Type": "application/json"
		},
		body: JSON.stringify({
			cpf: cpf.value
		})


	}).then(res => res.json())
		.then(data => {
			
			console.log(data);
			let msg = document.getElementById("naoEncontrado");
			if (data.length == 0) {
				msg.style.visibility = "visible";
			} else {
				msg.style.visibility = "hidden";
				localStorage.setItem("contas", JSON.stringify(data));
				window.location.href = "cartoesCliente.html";

			}
		
			
		})
		.catch(err => {
			console.error("Erro na requisição: ", err);
		})
	cpf.value = '';
}

function capitalize(str) {
	return str.charAt(0).toUpperCase() + str.slice(1);
}

function listarContas(contas) {

	let i = 0;
	for (let conta of contas) {

		conta.status = capitalize(conta.status_conta);
		conta.nome_estabelecimento = capitalize(conta.nome_estabelecimento);
		conta.nome_cliente = capitalize(conta.nome_cliente);

		let novaConta = document.createElement("div");
		novaConta.classList.add("conta");
		novaConta.id = "conta-" + i;
		novaConta.addEventListener("dblclick", () => {
			abrirConta(novaConta.id.slice(6));

		})


		let nomeEst = document.createElement("h2");
		nomeEst.textContent = `Estabelecimento: ${conta.nome_estabelecimento}`;

		let nomeTitular = document.createElement("p");
		nomeTitular.textContent = `Nome do titular: ${conta.nome_cliente}`;

		let status = document.createElement("p");
		status.textContent = `Status da conta: ${conta.status}`;

		novaConta.appendChild(nomeEst);
		novaConta.appendChild(nomeTitular);
		novaConta.appendChild(status);


		document.getElementById("contas").appendChild(novaConta);

		i++;
	}
}

function formatarDataDDMM(dataStr) {
	const data = new Date(dataStr);

	const dia = String(data.getDate()).padStart(2, "0");
	const mes = String(data.getMonth() + 1).padStart(2, "0");

	return `${dia}/${mes}`;
}

function formatarMesAno(dataStr) {
	const data = new Date(dataStr);

	const mes = String(data.getMonth() + 1).padStart(2, "0");
	const ano = String(data.getFullYear()).slice(-2); // últimos 2 dígitos

	return `${mes}/${ano}`;
}

function abrirConta(id) {
	let contas = JSON.parse(localStorage.getItem("contas"));
	localStorage.setItem("conta", JSON.stringify(contas[id]));
	window.location.href = "contaCliente.html";
}

function exibirConta(conta) {

	fetch("http://localhost:8080/gerenciadorCartoes/ExibeConta", {
		method: "POST",
		headers: {
			"Content-Type": "application/json"
		},
		body: JSON.stringify({
			cod_cliente: conta.cod_cliente,
			cod_estabelecimento: conta.cod_estabelecimento
		})
	}).then(res => res.json())
		.then(data => {

			let dadosConta = data;
			console.log(dadosConta.limite_disponivel);

			document.getElementById("nomeTitular").innerText += dadosConta.nome_cliente;
			document.getElementById("statusConta").innerText += capitalize(dadosConta.status_conta);

			document.getElementById("nomeEst").innerText += dadosConta.nome_estabelecimento;
			document.getElementById("statusCartao").innerText += capitalize(dadosConta.status_cartao);
			document.getElementById("conTotal").innerText += dadosConta.consumo_total;
			document.getElementById("limTotal").innerText += dadosConta.limite_total;
			document.getElementById("limDisponivel").innerText += dadosConta.limite_disponivel;

			let validadeCartao = formatarDataDDMM(dadosConta.vencimento_cartao);
			document.getElementById("validadeCartao").innerText += validadeCartao;




			document.getElementById("cep").innerText += dadosConta.cep;
			document.getElementById("logradouro").innerText += dadosConta.logradouro;
			document.getElementById("bairro").innerText += dadosConta.bairro;
			document.getElementById("municipio").innerText += dadosConta.municipio;
			document.getElementById("uf").innerText += dadosConta.uf;


			document.getElementById("vlrFatura").innerText += dadosConta.valor_fatura;
			let vencimentoFatura = formatarDataDDMM(dadosConta.vencimento_fatura);
			document.getElementById("vencFtr").innerText += vencimentoFatura;

		}).catch(err => {
			console.error("Erro na requisição: ", err);
		});


}

function revelarProdutos() {
	document.getElementById("overlay").style.display = "block";
	document.getElementById("divProdutos").style.display = "block";

	let conta = JSON.parse(localStorage.getItem("conta"));
	fetch("http://localhost:8080/gerenciadorCartoes/produtos", {
		method: "POST",
		headers: {
			"Content-Type": "application/json"
		},
		body: JSON.stringify({
			action: "listar",
			cod_conta: conta.cod_conta
		})
	}).then(res => res.json())
		.then(data => {
			localStorage.setItem("produtos", JSON.stringify(data));
			listarProdutos(data);
		}).catch(err => {
			console.error("Erro na requisição: ", err);
		});

}


function fecharProdutos() {
	document.getElementById("overlay").style.display = "none";
	document.getElementById("divProdutos").style.display = "none";
}


function listarProdutos(produtos) {
	let divProdutos = document.getElementById("produtos");
	divProdutos.innerHTML = "";
	let i = 0;
	for (let produto of produtos) {

		let novoProduto = document.createElement("div");
		novoProduto.classList.add("produto");
		novoProduto.id = "produto-" + i;
		let statusProduto = document.createElement("p");
		if (produto.ativo) {
			novoProduto.classList.add("produtoAtivo");
			novoProduto.addEventListener("dblclick", () => {
				abrirProdutoAtivo(novoProduto.id.slice(8));
			})
			statusProduto.textContent = "Ativo";
		} else {
			novoProduto.classList.add("produtoInativo");
			novoProduto.addEventListener("dblclick", () => {
				abrirProdutoInativo(novoProduto.id.slice(8));
			})
			statusProduto.textContent = "Inativo";
		}


		let nomeProduto = document.createElement("h4");
		nomeProduto.textContent = produto.nome_produto
		let valorProduto = document.createElement("p");
		valorProduto.textContent = `Valor: R$${produto.valor_produto}`;


		novoProduto.appendChild(nomeProduto);
		novoProduto.appendChild(valorProduto);
		novoProduto.appendChild(statusProduto);

		divProdutos.appendChild(novoProduto);
		i++;
	}

}

function abrirProdutoInativo(id) {
	let produtos = JSON.parse(localStorage.getItem("produtos"));
	localStorage.setItem("produto", JSON.stringify(produtos[id]));

	document.getElementById("aderirProduto").style.display = "flex";
}

function abrirProdutoAtivo(id) {
	let produtos = JSON.parse(localStorage.getItem("produtos"));
	localStorage.setItem("produto", JSON.stringify(produtos[id]));

	document.getElementById("cancelarProduto").style.display = "flex";
}

function aderirProduto() {
	let conta = JSON.parse(localStorage.getItem("conta"));
	let produto = JSON.parse(localStorage.getItem("produto"));



	fetch("http://localhost:8080/gerenciadorCartoes/produtos", {
		method: "POST",
		headers: {
			"Content-Type": "application/json"
		},

		body: JSON.stringify({
			action: "adicionar",
			cod_produto: produto.cod_produto,
			cod_conta: conta.cod_conta
		})
	}).then(res => {
		if (res.ok) {
			return res.json();
		} else {
			throw new Error('Erro na requisição');
		}
	})
		.then(data => {
			fecharProduto();
			revelarProdutos()
		}).catch(err => {  // Aqui está a correção
			console.error("Erro na requisição " + err);
		});
}


function cancelarProduto() {
	let conta = JSON.parse(localStorage.getItem("conta"));
	let produto = JSON.parse(localStorage.getItem("produto"));



	fetch("http://localhost:8080/gerenciadorCartoes/produtos", {
		method: "DELETE",
		headers: {
			"Content-Type": "application/json"
		},

		body: JSON.stringify({
			cod_produto: produto.cod_produto,
			cod_conta: conta.cod_conta
		})
	}

	).then(res => {
		if (res.ok) {
			return res.json();
		} else {
			throw new Error('Erro na requisição');
		}
	}).then(data => {
		fecharProduto();
		revelarProdutos()
	}).catch(err => {
		console.error("Erro na requisição " + err);
	});
}



function fecharProduto() {
	document.getElementById("cancelarProduto").style.display = "none";
	document.getElementById("aderirProduto").style.display = "none";
}



function abrirAltLimite() {
	document.getElementById("atualizarLimite").style.display = "block";
}

function fecharAltLimite() {
	document.getElementById("atualizarLimite").style.display = "none";
}


function atualizarLimite() {
	let conta = JSON.parse(localStorage.getItem("conta"));

	let limiteDesejado = document.getElementById("novoLimite");
	
	let novoLimite = limiteDesejado.value;
	fetch("http://localhost:8080/gerenciadorCartoes/atualizarLimite", {
		method: "PUT",

		headers: {
			"Content-Type": "application/json"
		},
		body: JSON.stringify({
			cod_conta: conta.cod_conta,
			limite_desejado: limiteDesejado.value
		})
	}).then(res => {
		fecharAltLimite();
		if (res.ok) {
			return res.json();
		} else {
			throw new Error('Erro na requisição');
		}
	}
	).then(data => {
		if (data.status = "sucesso") {
			let limiteTotal = document.getElementById("limTotal");
			limiteTotal.textContent = "Limite Total: R$" + novoLimite;
		}


	}).catch(err => {
		console.error("Erro na requisição " + err);
	})


	limiteDesejado.value = "";
}