# Ejemplo 12: función recursiva (factorial), guardando en la pila lo
# necesario.
#
# Programa C-:
#   int factorial(int n)
#   {
#       if (n <= 1)
#           return 1;
#       else
#           return n * factorial(n - 1);
#   }
#
#   void main(void)
#   {
#       output(factorial(5));
#       output(factorial(10));
#       output(factorial(3) + factorial(4));
#   }
#
# Salida esperada:
#   120
#   3628800
#   30
#
# Decisiones:
#   - Cada llamada a factorial crea su propio registro de activación en
#     la pila, con su ra, el s0 del llamador y su copia de n. Por eso cada
#     nivel de la recursión tiene su propia n y sabe a dónde volver.
#   - Temporales vivos durante una llamada: en  n * factorial(n - 1)  el
#     valor de n ya está en t0 cuando se llama a factorial, y la llamada
#     puede pisar t0 (lo conserva el llamador). Por eso, antes del call se
#     guardan en la pila los temporales en uso y se recuperan después:
#          addi sp, sp, -16 ; sw t0, 0(sp)    # guardar t0
#          call factorial
#          mv   t1, a0                        # resultado
#          lw   t0, 0(sp) ; addi sp, sp, 16   # recuperar t0
#     Lo mismo pasa en main con  factorial(3) + factorial(4) .
#   - Se reservan 16 bytes aunque t0 solo ocupe 4: el convenio de llamada
#     de RISC-V exige que sp sea múltiplo de 16 en cada call.
#   - n <= 1 se calcula como  no (1 < n):  slt + xori.
#   - El "j si_fin1" tras el primer return no se ejecuta nunca, pero
#     es lo que genera el esquema del if/else; se deja para que el código
#     sea igual al que producirá el compilador.
#
# Registro de activación de factorial (16 bytes):
#      s0 -  4 : ra
#      s0 -  8 : s0 del llamador
#      s0 - 12 : n   (parámetro, de a0)
#      s0 - 16 : (relleno)                <- sp
#      (debajo, bloques de 16 bytes con los temporales guardados
#       durante las llamadas)

        .text
        call main               # arranque: llamar a main...
        li      a7, 10          # ...y terminar cuando vuelva
        ecall

# ---------------------------------------------------------------
# int factorial(int n)
# ---------------------------------------------------------------
factorial:
        # --- prólogo ---
        addi    sp, sp, -16
        sw      ra, 12(sp)
        sw      s0, 8(sp)
        addi    s0, sp, 16
        sw      a0, -12(s0)     # n

        # if (n <= 1)
        lw      t0, -12(s0)     # t0 = n
        li      t1, 1
        slt     t0, t1, t0      # t0 = (1 < n)
        xori    t0, t0, 1       # t0 = (n <= 1)
        beqz    t0, si_else1
        #   return 1;
        li      t0, 1
        mv      a0, t0
        j       factorial_fin
        j       si_fin1         # (inalcanzable, ver comentario de arriba)
si_else1:
        #   return n * factorial(n - 1);
        lw      t0, -12(s0)     # t0 = n
        lw      t1, -12(s0)
        li      t2, 1
        sub     t1, t1, t2      # t1 = n - 1 (argumento)
        mv      a0, t1
        addi    sp, sp, -16     # guardar el temporal vivo t0 (= n);
        sw      t0, 0(sp)       #   16 bytes para que sp siga alineado
        call    factorial
        mv      t1, a0          # t1 = factorial(n - 1)
        lw      t0, 0(sp)       # recuperar t0
        addi    sp, sp, 16
        mul     t0, t0, t1      # t0 = n * factorial(n - 1)
        mv      a0, t0
        j       factorial_fin
si_fin1:

factorial_fin:
        # --- epílogo ---
        lw      ra, 12(sp)
        lw      s0, 8(sp)
        addi    sp, sp, 16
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

        # output(factorial(5));
        li      t0, 5
        mv      a0, t0
        call    factorial
        mv      t0, a0
        mv      a0, t0
        li      a7, 1
        ecall
        li      a0, 10
        li      a7, 11
        ecall

        # output(factorial(10));
        li      t0, 10
        mv      a0, t0
        call    factorial
        mv      t0, a0
        mv      a0, t0
        li      a7, 1
        ecall
        li      a0, 10
        li      a7, 11
        ecall

        # output(factorial(3) + factorial(4));
        li      t0, 3
        mv      a0, t0
        call    factorial
        mv      t0, a0          # t0 = factorial(3)
        li      t1, 4
        mv      a0, t1
        addi    sp, sp, -16     # guardar el temporal vivo t0
        sw      t0, 0(sp)       #   (16 bytes: sp alineado)
        call    factorial
        mv      t1, a0          # t1 = factorial(4)
        lw      t0, 0(sp)       # recuperar t0
        addi    sp, sp, 16
        add     t0, t0, t1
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
