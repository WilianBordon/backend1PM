-- CATEGORIAS
INSERT IGNORE INTO categoria (nome) VALUES
('Canecas'),
('Vestuário'),
('Cestas'),
('Acessórios');

-- SUBCATEGORIAS
INSERT INTO subcategoria (nome, categoria_id)
SELECT 'Canecas Personalizadas', c.id
FROM categoria c
WHERE c.nome = 'Canecas'
AND NOT EXISTS (
    SELECT 1 FROM subcategoria s
    WHERE s.nome = 'Canecas Personalizadas'
    AND s.categoria_id = c.id
);

INSERT INTO subcategoria (nome, categoria_id)
SELECT 'Camisetas Personalizadas', c.id
FROM categoria c
WHERE c.nome = 'Vestuário'
AND NOT EXISTS (
    SELECT 1 FROM subcategoria s
    WHERE s.nome = 'Camisetas Personalizadas'
    AND s.categoria_id = c.id
);

INSERT INTO subcategoria (nome, categoria_id)
SELECT 'Cestas Personalizadas', c.id
FROM categoria c
WHERE c.nome = 'Cestas'
AND NOT EXISTS (
    SELECT 1 FROM subcategoria s
    WHERE s.nome = 'Cestas Personalizadas'
    AND s.categoria_id = c.id
);

INSERT INTO subcategoria (nome, categoria_id)
SELECT 'Chaveiros Personalizados', c.id
FROM categoria c
WHERE c.nome = 'Acessórios'
AND NOT EXISTS (
    SELECT 1 FROM subcategoria s
    WHERE s.nome = 'Chaveiros Personalizados'
    AND s.categoria_id = c.id
);

-- PRODUTOS
INSERT INTO produto
(nome, descricao, preco, quantidade, imagem_principal, ativo, destaque, categoria_id, subcategoria_id)
SELECT
'Caneca Personalizada',
'Caneca personalizada para presentear.',
29.90, 20, '/assets/caneca.png', 1, 1, c.id, s.id
FROM categoria c
JOIN subcategoria s ON s.categoria_id = c.id
WHERE c.nome = 'Canecas'
AND s.nome = 'Canecas Personalizadas'
AND NOT EXISTS (
    SELECT 1 FROM produto WHERE nome = 'Caneca Personalizada'
);

INSERT INTO produto
(nome, descricao, preco, quantidade, imagem_principal, ativo, destaque, categoria_id, subcategoria_id)
SELECT
'Camiseta Personalizada',
'Camiseta personalizada sob encomenda.',
49.90, 20, '/assets/camiseta.png', 1, 1, c.id, s.id
FROM categoria c
JOIN subcategoria s ON s.categoria_id = c.id
WHERE c.nome = 'Vestuário'
AND s.nome = 'Camisetas Personalizadas'
AND NOT EXISTS (
    SELECT 1 FROM produto WHERE nome = 'Camiseta Personalizada'
);

INSERT INTO produto
(nome, descricao, preco, quantidade, imagem_principal, ativo, destaque, categoria_id, subcategoria_id)
SELECT
'Cesta Personalizada',
'Cesta personalizada para ocasiões especiais.',
89.90, 20, '/assets/cesta.png', 1, 1, c.id, s.id
FROM categoria c
JOIN subcategoria s ON s.categoria_id = c.id
WHERE c.nome = 'Cestas'
AND s.nome = 'Cestas Personalizadas'
AND NOT EXISTS (
    SELECT 1 FROM produto WHERE nome = 'Cesta Personalizada'
);

INSERT INTO produto
(nome, descricao, preco, quantidade, imagem_principal, ativo, destaque, categoria_id, subcategoria_id)
SELECT
'Chaveiro Personalizado',
'Chaveiro personalizado para presentear.',
14.90, 20, '/assets/chaveiro.png', 1, 1, c.id, s.id
FROM categoria c
JOIN subcategoria s ON s.categoria_id = c.id
WHERE c.nome = 'Acessórios'
AND s.nome = 'Chaveiros Personalizados'
AND NOT EXISTS (
    SELECT 1 FROM produto WHERE nome = 'Chaveiro Personalizado'
);
