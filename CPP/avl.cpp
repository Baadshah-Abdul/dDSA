#include <iostream>

using namespace std;

class Node
{
public:
    int key, height;
    Node *left;
    Node *right;

    Node(int key)
    {
        this->key = key;
        height = 1;
        left = right = nullptr;
    }
};

class AVL
{
    Node  *root = nullptr;
    int size = 0;

    int updateHeight(Node *n)
    {
        int hl = n->left ? n->left->height : 0;
        int hr = n->right ? n->right->height : 0;
        return (hl > hr ? hl : hr) + 1;
    }

    int balanceFactor(Node *n)
    {
        if(n == nullptr)
            return 0;

        int hl = n->left ? n->left->height : 0;
        int hr = n->right ? n->right->height : 0;
        return hl- hr;
    }

    Node* rotateRight(Node *n)
    {
        //lc and lcr
        Node *lc = n->left;
        Node *lcr = n->left->right;

        lc->right = n;
        n->left = lcr;

        n->height = updateHeight(n);
        lc->height = updateHeight(lc);
        return lc;
    }

    Node* rotateLeft(Node *n)
    {
        //r and rcl
        Node *rc = n->right;
        Node *rcl = n->right->left;

        rc->left = n;
        n->right = rcl;

        n->height = updateHeight(n);
        rc->height = updateHeight(rc);
        return rc;
    }

    Node* rebalance(Node *n)
    {
        n->height  = updateHeight(n);

        int bf = balanceFactor(n);
        int bflc = balanceFactor(n->left);
        int bfrc = balanceFactor(n->right);

        //LL
        if(bf > 1 && bflc >=0)
            return rotateRight(n);
        //RR
        if(bf < -1 && bfrc <= 0)
            return rotateLeft(n);
        //LR
        if(bf > 1 && bflc < 0)
        {
            n->left = rotateLeft(n->left);
            return rotateRight(n);
        }
        //RL
        if(bf < -1 && bfrc > 0)
        {
            n->right = rotateRight(n->right);
            return rotateLeft(n);
        }
        return n;
    }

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
        else
            return n;

        return rebalance(n);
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
                Node *temp = n->left;
                while(temp->right != nullptr)
                    temp = temp->right;
                n->key = temp->key;
                n->left = del(n->left, n->key);
            }
        }
        return rebalance(n);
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
    AVL tree;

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
