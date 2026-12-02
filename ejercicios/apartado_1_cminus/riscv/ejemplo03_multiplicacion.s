# Ejemplo 3: multiplicar dos enteros guardados en variables globales.
#
# Programa C-:
#   int a;
#   int b;
#   int producto;
#
#   void main(void)
#   {
#       a = 6;
#       b = 7;
#       producto = a * b;
#       output(producto);
#   }
#
# Salida esperada:
#   42
#
# Decisiones:
#   - C- no permite inicializar globales, así que se declaran con .word 0
#     en .data y se les da valor con asignaciones dentro de main.
#   - Una global se lee con  la tX, nombre  +  lw tY, 0(tX)
#     y se escribe con       la tX, nombre  +  sw tY, 0(tX).
#   - Las expresiones se evalúan en los temporales t0, t1, t2... (el
#     resultado de cada subexpresión va al siguiente temporal libre).
#   - main lleva el mismo prólogo/epílogo que cualquier otra función
#     (marco de 16 bytes: ra y s0), aunque aquí no haga falta.

        .data
a:        .word 0               # int a;
b:        .word 0               # int b;
producto: .word 0               # int producto;

        .text
        call main               # arranque: llamar a main...
        li      a7, 10          # ...y terminar cuando vuelva
        ecall

main:
        # --- prólogo: marco de 16 bytes ---
        addi    sp, sp, -16
        sw      ra, 12(sp)      # guardar dirección de retorno
        sw      s0, 8(sp)       # guardar el marco del llamador
        addi    s0, sp, 16      # s0 = base del marco de main

        # a = 6;
        li      t0, 6
        la      t1, a
        sw      t0, 0(t1)

        # b = 7;
        li      t0, 7
        la      t1, b
        sw      t0, 0(t1)

        # producto = a * b;
        la      t0, a
        lw      t0, 0(t0)       # t0 = a
        la      t1, b
        lw      t1, 0(t1)       # t1 = b
        mul     t0, t0, t1      # t0 = a * b   (extensión M)
        la      t1, producto
        sw      t0, 0(t1)       # producto = t0

        # output(producto);
        la      t0, producto
        lw      t0, 0(t0)
        mv      a0, t0          # entero a mostrar
        li      a7, 1           # llamada 1: imprimir entero
        ecall
        li      a0, 10          # '\n'
        li      a7, 11          # llamada 11: imprimir carácter
        ecall

main_fin:
        # --- epílogo ---
        lw      ra, 12(sp)
        lw      s0, 8(sp)
        addi    sp, sp, 16
        ret
