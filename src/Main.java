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

            System.out.println("Root value: " + root.getValue());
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