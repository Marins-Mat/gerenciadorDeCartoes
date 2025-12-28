CREATE DATABASE gerenciador_cartoes;

-- Criando as tabelas
Create table usuario (
	cod_usuario serial,
	nome_usuario varchar (255),
	login varchar(50),
	senha varchar(50)
);

Create table cliente (
	cod_cliente serial,
	nome_cliente varchar (255),
	cpf char(11) unique
);

Create table estabelecimento (
	cod_estabelecimento serial,
	nome_estabelecimento varchar(255),
	cnpj char(14)
);
	

Create table conta (
	cod_conta serial,
	limite_total numeric(10,2),
	consumo_total numeric(10,2),
	status varchar (50),
	cod_cliente int,
	cod_estabelecimento int
);

Create table cartao(
	cod_cartao serial,
	numero_cartao char(12),
	status varchar(50),
	vencimento date,
	cod_conta int
	);

Create table fatura(
	cod_fatura serial,
	valor_fatura decimal(10,2),
	vencimento_fatura date,
	fechamento_fatura date,
	cod_conta int
);

Create table endereco (
	cod_endereco serial,
	cep int,
	logradouro varchar(255),
	bairro varchar(255),
	municipio varchar(255),
	uf char(2)
);

Create table produto(
	cod_produto serial, 
	nome_produto varchar(50),
	valor_produto decimal (10,2)
)

Create table conta_produto (
	cod_produto int references  produto (cod_produto),
	cod_conta int references conta (cod_conta)
)
-- Adicionando as chaves das tabelas

-- Primarias

Alter table usuario
	add constraint pk_usuario primary key (cod_usuario);

Alter table cliente
	add constraint pk_cliente primary key (cod_cliente);

Alter table estabelecimento
	add constraint pk_estabelecimento primary key (cod_estabelecimento);

Alter table conta
	add constraint pk_conta primary key (cod_conta);

Alter table endereco 
	add constraint pk_endereco primary key (cod_endereco);


Alter table cartao 
	add constraint pk_cartao primary key (cod_cartao);

Alter table produto 
	add constraint pk_produto primary key (cod_produto);

Alter table conta_produto 
	add constraint pk_conta_produto primary key (cod_conta, cod_produto);
	
-- Estrangeiras

Alter table conta 	
	add constraint fk_cliente foreign key (cod_cliente)
		references cliente (cod_cliente);

Alter table conta
 	add constraint fk_estabelecimento foreign key (cod_estabelecimento)
	 references estabelecimento (cod_estabelecimento);

Alter table cartao
	add constraint fk_conta foreign key (cod_conta)
		references conta (cod_conta);


Alter table fatura
	add constraint fk_conta foreign key (cod_conta)
		references conta (cod_conta);

Alter table cliente
	add cod_endereco int;

Alter table cliente
	add constraint fk_endereco foreign key (cod_endereco)
		references endereco (cod_endereco);


-- Restrições
Alter table cliente
	add constraint cpf_unico unique (cpf);


Alter table estabelecimento
	add constraint cnpj_unico unique (cnpj);

Alter table conta
	add constraint conta_unica unique (cod_cliente, cod_estabelecimento);


	

-- Populando as tabelas 

-- Usuario

Insert into usuario (nome_usuario, login, senha) values ('Mateus Marins Real dos Santos', 'mateus.santos', 'ms123');

