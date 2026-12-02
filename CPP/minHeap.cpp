#include <iostream>

using namespace std;

class minheap
{
    int *arr;
    int size, cap;

    void siftup(int i)
    {
        while(i > 0)
        {
            int p = (i - 1)/2;//parent
            if(arr[p] <= arr[i])
                break;
            swap(arr[p], arr[i]);
            i = p;
        }
    }

    void siftdown(int i)
    {
        while(true)
        {
            int lc = 2*i + 1, rc = 2*i + 2;
            int smallest = i;
            if(lc < size && arr[lc] < arr[smallest])
                smallest = lc;
            if(rc < size && arr[rc] < arr[smallest])
                smallest = rc;

            if(smallest == i)
                break;
            swap(arr[i], arr[smallest]);
            i = smallest;
        }
    }
public:

    minheap(int cap)
    {
        this->cap = cap;
        size = 0;
        arr = new int[cap];
    }


    void build(int *a, int n)
    {
        for(int i = 0; i < n; i++)
            arr[i] = a[i];
        size = n;
        for(int i = n/2 - 1; i >= 0; i--)
            siftdown(i);
    }

    void push(int data)
    {
        if(size == cap)
        {
            cout << "Full\n";
            return;
        }
        arr[size] = data;
        size++;
        siftup(size - 1);
    }

    void pop()
    {
        if(size == 0)
        {
            cout << "empty\n";
            return;
        }
        arr[0] = arr[size -1];
        size--;
        if(size > 0)
            siftdown(0);
    }

    bool empty()
    {
        return size == 0;
    }

    int top()
    {
        return arr[0];
    }
};

int main()
{
    minheap mh(4);

    int n;
    cout << "Enter capacity\n";
    cin >> n;

    int *arr = new  int[n];
    for(int  i = 0; i < n ; i++)
        cin >> arr[i];

    mh.build(arr, n);

    while (!mh.empty())
    {
        cout << mh.top() << " ";
        mh.pop();
    }
    cout << endl;

    return 0;
}

