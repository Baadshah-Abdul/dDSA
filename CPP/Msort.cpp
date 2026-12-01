#include <iostream>

using namespace std;


void merge(int arr[], int l, int mid, int h)
{
    //size of arr
    int ls = mid - l +1;
    int rs = h - mid;

    //create arr
    int *larr = new int[ls];
    int *rarr = new int[rs];

    for(int i = 0; i < ls; i++)
        larr[i] = arr[l+i];

    for(int i = 0; i < rs; i++)
        rarr[i] = arr[mid + i + 1];

    //merge
    int i = 0, j = 0, k = l;

    while(i < ls && j < rs)
    {
        if(larr[i] <= rarr[j])
        {
            arr[k] = larr[i];
            i++;
            k++;
        }
        else
        {
            arr[k] = rarr[j];
            j++;
            k++;
        }
    }

    //copy left over
    while(i < ls)
    {
        arr[k] = larr[i];
        i++;
        k++;
    }
    while(j < rs)
    {
        arr[k] = rarr[j];
        j++;
        k++;
    }

    delete larr;
    delete rarr;
}

void mergeSort(int arr[], int l, int h)
{
    if(l < h)
    {
        int mid = (l+h)/2;
        mergeSort(arr, l, mid);
        mergeSort(arr, mid + 1, h);
        merge(arr, l, mid, h);
    }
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

    mergeSort(arr, 0, n-1);

    cout << "After Sort\n";
    for(int i = 0; i < n; i++)
    {
        cout << arr[i] << " ";
    }
    cout << endl;

}