Insert into usuario (nome_usuario, login, senha values ('Angela Peixoto Santana', 'angela.santana', 'as123');

Insert into usuario (nome_usuario, login, senha) values ('Bruno Martins Silva', 'bruno.silva', 'bms123');

Insert into usuario(nome_usuario, login, senha) values ('Carla Pereira Lima', 'carla.lima', 'cpl123');

Insert into usuario (nome_usuario, login, senha) values ('Diego Fernandes Rocha', 'diego.rocha', 'dfr123');

Insert into usuario (nome_usuario, login, senha) values ('Eduarda Nogueira Alves', 'eduarda.alves', 'ena123');

Insert into usuario (nome_usuario, login, senha) values ('Felipe Costa Moreira', 'felipe.moreira', 'fcm123');

Insert into usuario (nome_usuario, login, senha) values ('Gabriela Torres Mendes', 'gabriela.mendes', 'gtm123');

Insert into usuario (nome_usuario, login, senha) values ('Henrique Barbosa Ramos', 'henrique.ramos', 'hbr123');

Insert into usuario (nome_usuario, login, senha) values ('Isabela Castro Oliveira', 'isabela.oliveira', 'ico123');

Insert into usuario (nome_usuario, login, senha) values ('João Victor Santos', 'joao.santos', 'jvs123');


-- Cliente
Insert into cliente (nome_cliente, cpf) values 
('Mariana Oliveira Santos', '12345678901'),
('Pedro Henrique Costa', '23456789012'),
('Laura Beatriz Lima', '34567890123'),
('Ricardo Alves Nunes', '45678901234'),
('Camila Ferreira Rocha', '56789012345'),
('Lucas Gabriel Mendes', '67890123456'),
('Beatriz Martins Souza', '78901234567'),
('Thiago Gonçalves Pinto', '89012345678'),
('Fernanda Ribeiro Lopes', '90123456789'),
('Gustavo Pereira Silva', '01234567890');

-- Estabelecimento
Insert into estabelecimento (nome_estabelecimento, cnpj) values
('Supermercado Bom Preço', '12345678000199'),
('Restaurante Sabor & Arte', '23456789000188'),
('Farmácia Vida Saudável', '34567890000177'),
('Loja TecnoCell', '45678901000166'),
('Padaria Pão Quente', '56789012000155');

-- Conta
INSERT INTO conta (status, limite_total, consumo_total, cod_cliente, cod_estabelecimento) VALUES
('liberado',   1500.00,  350.00, 1, 1),
('liberado',   1800.00,  900.00, 1, 2),
('bloqueado',  2100.00, 2100.00, 1, 4),
('em análise', 2500.00, 1200.00, 2, 1),
('em análise', 2600.00,  800.00, 2, 2),
('liberado',   3000.00, 1500.00, 2, 3),
('liberado',   3200.00, 2900.00, 2, 5),
('bloqueado',  3500.00, 3500.00, 3, 3),
('liberado',   3600.00,  900.00, 3, 2),
('liberado',   4000.00,  750.00, 4, 1),
('em análise', 4200.00, 3200.00, 4, 5),
('cancelado',  5000.00, 1000.00, 5, 4),
('em análise', 5200.00,  600.00, 5, 1),
('liberado',   5400.00, 2500.00, 5, 3),
('liberado',   6000.00, 4800.00, 6, 5),
('em análise', 6200.00, 1300.00, 6, 1),
('bloqueado',  7000.00, 7000.00, 7, 5),
('liberado',   7200.00, 1800.00, 7, 2),
('cancelado',  7300.00,  500.00, 7, 3),
('bloqueado',  8000.00, 8000.00, 8, 3),
('em análise', 8300.00,  950.00, 8, 1),
('liberado',   8500.00, 3000.00, 8, 4),
('liberado',   9000.00, 2000.00, 9, 1),
('bloqueado',  9200.00, 2500.00, 9, 2),
('liberado',   9500.00, 6000.00, 9, 5),
('cancelado', 10000.00, 1500.00, 10, 1),
('em análise',10200.00, 3000.00, 10, 3),
('em análise',10500.00, 4500.00, 10, 5);

-- Endereco

INSERT INTO endereco (cep, logradouro, bairro, municipio, uf)
VALUES (40100123, 'Rua das Flores', 'Centro', 'Salvador', 'BA');

INSERT INTO endereco (cep, logradouro, bairro, municipio, uf)
VALUES (40235000, 'Avenida Jorge Amado', 'Imbuí', 'Salvador', 'BA');

INSERT INTO endereco (cep, logradouro, bairro, municipio, uf)
VALUES (40321010, 'Rua Direita', 'Liberdade', 'Salvador', 'BA');

INSERT INTO endereco (cep, logradouro, bairro, municipio, uf)
VALUES (57050123, 'Rua do Sol', 'Farol', 'Maceió', 'AL');

INSERT INTO endereco (cep, logradouro, bairro, municipio, uf)
VALUES (58074100, 'Rua das Acácias', 'Tambaú', 'João Pessoa', 'PB');

INSERT INTO endereco (cep, logradouro, bairro, municipio, uf)
VALUES (60125100, 'Rua Barão de Aracati', 'Meireles', 'Fortaleza', 'CE');

INSERT INTO endereco (cep, logradouro, bairro, municipio, uf)
VALUES (69905800, 'Rua do Contorno', 'Aviário', 'Rio Branco', 'AC');

INSERT INTO endereco (cep, logradouro, bairro, municipio, uf)
VALUES (78045000, 'Avenida da Fé', 'Coxipó', 'Cuiabá', 'MT');

INSERT INTO endereco (cep, logradouro, bairro, municipio, uf)
VALUES (79040310, 'Rua das Palmeiras', 'Moreninhas', 'Campo Grande', 'MS');

INSERT INTO endereco (cep, logradouro, bairro, municipio, uf)
VALUES (80010000, 'Rua XV de Novembro', 'Centro', 'Curitiba', 'PR');

INSERT INTO endereco (cep, logradouro, bairro, municipio, uf)
VALUES (88020001, 'Rua Felipe Schmidt', 'Centro', 'Florianópolis', 'SC');

INSERT INTO endereco (cep, logradouro, bairro, municipio, uf)
VALUES (69911200, 'Rua Amazonas', 'Bosque', 'Rio Branco', 'AC');

INSERT INTO endereco (cep, logradouro, bairro, municipio, uf)
VALUES (68906500, 'Avenida Acelino de Leão', 'Buritizal', 'Macapá', 'AP');

INSERT INTO endereco (cep, logradouro, bairro, municipio, uf)
VALUES (76829400, 'Rua Buenos Aires', 'Juscelino Kubitschek', 'Porto Velho', 'RO');

INSERT INTO endereco (cep, logradouro, bairro, municipio, uf)
VALUES (69309000, 'Rua Izídio Galdino', 'São Vicente', 'Boa Vista', 'RR');


-- Cartao

INSERT INTO cartao (numero_cartao, status, vencimento, cod_conta) VALUES
('457812340001', 'liberado',   '2027-03-01', 1),
('457812340002', 'liberado',   '2027-05-01', 2),
('457812340003', 'bloqueado',  '2026-12-01', 3),
('457812340004', 'em análise','2027-08-01', 4),
('457812340005', 'em análise','2027-10-01', 5),
('457812340006', 'liberado',   '2028-01-01', 6),
('457812340007', 'liberado',   '2027-11-01', 7),
('457812340008', 'bloqueado',  '2026-09-01', 8),
('457812340009', 'liberado',   '2028-04-01', 9),
('457812340010', 'liberado',   '2028-02-01', 10),
('457812340011', 'em análise','2027-06-01', 11),
('457812340012', 'cancelado',  '2026-07-01', 12),
('457812340013', 'em análise','2027-09-01', 13),
('457812340014', 'liberado',   '2028-03-01', 14),
('457812340015', 'liberado',   '2029-01-01', 15),
('457812340016', 'em análise','2028-05-01', 16),
('457812340017', 'bloqueado',  '2026-10-01', 17),
('457812340018', 'liberado',   '2028-06-01', 18),
('457812340019', 'cancelado',  '2026-11-01', 19),
('457812340020', 'bloqueado',  '2026-08-01', 20),
('457812340021', 'em análise','2027-02-01', 21),
('457812340022', 'liberado',   '2028-07-01', 22),
('457812340023', 'liberado',   '2029-03-01', 23),
('457812340024', 'liberado',   '2029-05-01', 24),
('457812340025', 'bloqueado',  '2027-01-01', 25),
('457812340026', 'liberado',   '2028-10-01', 26),
('457812340027', 'cancelado',  '2026-09-01', 27),
('457812340028', 'em análise','2027-12-01', 28);

-- Fatura 

INSERT INTO fatura (valor_fatura, vencimento_fatura, fechamento_fatura, cod_conta) VALUES
(350.00,  '2025-02-10', '2025-01-30', 1),
(900.00,  '2025-02-12', '2025-02-01', 2),
(2100.00, '2025-02-15', '2025-02-05', 3),
(1200.00, '2025-02-20', '2025-02-10', 4),
(800.00,  '2025-02-22', '2025-02-12', 5),
(1500.00, '2025-03-05', '2025-02-25', 6),
(2900.00, '2025-03-10', '2025-03-01', 7),
(3500.00, '2025-03-12', '2025-03-02', 8),
(900.00,  '2025-03-15', '2025-03-05', 9),
(750.00,  '2025-03-18', '2025-03-08', 10),
(3200.00, '2025-03-20', '2025-03-10', 11),
(1000.00, '2025-03-22', '2025-03-12', 12),
(600.00,  '2025-03-25', '2025-03-15', 13),
(2500.00, '2025-03-28', '2025-03-18', 14),
(4800.00, '2025-04-01', '2025-03-22', 15),
(1300.00, '2025-04-03', '2025-03-24', 16),
(7000.00, '2025-04-05', '2025-03-26', 17),
(1800.00, '2025-04-08', '2025-03-28', 18),
(500.00,  '2025-04-10', '2025-03-30', 19),
(8000.00, '2025-04-12', '2025-04-01', 20),
(950.00,  '2025-04-15', '2025-04-05', 21),
(3000.00, '2025-04-18', '2025-04-08', 22),
(2000.00, '2025-04-20', '2025-04-10', 23),
(6000.00, '2025-04-22', '2025-04-12', 24),
(2500.00, '2025-04-25', '2025-04-15', 25),
(1500.00, '2025-04-28', '2025-04-18', 26),
(3000.00, '2025-05-01', '2025-04-21', 27),
(4500.00, '2025-05-03', '2025-04-23', 28);

-- Produto 
INSERT INTO produto (nome_produto, valor_produto) VALUES
('Seguro Cartão Protegido', 19.90),
('Pacote de Serviços Essenciais', 12.50),
('Seguro de Vida Básico', 29.90),
('Assistência Residencial', 15.00),
('Assistência Automotiva 24h', 22.90);

-- Conta_produto

INSERT INTO conta_produto (cod_produto, cod_conta) VALUES
(1,  1),
(2,  1),
(3,  1),
(4,  2),
(5,  2),

(1,  3),
(3,  3),
(2,  4),
(5,  4),
(4,  5),

(1,  6),
(2,  6),
(5,  7),
(3,  7),
(4,  8),

(2,  8),
(1,  9),
(5,  9),
(3, 10),
(4, 10);


Update conta set status = 'liberado' where status = 'em análise';


Select	
	nome_cliente,
	cli.cod_cliente,
	nome_estabelecimento,
	est.cod_estabelecimento,
	status
	from cliente cli
inner 	
	join 
		conta con on cli.cpf='34567890123' and con.cod_cliente=cli.cod_cliente
inner 
	join 
		estabelecimento est on con.cod_estabelecimento=est.cod_estabelecimento;


Select 
	nome_cliente, 
	nome_estabelecimento, 
	status
	from cliente cli 
inner 
	join 
		conta con on cli.cod_cliente = 3 and con.cod_cliente=cli.cod_cliente 
inner 
	join 
		estabelecimento est on est.cod_estabelecimento = 3	and con.cod_estabelecimento = est.cod_estabelecimento




Create or Replace view vw_conta_completa as Select 
		cli.cod_cliente, cli.nome_cliente, cli.cpf,
		est.cod_estabelecimento, est.nome_estabelecimento, 
		con.status as status_conta, con.limite_total, con.consumo_total, con.cod_conta,
		cart.numero_cartao, cart.status as status_cartao, cart.vencimento as vencimento_cartao, 
		fat.valor_fatura, fat.vencimento_fatura, fat.fechamento_fatura, 
		ende.logradouro, ende.bairro, ende.municipio, ende.uf, ende.cep
from cliente cli 
	inner 
		join conta con 
on cli.cod_cliente = con.cod_cliente 
	inner 
		join estabelecimento est 
on est.cod_estabelecimento = con.cod_estabelecimento 
	inner 
		join cartao cart 
on cart.cod_conta = con.cod_conta 
	inner 
		join fatura fat 
on fat.cod_conta = con.cod_conta 
	inner 
		join endereco ende 
on ende.cod_endereco = cli.cod_endereco;



Delete from conta_produto where cod_produto = 1 and cod_conta = 3;

Select * from conta where cod_cliente=3 and cod_estabelecimento=2;

Update conta set limite_total = 4000 where cod_cliente = 3 and cod_estabelecimento = 2;


CREATE OR REPLACE FUNCTION func_calcular_saldo_disponivel(cod_conta INT)
RETURNS DECIMAL(10, 2) AS
$BODY$
DECLARE 
    limite_total DECIMAL(10,2);
    consumo_total DECIMAL(10,2);
    limite_disponivel DECIMAL(10,2);
BEGIN
    SELECT con.limite_total, con.consumo_total
    INTO limite_total, consumo_total
    FROM conta con
    WHERE con.cod_conta = func_calcular_saldo_disponivel.cod_conta;

    limite_disponivel := limite_total - consumo_total;
    
    RETURN limite_disponivel;
END;
$BODY$
LANGUAGE plpgsql;


Create or replace procedure proc_insertcontaproduto(par_codconta integer, par_codproduto integer)
language 'plpgsql'
As $BODY$ 
begin
insert into conta_produto(cod_conta, cod_produto) values (par_codconta, par_codproduto);
end;
$BODY$;



Create or replace procedure proc_deletecontaproduto(par_codconta integer, par_codproduto integer)
language 'plpgsql'
As $BODY$
begin 
	delete from conta_produto where cod_conta = par_codconta and cod_produto = par_codproduto;
end;
$BODY$





















