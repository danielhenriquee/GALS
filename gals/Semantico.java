package gals;

import java.util.Stack;
import java.util.Map;
import java.util.HashMap;

public class Semantico implements Constants
{
    Stack<Integer> pilha = new Stack<>();
    Map<String, Integer> variveis = new HashMap<String, Integer>();
    String varAtual;
    public void executeAction(int action, Token token)	throws SemanticError
    {
        Integer a, b;
        switch (action) {
            case 1: // Empilhar número
                pilha.push(Integer.parseInt(token.getLexeme(), 2));
                break;
            
            case 2: // Soma
                b = pilha.pop();
                a = pilha.pop();
                pilha.push(a + b);
                break;
            
            case 3: // Multiplicação
                b = pilha.pop();
                a = pilha.pop();
                pilha.push(a * b);
                break;
            
            case 4: // Empilhar variável
                Integer val = variveis.get(token.getLexeme());
                if (val == null) throw new SemanticError(
                    "Variável não inicializada: " + token.getLexeme());
                pilha.push(val);
                break;
            
            case 5: // Subtração
                b = pilha.pop();
                a = pilha.pop();
                pilha.push(a - b);
                break;
            
            case 6: // Divisão
                b = pilha.pop();
                a = pilha.pop();
                if (b == 0) throw new SemanticError("Divisão por zero");
                pilha.push(a / b);
                break;
            
            case 7: // Exponenciação
                b = pilha.pop();
                a = pilha.pop();
                pilha.push((int)Math.pow(a, b));
                break;

            case 8: // Show
                System.out.println("Resultado: " + Integer.toBinaryString(variveis.get(varAtual)) + "\n");
                break;

            case 9: // Atribuição
                variveis.put(varAtual, pilha.pop());
                break;

            case 10: // Definir variável atual
                varAtual = token.getLexeme();
                variveis.putIfAbsent(varAtual, 0);
                break;

            case 11: // Logarítmo base 10
                a = pilha.pop();
                pilha.push((int)Math.log10(a));
                break;

            default:
                break;
        }
    }	
}