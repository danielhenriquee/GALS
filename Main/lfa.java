package Main;
import gals.*;
import java.io.IOException;

public class lfa {
    public static void main(String[] args) throws IOException, AnalysisError {
        String entrada = "A=1010;B=10;C=A+B;show(C);D=C*B;show(D);E=D^B;show(E);F=E-1;show(F);G=F/0;show(G);";
        processamento(entrada);
    }

    private static void processamento(String entrada) throws IOException, AnalysisError {
        try {
            Lexico lexico = new Lexico(new java.io.StringReader(entrada));
            Sintatico sintatico = new Sintatico();
            Semantico semantico = new Semantico();
            sintatico.parse(lexico, semantico);
        } catch (LexicalError | SyntaticError | SemanticError e) {
            System.out.println(e.getMessage());
        }
    }
}
