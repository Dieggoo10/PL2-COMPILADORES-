/* Funciones no void que pueden terminar sin devolver un valor: 4 avisos,
   pero el programa se acepta y se genera código (el enunciado solo pide
   que cada return lleve valor). Las que devuelven por todos los caminos
   no dan aviso. main solo llama a estas últimas. Salida: 27 */

int sinReturn(int x)
{
    output(x);
}                                   /* aviso: no hay ningún return */

int soloIf(int x)
{
    if (x > 0) return 1;
}                                   /* aviso: falta el caso x <= 0 */

bool soloWhile(int x)
{
    while (x > 0) {
        return true;
    }
}                                   /* aviso: si x <= 0 no se entra en el bucle */

char ifFalso(void)
{
    if (0) return 'a';
}                                   /* aviso: la rama del return nunca se ejecuta */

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
