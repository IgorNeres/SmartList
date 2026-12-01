package view;

import javax.swing.*;
import javax.swing.border.MatteBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.util.Locale;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import org.kordamp.ikonli.swing.FontIcon;
import com.formdev.flatlaf.FlatLightLaf;

public class ModalCadastrarProdutoCatalogo extends JDialog {

    private static final Color COR_FUNDO_PAGINA = new Color(241, 245, 249);
    private static final Color COR_AZUL_PRIMARIO = new Color(55, 48, 224);
    private static final Color COR_TEXTO_ESCURO = new Color(15, 23, 42);
    private static final Color COR_TEXTO_MEDIO = new Color(51, 65, 85);
    private static final Color COR_TEXTO_SECUNDARIO = new Color(100, 116, 139);
    private static final Color COR_BORDA = new Color(226, 232, 240);
    private static final Color COR_ERRO = new Color(220, 38, 38);
    private static final Color COR_SUCESSO = new Color(21, 128, 61);

    public static class DadosProdutoCatalogo {
        public final String nome;
        public final String marca;
        public final String categoria;
        public final String unidade;
        public final double precoMedio;

        public DadosProdutoCatalogo(String nome, String marca, String categoria, String unidade, double precoMedio) {
            this.nome = nome;
            this.marca = marca;
            this.categoria = categoria;
            this.unidade = unidade;
            this.precoMedio = precoMedio;
        }
    }

    private JTextField campoNome;
    private JTextField campoMarca;
    private JComboBox<String> comboCategoria;
    private JComboBox<String> comboUnidade;
    private JSpinner spinnerPrecoMedio;

    private JLabel lblValidacaoNome;
    private JLabel lblValidacaoMarca;
    private JLabel lblValidacaoCategoria;
    private JLabel lblValidacaoPreco;

