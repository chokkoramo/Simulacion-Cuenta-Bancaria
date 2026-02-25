import java.util.*;

public class Main {
    public static void main(String[] args) {
        int saldoInicial = 1000000;
        int saldoHipoteca = 10500000;
        int cuotaHipoteca = 500000;
        String m = "1:50000;3:-1100000;14:30000;16:300000;20:-900000";

        int movFallidos = 0;
        int saldoCuenta = saldoInicial;
        boolean pagado = false;

        String[] movimientos = m.split(";");
        int indice = 0;

        for (int dia = 1; dia <= 30; dia++) {
            if (dia >= 15 && !pagado) {
                if (saldoCuenta >= cuotaHipoteca) {
                    saldoCuenta -= cuotaHipoteca;
                    saldoHipoteca -= cuotaHipoteca;
                    pagado = true;
                } else {
                    movFallidos++;
                }
            }

            while (indice < movimientos.length) {

                String[] movimiento = movimientos[indice].split(":");
                int diaMovimiento = Integer.parseInt(movimiento[0]);
                int monto = Integer.parseInt(movimiento[1]);

                if (diaMovimiento == dia) {
                    if (monto < 0) {
                        if (saldoCuenta >= -monto) {
                            saldoCuenta += monto;
                        } else {
                            movFallidos++;
                        }
                    } else {
                        saldoCuenta += monto;
                    }

                    indice++;

                } else {
                    break;
                }
            }
        }
        System.out.println("SFC: " + saldoCuenta);
        System.out.println("SFH: " + saldoHipoteca);
        System.out.println("F: " + movFallidos);
    }
}
