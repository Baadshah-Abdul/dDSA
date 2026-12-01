#include <iostream>
using namespace std;

const int MAXN = 1005;
int adj[MAXN][MAXN] = {0};
int visited[MAXN] = {0};
int q[MAXN];

void bfs(int start, int n)
{
    int front = 0, rear = 0;

    visited[start] = 1;
    q[rear] = start;
    rear++;

    while(front < rear )
    {
        int u = q[front];
        front++;
        cout << u << " ";

        for(int v = 0; v <= n; v++)
        {
            if(adj[u][v] == 1 && !visited[v])
            {
                visited[v] = 1;
                q[rear] = v;
                rear++;
            }
        }
    }
    cout << endl;

}


int main()
{
    int n, m;
    cout << "Enter the number of nodes and edges: \n";
    cin >> n >> m;

    if (n >= MAXN)
    {
        return 1;
    }

    for (int i = 0; i < m; i++)
    {
        cout << "Enter the connected Nodes\n";
        int u, v;
        cin >> u >> v;
        adj[u][v] = 1;
        adj[v][u] = 1;
    }

    for (int i = 1; i <= n; i++)
    {
        for (int j = 1; j <= n; j++)
        {
            cout << adj[i][j] << " ";
        }
        cout << "\n";
    }

    cout << "Enter the starting node\n";
    int start;
    cin >> start;
    bfs(start, n);
    return 0;
}
