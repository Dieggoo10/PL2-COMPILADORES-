/* Reglas de mezcla de tipos (ver la tabla del README) y tamaño de arrays */
int datos[1073741824];
bool f(void) { return 9; }
int h(bool x) { return 1; }
int suma(int v[]) { return v[0]; }
void main(void) {
    bool b; int i; char c; char cs[3]; bool bs[2];
    b = 7;
    i = true + 4;
    i = -b;
    i = b * 2;
    if (b < 1) i = 1;
    if (b == 1) i = 1;
    i = bs[b];
    i = h(3);
    i = suma(cs);
    b = i;
    /* A partir de aquí todo es correcto */
    c = 'a'; i = c + 1; c = i; b = i < c; b = b == true; b = !i; b = i && b;
    while (i) i = 0;
    output(b); output(c); output(i);
    i = h(b);
}
