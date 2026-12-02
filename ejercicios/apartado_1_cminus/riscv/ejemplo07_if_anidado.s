# Ejemplo 7: if/else anidados que muestran el resultado de cada rama.
#
# Programa C-:
#   void main(void)
#   {
#       int n;
#       n = 3;                         /* rama esperada: n < 5 */
#       if (n < 10) {
#           if (n < 5) output(1);       /* n < 5        */
#           else output(2);             /* 5 <= n < 10  */
#       } else {
#           if (n < 20) output(3);      /* 10 <= n < 20 */
#           else output(4);             /* n >= 20      */
#       }
#       n = 7;                         /* rama esperada: 5 <= n < 10 */
#       if (n < 10) {
#           if (n < 5) output(1);       /* n < 5        */
#           else output(2);             /* 5 <= n < 10  */
#       } else {
#           if (n < 20) output(3);      /* 10 <= n < 20 */
#           else output(4);             /* n >= 20      */
#       }
#       n = 15;                         /* rama esperada: 10 <= n < 20 */
#       if (n < 10) {
#           if (n < 5) output(1);       /* n < 5        */
#           else output(2);             /* 5 <= n < 10  */
#       } else {
#           if (n < 20) output(3);      /* 10 <= n < 20 */
#           else output(4);             /* n >= 20      */
#       }
#       n = 25;                         /* rama esperada: n >= 20 */
#       if (n < 10) {
#           if (n < 5) output(1);       /* n < 5        */
#           else output(2);             /* 5 <= n < 10  */
#       } else {
#           if (n < 20) output(3);      /* 10 <= n < 20 */
#           else output(4);             /* n >= 20      */
#       }
#   }
#
# Salida esperada:
#   1
#   2
#   3
#   4
#
# Se repite el mismo if/else anidado con cuatro valores de n, uno para
# cada rama, de modo que la salida muestra el resultado de las cuatro.
#
# Decisiones:
#   - Esquema de traducción de  if (E) S1 else S2 :
#          E -> t0
#          beqz  t0, si_elseK     # condición falsa: ir a la rama else
#          S1
#          j     si_finK
#      si_elseK:
#          S2
#      si_finK:
#     Sin else, el beqz salta directamente a si_finK.
#   - La condición se calcula como 0/1 (igual que en el ejemplo 5) y luego
#     se salta con beqz. Es el esquema general; un compilador más fino
#     usaría directamente bge t0, t1, si_elseK (ver optimizaciones).
#   - Cada if recibe un número K distinto (un contador global en el compilador),
#     así las etiquetas no se repiten aunque haya anidamiento.
#   - n es local: -12(s0).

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

        # n = 3;
        li      t0, 3
        sw      t0, -12(s0)

        # if (n < 10)                                  [if 1]
        lw      t0, -12(s0)
        li      t1, 10
        slt     t0, t0, t1
        beqz    t0, si_else1
        #   if (n < 5) output(1); else output(2);      [if 2]
        lw      t0, -12(s0)
        li      t1, 5
        slt     t0, t0, t1
        beqz    t0, si_else2
        li      t0, 1           #     output(1);
        mv      a0, t0
        li      a7, 1
        ecall
        li      a0, 10
        li      a7, 11
        ecall
        j       si_fin2
si_else2:
        li      t0, 2           #     output(2);
        mv      a0, t0
        li      a7, 1
        ecall
        li      a0, 10
        li      a7, 11
        ecall
si_fin2:
        j       si_fin1
si_else1:
        #   if (n < 20) output(3); else output(4);     [if 3]
        lw      t0, -12(s0)
        li      t1, 20
        slt     t0, t0, t1
        beqz    t0, si_else3
        li      t0, 3           #     output(3);
        mv      a0, t0
        li      a7, 1
        ecall
        li      a0, 10
        li      a7, 11
        ecall
        j       si_fin3
si_else3:
        li      t0, 4           #     output(4);
        mv      a0, t0
        li      a7, 1
        ecall
        li      a0, 10
        li      a7, 11
        ecall
