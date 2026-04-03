// Program 4: Print Pyramid Pattern of Stars
// This program prints a pyramid pattern of stars of given height

#include <stdio.h>

int main() {
    int n, i, j, space;
    printf("Enter height of pyramid: ");
    scanf("%d", &n);
    for(i = 1; i <= n; i++) {
        for(space = 1; space <= n - i; space++) {
            printf("  ");
        }
        for(j = 1; j <= (2 * i - 1); j++) {
            printf("* ");
        }
        printf("\n");
    }
    return 0;
}
