1. The root node in this program is "Start Build"

2. Nodes that have no more children nodes, e.g., Haas Claw, Blade of Despair, Blade of the Heptaseas, Malefic Roar, etc.

3. Because for this program we used Tree N-ary type, not Binary Tree that can contains max of 2 children nodes. This MLBB Build can have many paths, e.g., dagger -> another sub-item or can directly lead to final item.

4. Linear structure: stores elements sequentially, where each element has exactly one predecessor and one successor. Traversal can only be done in one direction, from  the beginning to the end or the opposite.
    Tree structure : hierarchical data structure where each node can have one parent but multiple children, forming a one-to-many relationship. Traversal can be performed in various ways such as preorder, inorder, and postorder.

5. Recursion helps because a tree is a structure that defines itself recursively. Every subtree is a new tree, so the same solution can be applied repeatedly without needing to write different logic for each level.

6. Start Build -> Dagger -> Regular Spear -> Corrosion Scythe

REFLECTION
1. Because one item can possibly lead to another different item, e.g. dagger -> Regular Spear, dagger -> Legion Sword
    where regular spear and legion sword does not have recipe that combining them together.

2. Rekursi bekerja dengan cara setiap method memanggil dirinya sendiri sambil menumpuk di call stack, dan berhenti saat mencapai base case. Di findPath, ada konsep tambahan yaitu backtracking jika jalur salah, node dibatalkan dari path sebelum mencoba jalur lain. Sedangkan di countOccurrencesRec, rekursi tidak berhenti saat ketemu melainkan terus jalan ke seluruh tree untuk mengakumulasi semua kemunculan.

3. Little bit probem when it comes to recursion