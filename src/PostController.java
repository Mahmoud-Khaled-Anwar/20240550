// Controller
public class PostController {
    private Post model;
    private PostView view;

    public PostController(Post model, PostView view) {
        this.model = model;
        this.view = view;
    }

    public void addComment(String author, String content) {
        Comment comment = new Comment(author, content);
        model.addComment(comment);
        view.display(model);
    }

    public void displayPost() {
        view.display(model);
    }
}
