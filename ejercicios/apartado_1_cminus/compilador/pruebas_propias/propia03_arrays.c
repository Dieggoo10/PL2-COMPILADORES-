/* Arrays: array local grande, asignación encadenada con elementos, array pasado dos veces */
int g[4];

void rellena(int v[], int n, int x)
{
    int i;
    i = 0;
    while (i < n) {
        v[i] = x + i;
        i = i + 1;
    }
}

int ultimo(int v[], int n)
{
    return v[n - 1];
}

int reenvia(int w[], int n)
{
    return ultimo(w, n);
}

void main(void)
{
    int a;
    int grande[1000];
    int b;
    rellena(grande, 1000, 5);
    output(grande[999]);
    output(reenvia(grande, 10));
    a = g[1] = b = 6;
    output(a + g[1] + b);
    rellena(g, 4, 100);
    output(g[0] + g[3]);
}
