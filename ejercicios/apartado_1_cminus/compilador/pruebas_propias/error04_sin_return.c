/* Funciones no void que pueden terminar sin devolver un valor (4 errores).
   Las que devuelven por todos los caminos no dan error. */

int sinReturn(int x)
{
    output(x);
}                                   /* error: no hay ningún return */

int soloIf(int x)
{
    if (x > 0) return 1;
}                                   /* error: falta el caso x <= 0 */

bool soloWhile(int x)
{
    while (x > 0) {
        return true;
    }
}                                   /* error: si x <= 0 no se entra en el bucle */

char ifFalso(void)
{
    if (0) return 'a';
}                                   /* error: la rama del return nunca se ejecuta */

int ifElse(int x)
{
    if (x > 0) return 1;
    else return 2;
}                                   /* bien: devuelve en las dos ramas */

int bloque(int x)
{
    {
        x = x + 1;
        return x;
    }
}                                   /* bien: el bloque acaba en return */

int bucleInfinito(int x)
{
    while (1) {
        if (x > 10) return x;
        x = x * 2;
    }
}                                   /* bien: del while (1) solo se sale con return */

int forSinCondicion(int x)
{
    for (; ; x = x + 1) {
        if (x > 10) return x;
    }
}                                   /* bien: igual que el anterior */

void main(void)
{
    output(ifElse(1) + bloque(2) + bucleInfinito(3) + forSinCondicion(4));
}
