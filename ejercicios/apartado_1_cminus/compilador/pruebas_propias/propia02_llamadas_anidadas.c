/* Llamadas dentro de argumentos, temporales vivos y nombres de registros */
int ra;

int add(int a, int b)
{
    return a + b;
}

int suma(int a, int b, int c, int d, int e, int f, int g, int h)
{
    return a + b + c + d + e + f + g + h;
}

void main(void)
{
    int sp;
    ra = 3;
    sp = 4;
    output(add(ra, sp));
    output(1 + add(add(1, 2), add(3, ra * sp)));
    output(suma(1, 2, 3, 4, 5, 6, 7, 8));
    output(10 * suma(1, 1, 1, 1, 1, 1, 1, add(1, 1)) + add(2, 3));
}
