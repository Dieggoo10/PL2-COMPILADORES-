/* Bloques anidados con variables que se ocultan, if sin else y while con return */
int x;

int busca(int n)
{
    int i;
    i = 0;
    while (1) {
        if (i * i >= n) return i;
        i = i + 1;
    }
    return 0 - 1;
}

void main(void)
{
    int x;
    x = 1;
    {
        int x;
        x = 2;
        {
            int x;
            x = 3;
            output(x);
        }
        output(x);
    }
    output(x);
    output(busca(50));
    if (x == 1) output(10);
    if (x != 1) output(11);
    output((7 - 10) / 2);
    output((0 - 7) - (0 - 7) / 2 * 2);
}
