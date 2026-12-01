#include <iostream>

using namespace std;

int getMax(int arr[], int n)
{
    int max = arr[0];
    for(int  i = 0; i < n; i++)
    {
        if(arr[i] > max)
            max = arr[i];
    }
    return max;
}

void countingSort(int arr[], int place, int n)
{
    int *output = new int[n];
    int count[10] = {0};

    //occurennce of  each digit
    for(int i = 0; i < n; i++)
    {
        int digit = (arr[i]/place) % 10;
        count[digit]++;
    }

    //total count
    for(int i = 1; i < 10; i++)
        count[i]  = count[i] + count[i -1];

    for(int i = n - 1; i >= 0; i--)
    {
        int digit = (arr[i]/place) % 10;
        output[count[digit] - 1] = arr[i];
        count[digit]--;
    }

    //copy top original
    for(int i  =  0; i < n; i++)
    {
        arr[i] = output[i];
    }

    delete[] output;
}

void radixSort(int arr[], int n)
{
    int max= getMax(arr, n);
    for(int place = 1; max/place > 0; place = place * 10)
        countingSort(arr, place, n);
}

int main()
{
    int arr[] = {23,5442,2, 654, 123, 55, 876,9};
    int n = sizeof(arr)/sizeof(arr[0]);

    cout << "Before Sort\n";
    for(int i = 0; i < n; i++)
    {
        cout << arr[i] << " ";
    }
    cout << endl;


    radixSort(arr, n);

    cout << "After Sort\n";
    for(int i = 0; i < n; i++)
    {
        cout << arr[i] << " ";
    }
    cout << endl;

    return 0;
}
