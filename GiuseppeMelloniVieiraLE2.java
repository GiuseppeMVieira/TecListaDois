/* 1 - Uma classe é um esquema, o qual define os métodos e as variáveis comuns, ou seja, é um molde que define as características e comportamentos de um objeto. 
Além disso, as classes são muito parecidas com os structs em C, como por exemplo, a declaração de variáveis(estáticas e dinâmicas) e métodos, além de alocar memória para acomodar os objetos(instância).


Para definir uma classe:

public class NomeDaClasse
{
    string nome;

    public void MostrarNome()
    {
        System.out.println(nome);
    }
}
*/




/* 2 - Uma instância é um objeto criado a partir de uma classe. Quando um objeto é criado é necessário alocar memória para armazenar as variáveis e métodos definidos na classe.

Para criar uma instância:

public class CriarInstancia
{
    public static void main(String[] args)
    {
        NomeDaClasse obj = new NomeDaClasse();
    }
}
*/ 


/* 3 -Em java, dizer que um métodos está sobrecarregado significa dizer que existem múltiplas versões do mesmo método na mesma classe, mas com valores distintos, ou seja, possui parâmetros diferentes. */


/* 4 - O override consiste em redefinir um método da superclasse utilizando a subclasse, possibilitanto a personalização do comportamento herdado. */


/* 5 - class Mostra extends MostraDados {
    void mostra(int l) {
        System.out.println(l);
    }

    void mostra(float f) {
        System.out.println(f);
    }
}
 */

 /* 6 - 
 interface MostraDados {
     void mostra(int l);
     void mostra(float f);
 }
 
 class Mostra implements MostraDados {
     public void mostra(int l) {
         System.out.println(l);
     }
 
     public void mostra(float f) {
         System.out.println(f);
     }
 }
 
 class ProgPrincipal {
     static int valor = 123;
     static float x = 4.56;
 
     static void mostraValores(MostraDados db) {
         db.mostra(x);
         db.mostra(valor);
     }
 
     public static void main(String[] s) {
         Mostra mostra = new Mostra();
         mostraValores(mostra);
     }
 } */

/*  7 - É possível utilizar dois métodos "mostra()", pois os métodos estão sobrecarregados, ou seja, possuem parâmetros diferentes. */