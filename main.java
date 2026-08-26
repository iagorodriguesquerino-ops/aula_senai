

      public static void main(String[] args) {
        String nome = "Iago";
        Integer idade = 16;
        Double altura = 1.80;

        String nome1 = "Neymar";
        Integer idade1 = 67;
        Double altura1 = 67.69;

        if (altura > altura1) {
            System.out.println("Verdadeiro");
        } else {
            System.out.println("Falso");
        }

        User usuario = new User("Iago", 16, 1.80);
        User usuario2 = new User("Neymar", 67, 67.69);

        String resultadoUsuario = usuario.compararAltura(usuario2.altura);

        System.out.println(resultadoUsuario);

        List<User> listaDeUsuario = new ArrayList<>();

        User messi = new User("Messi", 30, 1.67);
        User yamal = new User("Yamal", 19, 1.75);
        User cristiano = new User("Cristiano", 41, 1.88);

        listaDeUsuario.add(messi);
        listaDeUsuario.add(yamal);
        listaDeUsuario.add(cristiano);

        for (User user : listaDeUsuario) {
            System.out.println(user.compararAltura(altura));
        }

        messi.nome = "Messi";

        for (User user : listaDeUsuario) {
            System.out.println(user.compararAltura(altura));

        }
    }

    public static class User {

        String nome;
        Integer idade;
        Double altura;

        public User(String nome, Integer idade, Double altura) {
            this.nome = nome;
            this.idade = idade;
            this.altura = altura;
        }

        public String compararAltura(Double outraAltura) {
            String resultado = "sem resultado";

            if (this.altura > outraAltura) {
                resultado = this.nome + " é maior";
                return resultado;

            } else {
                resultado = this.nome + " é menor";

                return resultado;
            }
        }
    }
