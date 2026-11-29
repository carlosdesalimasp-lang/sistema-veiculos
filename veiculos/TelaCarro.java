package veiculos;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class TelaCarro extends JFrame {
    private Carro meuCarro;
    private final CarroDAO dao = new CarroDAO();

    private JTextField txtMarca, txtModelo, txtAno, txtCor, txtPlaca;
    private JTextArea areaSaida;
    private JButton btnCriar, btnLigar, btnDesligar, btnAbastecer, btnAcelerar, btnFrear, btnExibir;
    private JButton btnSalvar, btnAtualizar, btnCarregar, btnListar, btnExcluir;

    public TelaCarro() {
        setTitle("🚗 Sistema de Gerenciamento de Carro");
        setSize(620, 640);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        BancoDados.inicializar();

        Carro.setLogger(mensagem -> {
            areaSaida.append(mensagem + "\n");
            areaSaida.setCaretPosition(areaSaida.getDocument().getLength());
        });

        JPanel painelCadastro = new JPanel(new GridLayout(7, 2, 8, 8));
        painelCadastro.setBorder(BorderFactory.createTitledBorder("📝 Dados do Veículo"));

        painelCadastro.add(new JLabel("Marca:"));
        txtMarca = new JTextField();
        painelCadastro.add(txtMarca);

        painelCadastro.add(new JLabel("Modelo:"));
        txtModelo = new JTextField();
        painelCadastro.add(txtModelo);

        painelCadastro.add(new JLabel("Ano:"));
        txtAno = new JTextField();
        painelCadastro.add(txtAno);

        painelCadastro.add(new JLabel("Cor:"));
        txtCor = new JTextField();
        painelCadastro.add(txtCor);

        painelCadastro.add(new JLabel("Placa:"));
        txtPlaca = new JTextField();
        painelCadastro.add(txtPlaca);

        btnCriar = new JButton("✅ Criar Carro");
        painelCadastro.add(btnCriar);
        painelCadastro.add(new JLabel(""));

        JPanel painelAcoes = new JPanel(new GridLayout(2, 4, 8, 8));
        painelAcoes.setBorder(BorderFactory.createTitledBorder("🎮 Controles do Carro"));

        btnLigar = new JButton("🔑 Ligar");
        btnDesligar = new JButton("🔒 Desligar");
        btnAbastecer = new JButton("⛽ Abastecer");
        btnAcelerar = new JButton("🚀 Acelerar");
        btnFrear = new JButton("🛑 Frear");
        btnExibir = new JButton("📋 Dados");

        painelAcoes.add(btnLigar);
        painelAcoes.add(btnDesligar);
        painelAcoes.add(btnAbastecer);
        painelAcoes.add(btnAcelerar);
        painelAcoes.add(btnFrear);
        painelAcoes.add(btnExibir);

        JPanel painelBanco = new JPanel(new GridLayout(1, 5, 5, 5));
        painelBanco.setBorder(BorderFactory.createTitledBorder("💾 Banco de Dados"));

        btnSalvar = new JButton("💾 Salvar Novo");
        btnAtualizar = new JButton("🔄 Atualizar");
        btnCarregar = new JButton("📂 Carregar");
        btnListar = new JButton("📖 Listar");
        btnExcluir = new JButton("🗑️ Excluir");

        painelBanco.add(btnSalvar);
        painelBanco.add(btnAtualizar);
        painelBanco.add(btnCarregar);
        painelBanco.add(btnListar);
        painelBanco.add(btnExcluir);

        areaSaida = new JTextArea();
        areaSaida.setEditable(false);
        areaSaida.setFont(new Font("Monospaced", Font.PLAIN, 11));
        areaSaida.setMargin(new Insets(5, 5, 5, 5));
        JScrollPane rolagem = new JScrollPane(areaSaida);
        rolagem.setBorder(BorderFactory.createTitledBorder("📊 Saída"));

        JPanel painelSuperior = new JPanel(new BorderLayout(10, 10));
        painelSuperior.add(painelCadastro, BorderLayout.NORTH);
        painelSuperior.add(painelAcoes, BorderLayout.CENTER);
        painelSuperior.add(painelBanco, BorderLayout.SOUTH);

        add(painelSuperior, BorderLayout.NORTH);
        add(rolagem, BorderLayout.CENTER);

        btnCriar.addActionListener(e -> criarCarro());
        btnLigar.addActionListener(e -> { if (verificarCarro()) meuCarro.ligar(); });
        btnDesligar.addActionListener(e -> { if (verificarCarro()) meuCarro.desligar(); });
        btnAbastecer.addActionListener(e -> abastecer());
        btnAcelerar.addActionListener(e -> acelerar());
        btnFrear.addActionListener(e -> frear());
        btnExibir.addActionListener(e -> { if (verificarCarro()) meuCarro.exibirInformacoes(); });
        btnSalvar.addActionListener(e -> salvarNoBanco());
        btnAtualizar.addActionListener(e -> atualizarNoBanco());
        btnCarregar.addActionListener(e -> carregarDoBanco());
        btnListar.addActionListener(e -> listarDoBanco());
        btnExcluir.addActionListener(e -> excluirDoBanco());
    }

    private void criarCarro() {
        try {
            String marca = txtMarca.getText().trim();
            String modelo = txtModelo.getText().trim();
            int ano = Integer.parseInt(txtAno.getText().trim());
            String cor = txtCor.getText().trim();
            String placa = txtPlaca.getText().trim();

            if (marca.isEmpty() || modelo.isEmpty() || cor.isEmpty() || placa.isEmpty()) {
                JOptionPane.showMessageDialog(null, "⚠️ Preencha todos os campos!");
                return;
            }

            meuCarro = new Carro(marca, modelo, ano, cor, placa,
                    "CHASSI-" + placa, 4, "Flex", 50.0, 150, "Automático");

            areaSaida.append("✅ Carro criado: " + marca + " " + modelo + " - " + cor + "\n");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "⚠️ Digite um ano válido!");
        }
    }

    private void carregarDoBanco() {
        String placa = JOptionPane.showInputDialog(null,
                "Digite a placa do carro para carregar:",
                "📂 Carregar Carro", JOptionPane.QUESTION_MESSAGE);

        if (placa == null || placa.isBlank()) return;

        Carro carregado = dao.buscarPorPlaca(placa.trim());

        if (carregado != null) {
            meuCarro = carregado;
            txtMarca.setText(meuCarro.getMarca());
            txtModelo.setText(meuCarro.getModelo());
            txtAno.setText(String.valueOf(meuCarro.getAnoFabricacao()));
            txtCor.setText(meuCarro.getCor());
            txtPlaca.setText(meuCarro.getPlaca());

            areaSaida.append("\n📂 ✅ Carro CARREGADO com sucesso!\n");
            areaSaida.append("Agora você pode editar os dados e clicar em 🔄 Atualizar!\n");
        } else {
            JOptionPane.showMessageDialog(null,
                    "❌ Nenhum carro encontrado com essa placa.",
                    "Não encontrado", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void salvarNoBanco() {
        if (!verificarCarro()) return;
        boolean sucesso = dao.salvar(meuCarro);
        if (sucesso) {
            areaSaida.append("💾 ✅ Carro SALVO no banco de dados!\n");
        } else {
            areaSaida.append("❌ Não foi possível salvar. Placa já cadastrada?\n");
        }
    }

    private void atualizarNoBanco() {
        if (!verificarCarro()) return;

        int opcao = JOptionPane.showConfirmDialog(null,
                "Isso vai atualizar os dados no banco de dados.\nContinuar?",
                "🔄 Confirmar Alteração", JOptionPane.YES_NO_OPTION);

        if (opcao == JOptionPane.YES_OPTION) {
            boolean sucesso = dao.atualizar(meuCarro);
            if (sucesso) {
                areaSaida.append("🔄 ✅ Veículo ATUALIZADO com sucesso!\n");
                areaSaida.append("📝 Novos dados: " + meuCarro.getMarca() + " " + meuCarro.getModelo() +
                        " - " + meuCarro.getCor() + "\n");
            } else {
                areaSaida.append("❌ Não foi possível atualizar.\n");
            }
        }
    }

    private void listarDoBanco() {
        areaSaida.append("\n📖 ===== LISTA DE CARROS SALVOS =====\n");
        List<Carro> lista = dao.listarTodos();
        if (lista.isEmpty()) {
            areaSaida.append("📭 Nenhum carro salvo ainda.\n");
        } else {
            for (int i = 0; i < lista.size(); i++) {
                Carro c = lista.get(i);
                areaSaida.append(String.format("%d. %s %s | Cor: %s | Placa: %s\n",
                        i+1, c.getMarca(), c.getModelo(), c.getCor(), c.getPlaca()));
            }
            areaSaida.append("\n💡 Dica: Use 📂 Carregar → edite os dados → clique 🔄 Atualizar!\n");
        }
        areaSaida.append("====================================\n");
    }

    private void excluirDoBanco() {
        String placa = JOptionPane.showInputDialog(null,
                "Digite a placa do carro para excluir:",
                "🗑️ Excluir do Banco", JOptionPane.WARNING_MESSAGE);
        if (placa != null && !placa.isBlank()) {
            boolean ok = dao.excluir(placa.trim());
            if (ok) {
                areaSaida.append("🗑️ ✅ Carro excluído com sucesso!\n");
            } else {
                areaSaida.append("❌ Nenhum carro encontrado com essa placa.\n");
            }
        }
    }

    private void abastecer() {
        if (!verificarCarro()) return;
        String valor = JOptionPane.showInputDialog(null, "Quantos litros?", "⛽ Abastecer", JOptionPane.QUESTION_MESSAGE);
        if (valor != null && !valor.isBlank()) {
            try {
                double litros = Double.parseDouble(valor.trim());
                meuCarro.abastecer(litros);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "⚠️ Número inválido!");
            }
        }
    }

    private void acelerar() {
        if (!verificarCarro()) return;
        String valor = JOptionPane.showInputDialog(null, "Quantos km/h?", "🚀 Acelerar", JOptionPane.QUESTION_MESSAGE);
        if (valor != null && !valor.isBlank()) {
            try {
                int km = Integer.parseInt(valor.trim());
                meuCarro.acelerar(km);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "⚠️ Número inválido!");
            }
        }
    }

    private void frear() {
        if (!verificarCarro()) return;
        String valor = JOptionPane.showInputDialog(null, "Quantos km/h reduzir?", "🛑 Frear", JOptionPane.QUESTION_MESSAGE);
        if (valor != null && !valor.isBlank()) {
            try {
                int km = Integer.parseInt(valor.trim());
                meuCarro.frear(km);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "⚠️ Número inválido!");
            }
        }
    }

    private boolean verificarCarro() {
        if (meuCarro == null) {
            JOptionPane.showMessageDialog(null,
                    "⚠️ Primeiro crie um carro ou carregue um salvo!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TelaCarro().setVisible(true));
    }
}
