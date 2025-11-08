
public class Conversor {
    public static String convertir(int numero, int base) {
        if (numero == 0) return "0";
        StringBuilder sb = new StringBuilder();
        while (numero > 0) {
            int rem = numero % base;
            if (rem < 10) sb.append(rem);
            else sb.append((char)('A' + (rem - 10)));
            numero /= base;
        }
        return sb.reverse().toString();
    }

    public static ConversionRecord convertirCompleto(int numero) {
        String bin = convertir(numero, 2);
        String oct = convertir(numero, 8);
        String hex = convertir(numero, 16);
        return new ConversionRecord(numero, bin, oct, hex);
    }
}
