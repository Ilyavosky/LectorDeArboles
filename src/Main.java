import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import model.Node;

import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Main {
    public static void main(String[] args) {
        try {
            String json = new String(Files.readAllBytes(Paths.get("tree.json")));
            Gson gson = new Gson();
            Type nodeType = new TypeToken<Node<String>>() {}.getType();
            Node<String> root = gson.fromJson(json, nodeType);

            System.out.println("Valor de la raíz: " + root.getValue());

            System.out.println("--- Análisis del Árbol ---");

            int height = root.getHeight();
            System.out.println("Altura: " + height);

            int levels = height + 1;
            System.out.println("Niveles (Altura + 1): " + levels);

            int degree = root.getDegree();
            System.out.println("Grado (Máx. Hijos): " + degree);

            int order = root.getSize();
            System.out.println("Orden (Tamaño Total): " + order);

            System.out.println("--- Estructura ---");
            printTree(root, 0);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void printTree(Node<String> node, int level) {
        StringBuilder indent = new StringBuilder();
        for (int i = 0; i < level; i++) {
            indent.append("  ");
        }
        System.out.println(indent.toString() + "- " + node.getValue());
        for (Node<String> child : node.getChildren()) {
            printTree(child, level + 1);
        }
    }
}