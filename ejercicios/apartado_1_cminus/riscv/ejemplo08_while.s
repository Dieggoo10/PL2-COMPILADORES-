# Ejemplo 8: bucle while (cuenta atrás).
#
# Programa C-:
#   void main(void)
#   {
#       int n;
#       n = 5;
#       while (n > 0) {
#           output(n);
#           n = n - 1;
#       }
#       output(0);
#   }
#
# Salida esperada:
#   5
#   4
#   3
#   2
#   1
#   0
#
# Decisiones:
#   - Esquema de traducción de  while (E) S :
#      mientras_iniK:
#          E -> t0
#          beqz  t0, mientras_finK   # condición falsa: salir
#          S
#          j     mientras_iniK       # volver a comprobar
#      mientras_finK:
#   - n > 0 se calcula como 0 < n:  slt t0, t1, t0  (con t0 = n, t1 = 0).
#   - n es local: -12(s0). Se lee y se escribe en memoria en cada
#     iteración (sin optimizar), que es lo que hará el compilador básico.

        .text
        call main               # arranque: llamar a main...
        li      a7, 10          # ...y terminar cuando vuelva
        ecall

main:
        # --- prólogo ---
        addi    sp, sp, -16
        sw      ra, 12(sp)
        sw      s0, 8(sp)
        addi    s0, sp, 16

        # n = 5;
        li      t0, 5
        sw      t0, -12(s0)

        # while (n > 0)
mientras_ini1:
        lw      t0, -12(s0)     # t0 = n
        li      t1, 0
        slt     t0, t1, t0      # t0 = (0 < n) = (n > 0)
        beqz    t0, mientras_fin1
        #   output(n);
        lw      t0, -12(s0)
        mv      a0, t0
        li      a7, 1
        ecall
        li      a0, 10
        li      a7, 11
        ecall
        #   n = n - 1;
        lw      t0, -12(s0)
        li      t1, 1
        sub     t0, t0, t1
        sw      t0, -12(s0)
        j       mientras_ini1
mientras_fin1:

        # output(0);
        li      t0, 0
        mv      a0, t0
        li      a7, 1
        ecall
        li      a0, 10
        li      a7, 11
        ecall

main_fin:
        # --- epílogo ---
        lw      ra, 12(sp)
        lw      s0, 8(sp)
        addi    sp, sp, 16
        ret
