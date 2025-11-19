#include <stdio.h>

void calculateWaitingTime(int processes[], int n, int bt[], int wt[], int quantum) {
    int rem_bt[n];
    int i;
    for (i = 0; i < n; i++) 
        rem_bt[i] = bt[i]; // Copy burst times into remaining burst times array
    
    int t = 0; // Current time
    while (1) {
        int done = 1;
        for (i = 0; i < n; i++) {
            if (rem_bt[i] > 0) { // If burst time is left for a process
                done = 0; // There is a pending process
                if (rem_bt[i] > quantum) {
                    t += quantum;
                    rem_bt[i] -= quantum;
                } else {
                    t += rem_bt[i];
                    wt[i] = t - bt[i];
                    rem_bt[i] = 0;
                }
            }
        }
        if (done == 1) break; // If all processes are done
    }
}

void calculateTurnAroundTime(int processes[], int n, int bt[], int wt[], int tat[]) {
    int i;
    for (i = 0; i < n; i++) 
        tat[i] = bt[i] + wt[i];
}

void findAvgTime(int processes[], int n, int bt[], int quantum) {
    int wt[n], tat[n], total_wt = 0, total_tat = 0;
    int i;
    calculateWaitingTime(processes, n, bt, wt, quantum);
    calculateTurnAroundTime(processes, n, bt, wt, tat);

    printf("Processes    Burst Time    Waiting Time    Turnaround Time\n");
    
    for (i = 0; i < n; i++) {
        total_wt += wt[i];
        total_tat += tat[i];
        printf("    %d ", processes[i]);
        printf("          %d ", bt[i]);
        printf("          %d", wt[i]);
        printf("                %d\n", tat[i]);
    }
    printf("Average waiting time = %.2f\n", (float)total_wt / (float)n);
    printf("Average turnaround time = %.2f\n", (float)total_tat / (float)n);
}

int main() {
    int n, quantum, i;
    printf("Enter the number of processes: ");
    scanf("%d", &n);
    int processes[n], burst_time[n];
    
    printf("Enter burst times:\n");
    for (i = 0; i < n; i++) {
        processes[i] = i + 1;
        printf("P[%d]: ", i + 1);
        scanf("%d", &burst_time[i]);
    }
    
    printf("Enter the time quantum: ");
    scanf("%d", &quantum);

    findAvgTime(processes, n, burst_time, quantum);
    return 0;
}

