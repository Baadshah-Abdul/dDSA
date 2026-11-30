#include <iostream>

using namespace std;

class Node
{
public :
    int value;
    Node *next;

    Node(int value)
    {
        this->value = value;
        next = nullptr;
    }
};

class List
{
    Node *root = nullptr;
    int size = 0;

public:

    void insert(int value)
    {
        if(root == nullptr)
        {
            root = new Node(value);
            size++;
            return;
        }

        Node *temp = root;
        while(temp->next != nullptr)
        {
            temp = temp->next;
        }
        temp->next = new Node(value);
        size++;
        return;
    }

    void insertFront(int value)
    {
        Node *front = new Node(value);

        if(root == nullptr)
        {
            root = front;
            return;
        }

        Node *temp = root;
        front->next = root;
        root = front;
        size++;

    }


    void del(int value)
    {
        Node *prev =  nullptr;
        Node *curr = root;

        while(curr != nullptr && curr->value != value)
        {
            prev = curr;
            curr = curr->next;
        }

        if(curr == nullptr)
        {
            cout << "Not found\n";
            return;
        }

        if(prev == nullptr)
            root = curr->next;
        else
            prev->next = curr->next;

        delete curr;
        size--;
    }

    void  display()
    {
        Node *temp = root;
        while(temp->next !=nullptr)
        {
            cout << temp->value << " ";
            temp = temp->next;
        }
        cout <<temp->value <<  endl;

    }

    void getSize()
    {
        cout << "\nSize is: " <<  size << endl;
    }


};

int main()
{
    List head;

    head.insert(1);
    head.insert(2);
    head.getSize();
    head.insert(32);
    head.getSize();
    head.insert(42);
    head.getSize();
    head.insert(12);
    head.getSize();

    head.display();

    head.del(12);

    head.getSize();

    head.display();

    head.insertFront(2);
    head.getSize();

    head.display();

    head.getSize();

    return  0;
}




