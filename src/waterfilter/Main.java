package waterfilter;

import waterfilter.model.AmostraAgua;
import waterfilter.report.GeradorRelatorio;
import waterfilter.service.AnalisadorAgua;

/**
 * Ponto de entrada da aplicação.
 * Simula três amostras: limpa, semipoluída e muito poluída.
 */
public class Main {

    public static void main(String[] args) {

        AnalisadorAgua  analisador = new AnalisadorAgua();
        GeradorRelatorio gerador   = new GeradorRelatorio();

        AmostraAgua[] amostras = {

            // ✅ Água limpa
            new AmostraAgua(
                "AM-001", "Nascente Serra do Mar",
                7.2,   // pH ideal
                0.5,   // turbidez baixa
                8.0,   // OD alto
                1.5    // DBO baixa
            ),

            // ⚠️ Água semipoluída
            new AmostraAgua(
                "AM-002", "Rio Pinheiros – trecho urbano",
                6.0,   // pH levemente ácido
                6.5,   // turbidez moderada
                4.0,   // OD reduzido
                7.0    // DBO elevada
            ),

            // 🚨 Água muito poluída
            new AmostraAgua(
                "AM-003", "Córrego Industrial – Zona Norte",
                4.5,   // pH crítico
                25.0,  // turbidez crítica
                1.0,   // OD crítico
                18.0   // DBO crítica
            )
        };

        for (AmostraAgua amostra : amostras) {
            var resultado = analisador.analisar(amostra);
            System.out.println(gerador.gerar(resultado));
        }
    }
}
