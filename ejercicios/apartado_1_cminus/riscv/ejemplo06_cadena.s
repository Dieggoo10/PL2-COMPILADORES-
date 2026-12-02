# Ejemplo 6: mostrar una cadena de texto seguida de un número.
#
# C- no tiene cadenas, así que el programa se escribe en C:
#   #include <stdio.h>
#
#   int anio;
#
#   int main(void)
#   {
#       anio = 2026;
#       printf("Practica de compiladores, curso ");
#       printf("%d\n", anio);
#       printf("Siguiente: %d\n", anio + 1);
#       return 0;
#   }
#
# Salida esperada:
#   Practica de compiladores, curso 2026
#   Siguiente: 2027
#
# Decisiones:
#   - Las cadenas van en .data con .string (añade el 0 final). Dentro de
#     la cadena Ripes solo interpreta \n, y conviene no usar tildes ni ñ:
#     la llamada 4 imprime byte a byte y los caracteres no ASCII salen mal.
#   - Llamada 4: a0 = dirección de la cadena (se obtiene con la).
#   - Después se imprime el entero (llamada 1) y el salto de línea
#     (llamada 11), igual que hace output().
#   - El '\n' del final podría ir dentro de otra cadena, pero se usa la
#     llamada 11 para seguir el mismo patrón que output().

        .data
anio:   .word 0                 # int anio;
msg1:   .string "Practica de compiladores, curso "
msg2:   .string "Siguiente: "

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

        # anio = 2026;
        li      t0, 2026
        la      t1, anio
        sw      t0, 0(t1)

        # printf("Practica de compiladores, curso ");
        la      a0, msg1        # a0 = dirección de la cadena
        li      a7, 4           # llamada 4: imprimir cadena
        ecall

        # printf("%d\n", anio);
        la      t0, anio
        lw      t0, 0(t0)
        mv      a0, t0
        li      a7, 1           # imprimir entero
        ecall
        li      a0, 10
        li      a7, 11          # imprimir '\n'
        ecall

        # printf("Siguiente: %d\n", anio + 1);
        la      a0, msg2
        li      a7, 4
        ecall
        la      t0, anio
        lw      t0, 0(t0)
        li      t1, 1
        add     t0, t0, t1      # t0 = anio + 1
        mv      a0, t0
        li      a7, 1
        ecall
        li      a0, 10
        li      a7, 11
        ecall

main_fin:
        # --- epílogo (el "return 0" de C no hace falta en C-) ---
        lw      ra, 12(sp)
        lw      s0, 8(sp)
        addi    sp, sp, 16
        ret
