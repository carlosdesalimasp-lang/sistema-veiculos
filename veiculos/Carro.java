package veiculos;

/**
 * Classe que representa um Veículo/Carro
 */
public class Carro {
    // ====================== CONSTANTES ======================
    public static final int VELOCIDADE_MAXIMA = 200; // km/h 🚗

    // ====================== INTERFACE DE LOG ======================
    public interface Logger {
        void enviarMensagem(String texto);
    }

    private static Logger logger = System.out::println;

    public static void setLogger(Logger novoLogger) {
        logger = novoLogger;
    }

    // ====================== ATRIBUTOS ======================
    // Dados de identificação
    private String marca;
    private String modelo;
    private int anoFabricacao;
    private String cor;
    private String placa;
    private String chassi;
    
    // Características técnicas
    private int numeroPortas;
    private String tipoCombustivel;
    private double capacidadeTanque;
    private double potenciaMotor;
    private String tipoCambio;
    
    // Estado do veículo
    private int quilometragem;
    private boolean ligado;
    private double nivelCombustivel;
    private int velocidadeAtual;


    // ====================== CONSTRUTOR ======================
    public Carro(String marca, String modelo, int anoFabricacao, String cor, String placa,
                 String chassi, int numeroPortas, String tipoCombustivel,
                 double capacidadeTanque, double potenciaMotor, String tipoCambio) {
        this.marca = marca;
        this.modelo = modelo;
        this.anoFabricacao = anoFabricacao;
        this.cor = cor;
        this.placa = placa;
        this.chassi = chassi;
        this.numeroPortas = numeroPortas;
        this.tipoCombustivel = tipoCombustivel;
        this.capacidadeTanque = capacidadeTanque;
        this.potenciaMotor = potenciaMotor;
        this.tipoCambio = tipoCambio;
        
        this.quilometragem = 0;
        this.ligado = false;
        this.nivelCombustivel = 0;
        this.velocidadeAtual = 0;
    }

    // ====================== GETTERS (Leitura para o DAO) ======================
    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public int getAnoFabricacao() { return anoFabricacao; }
    public String getCor() { return cor; }
    public String getPlaca() { return placa; }
    public String getChassi() { return chassi; }
    public int getNumeroPortas() { return numeroPortas; }
    public String getTipoCombustivel() { return tipoCombustivel; }
    public double getCapacidadeTanque() { return capacidadeTanque; }
    public double getPotenciaMotor() { return potenciaMotor; }
    public String getTipoCambio() { return tipoCambio; }
    
    public int getQuilometragem() { return quilometragem; }
    public boolean isLigado() { return ligado; }
    public double getNivelCombustivel() { return nivelCombustivel; }
    public int getVelocidadeAtual() { return velocidadeAtual; }


    // ====================== MÉTODOS ======================
    public void ligar() {
        if (!ligado) {
            ligado = true;
            logger.enviarMensagem("🚗 O carro foi ligado.");
        } else {
            logger.enviarMensagem("⚠️ O carro já está ligado.");
        }
    }

    public void desligar() {
        if (ligado && velocidadeAtual == 0) {
            ligado = false;
            logger.enviarMensagem("🚗 O carro foi desligado.");
        } else if (velocidadeAtual > 0) {
            logger.enviarMensagem("⚠️ Pare o carro antes de desligar!");
        } else {
            logger.enviarMensagem("⚠️ O carro já está desligado.");
        }
    }

    public void abastecer(double litros) {
        if (litros > 0) {
            double espacoDisponivel = capacidadeTanque - nivelCombustivel;
            if (litros <= espacoDisponivel) {
                nivelCombustivel += litros;
                logger.enviarMensagem(String.format("⛽ Abastecidos %.2f L. Nível atual: %.2f / %.2f L",
                        litros, nivelCombustivel, capacidadeTanque));
            } else {
                nivelCombustivel = capacidadeTanque;
                logger.enviarMensagem("⛽ Tanque cheio!");
            }
        } else {
            logger.enviarMensagem("⚠️ Quantidade inválida!");
        }
    }

