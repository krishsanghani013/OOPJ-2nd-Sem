// Program 3: Print Right Triangle Pattern of Stars
// This program prints a right triangle pattern of stars of given height

#include <stdio.h>

int main() {
    int n, i, j;
    printf("Enter height of triangle: ");
    scanf("%d", &n);
    for(i = 1; i <= n; i++) {
        for(j = 1; j <= i; j++) {
            printf("* ");
        }
        printf("\n");
    }
    return 0;
}
