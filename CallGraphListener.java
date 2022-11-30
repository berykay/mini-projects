import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;
import org.antlr.v4.runtime.misc.*;
import java.util.*;


public class CallGraphListener extends Java8BaseListener {

   
    public static class Node{
        public String pckName;
        public String className;
        public String methodName;

        public Node(String pckName, String className, String methodName){
            this.pckName = pckName;
            this.className = className;
            this.methodName = methodName;
        }

        public String toString(){
            return pckName + "/" + className + "/" + methodName;
        }

    }

    public static class Edge{
        public Node from;
        public Node to;

        public Edge(Node from, Node to){
            this.from = from;
            this.to = to;
        }
    }

    public static class Graph{
        public List<Node> nodes;
        public List<Edge> edges;

        public Graph(){
            nodes = new ArrayList<Node>();
            edges = new ArrayList<Edge>();
        }

        public void addNode(Node node){
            nodes.add(node);
        }

        public void addEdge(Edge edge){
            edges.add(edge);
        }

        public Node getNode(String className, String methodName){
            for(Node n : nodes){
                if(n.className.equals(className) && n.methodName.equals(methodName)){
                    return n;
                }
            }
            return null;
        }

        public void addEdge(Node from, Node to){
            edges.add(new Edge(from, to));
        }

        public boolean isInGraph(Node node){
            for(Node n : nodes){
                if(n.className.equals(node.className) && n.methodName.equals(node.methodName)){
                    return true;
                }
            }
            return false;
        }

    }

    public static Graph graph = new Graph();




    public static void main(String[] args) throws Exception {
        ANTLRInputStream input = new ANTLRInputStream(System.in);
        Java8Lexer lexer = new Java8Lexer(input);
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        Java8Parser parser = new Java8Parser(tokens);
        ParseTree tree = parser.compilationUnit();
        ParseTreeWalker walker = new ParseTreeWalker();
        CallGraphListener listener = new CallGraphListener();
        // This is where we trigger the walk of the tree using our listener.
        walker.walk(listener, tree);

        
        
        
        StringBuilder buf = new StringBuilder();
        buf.append("digraph G {\n");
        
        for(Node n: graph.nodes){
            buf.append("\"" + n + "\""+ "[style=filled fillcolor=green shape=circle];");
        }

        for(Edge e: graph.edges){
            if(!graph.isInGraph(e.to)){
                buf.append("\"" + e.to + "\""+ "[style=filled fillcolor=white shape=circle];");
            }
        }

        for(Edge e: graph.edges){
                buf.append("\"" + e.from + "\" -> \"" + e.to + "\";");
        }

        

        buf.append("}");
        System.out.println(buf.toString());
}



    public String pck = "";
    public String clss = "";
    public String mthd = "";

    public void enterPackageDeclaration(Java8Parser.PackageDeclarationContext ctx) {
        String packageName = ctx.Identifier(0).getText()+ "." + ctx.Identifier(1).getText();
        //System.out.println("1-Package: " + packageName);
        pck = packageName;
    }

    public void enterClassDeclaration(Java8Parser.ClassDeclarationContext ctx) {
        String className = ctx.normalClassDeclaration().Identifier().getText();
        //System.out.println("    2-Active Class: " + className);
        clss = className;

    }

    public void enterMethodDeclaration(Java8Parser.MethodDeclarationContext ctx) {
        String methodName = ctx.methodHeader().methodDeclarator().Identifier().getText();
        //System.out.println("        3-Calling Method: " + methodName);
        mthd = methodName;
        if(graph.getNode(clss, mthd) == null){
            graph.addNode(new Node(pck, clss, mthd));
        }
    }
    
    public void enterA(Java8Parser.AContext ctx) {
        String methodName = ctx.methodName().Identifier().getText();
        //System.out.println("            4-From Self Class Method Called: " + methodName);
        Node from = graph.getNode(clss, mthd);
        Node to = graph.getNode(clss, methodName);
        if(to != null){
            graph.addEdge(from, to);
        }else{
            Node node = new Node(pck, clss, methodName);
            graph.addEdge(from, node);
        }
    }

    public void enterB(Java8Parser.BContext ctx) {
        String ClassName = ctx.typeName().getText();
        String methodName = ctx.Identifier().getText();
        //System.out.println("            5-From Another Class's Method Called: " + ClassName +" "+ methodName);
        Node from = graph.getNode(clss, mthd);
        Node to = graph.getNode(ClassName, methodName);
        if(to != null){
            graph.addEdge(from, to);
        }else{
            Node node = new Node(pck, ClassName, methodName);
            graph.addEdge(from, node);
        }
    }



    

    
    
    



    




}
