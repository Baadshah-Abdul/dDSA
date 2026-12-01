#include <iostream>

using namespace std;

class Queue
{
    int *arr;
    int front, rear, size, cap;
public:
    Queue(int cap)
    {
        this->cap = cap;
        arr = new int[cap];
        front = rear = 0;
        size = 0;
    }

    void enq(int data)
    {
        if(size == cap)
        {
            printf("Overflow\n");
            return;
        }
        arr[rear] = data;
        rear++;
        size++;
    }

    void deq()
    {
        if(size == 0)
        {
            cout << "Underflow\n";
            return;
        }
        front++;
        size--;
        if(size == 0)
            front = rear = 0;
    }

    void fpeek()
    {
        if(size == 0)
        {
            cout << "empty\n";
            return;
        }
        cout << arr[front] << endl;
    }

    void rpeek()
    {
        if(size == 0)
        {
            cout << "empty\n";
            return;
        }
        cout << arr[rear - 1] << endl;
    }
};

int main()
{
    Queue q(5);

    q.enq(4);
    q.fpeek();
    q.enq(54);
    q.rpeek();
    q.enq(786);
    q.rpeek();
    q.deq();
    q.enq(12);
    q.fpeek();
    q.enq(7);
    q.rpeek();
    q.enq(48);
    q.rpeek();
    q.enq(0);
    q.rpeek();
}
