/* Varios errores semánticos a la vez */
int output;
void v;

int f(int a, void b)
{
    return;
}

void g(int w[])
{
    int a;
    a = w;
    return 1;
}

void main(void)
{
    int a;
    int b[2];
    a = f;
    a[1] = 2;
    b = 3;
    h(1);
    a(2);
    g(a);
    g(b, 1);
    a = g(b);
    output(g(b));
    output(input());
}
