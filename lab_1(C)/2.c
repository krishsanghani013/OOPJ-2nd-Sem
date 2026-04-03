// Program 2: Print Square Pattern of Stars
// This program prints a square pattern of stars of given size

#include <stdio.h>

int main() {
    int n, i, j;
    printf("Enter size of square: ");
    scanf("%d", &n);
    for(i = 0; i < n; i++) {
        for(j = 0; j < n; j++) {
            printf("* ");
        }
        printf("\n");
    }
    return 0;
}
