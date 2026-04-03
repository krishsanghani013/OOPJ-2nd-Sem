// Program 5: Print Diamond Pattern of Stars
// This program prints a diamond pattern of stars of given height

#include <stdio.h>

int main() {
    int n, i, j, space;
    printf("Enter height of diamond (odd number): ");
    scanf("%d", &n);
    if(n % 2 == 0) {
        printf("Please enter an odd number for height.\n");
        return 1;
    }
    int half = (n + 1) / 2;
    // Upper part
    for(i = 1; i <= half; i++) {
        for(space = 1; space <= half - i; space++) {
            printf("  ");
        }
        for(j = 1; j <= (2 * i - 1); j++) {
            printf("* ");
        }
        printf("\n");
    }
    // Lower part
    for(i = half - 1; i >= 1; i--) {
        for(space = 1; space <= half - i; space++) {
            printf("  ");
        }
        for(j = 1; j <= (2 * i - 1); j++) {
            printf("* ");
        }
        printf("\n");
    }
    return 0;
}