    public void acelerar(int incremento) {
        if (ligado && nivelCombustivel > 0) {
            if (incremento < 0) {
                logger.enviarMensagem("⚠️ Use frear() para reduzir velocidade.");
                return;
            }
            
            int novaVelocidade = velocidadeAtual + incremento;
            
            if (novaVelocidade > VELOCIDADE_MAXIMA) {
                velocidadeAtual = VELOCIDADE_MAXIMA;
                logger.enviarMensagem(String.format("⚠️ Velocidade máxima de %d km/h atingida! Não é um avião! 😄", VELOCIDADE_MAXIMA));
                logger.enviarMensagem(String.format("🚀 Velocidade atual: %d km/h", velocidadeAtual));
            } else {
                velocidadeAtual = novaVelocidade;
                quilometragem += incremento / 10.0;
                nivelCombustivel -= incremento * 0.01;
                logger.enviarMensagem(String.format("🚀 Acelerando... Velocidade atual: %d km/h", velocidadeAtual));
            }
        } else if (!ligado) {
            logger.enviarMensagem("⚠️ Ligue o carro primeiro!");
        } else {
            logger.enviarMensagem("⚠️ Sem combustível! Abasteça primeiro.");
        }
    }

    public void frear(int decremento) {
        if (decremento < 0) {
            logger.enviarMensagem("⚠️ Valor inválido para frear!");
            return;
        }
        if (velocidadeAtual > 0) {
            velocidadeAtual = Math.max(0, velocidadeAtual - decremento);
            logger.enviarMensagem(String.format("🛑 Freando... Velocidade atual: %d km/h", velocidadeAtual));
        } else {
            logger.enviarMensagem("⚠️ O carro já está parado.");
        }
    }


    // ====================== EXIBIR DADOS ======================
    public void exibirInformacoes() {
        logger.enviarMensagem("========================================");
        logger.enviarMensagem("          📋 DADOS DO VEÍCULO           ");
        logger.enviarMensagem("========================================");
        logger.enviarMensagem("Marca:           " + marca);
        logger.enviarMensagem("Modelo:          " + modelo);
        logger.enviarMensagem("Ano:             " + anoFabricacao);
        logger.enviarMensagem("Cor:             " + cor);
        logger.enviarMensagem("Placa:           " + placa);
        logger.enviarMensagem("Chassi:          " + chassi);
        logger.enviarMensagem("Portas:          " + numeroPortas);
        logger.enviarMensagem("Combustível:     " + tipoCombustivel);
        logger.enviarMensagem(String.format("Tanque:          %.2f L", capacidadeTanque));
        logger.enviarMensagem(String.format("Potência:        %.0f cv", potenciaMotor));
        logger.enviarMensagem("Câmbio:          " + tipoCambio);
        logger.enviarMensagem("----------------------------------------");
        logger.enviarMensagem("Velocidade Máx.: " + VELOCIDADE_MAXIMA + " km/h");
        logger.enviarMensagem("Quilometragem:   " + quilometragem + " km");
        logger.enviarMensagem("Status:          " + (ligado ? "🟢 Ligado" : "🔴 Desligado"));
        logger.enviarMensagem(String.format("Combustível:     %.2f L", nivelCombustivel));
        logger.enviarMensagem("Velocidade:      " + velocidadeAtual + " km/h");
        logger.enviarMensagem("========================================\n");
    }


    // ====================== MÉTODO PRINCIPAL ======================
    public static void main(String[] args) {
        Carro meuCarro = new Carro(
                "Toyota",
                "Corolla",
                2024,
                "Branco",
                "ABC-1234",
                "9BRBZ42E9EX000001",
                4,
                "Flex",
                50.0,
                169,
                "Automático"
        );

        meuCarro.exibirInformacoes();
        meuCarro.ligar();
        meuCarro.abastecer(50);
        meuCarro.acelerar(150);
        meuCarro.acelerar(80);
        meuCarro.frear(50);
    }
}
