import java.util.*;

public class Main {
    @SuppressWarnings("ConvertToTryWithResources")
    public static void main(String[] args) {
        ProdutoDAO pdao = new ProdutoDAO();
        CategoriaDAO cdao = new CategoriaDAO();
        Scanner sc = new Scanner(System.in);

        System.out.println("Qual tabela você deseja alterar?");
        System.out.println("1 - Produtos | 2 - Categorias");
        int opcao1 = sc.nextInt();
        sc.nextLine(); //limpa buffer

        switch (opcao1) {
            case 1:{ //produto
                System.out.println(
                "1 - Inserir | 2 - Listar | 3 - Atualizar | 4 - Deletar"
                );
                int opcao2 = sc.nextInt();
                sc.nextLine(); //limpa buffer

                switch (opcao2) {
                    case 1:
                        {System.out.println("Nome: ");
                        String nome = sc.nextLine();
                        System.out.println("Preço: ");
                        double preco = sc.nextDouble();
                        Produto p = new Produto(nome, preco);
                        pdao.inserir(p);}
                        break;
                    case 2:
                        {for (Produto prod : pdao.listar()) {
                            System.out.println(
                                prod.getId() + " - " +
                                prod.getNome() + " - R$" +
                                prod.getPreco()
                            );
                        }}
                        break;
                    case 3:
                        {System.out.println("ID do produto: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Novo nome: ");
                        String nome = sc.nextLine();
                        System.out.println("Novo preço: ");
                        double preco = sc.nextDouble();
                        Produto p = new Produto(nome, preco);
                        p.setId(id);
                        pdao.atualizar(p);}
                        break;
                    case 4:
                        {System.out.println("Id do produto a deletar: ");
                        int id = sc.nextInt();
                        pdao.deletar(id);}
                        break;
                    default:
                    System.out.println("Opção Inválida");
                }
                break;
            }
            case 2:{ //categoria
                System.out.println(
                "1 - Inserir | 2 - Listar | 3 - Atualizar | 4 - Deletar"
                );
                int opcao2 = sc.nextInt();
                sc.nextLine(); //limpa buffer
                switch (opcao2) {
                    case 1:
                        {System.out.println("Nome: ");
                        String nome = sc.nextLine();
                        System.out.println("Ativo: ");
                        boolean ativo = sc.nextBoolean();
                        Categoria c = new Categoria(nome, ativo);
                        cdao.inserir(c);}
                        break;
                    case 2:
                        {for (Categoria c : cdao.listar()) {
                            System.out.println(
                            c.getId() + " - " +
                            c.getNome() + " - " +
                            c.getAtivo()
                            );
                        }}
                        break;
                    case 3:
                        {System.out.println("ID da categoria: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Novo nome: ");
                        String nome = sc.nextLine();
                        System.out.println("Novo status (ativo): ");
                        boolean ativo = sc.nextBoolean();
                        Categoria c = new Categoria(nome, ativo);
                        c.setId(id);
                        cdao.atualizar(c);}
                        break;
                    case 4:
                        {System.out.println("Id da categoria a deletar: ");
                        int id = sc.nextInt();
                        pdao.deletar(id);}
                        break;
                    default:
                    System.out.println("Opção Inválida");
                }
                break;
            }
        }
    }
}