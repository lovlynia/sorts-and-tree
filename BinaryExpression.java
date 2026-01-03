import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class BinaryExpression {


    public static class Node {
        String value;   // number of variable
        char operator;
        Node left, right;
        boolean check;

        public Node(String value) //constructor for leaf nodes
        {
            this.value = value;
            this.check = false;
        }

        public Node(char operator, Node left, Node right) //constructor for operator nodes
        {
            this.operator = operator;
            this.left = left;
            this.right = right;
            this.check = true;
        }

    public static class Nodes
    {
        private Node[] data; 
        private int top; 

        public Nodes(int capacity) 
        {
            data = new Node[capacity];
            top = -1;
        }

        public void push(Node node) 
        {
            if (top == data.length - 1) 
            {
                throw new StackOverflowError("Stack is full");
            }
            data[++top] = node;
        }

        public Node pop() 
        {
            if (isEmpty()) 
            {
                throw new IllegalStateException("Stack is empty");
            }
            return data[top--];
        }

        public boolean isEmpty() 
        {
            return top == -1;
        }

        public Node peek() 
        {
            if (isEmpty()) 
            {
                throw new IllegalStateException("Stack is empty");
            }
            return data[top];
        }

    }  

    public static class Characters
    {
        private char[] data; 
        private int top; 

        public Characters(int capacity) 
        {
            data = new char[capacity];
            top = -1;
        }

        public void push(char c) 
        {
            if (top == data.length - 1) 
            {
                throw new StackOverflowError("Stack is full");
            }
            data[++top] = c;
        }

        public char pop() 
        {
            if (isEmpty()) 
            {
                throw new IllegalStateException("Stack is empty");
            }
            return data[top--];
        }

        public boolean isEmpty() 
        {
            return top == -1;
        }

        public char peek() 
        {
            if (isEmpty()) 
            {
                throw new IllegalStateException("Stack is empty");
            }
            return data[top];
        }

    }

    
    

    public int evaluate(int[] arr) // Evaluate the expression represented by the tree
    {
        if (!check) //if statement for leaf nodes
        {
            if (value.startsWith("X")) //if statement to check for variable
            {
                int newint = Integer.parseInt(value.substring(1));//extract index from variable
                return arr[newint];//return value from array
            }
            return Integer.parseInt(value);//return int
        }

            int a = left.evaluate(arr);
            int b = right.evaluate(arr);

            switch (operator) 
            {
                case '+': return a + b;
                case '-': return a - b;
                case '*': return a * b;
                case '/': return b != 0 ? a / b : 0;
            }
            return 0;
    }



    public void printTree() 
    {
        int height = getHeight(this);
        int maxLevelNodes = (int)Math.pow(2, height - 1);

        List<Node> nodes = new ArrayList<>();
        nodes.add(this);

        int level = 1;

        while (level <= height) 
        {
            int floor = height - level;
            int edgeLines = (int)Math.pow(2, Math.max(floor - 1, 0));
            int space = 2; 
            int firstSpaces = space * floor + 1;
            int betweenSpaces = space * (floor + 1) + 1;


            printSpaces(firstSpaces);

            List<Node> next = new ArrayList<>();

        
            for (Node myNode : nodes) 
            {
                if (myNode == null) 
                {
                    System.out.print(" ");
                    next.add(null);
                    next.add(null);
                } else 
                {
                    System.out.print(myNode.check ? myNode.operator : myNode.value);
                    next.add(myNode.left);
                    next.add(myNode.right);
                }
                printSpaces(betweenSpaces);
            }
            System.out.println();

        
            for (int i = 1; i <= edgeLines; i++) 
            {
                for (int j = 0; j < nodes.size(); j++) 
                {
                    printSpaces(firstSpaces - i);

                    if (nodes.get(j) == null) 
                    {
                        printSpaces(edgeLines + edgeLines + i + 1);
                        continue;
                    }

                    System.out.print(nodes.get(j).left != null ? "/" : " ");
                    printSpaces(i + i - 1);
                    System.out.print(nodes.get(j).right != null ? "\\" : " ");
                    printSpaces(edgeLines + edgeLines - i + 1);
                }
                System.out.println();
            }

            nodes = next;
            level++;
        }
    }

    public int getHeight(Node n) 
    {
        if (n == null) return 0;
        return 1 + Math.max(getHeight(n.left), getHeight(n.right));
    }

    public void printSpaces(int n) 
    {
        for (int i = 0; i < n; i++) System.out.print(" ");
    }


    
      

    public static Node parseExpression(String s) 
    {
        Nodes stacknodes = new Nodes(200);
        Characters ops = new Characters(200);

        char[] temp = new char[20];
        int len;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (c == ' ') continue;

            if (c == '(') continue;

          
            if (c >= '0' && c <= '9') {
                len = 0;
                while (i < s.length() && s.charAt(i) >= '0' && s.charAt(i) <= '9') {
                    temp[len++] = s.charAt(i);
                    i++;
                }
                i--;
                stacknodes.push(new Node(new String(temp, 0, len)));
            }

            else if (c == 'X') {
                temp[0] = 'X';
                len = 1;
                i++;
                while (i < s.length() && s.charAt(i) >= '0' && s.charAt(i) <= '9') {
                    temp[len++] = s.charAt(i);
                    i++;
                }
                i--;
                stacknodes.push(new Node(new String(temp, 0, len)));
            }

          
            else if (c == '+' || c == '-' || c == '*' || c == '/') {
                ops.push(c);
            }

            else if (c == ')') {
                char op = ops.pop();
                Node right = stacknodes.pop();
                Node left = stacknodes.pop();
                stacknodes.push(new Node(op, left, right));
            }
        }

        return stacknodes.pop();
    }

    
    public static void main (String[] args)
    {
        Scanner scan = new Scanner(System.in);

        int[] vars = new int[100]; 

        System.out.println("Enter fully parenthesized expression:");
        String expr = scan.nextLine();

        Node root = parseExpression(expr);

        while (true) {
            System.out.println("\nExpression Tree:");
            root.printTree();

            System.out.println("\nValue = " + root.evaluate(vars));

            System.out.println("\nUpdate variable (x1,x2,x3=number) or n/a:");
            String input = scan.nextLine().trim();

            if (input.equalsIgnoreCase("n/a")) break;

            if (input.matches("X\\d+ *= *-?\\d+")) {
                String[] parts = input.split("=");
                String var = parts[0].trim();
                int index = Integer.parseInt(var.substring(1));
                int value = Integer.parseInt(parts[1].trim());
                vars[index] = value;
            } else {
                System.out.println("Invalid format!");
            }
        }

        scan.close();
    }
}
}
    