si_fin3:
si_fin1:

        # n = 7;
        li      t0, 7
        sw      t0, -12(s0)

        # if (n < 10)                                  [if 4]
        lw      t0, -12(s0)
        li      t1, 10
        slt     t0, t0, t1
        beqz    t0, si_else4
        #   if (n < 5) output(1); else output(2);      [if 5]
        lw      t0, -12(s0)
        li      t1, 5
        slt     t0, t0, t1
        beqz    t0, si_else5
        li      t0, 1           #     output(1);
        mv      a0, t0
        li      a7, 1
        ecall
        li      a0, 10
        li      a7, 11
        ecall
        j       si_fin5
si_else5:
        li      t0, 2           #     output(2);
        mv      a0, t0
        li      a7, 1
        ecall
        li      a0, 10
        li      a7, 11
        ecall
si_fin5:
        j       si_fin4
si_else4:
        #   if (n < 20) output(3); else output(4);     [if 6]
        lw      t0, -12(s0)
        li      t1, 20
        slt     t0, t0, t1
        beqz    t0, si_else6
        li      t0, 3           #     output(3);
        mv      a0, t0
        li      a7, 1
        ecall
        li      a0, 10
        li      a7, 11
        ecall
        j       si_fin6
si_else6:
        li      t0, 4           #     output(4);
        mv      a0, t0
        li      a7, 1
        ecall
        li      a0, 10
        li      a7, 11
        ecall
si_fin6:
si_fin4:

        # n = 15;
        li      t0, 15
        sw      t0, -12(s0)

        # if (n < 10)                                  [if 7]
        lw      t0, -12(s0)
        li      t1, 10
        slt     t0, t0, t1
        beqz    t0, si_else7
        #   if (n < 5) output(1); else output(2);      [if 8]
        lw      t0, -12(s0)
        li      t1, 5
        slt     t0, t0, t1
        beqz    t0, si_else8
        li      t0, 1           #     output(1);
        mv      a0, t0
        li      a7, 1
        ecall
        li      a0, 10
        li      a7, 11
        ecall
        j       si_fin8
si_else8:
        li      t0, 2           #     output(2);
        mv      a0, t0
        li      a7, 1
        ecall
        li      a0, 10
        li      a7, 11
        ecall
si_fin8:
        j       si_fin7
si_else7:
        #   if (n < 20) output(3); else output(4);     [if 9]
        lw      t0, -12(s0)
        li      t1, 20
        slt     t0, t0, t1
        beqz    t0, si_else9
        li      t0, 3           #     output(3);
        mv      a0, t0
        li      a7, 1
        ecall
        li      a0, 10
        li      a7, 11
        ecall
        j       si_fin9
si_else9:
        li      t0, 4           #     output(4);
        mv      a0, t0
        li      a7, 1
        ecall
        li      a0, 10
        li      a7, 11
        ecall
si_fin9:
si_fin7:

        # n = 25;
        li      t0, 25
        sw      t0, -12(s0)

        # if (n < 10)                                  [if 10]
        lw      t0, -12(s0)
        li      t1, 10
        slt     t0, t0, t1
        beqz    t0, si_else10
        #   if (n < 5) output(1); else output(2);      [if 11]
        lw      t0, -12(s0)
        li      t1, 5
        slt     t0, t0, t1
        beqz    t0, si_else11
        li      t0, 1           #     output(1);
        mv      a0, t0
        li      a7, 1
        ecall
        li      a0, 10
        li      a7, 11
        ecall
        j       si_fin11
si_else11:
        li      t0, 2           #     output(2);
        mv      a0, t0
        li      a7, 1
        ecall
        li      a0, 10
        li      a7, 11
        ecall
si_fin11:
        j       si_fin10
si_else10:
        #   if (n < 20) output(3); else output(4);     [if 12]
        lw      t0, -12(s0)
        li      t1, 20
        slt     t0, t0, t1
        beqz    t0, si_else12
        li      t0, 3           #     output(3);
        mv      a0, t0
        li      a7, 1
        ecall
        li      a0, 10
        li      a7, 11
        ecall
        j       si_fin12
si_else12:
        li      t0, 4           #     output(4);
        mv      a0, t0
        li      a7, 1
        ecall
        li      a0, 10
        li      a7, 11
        ecall
si_fin12:
si_fin10:

main_fin:
        # --- epílogo ---
        lw      ra, 12(sp)
        lw      s0, 8(sp)
        addi    sp, sp, 16
        ret
