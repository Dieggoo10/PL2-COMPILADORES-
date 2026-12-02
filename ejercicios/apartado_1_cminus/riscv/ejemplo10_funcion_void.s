# Ejemplo 10: llamada a una función sin parámetros ni valor de retorno.
#
# Programa C-:
#   int contador;
#
#   void incrementa(void)
#   {
#       contador = contador + 1;
#       output(contador);
#   }
#
#   void main(void)
#   {
#       contador = 0;
#       incrementa();
#       incrementa();
#       incrementa();
#   }
#
# Salida esperada:
#   1
#   2
#   3
#
# Decisiones:
#   - Las funciones se escriben en el mismo orden que en el programa C-;
#     el arranque salta a main con call, así que el orden da igual.
#   - Llamada a una función sin argumentos:  call incrementa
#     (call guarda en ra la dirección de vuelta). Si hubiera temporales
#     con valores vivos, se guardarían antes en la pila (ver ejemplo 12).
#   - Todas las funciones tienen el mismo prólogo y epílogo: guardan ra
#     (porque pueden llamar a otras y call lo sobreescribe) y s0 (el
#     llamado debe conservarlo). Por eso main sigue volviendo bien al
#     arranque aunque haya llamado a incrementa.
#   - Una función void termina en su etiqueta  <nombre>_fin : un
#     "return;" se traduciría como  j <nombre>_fin .

        .data
contador: .word 0               # int contador;

        .text
        call main               # arranque: llamar a main...
        li      a7, 10          # ...y terminar cuando vuelva
        ecall

# ---------------------------------------------------------------
# void incrementa(void)
# ---------------------------------------------------------------
incrementa:
        # --- prólogo ---
        addi    sp, sp, -16
        sw      ra, 12(sp)
        sw      s0, 8(sp)
        addi    s0, sp, 16

        # contador = contador + 1;
        la      t0, contador
        lw      t0, 0(t0)
        li      t1, 1
        add     t0, t0, t1
        la      t1, contador
        sw      t0, 0(t1)

        # output(contador);
        la      t0, contador
        lw      t0, 0(t0)
        mv      a0, t0
        li      a7, 1
        ecall
        li      a0, 10
        li      a7, 11
        ecall

incrementa_fin:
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

        # contador = 0;
        li      t0, 0
        la      t1, contador
        sw      t0, 0(t1)

        # incrementa(); (tres veces)
        call    incrementa
        call    incrementa
        call    incrementa

main_fin:
        # --- epílogo ---
        lw      ra, 12(sp)
        lw      s0, 8(sp)
        addi    sp, sp, 16
        ret
