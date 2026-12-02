# Ejemplo 9: bucle que recorre un array global y suma sus elementos.
#
# Programa C-:
#   int v[6];
#
#   void main(void)
#   {
#       int i;
#       int suma;
#       i = 0;
#       while (i < 6) {             /* rellenar: 1 2 5 10 17 26 */
#           v[i] = i * i + 1;
#           i = i + 1;
#       }
#       suma = 0;
#       i = 0;
#       while (i < 6) {             /* recorrer y sumar */
#           suma = suma + v[i];
#           i = i + 1;
#       }
#       output(suma);
#   }
#
# Salida esperada:
#   61
#
# Decisiones:
#   - C- no permite inicializar arrays, así que v se reserva con .zero 24
#     (6 enteros de 4 bytes) y se rellena con el primer bucle.
#   - i y suma son locales: i en -12(s0), suma en -16(s0).
#   - Dirección de v[E]:
#          E -> tK
#          bltz  tK, error_indice   # índice negativo: terminar con código 1
#          slli  tK, tK, 2          # índice * 4 (bytes por entero)
#          la    tK+1, v
#          add   tK, tK+1, tK       # tK = &v[E]
#     Leer:     lw tK, 0(tK)
#     Escribir: se calcula primero la dirección (tK), después el valor
#               (tK+1) y se hace sw tK+1, 0(tK).
#   - El enunciado pide que un índice negativo pare el programa con la
#     llamada 93 y código 1; el límite superior no se comprueba. La rutina
#     error_indice va al final y la comparten todos los accesos.

        .data
v:      .zero 24                # int v[6];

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

        # i = 0;
        li      t0, 0
        sw      t0, -12(s0)

        # while (i < 6)
mientras_ini1:
        lw      t0, -12(s0)
        li      t1, 6
        slt     t0, t0, t1
        beqz    t0, mientras_fin1
        #   v[i] = i * i + 1;
        lw      t0, -12(s0)     # t0 = i (índice)
        bltz    t0, error_indice
        slli    t0, t0, 2       # t0 = i * 4
        la      t1, v
        add     t0, t1, t0      # t0 = &v[i]
        lw      t1, -12(s0)     # t1 = i
        lw      t2, -12(s0)     # t2 = i
        mul     t1, t1, t2      # t1 = i * i
        li      t2, 1
        add     t1, t1, t2      # t1 = i * i + 1
        sw      t1, 0(t0)       # v[i] = t1
        #   i = i + 1;
        lw      t0, -12(s0)
        li      t1, 1
        add     t0, t0, t1
        sw      t0, -12(s0)
        j       mientras_ini1
mientras_fin1:

        # suma = 0;
        li      t0, 0
        sw      t0, -16(s0)
        # i = 0;
        li      t0, 0
        sw      t0, -12(s0)

        # while (i < 6)
mientras_ini2:
        lw      t0, -12(s0)
        li      t1, 6
        slt     t0, t0, t1
        beqz    t0, mientras_fin2
        #   suma = suma + v[i];
        lw      t0, -16(s0)     # t0 = suma
        lw      t1, -12(s0)     # t1 = i (índice)
        bltz    t1, error_indice
        slli    t1, t1, 2
        la      t2, v
        add     t1, t2, t1      # t1 = &v[i]
        lw      t1, 0(t1)       # t1 = v[i]
        add     t0, t0, t1      # t0 = suma + v[i]
        sw      t0, -16(s0)
        #   i = i + 1;
        lw      t0, -12(s0)
        li      t1, 1
        add     t0, t0, t1
        sw      t0, -12(s0)
        j       mientras_ini2
mientras_fin2:

        # output(suma);
        lw      t0, -16(s0)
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

# Índice negativo: terminar con la llamada 93 y código de salida 1.
error_indice:
        li      a0, 1
        li      a7, 93
        ecall