    private DadosProdutoCatalogo produtoConfirmado = null;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                FlatLightLaf.setup();
            } catch (Exception ignored) {
            }
            ModalCadastrarProdutoCatalogo modal = new ModalCadastrarProdutoCatalogo(null);
            modal.setVisible(true);
        });
    }

    public ModalCadastrarProdutoCatalogo(Window janelaPai) {
        super(janelaPai, "Cadastrar Novo Produto no Catálogo", ModalityType.APPLICATION_MODAL);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(520, 550);
        setResizable(false);
        setLocationRelativeTo(janelaPai);

        JPanel painelRaiz = new JPanel(new BorderLayout());
        painelRaiz.setBackground(Color.WHITE);
        painelRaiz.setBorder(BorderFactory.createLineBorder(COR_BORDA));

        // ==========================================
        // 1. CABEÇALHO DO MODAL
        // ==========================================

        JPanel painelCabecalho = new JPanel(new BorderLayout(10, 0));
        painelCabecalho.setBackground(COR_FUNDO_PAGINA);
        painelCabecalho.setBorder(BorderFactory.createCompoundBorder(
                new MatteBorder(0, 0, 1, 0, COR_BORDA),
                BorderFactory.createEmptyBorder(12, 18, 12, 14)));

        FontIcon iconeTituloModal = FontIcon.of(FontAwesomeSolid.ARCHIVE, 14, COR_AZUL_PRIMARIO);
        JLabel lblTituloModal = new JLabel("Cadastrar Novo Produto no Catálogo", iconeTituloModal, JLabel.LEFT);
        lblTituloModal.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblTituloModal.setForeground(COR_TEXTO_ESCURO);
        lblTituloModal.setIconTextGap(9);

        FontIcon iconeFechar = FontIcon.of(FontAwesomeSolid.TIMES, 13, COR_TEXTO_SECUNDARIO);
        JButton btnFecharModal = new JButton(iconeFechar);
        btnFecharModal.setToolTipText("Fechar [Esc]");
        btnFecharModal.setBackground(COR_FUNDO_PAGINA);
        btnFecharModal.setFocusPainted(false);
        btnFecharModal.setBorderPainted(false);
        btnFecharModal.setContentAreaFilled(false);
        btnFecharModal.setOpaque(true);
        btnFecharModal.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnFecharModal.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));
        btnFecharModal.addActionListener(e -> dispose());

        painelCabecalho.add(lblTituloModal, BorderLayout.WEST);
        painelCabecalho.add(btnFecharModal, BorderLayout.EAST);

        // ==========================================
        // 2. CORPO DO FORMULÁRIO
        // ==========================================

        JPanel painelFormulario = new JPanel();
        painelFormulario.setLayout(new BoxLayout(painelFormulario, BoxLayout.Y_AXIS));
        painelFormulario.setBackground(Color.WHITE);
        painelFormulario.setBorder(BorderFactory.createEmptyBorder(14, 18, 14, 18));

        // --- CAMPO 1: NOME DO PRODUTO ---
        adicionarCampoTexto(painelFormulario,
            "Nome do Produto (nome) *", "String (obrigatório)",
            "Ex: Arroz Branco Tipo 1",
            campoNome = new JTextField(),
            lblValidacaoNome = new JLabel("Validação: \"O nome não pode ser vazio.\"",
                FontIcon.of(FontAwesomeSolid.INFO_CIRCLE, 11, COR_TEXTO_SECUNDARIO), JLabel.LEFT));

        painelFormulario.add(Box.createVerticalStrut(12));

        // --- CAMPO 2: MARCA ---
        adicionarCampoTexto(painelFormulario,
            "Marca (marca)", "String (opcional)",
            "Ex: Tio João, Camil, Qualitá",
            campoMarca = new JTextField(),
            lblValidacaoMarca = new JLabel("Opcional",
                FontIcon.of(FontAwesomeSolid.INFO_CIRCLE, 11, COR_TEXTO_SECUNDARIO), JLabel.LEFT));

        painelFormulario.add(Box.createVerticalStrut(12));

        // --- CAMPOS 3 E 4: CATEGORIA + UNIDADE (2 COLUNAS) ---
        JPanel gridCategoriaUnidade = new JPanel(new GridLayout(1, 2, 14, 0));
        gridCategoriaUnidade.setAlignmentX(Component.LEFT_ALIGNMENT);
        gridCategoriaUnidade.setOpaque(false);
        gridCategoriaUnidade.setMaximumSize(new Dimension(Integer.MAX_VALUE, 76));

        // Coluna Esquerda: Categoria
        JPanel colCategoria = new JPanel();
        colCategoria.setLayout(new BoxLayout(colCategoria, BoxLayout.Y_AXIS));
        colCategoria.setOpaque(false);

        adicionarLabelColuna(colCategoria, "Categoria (categoria) *", "String");

        comboCategoria = new JComboBox<>(new String[]{
                "Hortifrúti", "Alimentos", "Açougue", "Limpeza", "Bebidas", "Padaria & Frios", "Higiene", "Outros"
        });
        comboCategoria.setAlignmentX(Component.LEFT_ALIGNMENT);
        comboCategoria.setFont(new Font("SansSerif", Font.PLAIN, 12));
        comboCategoria.setForeground(COR_TEXTO_ESCURO);
        comboCategoria.setBackground(new Color(248, 250, 252));
        comboCategoria.setBorder(BorderFactory.createLineBorder(new Color(203, 213, 225)));
        comboCategoria.setMaximumSize(new Dimension(Integer.MAX_VALUE, 34));

        lblValidacaoCategoria = new JLabel("Validação: \"A categoria não pode ser vazia.\"",
                FontIcon.of(FontAwesomeSolid.INFO_CIRCLE, 11, COR_TEXTO_SECUNDARIO), JLabel.LEFT);
        lblValidacaoCategoria.setAlignmentX(Component.LEFT_ALIGNMENT);
        lblValidacaoCategoria.setFont(new Font("SansSerif", Font.PLAIN, 10));
        lblValidacaoCategoria.setForeground(COR_TEXTO_SECUNDARIO);
        lblValidacaoCategoria.setIconTextGap(5);

        colCategoria.add(comboCategoria);
        colCategoria.add(Box.createVerticalStrut(4));
        colCategoria.add(lblValidacaoCategoria);

        // Coluna Direita: Unidade
        JPanel colUnidade = new JPanel();
        colUnidade.setLayout(new BoxLayout(colUnidade, BoxLayout.Y_AXIS));
        colUnidade.setOpaque(false);

        adicionarLabelColuna(colUnidade, "Unidade de Medida (unidade) *", "String");

        comboUnidade = new JComboBox<>(new String[]{"un", "kg", "L", "ml", "g", "pct", "cx"});
        comboUnidade.setAlignmentX(Component.LEFT_ALIGNMENT);
        comboUnidade.setFont(new Font("SansSerif", Font.PLAIN, 12));
        comboUnidade.setForeground(COR_TEXTO_ESCURO);
        comboUnidade.setBackground(new Color(248, 250, 252));
        comboUnidade.setBorder(BorderFactory.createLineBorder(new Color(203, 213, 225)));
        comboUnidade.setMaximumSize(new Dimension(Integer.MAX_VALUE, 34));

        JLabel lblValidacaoUnidade = new JLabel("Selecione a unidade padrão do produto",
                FontIcon.of(FontAwesomeSolid.INFO_CIRCLE, 11, COR_TEXTO_SECUNDARIO), JLabel.LEFT);
        lblValidacaoUnidade.setAlignmentX(Component.LEFT_ALIGNMENT);
        lblValidacaoUnidade.setFont(new Font("SansSerif", Font.PLAIN, 10));
        lblValidacaoUnidade.setForeground(COR_TEXTO_SECUNDARIO);
        lblValidacaoUnidade.setIconTextGap(5);

        colUnidade.add(comboUnidade);
        colUnidade.add(Box.createVerticalStrut(4));
        colUnidade.add(lblValidacaoUnidade);

        gridCategoriaUnidade.add(colCategoria);
        gridCategoriaUnidade.add(colUnidade);

        painelFormulario.add(gridCategoriaUnidade);
        painelFormulario.add(Box.createVerticalStrut(12));

        // --- CAMPO 5: PREÇO MÉDIO ---
        JPanel linhaLabelPreco = new JPanel(new BorderLayout());
        linhaLabelPreco.setAlignmentX(Component.LEFT_ALIGNMENT);
        linhaLabelPreco.setOpaque(false);
        linhaLabelPreco.setMaximumSize(new Dimension(Integer.MAX_VALUE, 18));

        JLabel lblTituloPreco = new JLabel(
                "<html>Preço Médio R$ (precoMedio) <span style='color:#DC2626;'>*</span></html>");
        lblTituloPreco.setFont(new Font("SansSerif", Font.BOLD, 11));
        lblTituloPreco.setForeground(COR_TEXTO_ESCURO);

        JLabel lblTipoPreco = new JLabel("double (> 0)");
        lblTipoPreco.setFont(new Font("Monospaced", Font.PLAIN, 10));
        lblTipoPreco.setForeground(COR_TEXTO_SECUNDARIO);

        linhaLabelPreco.add(lblTituloPreco, BorderLayout.WEST);
        linhaLabelPreco.add(lblTipoPreco, BorderLayout.EAST);

        JPanel boxSpinnerPreco = new JPanel(new BorderLayout(6, 0));
        boxSpinnerPreco.setAlignmentX(Component.LEFT_ALIGNMENT);
        boxSpinnerPreco.setBackground(new Color(248, 250, 252));
        boxSpinnerPreco.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(203, 213, 225)),
                BorderFactory.createEmptyBorder(2, 10, 2, 4)));
        boxSpinnerPreco.setMaximumSize(new Dimension(Integer.MAX_VALUE, 34));

        JLabel lblCifrao = new JLabel("$");
        lblCifrao.setFont(new Font("Monospaced", Font.BOLD, 12));
        lblCifrao.setForeground(COR_TEXTO_SECUNDARIO);

        SpinnerNumberModel modeloPreco = new SpinnerNumberModel(0.00, 0.00, 99999.99, 0.50);
        spinnerPrecoMedio = new JSpinner(modeloPreco);
        spinnerPrecoMedio.setFont(new Font("Monospaced", Font.PLAIN, 12));
        spinnerPrecoMedio.setBorder(null);
        spinnerPrecoMedio.setOpaque(false);

        JSpinner.NumberEditor editorPreco = new JSpinner.NumberEditor(spinnerPrecoMedio, "0.00");
        editorPreco.getFormat().setDecimalFormatSymbols(
                java.text.DecimalFormatSymbols.getInstance(Locale.US));
        editorPreco.getTextField().setHorizontalAlignment(SwingConstants.LEFT);
        editorPreco.getTextField().setBackground(new Color(248, 250, 252));
        editorPreco.getTextField().setForeground(COR_TEXTO_ESCURO);
        editorPreco.getTextField().setBorder(null);
        spinnerPrecoMedio.setEditor(editorPreco);

        boxSpinnerPreco.add(lblCifrao, BorderLayout.WEST);
        boxSpinnerPreco.add(spinnerPrecoMedio, BorderLayout.CENTER);

        lblValidacaoPreco = new JLabel("Regra: \"O preço deve ser maior que zero.\"",
                FontIcon.of(FontAwesomeSolid.EXCLAMATION_CIRCLE, 11, COR_ERRO), JLabel.LEFT);
        lblValidacaoPreco.setAlignmentX(Component.LEFT_ALIGNMENT);
        lblValidacaoPreco.setFont(new Font("SansSerif", Font.PLAIN, 10));
        lblValidacaoPreco.setForeground(COR_ERRO);
        lblValidacaoPreco.setIconTextGap(5);

        painelFormulario.add(linhaLabelPreco);
        painelFormulario.add(Box.createVerticalStrut(4));
        painelFormulario.add(boxSpinnerPreco);
        painelFormulario.add(Box.createVerticalStrut(4));
        painelFormulario.add(lblValidacaoPreco);

        // ==========================================
        // 3. RODAPÉ DO MODAL (BOTÕES)
        // ==========================================

        JPanel painelRodape = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        painelRodape.setBackground(COR_FUNDO_PAGINA);
        painelRodape.setBorder(BorderFactory.createCompoundBorder(
                new MatteBorder(1, 0, 0, 0, COR_BORDA),
                BorderFactory.createEmptyBorder(12, 18, 12, 14)));

        FontIcon iconeCancelar = FontIcon.of(FontAwesomeSolid.TIMES, 11, new Color(51, 65, 85));
        JButton btnCancelar = new JButton("Cancelar", iconeCancelar);
        btnCancelar.setFont(new Font("SansSerif", Font.BOLD, 11));
        btnCancelar.setBackground(Color.WHITE);
        btnCancelar.setForeground(new Color(51, 65, 85));
        btnCancelar.setFocusPainted(false);
        btnCancelar.setContentAreaFilled(false);
        btnCancelar.setOpaque(true);
        btnCancelar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnCancelar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(203, 213, 225)),
                BorderFactory.createEmptyBorder(6, 14, 6, 14)));
        btnCancelar.addActionListener(e -> dispose());

        FontIcon iconeSalvar = FontIcon.of(FontAwesomeSolid.SAVE, 11, Color.WHITE);
        JButton btnSalvar = new JButton("Cadastrar Produto", iconeSalvar);
        btnSalvar.setFont(new Font("SansSerif", Font.BOLD, 11));
        btnSalvar.setBackground(COR_AZUL_PRIMARIO);
        btnSalvar.setForeground(Color.WHITE);
        btnSalvar.setFocusPainted(false);
        btnSalvar.setBorderPainted(false);
        btnSalvar.setContentAreaFilled(true);
        btnSalvar.setOpaque(true);
        btnSalvar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnSalvar.setBorder(BorderFactory.createEmptyBorder(7, 14, 7, 14));
        btnSalvar.addActionListener(e -> validarESalvar());

        painelRodape.add(btnCancelar);
        painelRodape.add(btnSalvar);

        // Montagem final
        JScrollPane scrollFormulario = new JScrollPane(painelFormulario);
        scrollFormulario.setBorder(null);
        scrollFormulario.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scrollFormulario.getVerticalScrollBar().setUnitIncrement(16);
        scrollFormulario.getViewport().setBackground(Color.WHITE);

        painelRaiz.add(painelCabecalho, BorderLayout.NORTH);
        painelRaiz.add(scrollFormulario, BorderLayout.CENTER);
        painelRaiz.add(painelRodape, BorderLayout.SOUTH);

        setContentPane(painelRaiz);
        getRootPane().setDefaultButton(btnSalvar);
    }

    private void adicionarCampoTexto(JPanel painelPai, String titulo, String tipo, String placeholder,
                                     JTextField campo, JLabel lblValidacao) {
        JPanel linhaLabel = new JPanel(new BorderLayout());
        linhaLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        linhaLabel.setOpaque(false);
        linhaLabel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 18));

        JLabel lblTitulo = new JLabel(tipo.contains("obrigatório") ?
            "<html>" + titulo + " <span style='color:#DC2626;'>*</span></html>" : titulo);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 11));
        lblTitulo.setForeground(COR_TEXTO_ESCURO);

        JLabel lblTipo = new JLabel(tipo);
        lblTipo.setFont(new Font("Monospaced", Font.PLAIN, 10));
        lblTipo.setForeground(COR_TEXTO_SECUNDARIO);

        linhaLabel.add(lblTitulo, BorderLayout.WEST);
        linhaLabel.add(lblTipo, BorderLayout.EAST);

        JPanel boxCampo = new JPanel(new BorderLayout());
        boxCampo.setAlignmentX(Component.LEFT_ALIGNMENT);
        boxCampo.setBackground(new Color(248, 250, 252));
        boxCampo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(203, 213, 225)),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)));
        boxCampo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 34));

        campo.setFont(new Font("SansSerif", Font.PLAIN, 12));
        campo.setForeground(COR_TEXTO_ESCURO);
        campo.setOpaque(false);
        campo.setBorder(null);
        aplicarPlaceholder(campo, placeholder);
        boxCampo.add(campo, BorderLayout.CENTER);

        lblValidacao.setAlignmentX(Component.LEFT_ALIGNMENT);
        lblValidacao.setFont(new Font("SansSerif", Font.PLAIN, 10));
        lblValidacao.setForeground(COR_TEXTO_SECUNDARIO);
        lblValidacao.setIconTextGap(5);

        painelPai.add(linhaLabel);
        painelPai.add(Box.createVerticalStrut(4));
        painelPai.add(boxCampo);
        painelPai.add(Box.createVerticalStrut(4));
        painelPai.add(lblValidacao);
    }

    private void adicionarLabelColuna(JPanel painelPai, String titulo, String tipo) {
        JPanel linhaLabel = new JPanel(new BorderLayout());
        linhaLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        linhaLabel.setOpaque(false);
        linhaLabel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 18));

        JLabel lblTitulo = new JLabel("<html>" + titulo + " <span style='color:#DC2626;'>*</span></html>");
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 11));
        lblTitulo.setForeground(COR_TEXTO_ESCURO);

        JLabel lblTipo = new JLabel(tipo);
        lblTipo.setFont(new Font("Monospaced", Font.PLAIN, 10));
        lblTipo.setForeground(COR_TEXTO_SECUNDARIO);

        linhaLabel.add(lblTitulo, BorderLayout.WEST);
        linhaLabel.add(lblTipo, BorderLayout.EAST);

        painelPai.add(linhaLabel);
        painelPai.add(Box.createVerticalStrut(4));
    }

    private void aplicarPlaceholder(JTextField campo, String placeholder) {
        campo.setForeground(COR_TEXTO_SECUNDARIO);
        campo.setText(placeholder);
        campo.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent e) {
                if (campo.getText().equals(placeholder)) {
                    campo.setText("");
                    campo.setForeground(COR_TEXTO_ESCURO);
                }
            }
            @Override
            public void focusLost(java.awt.event.FocusEvent e) {
                if (campo.getText().isEmpty()) {
                    campo.setForeground(COR_TEXTO_SECUNDARIO);
                    campo.setText(placeholder);
                }
            }
        });
    }

    private void validarESalvar() {
        String nome = campoNome.getText().trim();
        String marca = campoMarca.getText().trim();
        String categoria = (String) comboCategoria.getSelectedItem();
        String unidade = (String) comboUnidade.getSelectedItem();
        double precoMedio = (double) spinnerPrecoMedio.getValue();

        boolean valido = true;

        if (nome.isEmpty() || nome.equals("Ex: Arroz Branco Tipo 1")) {
            lblValidacaoNome.setText("Erro: O nome não pode ser vazio");
            lblValidacaoNome.setForeground(COR_ERRO);
            valido = false;
        } else {
            lblValidacaoNome.setText("Validação: \"O nome não pode ser vazio.\"");
            lblValidacaoNome.setForeground(COR_TEXTO_SECUNDARIO);
        }

        if (categoria == null || categoria.isEmpty()) {
            lblValidacaoCategoria.setText("Erro: A categoria não pode ser vazia");
            lblValidacaoCategoria.setForeground(COR_ERRO);
            valido = false;
        } else {
            lblValidacaoCategoria.setText("Validação: \"A categoria não pode ser vazia.\"");
            lblValidacaoCategoria.setForeground(COR_TEXTO_SECUNDARIO);
        }

        if (precoMedio <= 0) {
            lblValidacaoPreco.setText("Erro: O preço deve ser maior que zero");
            lblValidacaoPreco.setForeground(COR_ERRO);
            valido = false;
        } else {
            lblValidacaoPreco.setText("Regra: \"O preço deve ser maior que zero.\"");
            lblValidacaoPreco.setForeground(COR_ERRO);
        }

        if (valido) {
            produtoConfirmado = new DadosProdutoCatalogo(nome, marca, categoria, unidade, precoMedio);
            dispose();
        }
    }

    public DadosProdutoCatalogo getProdutoConfirmado() {
        return produtoConfirmado;
    }

    public static DadosProdutoCatalogo exibir(Window janelaPai) {
        ModalCadastrarProdutoCatalogo modal = new ModalCadastrarProdutoCatalogo(janelaPai);
        modal.setVisible(true);
        return modal.getProdutoConfirmado();
    }
}