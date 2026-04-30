// Main - Entry Point
public class Main {
    public static void main(String[] args) {
        // Create the Model
        Post post = new Post("Hassan", "YOLO!");

        // Create the View
        PostView view = new PostView();

        // Create the Controller
        PostController controller = new PostController(post, view);

        // Display initial state
        controller.displayPost();

        System.out.println("------------------------------");

        // Add a comment and display updated state
        controller.addComment("Omar", "widsom :D");
    }
}
