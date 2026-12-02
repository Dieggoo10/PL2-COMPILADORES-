# Ejemplo 5: resultado (0 o 1) de una comparación y de una operación
# lógica entre dos comparaciones.
#
# Programa C- (con las ampliaciones && y || de la PL1):
#   int a;
#   int b;
#
#   void main(void)
#   {
#       a = 3;
#       b = 8;
#       output(a < b);                 /* 1 */
#       output(a == b);                /* 0 */
#       output(a >= b);                /* 0 */
#       output((a < b) && (b < 5));    /* 0 */
#       output((a > b) || (b >= 8));   /* 1 */
#   }
#
# Salida esperada:
#   1
#   0
#   0
#   0
#   1
#
# Decisiones:
#   - Una comparación deja 0 o 1 en un temporal. Solo '<' tiene
#     instrucción propia (slt); el resto se construye así:
#        a <  b :  slt  t0, t0, t1
#        a >  b :  slt  t0, t1, t0                  (b < a)
#        a <= b :  slt  t0, t1, t0 ; xori t0, t0, 1  (no (b < a))
#        a >= b :  slt  t0, t0, t1 ; xori t0, t0, 1  (no (a < b))
#        a == b :  sub  t0, t0, t1 ; seqz t0, t0
#        a != b :  sub  t0, t0, t1 ; snez t0, t0
#   - && y || se evalúan en cortocircuito: si el operando izquierdo ya
#     decide el resultado, el derecho no se evalúa.
#        X && Y :  X -> t0 ; beqz t0, Lfin ; Y -> t0 ; snez t0, t0 ; Lfin:
#        X || Y :  X -> t0 ; snez t0, t0 ; bnez t0, Lfin ; Y -> t0 ;
#                  snez t0, t0 ; Lfin:
#     (snez normaliza cualquier valor distinto de 0 a 1).
#   - Las etiquetas llevan un número para que sean únicas (y_fin1,
#     o_fin2...). Como en C- los identificadores solo tienen letras, una
#     etiqueta con '_' nunca choca con el nombre de una variable o función.

        .data
a:      .word 0                 # int a;
b:      .word 0                 # int b;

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

        # a = 3;
        li      t0, 3
        la      t1, a
        sw      t0, 0(t1)
        # b = 8;
        li      t0, 8
        la      t1, b
        sw      t0, 0(t1)

        # output(a < b);
        la      t0, a
        lw      t0, 0(t0)       # t0 = a
        la      t1, b
        lw      t1, 0(t1)       # t1 = b
        slt     t0, t0, t1      # t0 = (a < b)
        mv      a0, t0
        li      a7, 1
        ecall
        li      a0, 10
        li      a7, 11
        ecall

        # output(a == b);
        la      t0, a
        lw      t0, 0(t0)
        la      t1, b
        lw      t1, 0(t1)
        sub     t0, t0, t1      # t0 = a - b
        seqz    t0, t0          # t0 = (a - b == 0)
        mv      a0, t0
        li      a7, 1
        ecall
        li      a0, 10
        li      a7, 11
        ecall

        # output(a >= b);
        la      t0, a
        lw      t0, 0(t0)
        la      t1, b
        lw      t1, 0(t1)
        slt     t0, t0, t1      # t0 = (a < b)
        xori    t0, t0, 1       # t0 = no (a < b) = (a >= b)
        mv      a0, t0
        li      a7, 1
        ecall
        li      a0, 10
        li      a7, 11
        ecall

        # output((a < b) && (b < 5));
        la      t0, a           # operando izquierdo: a < b
        lw      t0, 0(t0)
        la      t1, b
        lw      t1, 0(t1)
        slt     t0, t0, t1
        beqz    t0, y_fin1      # si es falso, el && ya vale 0
        la      t0, b           # operando derecho: b < 5
        lw      t0, 0(t0)
        li      t1, 5
        slt     t0, t0, t1
        snez    t0, t0          # resultado 0 o 1
y_fin1:
        mv      a0, t0
        li      a7, 1
        ecall
        li      a0, 10
        li      a7, 11
        ecall

        # output((a > b) || (b >= 8));
        la      t0, a           # operando izquierdo: a > b
        lw      t0, 0(t0)
        la      t1, b
        lw      t1, 0(t1)
        slt     t0, t1, t0      # t0 = (b < a) = (a > b)
        snez    t0, t0
        bnez    t0, o_fin2      # si es cierto, el || ya vale 1
        la      t0, b           # operando derecho: b >= 8
        lw      t0, 0(t0)
        li      t1, 8
        slt     t0, t0, t1
        xori    t0, t0, 1
        snez    t0, t0
o_fin2:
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
