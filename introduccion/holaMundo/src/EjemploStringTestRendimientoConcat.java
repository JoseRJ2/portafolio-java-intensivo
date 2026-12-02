public class EjemploStringTestRendimientoConcat {
    public static void main(String []args){
        String a = "a";
        String b = "b";
        String c = a;

        StringBuilder sb = new StringBuilder(a);

        long inicio = System.currentTimeMillis();

        for(int i = 0; i <= 100000; i++){
            //sb.append(a).append(b).append("/n");
            //c = c + a + b;
            c = c.concat(b).concat(a).concat("\n");
        }

        long fin = System.currentTimeMillis();
        System.out.print(fin - inicio);
    }
}
