package parcial01;

// Trabajando con variables y literales enteras
public class p016_TrabajandoEnteros {
    public static void main(String[] args) {
        int num1 = 42;
        int num2 = 0x2A;
        int num3 = 0b00101010;
        int num4 = 052;

        byte val1 = 120, val2 = 1;
        short horas = 24, dias = 9099;
        long ganancias = 9223372036854733307L;

        System.out.println("\033[H\033[2J\033[3J");

        System.out.println("Uso de String.formant para formateo de numeros enteros");
        System.out.println(String.format("num1 base decimal : %d", num1));
        System.out.println(String.format("num1 base octal : %o", num1));
        System.out.println(String.format("num2 base hexadecimal : %x", num2));
        System.out.println(String.format("La ganancia anual : %,d", ganancias));

        System.out.println("Uso de integer.toString para formateo de numeros enteros");
        System.out.println("Num2 base decimal :"+ Integer.toString(num2));
        System.out.println("Num2 base octal :"+ Integer.toString(num2,8));
        System.out.println("Num2 base hexadecimal :"+ Integer.toString(num2,16));
        System.out.println("Num2 base decimal :"+ Integer.toString(num2,2));
        System.out.println("Num3 base decimal :"+ Integer.toString(num3,2));
        System.out.println("Num4 base octal :"+ Integer.toString(num4,8));
        System.out.println("Num4 base decimal :"+ Integer.toString(num4,10));
        System.out.println("Uso de System.out.ptinf para dar formato a numeros enteros: ");
        System.out.printf("val1, val2 en formato decimal :%d %d \n ",val1, val2);
        System.out.printf("horas, dias en formato decimal :%d %d \n ",horas, dias);
        System.out.printf("horas, dias en formato octal :%o %o \n ",horas, dias);
        System.out.printf("horas, dias en formato hexadecimal :%x %x \n ",horas, dias);

        System.out.println("\n Uso de MIN_VALUE Y MAX_VALUE conocer los rangos de los numeros enteros: ");
        System.out.println(String.format("\nTipo: bite Min: %d Max:%d",Byte.MIN_VALUE,Byte.MAX_VALUE));
        System.out.println(String.format("\nTipo: short Min: %d Max:%d",Short.MIN_VALUE,Short.MAX_VALUE));
        System.out.println(String.format("\nTipo: Int Min: %d Max:%d",Integer.MIN_VALUE,Integer.MAX_VALUE));
        System.out.println(String.format("\nTipo: long Min: %d Max:%d",Long.MIN_VALUE, Long.MAX_VALUE));
        

    }
}
