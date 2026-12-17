#include <stdio.h>

int main(void) {
    int a, b;
    printf("a = ");
    scanf("%d", &a);
    printf("b = ");
    scanf("%d", &b);

    printf("suma = %d\n", a + b);
    printf("produs = %d\n", a * b);
    printf("media = %.1f\n", (a + b) / 2.0);
    return 0;
}