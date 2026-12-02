# Ejemplo 11: llamada a una función con varios parámetros que devuelve
# un entero.
#
# Programa C-:
#   int combina(int a, int b, int c)
#   {
#       int r;
#       r = a * 100 + b * 10;
#       return r + c;
#   }
#
#   void main(void)
#   {
#       int x;
#       x = combina(1, 2, 3);
#       output(x);
#       output(combina(x, 4, 5) - 1);
#   }
#
# Salida esperada:
#   123
#   12344
#
# Decisiones (convenio de llamada de RISC-V):
#   - Los argumentos se evalúan de izquierda a derecha en temporales y se
#     copian a a0, a1, a2... justo antes del call. El resultado vuelve en a0.
#   - Al empezar, la función copia sus parámetros desde a0..a2 a su marco,
#     para que se puedan usar como cualquier variable local y para que no
#     se pierdan si la función llama a otra.
#   - return E :  E -> t0 ; mv a0, t0 ; j combina_fin
#     Así todas las salidas pasan por el mismo epílogo.
#   - Usar a0 nada más volver (mv tK, a0), antes de que otra llamada lo pise.
#
# Registro de activación de combina (32 bytes, múltiplo de 16):
#      s0 -  4 : ra                      (28(sp))
#      s0 -  8 : s0 del llamador         (24(sp))
#      s0 - 12 : a   (parámetro 1, de a0)
#      s0 - 16 : b   (parámetro 2, de a1)
#      s0 - 20 : c   (parámetro 3, de a2)
#      s0 - 24 : r   (variable local)
#      s0 - 28 : (relleno)
#      s0 - 32 : (relleno)                <- sp
#
# Registro de activación de main (16 bytes):
#      s0 -  4 : ra
#      s0 -  8 : s0 del llamador
#      s0 - 12 : x
#      s0 - 16 : (relleno)                <- sp

        .text
        call main               # arranque: llamar a main...
        li      a7, 10          # ...y terminar cuando vuelva
        ecall

# ---------------------------------------------------------------
# int combina(int a, int b, int c)
# ---------------------------------------------------------------
combina:
        # --- prólogo ---
        addi    sp, sp, -32
        sw      ra, 28(sp)
        sw      s0, 24(sp)
        addi    s0, sp, 32
        sw      a0, -12(s0)     # a
        sw      a1, -16(s0)     # b
        sw      a2, -20(s0)     # c

        # r = a * 100 + b * 10;
        lw      t0, -12(s0)     # t0 = a
        li      t1, 100
        mul     t0, t0, t1      # t0 = a * 100
        lw      t1, -16(s0)     # t1 = b
        li      t2, 10
        mul     t1, t1, t2      # t1 = b * 10
        add     t0, t0, t1      # t0 = a * 100 + b * 10
        sw      t0, -24(s0)     # r = t0

        # return r + c;
        lw      t0, -24(s0)     # t0 = r
        lw      t1, -20(s0)     # t1 = c
        add     t0, t0, t1
        mv      a0, t0          # valor de retorno en a0
        j       combina_fin

combina_fin:
        # --- epílogo ---
        lw      ra, 28(sp)
        lw      s0, 24(sp)
        addi    sp, sp, 32
        ret

# ---------------------------------------------------------------
# void main(void)
# ---------------------------------------------------------------
main:
        # --- prólogo ---
        addi    sp, sp, -16
        sw      ra, 12(sp)
        sw      s0, 8(sp)
        addi    s0, sp, 16

        # x = combina(1, 2, 3);
        li      t0, 1           # argumento 1
        li      t1, 2           # argumento 2
        li      t2, 3           # argumento 3
        mv      a0, t0
        mv      a1, t1
        mv      a2, t2
        call    combina         # no hay temporales vivos que guardar
        mv      t0, a0          # t0 = valor devuelto
        sw      t0, -12(s0)     # x = t0

        # output(x);
        lw      t0, -12(s0)
        mv      a0, t0
        li      a7, 1
        ecall
        li      a0, 10
        li      a7, 11
        ecall

        # output(combina(x, 4, 5) - 1);
        lw      t0, -12(s0)     # argumento 1: x
        li      t1, 4           # argumento 2
        li      t2, 5           # argumento 3
        mv      a0, t0
        mv      a1, t1
        mv      a2, t2
        call    combina
        mv      t0, a0          # t0 = combina(x, 4, 5)
        li      t1, 1
        sub     t0, t0, t1      # t0 = combina(x, 4, 5) - 1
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
