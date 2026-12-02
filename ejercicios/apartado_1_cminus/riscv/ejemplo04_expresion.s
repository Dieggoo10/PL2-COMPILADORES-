# Ejemplo 4: expresión aritmética con paréntesis y varios operadores
# (incluidos la división y el resto).
#
# Programa C-:
#   void main(void)
#   {
#       int x;
#       int y;
#       x = 20;
#       y = 6;
#       output((x + 3) * 4 - x / (y - 2) % 3);
#       output((x - 27) % 4);
#   }
#
# Salida esperada:
#   90
#   -3
#
# Cálculo: (20+3)*4 = 92;  20/(6-2) = 5;  5 % 3 = 2;  92 - 2 = 90.
#          (20-27) % 4 = -7 % 4 = -3 (div/rem truncan hacia cero, como en C).
#
# Decisiones:
#   - x e y son locales: viven en el marco de main, en -12(s0) y -16(s0).
#   - Cada subexpresión deja su valor en el siguiente temporal libre
#     (t0, t1, t2, t3...). Al terminar un operador binario, el resultado
#     queda en el temporal del operando izquierdo y el derecho se libera.
#     Así los paréntesis no necesitan nada especial: solo cambian el orden
#     en que se recorre el árbol.
#
# Registro de activación de main (16 bytes):
#      s0 -  4 : ra
#      s0 -  8 : s0 del llamador
#      s0 - 12 : x
#      s0 - 16 : y        <- sp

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

        # x = 20;
        li      t0, 20
        sw      t0, -12(s0)

        # y = 6;
        li      t0, 6
        sw      t0, -16(s0)

        # output((x + 3) * 4 - x / (y - 2) % 3);
        lw      t0, -12(s0)     # t0 = x
        li      t1, 3
        add     t0, t0, t1      # t0 = x + 3
        li      t1, 4
        mul     t0, t0, t1      # t0 = (x + 3) * 4
        lw      t1, -12(s0)     # t1 = x
        lw      t2, -16(s0)     # t2 = y
        li      t3, 2
        sub     t2, t2, t3      # t2 = y - 2
        div     t1, t1, t2      # t1 = x / (y - 2)
        li      t2, 3
        rem     t1, t1, t2      # t1 = x / (y - 2) % 3
        sub     t0, t0, t1      # t0 = resultado final
        mv      a0, t0
        li      a7, 1           # imprimir entero
        ecall
        li      a0, 10
        li      a7, 11          # imprimir '\n'
        ecall

        # output((x - 27) % 4);
        lw      t0, -12(s0)     # t0 = x
        li      t1, 27
        sub     t0, t0, t1      # t0 = x - 27 = -7
        li      t1, 4
        rem     t0, t0, t1      # t0 = -7 % 4 = -3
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
