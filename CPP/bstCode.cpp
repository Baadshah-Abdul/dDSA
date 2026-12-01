#include <iostream>

using namespace std;

class Node
{
public:
    int key;
    Node *left;
    Node *right;

    Node(int key)
    {
        this->key = key;
        left = right = nullptr;
    }
};

class BST
{
    Node  *root = nullptr;
    int size = 1;

    Node* insert(Node *n, int key)
    {
        if(n == nullptr)
        {
            size++;
            return new Node(key);
        }
        if(n->key > key)
            n->left = insert(n->left, key);
        else if(n->key < key)
            n->right = insert(n->right, key);
        return n;
    }

    void inorder(Node* n)
    {
        if(n ==  nullptr)
            return;

        if(n->left != nullptr)
        {
            inorder(n->left);
        }
        cout << n->key << endl;
        if(n->right != nullptr)
        {
            inorder(n->right);
        }
    }

    Node* del(Node *n, int key)
    {
        if(n == nullptr)
            return nullptr;

        if(n->key > key)
        {
            n->left = del(n->left, key);
        }
        else if(n->key < key)
            n->right = del(n->right, key);

        else
        {
            //leaf node
            if(n->left == nullptr && n->right == nullptr)
            {
                size--;
                delete n;
                return nullptr;
            }
            //one child
            if(n->left != nullptr && n->right == nullptr)
            {
                size--;
                Node *temp = n->left;
                delete n;
                return temp;
            }
            if(n->left == nullptr && n->right != nullptr)
            {
                size--;
                Node *temp = n->right;
                delete n;
                return  temp;
            }

            //2 children
            if(n->left != nullptr && n->right != nullptr)
            {
                size--;
                Node *temp = n->left;
                while(temp->right != nullptr)
                    temp = temp->right;
                n->key = temp->key;
                n->left = del(n->left, n->key);
            }
        }
        return n;
    }


public:
    void insert(int key)
    {
        root = insert(root, key);
    }

    void inorder()
    {
        inorder(root);
    }

    void del(int key)
    {
        root = del(root, key);
    }

    void getSize()
    {
        cout <<"Size is : " << size << endl;
    }

};


int main()
{
    BST tree;

    tree.insert(12);
    tree.insert(2);
    tree.insert(1);
    tree.insert(15);
    tree.insert(11);

    tree.inorder();

    tree.del(2);

    tree.inorder();
    tree.getSize();

    return 0;
}
